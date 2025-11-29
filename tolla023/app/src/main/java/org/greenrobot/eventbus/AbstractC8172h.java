package org.greenrobot.eventbus;

import android.os.Looper;

/* renamed from: org.greenrobot.eventbus.h */
/* loaded from: classes2.dex */
public interface AbstractC8172h {

    /* renamed from: org.greenrobot.eventbus.h$a */
    /* loaded from: classes2.dex */
    public static class C8173a implements AbstractC8172h {

        /* renamed from: a */
        private final Looper f31675a;

        public C8173a(Looper looper) {
            this.f31675a = looper;
        }

        @Override // org.greenrobot.eventbus.AbstractC8172h
        /* renamed from: a */
        public AbstractC8177l mo154a(C8162c c8162c) {
            return new HandlerC8168f(c8162c, this.f31675a, 10);
        }

        @Override // org.greenrobot.eventbus.AbstractC8172h
        /* renamed from: b */
        public boolean mo153b() {
            return this.f31675a == Looper.myLooper();
        }
    }

    /* renamed from: a */
    AbstractC8177l mo154a(C8162c c8162c);

    /* renamed from: b */
    boolean mo153b();
}
