package d.b.a.u.k;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import d.b.a.u.l.f;

/* compiled from: NotificationTarget.java */
/* loaded from: classes.dex */
public class j extends l<Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    private final RemoteViews f7201d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f7202e;

    /* renamed from: f  reason: collision with root package name */
    private final int f7203f;

    /* renamed from: g  reason: collision with root package name */
    private final String f7204g;

    /* renamed from: h  reason: collision with root package name */
    private final Notification f7205h;

    /* renamed from: i  reason: collision with root package name */
    private final int f7206i;

    public j(Context context, int i2, RemoteViews remoteViews, Notification notification, int i3) {
        this(context, i2, remoteViews, notification, i3, null);
    }

    private void e() {
        ((NotificationManager) d.b.a.w.j.a((NotificationManager) this.f7202e.getSystemService("notification"))).notify(this.f7204g, this.f7203f, this.f7205h);
    }

    @Override // d.b.a.u.k.n
    public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
        a((Bitmap) obj, (f<? super Bitmap>) fVar);
    }

    public j(Context context, int i2, RemoteViews remoteViews, Notification notification, int i3, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i2, remoteViews, notification, i3, str);
    }

    public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
        this.f7201d.setImageViewBitmap(this.f7206i, bitmap);
        e();
    }

    public j(Context context, int i2, int i3, int i4, RemoteViews remoteViews, Notification notification, int i5, String str) {
        super(i2, i3);
        this.f7202e = (Context) d.b.a.w.j.a(context, "Context must not be null!");
        this.f7205h = (Notification) d.b.a.w.j.a(notification, "Notification object can not be null!");
        this.f7201d = (RemoteViews) d.b.a.w.j.a(remoteViews, "RemoteViews object can not be null!");
        this.f7206i = i4;
        this.f7203f = i5;
        this.f7204g = str;
    }
}
