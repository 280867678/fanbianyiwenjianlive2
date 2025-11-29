package com.bumptech.glide.request.k;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.l.f;
import com.bumptech.glide.util.k;

/* compiled from: AppWidgetTarget.java */
/* loaded from: classes.dex */
public class a extends e<Bitmap> {
    private final int[] r0;
    private final ComponentName s0;
    private final RemoteViews t0;
    private final Context u0;
    private final int v0;

    public a(Context context, int i, int i2, int i3, RemoteViews remoteViews, int... iArr) {
        super(i, i2);
        if (iArr.length != 0) {
            this.u0 = (Context) k.a(context, "Context can not be null!");
            this.t0 = (RemoteViews) k.a(remoteViews, "RemoteViews object can not be null!");
            this.r0 = (int[]) k.a(iArr, "WidgetIds can not be null!");
            this.v0 = i3;
            this.s0 = null;
            return;
        }
        throw new IllegalArgumentException("WidgetIds must have length > 0");
    }

    private void b() {
        AppWidgetManager instance = AppWidgetManager.getInstance(this.u0);
        ComponentName componentName = this.s0;
        if (componentName != null) {
            instance.updateAppWidget(componentName, this.t0);
        } else {
            instance.updateAppWidget(this.r0, this.t0);
        }
    }

    @Override // com.bumptech.glide.request.k.p
    public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable f fVar) {
        a((Bitmap) obj, (f<? super Bitmap>) fVar);
    }

    @Override // com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
        a((Bitmap) null);
    }

    public void a(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        a(bitmap);
    }

    private void a(@Nullable Bitmap bitmap) {
        this.t0.setImageViewBitmap(this.v0, bitmap);
        b();
    }

    public a(Context context, int i, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, iArr);
    }

    public a(Context context, int i, int i2, int i3, RemoteViews remoteViews, ComponentName componentName) {
        super(i, i2);
        this.u0 = (Context) k.a(context, "Context can not be null!");
        this.t0 = (RemoteViews) k.a(remoteViews, "RemoteViews object can not be null!");
        this.s0 = (ComponentName) k.a(componentName, "ComponentName can not be null!");
        this.v0 = i3;
        this.r0 = null;
    }

    public a(Context context, int i, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, componentName);
    }
}
