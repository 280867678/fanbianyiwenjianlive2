package org.fourthline.cling.support.shared;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import javax.swing.JFrame;
import org.seamless.swing.Controller;

public class PlatformApple {

    static class AppListenerProxy implements InvocationHandler {
        private Controller<JFrame> appController;
        private Object object;

        public static Object newInstance(Object obj, Controller<JFrame> controller) {
            return Proxy.newProxyInstance(obj.getClass().getClassLoader(), obj.getClass().getInterfaces(), new AppListenerProxy(obj, controller));
        }

        private AppListenerProxy(Object obj, Controller<JFrame> controller) {
            this.object = obj;
            this.appController = controller;
        }

        public java.lang.Object invoke(java.lang.Object r3, java.lang.reflect.Method r4, java.lang.Object[] r5) throws java.lang.Throwable {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r3 = 0;
            r0 = "handleQuit";	 Catch:{ Exception -> 0x0028 }
            r1 = r4.getName();	 Catch:{ Exception -> 0x0028 }
            r0 = r0.equals(r1);	 Catch:{ Exception -> 0x0028 }
            if (r0 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0028 }
        L_0x000d:
            r4 = r2.appController;	 Catch:{ Exception -> 0x0028 }
            if (r4 == 0) goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
        L_0x0011:
            r4 = r2.appController;	 Catch:{ Exception -> 0x0028 }
            r4.dispose();	 Catch:{ Exception -> 0x0028 }
            r4 = r2.appController;	 Catch:{ Exception -> 0x0028 }
            r4 = r4.getView();	 Catch:{ Exception -> 0x0028 }
            r4 = (javax.swing.JFrame) r4;	 Catch:{ Exception -> 0x0028 }
            r4.dispose();	 Catch:{ Exception -> 0x0028 }
            goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
        L_0x0022:
            r0 = r2.object;	 Catch:{ Exception -> 0x0028 }
            r3 = r4.invoke(r0, r5);	 Catch:{ Exception -> 0x0028 }
        L_0x0028:
            return r3;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.PlatformApple.AppListenerProxy.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
        }
    }

    public static void setup(Controller<JFrame> controller, String str) throws Exception {
        String str2 = "true";
        System.setProperty("apple.laf.useScreenMenuBar", str2);
        System.setProperty("com.apple.mrj.application.apple.menu.about.name", str);
        System.setProperty("apple.awt.showGrowBox", str2);
        str = Class.forName("com.apple.eawt.Application");
        Object newInstance = str.newInstance();
        str = str.getDeclaredMethod("addApplicationListener", new Class[]{Class.forName("com.apple.eawt.ApplicationListener")});
        controller = AppListenerProxy.newInstance(Class.forName("com.apple.eawt.ApplicationAdapter").newInstance(), controller);
        str.invoke(newInstance, new Object[]{controller});
    }
}
