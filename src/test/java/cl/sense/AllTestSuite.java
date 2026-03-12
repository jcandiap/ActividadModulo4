package cl.sense;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Evaluación Modular 4 - Suite Completa")
@SelectPackages("cl.sense.service")
public class AllTestSuite {
}
