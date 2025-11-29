package com.bumptech.glide.p296r.p297j;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import com.bumptech.glide.p296r.p298k.AbstractC4008d;

/* renamed from: com.bumptech.glide.r.j.g */
/* loaded from: classes.dex */
public final class C3996g<Z> extends AbstractC3992c<Z> {

    /* renamed from: d */
    private static final Handler f15094d = new Handler(Looper.getMainLooper(), new C3997a());

    /* renamed from: e */
    private final ComponentCallbacks2C3565l f15095e;

    /* renamed from: com.bumptech.glide.r.j.g$a */
    /* loaded from: classes.dex */
    class C3997a implements Handler.Callback {
        C3997a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((C3996g) message.obj).m13947f();
                return true;
            }
            return false;
        }
    }

    private C3996g(ComponentCallbacks2C3565l componentCallbacks2C3565l, int i, int i2) {
        super(i, i2);
        this.f15095e = componentCallbacks2C3565l;
    }

    /* renamed from: h */
    public static <Z> C3996g<Z> m13946h(ComponentCallbacks2C3565l componentCallbacks2C3565l, int i, int i2) {
        return new C3996g<>(componentCallbacks2C3565l, i, i2);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: d */
    public void mo13944d(Z z, AbstractC4008d<? super Z> abstractC4008d) {
        f15094d.obtainMessage(1, this).sendToTarget();
    }

    /* renamed from: f */
    void m13947f() {
        this.f15095e.m14911o(this);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: k */
    public void mo13938k(Drawable drawable) {
    }
}
