package d.b.a.u.k;

import a.b.a.g0;
import a.b.a.h0;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import d.b.a.u.l.f;
import d.b.a.w.j;

/* compiled from: AppWidgetTarget.java */
/* loaded from: classes.dex */
public class a extends l<Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    private final int[] f7185d;

    /* renamed from: e  reason: collision with root package name */
    private final ComponentName f7186e;

    /* renamed from: f  reason: collision with root package name */
    private final RemoteViews f7187f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f7188g;

    /* renamed from: h  reason: collision with root package name */
    private final int f7189h;

    public a(Context context, int i2, int i3, int i4, RemoteViews remoteViews, int... iArr) {
        super(i2, i3);
        if (iArr.length != 0) {
            this.f7188g = (Context) j.a(context, "Context can not be null!");
            this.f7187f = (RemoteViews) j.a(remoteViews, "RemoteViews object can not be null!");
            this.f7185d = (int[]) j.a(iArr, "WidgetIds can not be null!");
            this.f7189h = i4;
            this.f7186e = null;
            return;
        }
        throw new IllegalArgumentException("WidgetIds must have length > 0");
    }

    private void e() {
        AppWidgetManager instance = AppWidgetManager.getInstance(this.f7188g);
        ComponentName componentName = this.f7186e;
        if (componentName != null) {
            instance.updateAppWidget(componentName, this.f7187f);
        } else {
            instance.updateAppWidget(this.f7185d, this.f7187f);
        }
    }

    @Override // d.b.a.u.k.n
    public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
        a((Bitmap) obj, (f<? super Bitmap>) fVar);
    }

    public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
        this.f7187f.setImageViewBitmap(this.f7189h, bitmap);
        e();
    }

    public a(Context context, int i2, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i2, remoteViews, iArr);
    }

    public a(Context context, int i2, int i3, int i4, RemoteViews remoteViews, ComponentName componentName) {
        super(i2, i3);
        this.f7188g = (Context) j.a(context, "Context can not be null!");
        this.f7187f = (RemoteViews) j.a(remoteViews, "RemoteViews object can not be null!");
        this.f7186e = (ComponentName) j.a(componentName, "ComponentName can not be null!");
        this.f7189h = i4;
        this.f7185d = null;
    }

    public a(Context context, int i2, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i2, remoteViews, componentName);
    }
}
