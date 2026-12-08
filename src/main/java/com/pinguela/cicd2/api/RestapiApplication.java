package com.pinguela.cicd2.api;

import org.glassfish.jersey.internal.JaxrsProviders;
import org.glassfish.jersey.server.ResourceConfig;

import jakarta.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class RestapiApplication extends ResourceConfig{
	//ResourceConfig is a subclass of Application
	public RestapiApplication() {
		 // in case automatic scan is not enabled: para descubrir os paquetes rexistramos os 
                 //o paquete cos puntos de servizo
                 packages("com.pinguela.cicd2.api");
                 // ou, se está no mesmo paquete que a clase actual:
                 //packages(RestapiApplication.class.getPackage().getName());
                 
                 // Rexistramos os proveedores para serializar/deserializar obxectos JSON
                  //register(JaxrsProviders.class);
	}
}
