package org.eclipse.jetty.util.preventers;

import javax.imageio.ImageIO;
import org.eclipse.jetty.util.log.Logger;

public class AppContextLeakPreventer extends AbstractLeakPreventer {
    public void prevent(ClassLoader classLoader) {
        Logger logger = AbstractLeakPreventer.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pinning classloader for AppContext.getContext() with ");
        stringBuilder.append(classLoader);
        logger.debug(stringBuilder.toString(), new Object[0]);
        ImageIO.getUseCache();
    }
}
