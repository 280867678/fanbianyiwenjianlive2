package com.bumptech.glide.request.k;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.l.f;
import com.bumptech.glide.util.k;

/* compiled from: NotificationTarget.java */
/* loaded from: classes.dex */
public class l extends e<Bitmap> {
    private final RemoteViews r0;
    private final Context s0;
    private final int t0;
    private final String u0;
    private final Notification v0;
    private final int w0;

    public l(Context context, int i, RemoteViews remoteViews, Notification notification, int i2) {
        this(context, i, remoteViews, notification, i2, null);
    }

    private void b() {
        ((NotificationManager) k.a((NotificationManager) this.s0.getSystemService("notification"))).notify(this.u0, this.t0, this.v0);
    }

    @Override // com.bumptech.glide.request.k.p
    public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable f fVar) {
        a((Bitmap) obj, (f<? super Bitmap>) fVar);
    }

    @Override // com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
        a((Bitmap) null);
    }

    public l(Context context, int i, RemoteViews remoteViews, Notification notification, int i2, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, notification, i2, str);
    }

    public void a(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        a(bitmap);
    }

    public l(Context context, int i, int i2, int i3, RemoteViews remoteViews, Notification notification, int i4, String str) {
        super(i, i2);
        this.s0 = (Context) k.a(context, "Context must not be null!");
        this.v0 = (Notification) k.a(notification, "Notification object can not be null!");
        this.r0 = (RemoteViews) k.a(remoteViews, "RemoteViews object can not be null!");
        this.w0 = i3;
        this.t0 = i4;
        this.u0 = str;
    }

    private void a(@Nullable Bitmap bitmap) {
        this.r0.setImageViewBitmap(this.w0, bitmap);
        b();
    }
}
