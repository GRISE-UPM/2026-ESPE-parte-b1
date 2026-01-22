package es.upm.grise.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
	public void testAddSubscriberSuccessfully() {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		
		assertDoesNotThrow(() -> service.addSubscriber(user));
		assertTrue(service.getSubscribers().contains(user));
	}
	
	@Test
	public void testAddSubscriberWithNullUserThrowsException() {
		assertThrows(NullUserException.class, () -> service.addSubscriber(null));
	}
	
	@Test
	public void testAddExistingUserThrowsException() throws NullUserException, ExistingUserException, LocalUserDoesNotHaveNullEmailException {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		
		service.addSubscriber(user);
		
		assertThrows(ExistingUserException.class, () -> service.addSubscriber(user));
	}
	
	@Test
	public void testAddSubscriberWithLOCALDeliveryAndNullEmail() {
		User user = new User();
		user.setEmail(null);
		user.setDelivery(Delivery.LOCAL);
		
		assertDoesNotThrow(() -> service.addSubscriber(user));
		assertTrue(service.getSubscribers().contains(user));
	}
	
	@Test
	public void testAddSubscriberWithLOCALDeliveryAndNonNullEmailThrowsException() {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.LOCAL);
		
		assertThrows(LocalUserDoesNotHaveNullEmailException.class, () -> service.addSubscriber(user));
	}
	
	@Test
	public void testServiceStartsWithNoSubscribers() {
		assertTrue(service.getSubscribers().isEmpty());
	}
	
	@Test
	public void testAddMultipleSubscribers() throws NullUserException, ExistingUserException, LocalUserDoesNotHaveNullEmailException {
		User user1 = new User();
		user1.setEmail("user1@example.com");
		user1.setDelivery(Delivery.DO_NOT_DELIVER);
		
		User user2 = new User();
		user2.setEmail("user2@example.com");
		user2.setDelivery(Delivery.DO_NOT_DELIVER);
		
		service.addSubscriber(user1);
		service.addSubscriber(user2);
		
		assertEquals(2, service.getSubscribers().size());
		assertTrue(service.getSubscribers().contains(user1));
		assertTrue(service.getSubscribers().contains(user2));
	}
	
}
