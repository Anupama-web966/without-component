package org.studyeasyy;

import org.springframework.stereotype.Component; // Add this
import org.studyeasy.interfaces.Car;

@Component("Swift") // This registers it with Spring under the name "swift"
public class Swift implements Car {

    @Override
    public String specs() {
        return "Hatchback from Maruti Suzuki";
    }
}