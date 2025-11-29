package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.p155a.CustomViewTarget;
import com.bumptech.glide.request.p155a.SizeReadyCallback;
import com.bumptech.glide.request.p156b.Transition;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.util.m */
/* loaded from: classes.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.AbstractC2033b<T>, SizeReadyCallback {

    /* renamed from: a */
    private int[] f14370a;

    /* renamed from: b */
    private C2283a f14371b;

    public ViewPreloadSizeProvider() {
    }

    public ViewPreloadSizeProvider(@NonNull View view) {
        this.f14371b = new C2283a(view);
        this.f14371b.mo27461a((SizeReadyCallback) this);
    }

    @Override // com.bumptech.glide.ListPreloader.AbstractC2033b
    @Nullable
    /* renamed from: a */
    public int[] mo27292a(@NonNull T t, int i, int i2) {
        int[] iArr = this.f14370a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // com.bumptech.glide.request.p155a.SizeReadyCallback
    /* renamed from: a */
    public void mo27294a(int i, int i2) {
        this.f14370a = new int[]{i, i2};
        this.f14371b = null;
    }

    /* renamed from: a */
    public void m27293a(@NonNull View view) {
        if (this.f14370a == null && this.f14371b == null) {
            this.f14371b = new C2283a(view);
            this.f14371b.mo27461a((SizeReadyCallback) this);
        }
    }

    /* compiled from: ViewPreloadSizeProvider.java */
    /* renamed from: com.bumptech.glide.util.m$a */
    /* loaded from: classes.dex */
    static final class C2283a extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo7038a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: b */
        public void mo7037b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p155a.CustomViewTarget
        /* renamed from: d */
        protected void mo27291d(@Nullable Drawable drawable) {
        }

        C2283a(@NonNull View view) {
            super(view);
        }
    }
}
