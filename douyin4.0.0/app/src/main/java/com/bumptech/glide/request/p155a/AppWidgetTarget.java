package com.bumptech.glide.request.p155a;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.request.a.a */
/* loaded from: classes.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {

    /* renamed from: a */
    private final int[] f14169a;

    /* renamed from: b */
    private final ComponentName f14170b;

    /* renamed from: d */
    private final RemoteViews f14171d;

    /* renamed from: e */
    private final Context f14172e;

    /* renamed from: f */
    private final int f14173f;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo7038a(@NonNull Object obj, @Nullable Transition fVar) {
        m27543a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
    }

    public AppWidgetTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, int... iArr) {
        super(i, i2);
        if (iArr.length != 0) {
            this.f14172e = (Context) C2280k.m27321a(context, "Context can not be null!");
            this.f14171d = (RemoteViews) C2280k.m27321a(remoteViews, "RemoteViews object can not be null!");
            this.f14169a = (int[]) C2280k.m27321a(iArr, "WidgetIds can not be null!");
            this.f14173f = i3;
            this.f14170b = null;
            return;
        }
        throw new IllegalArgumentException("WidgetIds must have length > 0");
    }

    public AppWidgetTarget(Context context, int i, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, iArr);
    }

    public AppWidgetTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, ComponentName componentName) {
        super(i, i2);
        this.f14172e = (Context) C2280k.m27321a(context, "Context can not be null!");
        this.f14171d = (RemoteViews) C2280k.m27321a(remoteViews, "RemoteViews object can not be null!");
        this.f14170b = (ComponentName) C2280k.m27321a(componentName, "ComponentName can not be null!");
        this.f14173f = i3;
        this.f14169a = null;
    }

    public AppWidgetTarget(Context context, int i, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, componentName);
    }

    /* renamed from: e */
    private void m27542e() {
        AppWidgetManager instance = AppWidgetManager.getInstance(this.f14172e);
        ComponentName componentName = this.f14170b;
        if (componentName != null) {
            instance.updateAppWidget(componentName, this.f14171d);
        } else {
            instance.updateAppWidget(this.f14169a, this.f14171d);
        }
    }

    /* renamed from: a */
    public void m27543a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
        m27544a(bitmap);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
        m27544a((Bitmap) null);
    }

    /* renamed from: a */
    private void m27544a(@Nullable Bitmap bitmap) {
        this.f14171d.setImageViewBitmap(this.f14173f, bitmap);
        m27542e();
    }
}
