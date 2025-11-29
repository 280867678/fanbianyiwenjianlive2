package org.eclipse.jetty.util.preventers;

public class GCThreadLeakPreventer extends AbstractLeakPreventer {
    public void prevent(ClassLoader classLoader) {
        try {
            Class.forName("sun.misc.GC").getMethod("requestLatency", new Class[]{Long.TYPE}).invoke(null, new Object[]{Long.valueOf(9223372036854775806L)});
        } catch (ClassLoader classLoader2) {
            AbstractLeakPreventer.LOG.ignore(classLoader2);
        } catch (ClassLoader classLoader22) {
            AbstractLeakPreventer.LOG.warn(classLoader22);
        }
    }
}
