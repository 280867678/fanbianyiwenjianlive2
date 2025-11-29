package org.greenrobot.eventbus;

import android.os.Looper;

/* renamed from: org.greenrobot.eventbus.h */
/* loaded from: classes2.dex */
public interface AbstractC7769h {

    /* renamed from: org.greenrobot.eventbus.h$a */
    /* loaded from: classes2.dex */
    public static class C7770a implements AbstractC7769h {

        /* renamed from: a */
        private final Looper f27928a;

        public C7770a(Looper looper) {
            this.f27928a = looper;
        }

        @Override // org.greenrobot.eventbus.AbstractC7769h
        /* renamed from: a */
        public AbstractC7774l mo26436a(C7759c c7759c) {
            return new HandlerC7765f(c7759c, this.f27928a, 10);
        }

        @Override // org.greenrobot.eventbus.AbstractC7769h
        /* renamed from: b */
        public boolean mo26437b() {
            return this.f27928a == Looper.myLooper();
        }
    }

    /* renamed from: a */
    AbstractC7774l mo26436a(C7759c c7759c);

    /* renamed from: b */
    boolean mo26437b();
}
