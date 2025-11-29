package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Preconditions;
import com.lody.virtual.client.ipc.ServiceManagerNative;

/* loaded from: classes.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {

    /* renamed from: d */
    public final RemoteViews f12296d;

    /* renamed from: e */
    public final Context f12297e;

    /* renamed from: f */
    public final int f12298f;

    /* renamed from: g */
    public final String f12299g;

    /* renamed from: h */
    public final Notification f12300h;

    /* renamed from: i */
    public final int f12301i;

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo32050a(@NonNull Object obj, @Nullable Transition transition) {
        m32155a((Bitmap) obj, (Transition<? super Bitmap>) transition);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
        m32156a((Bitmap) null);
    }

    /* renamed from: d */
    public final void m32154d() {
        NotificationManager notificationManager = (NotificationManager) this.f12297e.getSystemService(ServiceManagerNative.NOTIFICATION);
        Preconditions.m32081a(notificationManager);
        notificationManager.notify(this.f12299g, this.f12298f, this.f12300h);
    }

    /* renamed from: a */
    public void m32155a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
        m32156a(bitmap);
    }

    /* renamed from: a */
    public final void m32156a(@Nullable Bitmap bitmap) {
        this.f12296d.setImageViewBitmap(this.f12301i, bitmap);
        m32154d();
    }
}
