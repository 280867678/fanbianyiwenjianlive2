package org.eclipse.jetty.util.preventers;

import java.awt.Toolkit;
import org.eclipse.jetty.util.log.Logger;

public class AWTLeakPreventer extends AbstractLeakPreventer {
    public void prevent(ClassLoader classLoader) {
        Logger logger = AbstractLeakPreventer.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pinning classloader for java.awt.EventQueue using ");
        stringBuilder.append(classLoader);
        logger.debug(stringBuilder.toString(), new Object[0]);
        Toolkit.getDefaultToolkit();
    }
}
