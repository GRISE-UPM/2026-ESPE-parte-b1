package es.upm.grise.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.ExistingUserException;
import es.upm.grise.profundizacion.exceptions.LocalUserDoesNotHaveNullEmailException;
import es.upm.grise.profundizacion.exceptions.NullUserException;

public class SubscriptionServiceTest {

	@Test
	public void addSubscriber_localWithNullEmail_isAdded() throws Exception {
		SubscriptionService service = new SubscriptionService();
		User user = new User();
		user.setDelivery(Delivery.LOCAL);
		user.setEmail(null);
		service.addSubscriber(user);
		assertTrue(service.getSubscribers().contains(user));
	}

	@Test
	public void addSubscriber_localWithNonNullEmail_throws() {
		SubscriptionService service = new SubscriptionService();
		User user = new User();
		user.setDelivery(Delivery.LOCAL);
		user.setEmail("a@b.com");
		assertThrows(LocalUserDoesNotHaveNullEmailException.class, () -> service.addSubscriber(user));
	}

	@Test
	public void addSubscriber_nullUser_throws() {
		SubscriptionService service = new SubscriptionService();
		assertThrows(NullUserException.class, () -> service.addSubscriber(null));
	}

	@Test
	public void addSubscriber_existingUser_throws() throws Exception {
		SubscriptionService service = new SubscriptionService();
		User user = new User();
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		user.setEmail("dup@ex.com");
		service.addSubscriber(user);
		assertThrows(ExistingUserException.class, () -> service.addSubscriber(user));
	}

	@Test
	public void addSubscriber_doNotDeliverWithEmail_isAdded() throws Exception {
		SubscriptionService service = new SubscriptionService();
		User user = new User();
		user.setDelivery(Delivery.DO_NOT_DELIVER);
		user.setEmail("user@example.com");
		service.addSubscriber(user);
		assertTrue(service.getSubscribers().contains(user));
	}

}
