package org.fourthline.cling.support.shared;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

public class NewPlatformApple {

    static class AppListenerProxy implements InvocationHandler {
        private Object object;
        private ShutdownHandler shutdownHandler;

        public static Object newInstance(Object obj, ShutdownHandler shutdownHandler) {
            return Proxy.newProxyInstance(obj.getClass().getClassLoader(), obj.getClass().getInterfaces(), new AppListenerProxy(obj, shutdownHandler));
        }

        private AppListenerProxy(Object obj, ShutdownHandler shutdownHandler) {
            this.object = obj;
            this.shutdownHandler = shutdownHandler;
        }

        public java.lang.Object invoke(java.lang.Object r3, java.lang.reflect.Method r4, java.lang.Object[] r5) throws java.lang.Throwable {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r3 = 0;
            r0 = "handleQuit";	 Catch:{ Exception -> 0x001d }
            r1 = r4.getName();	 Catch:{ Exception -> 0x001d }
            r0 = r0.equals(r1);	 Catch:{ Exception -> 0x001d }
            if (r0 == 0) goto L_0x0017;	 Catch:{ Exception -> 0x001d }
        L_0x000d:
            r4 = r2.shutdownHandler;	 Catch:{ Exception -> 0x001d }
            if (r4 == 0) goto L_0x001d;	 Catch:{ Exception -> 0x001d }
        L_0x0011:
            r4 = r2.shutdownHandler;	 Catch:{ Exception -> 0x001d }
            r4.shutdown();	 Catch:{ Exception -> 0x001d }
            goto L_0x001d;	 Catch:{ Exception -> 0x001d }
        L_0x0017:
            r0 = r2.object;	 Catch:{ Exception -> 0x001d }
            r3 = r4.invoke(r0, r5);	 Catch:{ Exception -> 0x001d }
        L_0x001d:
            return r3;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.NewPlatformApple.AppListenerProxy.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
        }
    }

    public static void setup(ShutdownHandler shutdownHandler, String str) throws Exception {
        String str2 = "true";
        System.setProperty("apple.laf.useScreenMenuBar", str2);
        System.setProperty("com.apple.mrj.application.apple.menu.about.name", str);
        System.setProperty("apple.awt.showGrowBox", str2);
        str = Class.forName("com.apple.eawt.Application");
        Object newInstance = str.newInstance();
        str = str.getDeclaredMethod("addApplicationListener", new Class[]{Class.forName("com.apple.eawt.ApplicationListener")});
        shutdownHandler = AppListenerProxy.newInstance(Class.forName("com.apple.eawt.ApplicationAdapter").newInstance(), shutdownHandler);
        str.invoke(newInstance, new Object[]{shutdownHandler});
    }
}
