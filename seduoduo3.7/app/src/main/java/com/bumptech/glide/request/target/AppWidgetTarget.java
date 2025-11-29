package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {

    /* renamed from: d */
    public final int[] f12265d;

    /* renamed from: e */
    public final ComponentName f12266e;

    /* renamed from: f */
    public final RemoteViews f12267f;

    /* renamed from: g */
    public final Context f12268g;

    /* renamed from: h */
    public final int f12269h;

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo32050a(@NonNull Object obj, @Nullable Transition transition) {
        m32186a((Bitmap) obj, (Transition<? super Bitmap>) transition);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
        m32187a((Bitmap) null);
    }

    /* renamed from: d */
    public final void m32185d() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f12268g);
        ComponentName componentName = this.f12266e;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f12267f);
        } else {
            appWidgetManager.updateAppWidget(this.f12265d, this.f12267f);
        }
    }

    /* renamed from: a */
    public void m32186a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
        m32187a(bitmap);
    }

    /* renamed from: a */
    public final void m32187a(@Nullable Bitmap bitmap) {
        this.f12267f.setImageViewBitmap(this.f12269h, bitmap);
        m32185d();
    }
}
