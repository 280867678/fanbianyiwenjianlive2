package org.aspectj.runtime.internal;

import java.util.Stack;
import java.util.Vector;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.runtime.CFlow;
import org.aspectj.runtime.internal.cflowstack.ThreadStack;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactory;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl11;

public class CFlowStack {
    private static ThreadStackFactory tsFactory;
    private ThreadStack stackProxy = tsFactory.getNewThreadStack();

    static {
        selectFactoryForVMVersion();
    }

    private Stack getThreadStack() {
        return this.stackProxy.getThreadStack();
    }

    public void push(Object obj) {
        getThreadStack().push(obj);
    }

    public void pushInstance(Object obj) {
        getThreadStack().push(new CFlow(obj));
    }

    public void push(Object[] objArr) {
        getThreadStack().push(new CFlowPlusState(objArr));
    }

    public void pop() {
        Vector threadStack = getThreadStack();
        threadStack.pop();
        if (threadStack.isEmpty()) {
            this.stackProxy.removeThreadStack();
        }
    }

    public Object peek() {
        Vector threadStack = getThreadStack();
        if (!threadStack.isEmpty()) {
            return threadStack.peek();
        }
        throw new NoAspectBoundException();
    }

    public Object get(int i) {
        CFlow peekCFlow = peekCFlow();
        if (peekCFlow == null) {
            return 0;
        }
        return peekCFlow.get(i);
    }

    public Object peekInstance() {
        CFlow peekCFlow = peekCFlow();
        if (peekCFlow != null) {
            return peekCFlow.getAspect();
        }
        throw new NoAspectBoundException();
    }

    public CFlow peekCFlow() {
        Vector threadStack = getThreadStack();
        if (threadStack.isEmpty()) {
            return null;
        }
        return (CFlow) threadStack.peek();
    }

    public CFlow peekTopCFlow() {
        Vector threadStack = getThreadStack();
        if (threadStack.isEmpty()) {
            return null;
        }
        return (CFlow) threadStack.elementAt(0);
    }

    public boolean isValid() {
        return getThreadStack().isEmpty() ^ 1;
    }

    private static ThreadStackFactory getThreadLocalStackFactory() {
        return new ThreadStackFactoryImpl();
    }

    private static ThreadStackFactory getThreadLocalStackFactoryFor11() {
        return new ThreadStackFactoryImpl11();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void selectFactoryForVMVersion() {
        /*
        r0 = "unspecified";
        r1 = "aspectj.runtime.cflowstack.usethreadlocal";
        r1 = getSystemPropertyWithoutSecurityException(r1, r0);
        r0 = r1.equals(r0);
        r2 = 0;
        r3 = 1;
        if (r0 == 0) goto L_0x0022;
    L_0x0010:
        r0 = "java.class.version";
        r1 = "0.0";
        r0 = java.lang.System.getProperty(r0, r1);
        r1 = "46.0";
        r0 = r0.compareTo(r1);
        if (r0 < 0) goto L_0x0033;
    L_0x0020:
        r2 = 1;
        goto L_0x0033;
    L_0x0022:
        r0 = "yes";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x0020;
    L_0x002a:
        r0 = "true";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0033;
    L_0x0032:
        goto L_0x0020;
    L_0x0033:
        if (r2 == 0) goto L_0x003c;
    L_0x0035:
        r0 = getThreadLocalStackFactory();
        tsFactory = r0;
        goto L_0x0042;
    L_0x003c:
        r0 = getThreadLocalStackFactoryFor11();
        tsFactory = r0;
    L_0x0042:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.internal.CFlowStack.selectFactoryForVMVersion():void");
    }

    private static java.lang.String getSystemPropertyWithoutSecurityException(java.lang.String r0, java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.System.getProperty(r0, r1);	 Catch:{ SecurityException -> 0x0005 }
        return r0;
    L_0x0005:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.internal.CFlowStack.getSystemPropertyWithoutSecurityException(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String getThreadStackFactoryClassName() {
        return tsFactory.getClass().getName();
    }
}
