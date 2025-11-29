package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {

    /* renamed from: d */
    public static final Handler f12302d = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bumptech.glide.request.target.PreloadTarget.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((PreloadTarget) message.obj).m32153d();
            return true;
        }
    });

    /* renamed from: e */
    public final RequestManager f12303e;

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32050a(@NonNull Z z, @Nullable Transition<? super Z> transition) {
        f12302d.obtainMessage(1, this).sendToTarget();
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
    }

    /* renamed from: d */
    public void m32153d() {
        this.f12303e.m33142a(this);
    }
}
