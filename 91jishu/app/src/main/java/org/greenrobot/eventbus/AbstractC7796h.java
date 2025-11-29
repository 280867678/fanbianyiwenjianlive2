package org.greenrobot.eventbus;

import android.os.Looper;

/* renamed from: org.greenrobot.eventbus.h */
/* loaded from: classes2.dex */
public interface AbstractC7796h {

    /* renamed from: org.greenrobot.eventbus.h$a */
    /* loaded from: classes2.dex */
    public static class C7797a implements AbstractC7796h {

        /* renamed from: a */
        private final Looper f30777a;

        public C7797a(Looper looper) {
            this.f30777a = looper;
        }

        @Override // org.greenrobot.eventbus.AbstractC7796h
        /* renamed from: a */
        public AbstractC7801l mo154a(C7786c c7786c) {
            return new HandlerC7792f(c7786c, this.f30777a, 10);
        }

        @Override // org.greenrobot.eventbus.AbstractC7796h
        /* renamed from: b */
        public boolean mo153b() {
            return this.f30777a == Looper.myLooper();
        }
    }

    /* renamed from: a */
    AbstractC7801l mo154a(C7786c c7786c);

    /* renamed from: b */
    boolean mo153b();
}
