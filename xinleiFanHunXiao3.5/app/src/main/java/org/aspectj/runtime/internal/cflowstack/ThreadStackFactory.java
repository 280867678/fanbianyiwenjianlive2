package org.aspectj.runtime.internal.cflowstack;

/* loaded from: classes12.dex */
public interface ThreadStackFactory {
    ThreadCounter getNewThreadCounter();

    ThreadStack getNewThreadStack();
}
