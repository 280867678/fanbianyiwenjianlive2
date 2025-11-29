package org.eclipse.jetty.servlet.listener;

import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ELContextCleaner implements ServletContextListener {
    private static final Logger LOG = Log.getLogger(ELContextCleaner.class);

    public void contextInitialized(ServletContextEvent servletContextEvent) {
    }

    public void contextDestroyed(javax.servlet.ServletContextEvent r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r5 = "Cannot purge classes from javax.el.BeanELResolver";
        r0 = 0;
        r1 = r4.getClass();	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r2 = "javax.el.BeanELResolver";	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r1 = org.eclipse.jetty.util.Loader.loadClass(r1, r2);	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r1 = r4.getField(r1);	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r4.purgeEntries(r1);	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r1 = LOG;	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r2 = "javax.el.BeanELResolver purged";	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r3 = new java.lang.Object[r0];	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        r1.info(r2, r3);	 Catch:{ ClassNotFoundException -> 0x003c, SecurityException -> 0x0036, IllegalArgumentException -> 0x002f, IllegalAccessException -> 0x0028, NoSuchFieldException -> 0x001e }
        goto L_0x003c;
    L_0x001e:
        r5 = LOG;
        r0 = new java.lang.Object[r0];
        r1 = "Not cleaning cached beans: no such field javax.el.BeanELResolver.properties";
        r5.info(r1, r0);
        goto L_0x003c;
    L_0x0028:
        r0 = move-exception;
        r1 = LOG;
        r1.warn(r5, r0);
        goto L_0x003c;
    L_0x002f:
        r0 = move-exception;
        r1 = LOG;
        r1.warn(r5, r0);
        goto L_0x003c;
    L_0x0036:
        r0 = move-exception;
        r1 = LOG;
        r1.warn(r5, r0);
    L_0x003c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.listener.ELContextCleaner.contextDestroyed(javax.servlet.ServletContextEvent):void");
    }

    protected Field getField(Class cls) throws SecurityException, NoSuchFieldException {
        return cls == null ? null : cls.getDeclaredField("properties");
    }

    protected void purgeEntries(Field field) throws IllegalArgumentException, IllegalAccessException {
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) field.get(null);
            if (concurrentHashMap != null) {
                field = concurrentHashMap.keySet().iterator();
                while (field.hasNext()) {
                    Class cls = (Class) field.next();
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Clazz: ");
                    stringBuilder.append(cls);
                    stringBuilder.append(" loaded by ");
                    stringBuilder.append(cls.getClassLoader());
                    logger.info(stringBuilder.toString(), new Object[0]);
                    if (Thread.currentThread().getContextClassLoader().equals(cls.getClassLoader())) {
                        field.remove();
                        LOG.info("removed", new Object[0]);
                    } else {
                        logger = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("not removed: contextclassloader=");
                        stringBuilder.append(Thread.currentThread().getContextClassLoader());
                        stringBuilder.append("clazz's classloader=");
                        stringBuilder.append(cls.getClassLoader());
                        logger.info(stringBuilder.toString(), new Object[0]);
                    }
                }
            }
        }
    }
}
