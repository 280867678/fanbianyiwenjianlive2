package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.a.m */
/* loaded from: classes.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {

    /* renamed from: a */
    private static final int f12465a = 1;

    /* renamed from: b */
    private static final Handler f12466b = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bumptech.glide.request.a.m.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((PreloadTarget) message.obj).m24374e();
            return true;
        }
    });

    /* renamed from: d */
    private final RequestManager f12467d;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
    }

    /* renamed from: a */
    public static <Z> PreloadTarget<Z> m24375a(RequestManager iVar, int i, int i2) {
        return new PreloadTarget<>(iVar, i, i2);
    }

    private PreloadTarget(RequestManager iVar, int i, int i2) {
        super(i, i2);
        this.f12467d = iVar;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo7619a(@NonNull Z z, @Nullable Transition<? super Z> fVar) {
        f12466b.obtainMessage(1, this).sendToTarget();
    }

    /* renamed from: e */
    void m24374e() {
        this.f12467d.m25346a((Target<?>) this);
    }
}
