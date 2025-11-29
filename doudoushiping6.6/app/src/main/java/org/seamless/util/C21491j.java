package org.seamless.util;

import java.lang.management.ManagementFactory;
import java.util.Arrays;

/* renamed from: org.seamless.util.j */
/* loaded from: classes.dex */
public class C21491j {
    /* renamed from: a */
    public static ThreadGroup m1225a() {
        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
        while (true) {
            ThreadGroup parent = threadGroup.getParent();
            if (parent == null) {
                return threadGroup;
            }
            threadGroup = parent;
        }
    }

    /* renamed from: b */
    public static Thread[] m1223b() {
        Thread[] threadArr;
        int enumerate;
        ThreadGroup a = m1225a();
        int threadCount = ManagementFactory.getThreadMXBean().getThreadCount();
        do {
            threadCount *= 2;
            threadArr = new Thread[threadCount];
            enumerate = a.enumerate(threadArr, true);
        } while (enumerate == threadCount);
        return (Thread[]) Arrays.copyOf(threadArr, enumerate);
    }

    /* renamed from: a */
    public static Thread m1224a(long j) {
        Thread[] b;
        for (Thread thread : m1223b()) {
            if (thread.getId() == j) {
                return thread;
            }
        }
        return null;
    }
}
