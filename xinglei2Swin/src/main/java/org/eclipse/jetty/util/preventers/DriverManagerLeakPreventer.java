package org.eclipse.jetty.util.preventers;

import java.sql.DriverManager;
import org.eclipse.jetty.util.log.Logger;

public class DriverManagerLeakPreventer extends AbstractLeakPreventer {
    public void prevent(ClassLoader classLoader) {
        Logger logger = AbstractLeakPreventer.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pinning DriverManager classloader with ");
        stringBuilder.append(classLoader);
        logger.debug(stringBuilder.toString(), new Object[0]);
        DriverManager.getDrivers();
    }
}
