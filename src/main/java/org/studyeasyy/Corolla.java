package org.studyeasyy;

import org.springframework.stereotype.Component; // Add this
import org.studyeasy.interfaces.Car;

@Component("corolla") // This registers it with Spring under the name "corolla"
public class Corolla implements Car {

    @Override
    public String specs() {
        return "Sedan from Toyota";
    }
}
