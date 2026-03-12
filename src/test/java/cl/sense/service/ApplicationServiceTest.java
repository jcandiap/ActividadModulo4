package cl.sense.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@DisplayName("Pruebas del sistema de gestión de servicios")
public class ApplicationServiceTest {

    private ApplicationService applicationService;
    private Notificator notificatorMock;

    @BeforeEach
    void setUp() {
        notificatorMock = mock(Notificator.class);
        applicationService = new ApplicationService(notificatorMock);
    }

    @Nested
    @DisplayName("Pruebas de calculo de costos de servicio")
    class CostCalculationTest {

        @Test
        @DisplayName("Debe calcular correctamente el total con recargos de Internet y TV")
        void testCalculateTotalForClients() {
            String rut = "19236274-1";
            applicationService.registerClient(rut, "Jose Candia");

            applicationService.addInternetService(rut, "Plan fibra", 20000, 600);
            applicationService.addTelevisionService(rut, "Plan 150 canales", 30000, true);

            double spectedTotal = (20000 + 30000) + (10000 + 7000);
            double total = applicationService.calculateTotalForClient(rut);

            assertEquals(spectedTotal, total);

            verify(notificatorMock, times(1)).sendNotification(anyString());
        }

        @Test
        @DisplayName("Debe aplicar recargo en Telefonía cuando supera los 300 minutos")
        void testTelephonyExtraCharge() {
            String rut = "11222333-4";
            applicationService.registerClient(rut, "Ana Maria");

            applicationService.addTelephonyService(rut, "Plan Pro", 10000, 400);

            double total = applicationService.calculateTotalForClient(rut);
            assertEquals(15000, total, "El recargo de telefonía no se aplicó correctamente");
        }

        @Test
        @DisplayName("Debe retornar cero si el cliente no tiene servicios contratados")
        void testTotalForClientWithNoServices() {
            String rut = "99888777-6";
            applicationService.registerClient(rut, "Carlos Solo");

            double total = applicationService.calculateTotalForClient(rut);
            assertEquals(0, total, "El total debería ser 0 para un cliente sin servicios");
        }

    }

}
