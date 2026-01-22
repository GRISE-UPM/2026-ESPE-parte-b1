package es.upm.grise.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.ExistingUserException;
import es.upm.grise.profundizacion.exceptions.LocalUserDoesNotHaveNullEmailException;
import es.upm.grise.profundizacion.exceptions.NullUserException;

public class SubscriptionServiceTest {
	
	private SubscriptionService subscriptionService;
	
	@BeforeEach
	public void setUp() {
		subscriptionService = new SubscriptionService();
	}
	
	@Test
	public void smokeTest() {}
	
	@Test
	public void testAddSubscriberNullUser() {
		assertThrows(NullUserException.class, () -> {
			subscriptionService.addSubscriber(null);
		});
	}
	
	@Test
	public void testAddSubscriberExistingUser() throws Exception {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		
		subscriptionService.addSubscriber(user);
		
		assertThrows(ExistingUserException.class, () -> {
			subscriptionService.addSubscriber(user);
		});
	}
	
	@Test
	public void testAddSubscriberLocalWithEmail() {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.LOCAL);
		
		assertThrows(LocalUserDoesNotHaveNullEmailException.class, () -> {
			subscriptionService.addSubscriber(user);
		});
	}
	
	@Test
	public void testAddSubscriberLocalWithoutEmail() throws Exception {
		User user = new User();
		user.setEmail(null);
		user.setDelivery(Delivery.LOCAL);
		
		subscriptionService.addSubscriber(user);
		
		assertTrue(subscriptionService.getSubscribers().contains(user));
	}
	
	@Test
	public void testAddSubscriberDoNotDeliver() throws Exception {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		
		subscriptionService.addSubscriber(user);
		
		assertTrue(subscriptionService.getSubscribers().contains(user));
	}
	
	@Test
	public void testAddSubscriberSuccess() throws Exception {
		User user = new User();
		user.setEmail("test@example.com");
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		
		subscriptionService.addSubscriber(user);
		
		assertEquals(1, subscriptionService.getSubscribers().size());
		assertTrue(subscriptionService.getSubscribers().contains(user));
	}
	
}
