package org.greenrobot.eventbus.util;

import java.lang.reflect.Constructor;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes3.dex */
public class AsyncExecutor {

    /* renamed from: a */
    public final Constructor<?> f44322a;

    /* renamed from: b */
    public final EventBus f44323b;

    /* renamed from: c */
    public final Object f44324c;

    /* renamed from: org.greenrobot.eventbus.util.AsyncExecutor$1 */
    /* loaded from: classes3.dex */
    public class RunnableC53511 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ RunnableEx f44325a;
        public final /* synthetic */ AsyncExecutor this$0;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f44325a.run();
            } catch (Exception e) {
                try {
                    Object newInstance = this.this$0.f44322a.newInstance(e);
                    if (newInstance instanceof HasExecutionScope) {
                        ((HasExecutionScope) newInstance).mo359a(this.this$0.f44324c);
                    }
                    this.this$0.f44323b.m418a(newInstance);
                } catch (Exception e2) {
                    this.this$0.f44323b.m405c().mo396a(Level.SEVERE, "Original exception:", e);
                    throw new RuntimeException("Could not create failure event", e2);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class Builder {
    }

    /* loaded from: classes3.dex */
    public interface RunnableEx {
        void run() throws Exception;
    }
}
