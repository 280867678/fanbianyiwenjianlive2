package com.bumptech.glide.request.p148a;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.request.a.l */
/* loaded from: classes.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {

    /* renamed from: a */
    private final RemoteViews f12459a;

    /* renamed from: b */
    private final Context f12460b;

    /* renamed from: d */
    private final int f12461d;

    /* renamed from: e */
    private final String f12462e;

    /* renamed from: f */
    private final Notification f12463f;

    /* renamed from: g */
    private final int f12464g;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
        m24377a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
    }

    public NotificationTarget(Context context, int i, RemoteViews remoteViews, Notification notification, int i2) {
        this(context, i, remoteViews, notification, i2, null);
    }

    public NotificationTarget(Context context, int i, RemoteViews remoteViews, Notification notification, int i2, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, notification, i2, str);
    }

    public NotificationTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, Notification notification, int i4, String str) {
        super(i, i2);
        this.f12460b = (Context) C1995k.m24188a(context, "Context must not be null!");
        this.f12463f = (Notification) C1995k.m24188a(notification, "Notification object can not be null!");
        this.f12459a = (RemoteViews) C1995k.m24188a(remoteViews, "RemoteViews object can not be null!");
        this.f12464g = i3;
        this.f12461d = i4;
        this.f12462e = str;
    }

    /* renamed from: e */
    private void m24376e() {
        ((NotificationManager) C1995k.m24189a((NotificationManager) this.f12460b.getSystemService("notification"))).notify(this.f12462e, this.f12461d, this.f12463f);
    }

    /* renamed from: a */
    public void m24377a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
        m24378a(bitmap);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
        m24378a((Bitmap) null);
    }

    /* renamed from: a */
    private void m24378a(@Nullable Bitmap bitmap) {
        this.f12459a.setImageViewBitmap(this.f12464g, bitmap);
        m24376e();
    }
}
