package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.p148a.CustomViewTarget;
import com.bumptech.glide.request.p148a.SizeReadyCallback;
import com.bumptech.glide.request.p149b.Transition;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.util.m */
/* loaded from: classes.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.AbstractC1749b<T>, SizeReadyCallback {

    /* renamed from: a */
    private int[] f12626a;

    /* renamed from: b */
    private C1998a f12627b;

    public ViewPreloadSizeProvider() {
    }

    public ViewPreloadSizeProvider(@NonNull View view) {
        this.f12627b = new C1998a(view);
        this.f12627b.mo24328a((SizeReadyCallback) this);
    }

    @Override // com.bumptech.glide.ListPreloader.AbstractC1749b
    @Nullable
    /* renamed from: a */
    public int[] mo24159a(@NonNull T t, int i, int i2) {
        int[] iArr = this.f12626a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // com.bumptech.glide.request.p148a.SizeReadyCallback
    /* renamed from: a */
    public void mo24161a(int i, int i2) {
        this.f12626a = new int[]{i, i2};
        this.f12627b = null;
    }

    /* renamed from: a */
    public void m24160a(@NonNull View view) {
        if (this.f12626a == null && this.f12627b == null) {
            this.f12627b = new C1998a(view);
            this.f12627b.mo24328a((SizeReadyCallback) this);
        }
    }

    /* compiled from: ViewPreloadSizeProvider.java */
    /* renamed from: com.bumptech.glide.util.m$a */
    /* loaded from: classes.dex */
    static final class C1998a extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo7619a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: b */
        public void mo24158b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p148a.CustomViewTarget
        /* renamed from: d */
        protected void mo24157d(@Nullable Drawable drawable) {
        }

        C1998a(@NonNull View view) {
            super(view);
        }
    }
}
