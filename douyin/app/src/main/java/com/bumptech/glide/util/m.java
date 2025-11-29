package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.f;
import com.bumptech.glide.request.k.o;
import java.util.Arrays;

/* compiled from: ViewPreloadSizeProvider.java */
/* loaded from: classes.dex */
public class m<T> implements f.b<T>, o {

    /* renamed from: a  reason: collision with root package name */
    private int[] f4249a;

    /* renamed from: b  reason: collision with root package name */
    private a f4250b;

    /* compiled from: ViewPreloadSizeProvider.java */
    /* loaded from: classes.dex */
    static final class a extends com.bumptech.glide.request.k.f<View, Object> {
        a(@NonNull View view) {
            super(view);
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@NonNull Object obj, @Nullable com.bumptech.glide.request.l.f<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.k.f
        protected void d(@Nullable Drawable drawable) {
        }
    }

    public m() {
    }

    @Override // com.bumptech.glide.f.b
    @Nullable
    public int[] a(@NonNull T t, int i, int i2) {
        int[] iArr = this.f4249a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public m(@NonNull View view) {
        this.f4250b = new a(view);
        this.f4250b.b(this);
    }

    @Override // com.bumptech.glide.request.k.o
    public void a(int i, int i2) {
        this.f4249a = new int[]{i, i2};
        this.f4250b = null;
    }

    public void a(@NonNull View view) {
        if (this.f4249a == null && this.f4250b == null) {
            this.f4250b = new a(view);
            this.f4250b.b(this);
        }
    }
}
