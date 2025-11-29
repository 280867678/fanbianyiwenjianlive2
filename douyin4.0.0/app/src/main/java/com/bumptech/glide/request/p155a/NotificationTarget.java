package com.bumptech.glide.request.p155a;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.request.a.l */
/* loaded from: classes.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {

    /* renamed from: a */
    private final RemoteViews f14203a;

    /* renamed from: b */
    private final Context f14204b;

    /* renamed from: d */
    private final int f14205d;

    /* renamed from: e */
    private final String f14206e;

    /* renamed from: f */
    private final Notification f14207f;

    /* renamed from: g */
    private final int f14208g;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo7038a(@NonNull Object obj, @Nullable Transition fVar) {
        m27510a((Bitmap) obj, (Transition<? super Bitmap>) fVar);
    }

    public NotificationTarget(Context context, int i, RemoteViews remoteViews, Notification notification, int i2) {
        this(context, i, remoteViews, notification, i2, null);
    }

    public NotificationTarget(Context context, int i, RemoteViews remoteViews, Notification notification, int i2, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, notification, i2, str);
    }

    public NotificationTarget(Context context, int i, int i2, int i3, RemoteViews remoteViews, Notification notification, int i4, String str) {
        super(i, i2);
        this.f14204b = (Context) C2280k.m27321a(context, "Context must not be null!");
        this.f14207f = (Notification) C2280k.m27321a(notification, "Notification object can not be null!");
        this.f14203a = (RemoteViews) C2280k.m27321a(remoteViews, "RemoteViews object can not be null!");
        this.f14208g = i3;
        this.f14205d = i4;
        this.f14206e = str;
    }

    /* renamed from: e */
    private void m27509e() {
        ((NotificationManager) C2280k.m27322a((NotificationManager) this.f14204b.getSystemService("notification"))).notify(this.f14206e, this.f14205d, this.f14207f);
    }

    /* renamed from: a */
    public void m27510a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> fVar) {
        m27511a(bitmap);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
        m27511a((Bitmap) null);
    }

    /* renamed from: a */
    private void m27511a(@Nullable Bitmap bitmap) {
        this.f14203a.setImageViewBitmap(this.f14208g, bitmap);
        m27509e();
    }
}
