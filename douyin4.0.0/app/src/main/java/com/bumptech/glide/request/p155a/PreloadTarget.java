package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.a.m */
/* loaded from: classes.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {

    /* renamed from: a */
    private static final int f14209a = 1;

    /* renamed from: b */
    private static final Handler f14210b = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bumptech.glide.request.a.m.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((PreloadTarget) message.obj).m27507e();
            return true;
        }
    });

    /* renamed from: d */
    private final RequestManager f14211d;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
    }

    /* renamed from: a */
    public static <Z> PreloadTarget<Z> m27508a(RequestManager iVar, int i, int i2) {
        return new PreloadTarget<>(iVar, i, i2);
    }

    private PreloadTarget(RequestManager iVar, int i, int i2) {
        super(i, i2);
        this.f14211d = iVar;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo7038a(@NonNull Z z, @Nullable Transition<? super Z> fVar) {
        f14210b.obtainMessage(1, this).sendToTarget();
    }

    /* renamed from: e */
    void m27507e() {
        this.f14211d.m28479a((Target<?>) this);
    }
}
