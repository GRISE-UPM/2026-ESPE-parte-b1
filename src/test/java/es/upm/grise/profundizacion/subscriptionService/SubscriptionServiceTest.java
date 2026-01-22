package es.upm.grise.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.ExistingUserException;
import es.upm.grise.profundizacion.exceptions.LocalUserDoesNotHaveNullEmailException;
import es.upm.grise.profundizacion.exceptions.NullUserException;

public class SubscriptionServiceTest {
	//Aqui se realizan los test a ejecutar
	
	@Test
	public void smokeTest() {
		SubscriptionService service = new SubscriptionService();

		      assertThrows(NullUserException.class, () -> {
            service.addSubscriber(null);
        });


	}


	@Test
    public void usuarioTest() throws Exception{
		SubscriptionService service = new SubscriptionService();
		User user = new User();
		user.setEmail("alejo@espe.edu.ec");
		user.setDelivery(Delivery.DIGITAL);

		service.addSubscriber(user);
		
       
 		assertThrows(ExistingUserException.class, () -> {
            service.addSubscriber(user);
    });
	}

	@Test
    public void usuarioTes() {		
		User user2 = new User();
		user2.setEmail("erick@hotmail.com");
		user2.setDelivery(Delivery.LOCAL);
		
        SubscriptionService service = new SubscriptionService();
 		      assertThrows(LocalUserDoesNotHaveNullEmailException.class, () -> {
            service.addSubscriber(user2);
	});
	}

	@Test
    public void usuarioCuartro() throws Exception {		
		User user2 = new User();
		user2.setEmail("erick@hotmail.com");
		user2.setDelivery(Delivery.DIGITAL);
		
        SubscriptionService service = new SubscriptionService();
 		      
            service.addSubscriber(user2);
	
	}
	


	
}
