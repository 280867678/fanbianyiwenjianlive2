package com.bumptech.glide.p291r.p292j;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import com.bumptech.glide.p291r.p293k.AbstractC3935d;

/* renamed from: com.bumptech.glide.r.j.g */
/* loaded from: classes.dex */
public final class C3923g<Z> extends AbstractC3919c<Z> {

    /* renamed from: d */
    private static final Handler f14921d = new Handler(Looper.getMainLooper(), new C3924a());

    /* renamed from: e */
    private final ComponentCallbacks2C3492l f14922e;

    /* renamed from: com.bumptech.glide.r.j.g$a */
    /* loaded from: classes.dex */
    class C3924a implements Handler.Callback {
        C3924a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((C3923g) message.obj).m13036f();
                return true;
            }
            return false;
        }
    }

    private C3923g(ComponentCallbacks2C3492l componentCallbacks2C3492l, int i, int i2) {
        super(i, i2);
        this.f14922e = componentCallbacks2C3492l;
    }

    /* renamed from: h */
    public static <Z> C3923g<Z> m13035h(ComponentCallbacks2C3492l componentCallbacks2C3492l, int i, int i2) {
        return new C3923g<>(componentCallbacks2C3492l, i, i2);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: d */
    public void mo13033d(Z z, AbstractC3935d<? super Z> abstractC3935d) {
        f14921d.obtainMessage(1, this).sendToTarget();
    }

    /* renamed from: f */
    void m13036f() {
        this.f14922e.m14000o(this);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: k */
    public void mo13027k(Drawable drawable) {
    }
}
