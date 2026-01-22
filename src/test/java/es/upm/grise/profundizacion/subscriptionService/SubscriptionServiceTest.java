//UNIVERSIDAD DE LAS FUERZAS ARMADAS - ESPE
//César Luis Galarza Villalva
//Sangolquí, 22th January, 2026

//JUnit test class for CruiseControl with StandAlone

package es.upm.grise.profundizacion.subscriptionService;
//Because the call of lib.jar is faling, we need to improve with import
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
//For the @BeforeEach in the original code, its necessary 
//to import another library that not know before
import org.junit.jupiter.api.BeforeEach;

import es.upm.grise.profundizacion.exceptions.ExistingUserException;
import es.upm.grise.profundizacion.exceptions.LocalUserDoesNotHaveNullEmailException;
import es.upm.grise.profundizacion.exceptions.NullUserException;

public class SubscriptionServiceTest {
    
    private SubscriptionService service;
    
    @BeforeEach
    public void setUp() {
        service = new SubscriptionService();
    }

    @Test
    public void testAddSubscriber_NullUser_ThrowsException() {
        assertThrows(NullUserException.class, () -> service.addSubscriber(null));
    }

    @Test
    public void testAddSubscriber_ExistingUser_ThrowsException() throws NullUserException, ExistingUserException, LocalUserDoesNotHaveNullEmailException {
        User user = new User();
        user.setDelivery(Delivery.DO_NOT_DELIVER);
        user.setEmail("test@email.com");
        
        service.addSubscriber(user);
        
        assertThrows(ExistingUserException.class, () -> service.addSubscriber(user));
    }

    @Test
    public void testAddSubscriber_LocalDeliveryWithEmail_ThrowsException() {
        User user = new User();
        user.setDelivery(Delivery.LOCAL);
        user.setEmail("error@email.com");
        
        assertThrows(LocalUserDoesNotHaveNullEmailException.class, () -> service.addSubscriber(user));
    }

    @Test
    public void testAddSubscriber_LocalDeliveryNullEmail_Success() throws NullUserException, ExistingUserException, LocalUserDoesNotHaveNullEmailException {
        User user = new User();
        user.setDelivery(Delivery.LOCAL);
        user.setEmail(null);
        
        service.addSubscriber(user);
        
        assertTrue(service.getSubscribers().contains(user));
        assertEquals(1, service.getSubscribers().size());
    }

    @Test
    public void smokeTest(){}
}