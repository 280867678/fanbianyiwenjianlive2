package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.i;
import com.bumptech.glide.request.l.f;

/* compiled from: PreloadTarget.java */
/* loaded from: classes.dex */
public final class m<Z> extends e<Z> {
    private static final int s0 = 1;
    private static final Handler t0 = new Handler(Looper.getMainLooper(), new a());
    private final i r0;

    /* compiled from: PreloadTarget.java */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((m) message.obj).b();
            return true;
        }
    }

    private m(i iVar, int i, int i2) {
        super(i, i2);
        this.r0 = iVar;
    }

    public static <Z> m<Z> a(i iVar, int i, int i2) {
        return new m<>(iVar, i, i2);
    }

    void b() {
        this.r0.a((p<?>) this);
    }

    @Override // com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@NonNull Z z, @Nullable f<? super Z> fVar) {
        t0.obtainMessage(1, this).sendToTarget();
    }
}
