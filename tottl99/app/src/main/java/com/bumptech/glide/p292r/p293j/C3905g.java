package com.bumptech.glide.p292r.p293j;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import com.bumptech.glide.p292r.p294k.AbstractC3917d;

/* renamed from: com.bumptech.glide.r.j.g */
/* loaded from: classes.dex */
public final class C3905g<Z> extends AbstractC3901c<Z> {

    /* renamed from: d */
    private static final Handler f14915d = new Handler(Looper.getMainLooper(), new C3906a());

    /* renamed from: e */
    private final ComponentCallbacks2C3474l f14916e;

    /* renamed from: com.bumptech.glide.r.j.g$a */
    /* loaded from: classes.dex */
    class C3906a implements Handler.Callback {
        C3906a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((C3905g) message.obj).mo13687f();
                return true;
            }
            return false;
        }
    }

    private C3905g(ComponentCallbacks2C3474l componentCallbacks2C3474l, int i, int i2) {
        super(i, i2);
        this.f14916e = componentCallbacks2C3474l;
    }

    /* renamed from: h */
    public static <Z> C3905g<Z> m17352h(ComponentCallbacks2C3474l componentCallbacks2C3474l, int i, int i2) {
        return new C3905g<>(componentCallbacks2C3474l, i, i2);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: d */
    public void mo12861d(Z z, AbstractC3917d<? super Z> abstractC3917d) {
        f14915d.obtainMessage(1, this).sendToTarget();
    }

    /* renamed from: f */
    void mo13687f() {
        this.f14916e.mo12919o(this);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: k */
    public void mo12864k(Drawable drawable) {
    }
}
