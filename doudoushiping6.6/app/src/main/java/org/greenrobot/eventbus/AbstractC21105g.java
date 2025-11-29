package org.greenrobot.eventbus;

import android.os.Looper;

/* renamed from: org.greenrobot.eventbus.g */
/* loaded from: classes3.dex */
public interface AbstractC21105g {
    /* renamed from: a */
    AbstractC21110k mo2855a(C21094c cVar);

    /* renamed from: a */
    boolean mo2856a();

    /* renamed from: org.greenrobot.eventbus.g$a */
    /* loaded from: classes2.dex */
    public static class C21106a implements AbstractC21105g {

        /* renamed from: a */
        private final Looper f65536a;

        public C21106a(Looper looper) {
            this.f65536a = looper;
        }

        @Override // org.greenrobot.eventbus.AbstractC21105g
        /* renamed from: a */
        public boolean mo2856a() {
            return this.f65536a == Looper.myLooper();
        }

        @Override // org.greenrobot.eventbus.AbstractC21105g
        /* renamed from: a */
        public AbstractC21110k mo2855a(C21094c cVar) {
            return new HandlerC21100e(cVar, this.f65536a, 10);
        }
    }
}
