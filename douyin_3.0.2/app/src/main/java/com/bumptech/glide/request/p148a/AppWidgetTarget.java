package com.bumptech.glide.request.p148a;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.request.a.a */
/* loaded from: classes.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {

    /* renamed from: a */
    private final int[] f12425a;

    /* renamed from: b */
    private final ComponentName f12426b;

    /* renamed from: d */
    private final RemoteViews f12427d;

    /* renamed from: e */
    private final Context f12428e;

    /* renamed from: f */
    private final int f12429f;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
        m24410a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
    }

    public AppWidgetTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, int... iArr) {
        super(i, i2);
        if (iArr.length != 0) {
            this.f12428e = (Context) C1995k.m24188a(context, "Context can not be null!");
            this.f12427d = (RemoteViews) C1995k.m24188a(remoteViews, "RemoteViews object can not be null!");
            this.f12425a = (int[]) C1995k.m24188a(iArr, "WidgetIds can not be null!");
            this.f12429f = i3;
            this.f12426b = null;
            return;
        }
        throw new IllegalArgumentException("WidgetIds must have length > 0");
    }

    public AppWidgetTarget(Context context, int i, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, iArr);
    }

    public AppWidgetTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, ComponentName componentName) {
        super(i, i2);
        this.f12428e = (Context) C1995k.m24188a(context, "Context can not be null!");
        this.f12427d = (RemoteViews) C1995k.m24188a(remoteViews, "RemoteViews object can not be null!");
        this.f12426b = (ComponentName) C1995k.m24188a(componentName, "ComponentName can not be null!");
        this.f12429f = i3;
        this.f12425a = null;
    }

    public AppWidgetTarget(Context context, int i, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, componentName);
    }

    /* renamed from: e */
    private void m24409e() {
        AppWidgetManager instance = AppWidgetManager.getInstance(this.f12428e);
        ComponentName componentName = this.f12426b;
        if (componentName != null) {
            instance.updateAppWidget(componentName, this.f12427d);
        } else {
            instance.updateAppWidget(this.f12425a, this.f12427d);
        }
    }

    /* renamed from: a */
    public void m24410a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
        m24411a(bitmap);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
        m24411a((Bitmap) null);
    }

    /* renamed from: a */
    private void m24411a(@Nullable Bitmap bitmap) {
        this.f12427d.setImageViewBitmap(this.f12429f, bitmap);
        m24409e();
    }
}
