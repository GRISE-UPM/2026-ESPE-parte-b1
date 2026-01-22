package es.upm.grise.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import es.upm.grise.profundizacion.exceptions.*;


public class SubscriptionServiceTest {

    private SubscriptionService service = new SubscriptionService();
    private User user;

    @Test
    public void testUsuarioNulo() {
        user = null;

        assertThrows(
            NullUserException.class,
            () -> service.addSubscriber(user)
        );
    }

	@Test 
	public void testUsuarioExistente() throws Exception { 
		user = new User(); 
		service.addSubscriber(user); 
		assertThrows(
			ExistingUserException.class, 
			() -> { service.addSubscriber(user);

		}); 
	}

    @Test
    public void testUsuarioLocalConEmailNoNulo() {
        user = new User();
        user.setDelivery(Delivery.LOCAL);
        user.setEmail("user@email.com");

        assertThrows(
            LocalUserDoesNotHaveNullEmailException.class,
            () -> service.addSubscriber(user)
        );
    }

    @Test
    public void testUsuarioLocalConEmailNulo() {
        user = new User();
        user.setDelivery(Delivery.LOCAL);
        user.setEmail(null);

        assertDoesNotThrow(
            () -> service.addSubscriber(user)
        );
    }

    @Test
    public void testUsuarioNoLocalConEmail() {
        user = new User();
        user.setDelivery(Delivery.DO_NOT_DELIVER);
        user.setEmail("user@email.com");

        assertDoesNotThrow(
            () -> service.addSubscriber(user)
        );
    }
}
