package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6644ac;
import com.xiaomi.push.service.C6663ao;
import com.xiaomi.push.service.C6664ap;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.ep */
/* loaded from: classes2.dex */
public abstract class AbstractNotification$BuilderC6456ep extends Notification$BuilderC6454en {

    /* renamed from: a */
    private int f24446a;

    /* renamed from: a */
    protected Bitmap f24447a;

    /* renamed from: a */
    private RemoteViews f24448a;

    /* renamed from: a */
    protected CharSequence f24449a;

    /* renamed from: a */
    private String f24450a;

    /* renamed from: a */
    protected Map<String, String> f24451a;

    /* renamed from: a */
    private boolean f24452a;

    /* renamed from: b */
    protected CharSequence f24453b;

    /* renamed from: b */
    private boolean f24454b;

    public AbstractNotification$BuilderC6456ep(Context context, int i, String str) {
        super(context);
        this.f24450a = str;
        this.f24446a = i;
        m2000c();
    }

    public AbstractNotification$BuilderC6456ep(Context context, String str) {
        super(context);
        this.f24450a = str;
        m2000c();
    }

    /* renamed from: a */
    private Bitmap m2016a() {
        return C6644ac.m787a(C6501g.m1806a(m2016a(), this.f24450a));
    }

    /* renamed from: c */
    private String m2001c() {
        this.f24454b = m1996e();
        return this.f24454b ? mo2005b() : mo26333a();
    }

    /* renamed from: c */
    private void m2000c() {
        int a = m2025a(m2016a().getResources(), m2001c(), "layout", m2016a().getPackageName());
        if (a != 0) {
            this.f24448a = new RemoteViews(m2016a().getPackageName(), a);
            this.f24452a = mo26333a();
            return;
        }
        AbstractC6188c.m3173a("create RemoteViews failed, no such layout resource was found");
    }

    /* renamed from: c */
    private boolean m1999c() {
        Map<String, String> map = this.f24451a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    /* renamed from: d */
    private void m1998d() {
        if (Build.VERSION.SDK_INT >= 11) {
            super.setContentTitle(this.f24449a);
            super.setContentText(this.f24453b);
        }
    }

    /* renamed from: d */
    private boolean m1997d() {
        return !TextUtils.isEmpty(mo2005b()) && !TextUtils.isEmpty(this.f24450a);
    }

    /* renamed from: e */
    private boolean m1996e() {
        return m1997d() && m1995f();
    }

    /* renamed from: f */
    private boolean m1995f() {
        List<StatusBarNotification> b;
        if (Build.VERSION.SDK_INT >= 20 && (b = C6663ao.m702a(m2016a(), this.f24450a).m691b()) != null && !b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : b) {
                if (statusBarNotification.getId() == this.f24446a) {
                    Notification notification = statusBarNotification.getNotification();
                    if (notification == null) {
                        return false;
                    }
                    return !notification.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m2014a(float f) {
        return (int) ((f * m2016a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bitmap m2008a(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    public final RemoteViews mo26333a() {
        return this.f24448a;
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    public Notification$BuilderC6454en mo2006a(Map<String, String> map) {
        this.f24451a = map;
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC6456ep addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC6456ep addAction(Notification.Action action) {
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC6456ep setLargeIcon(Bitmap bitmap) {
        this.f24447a = bitmap;
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC6456ep setContentTitle(CharSequence charSequence) {
        this.f24449a = charSequence;
        return this;
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a  reason: collision with other method in class */
    protected abstract String mo26333a();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    public void mo26333a() {
        super.m2026a();
        Bundle bundle = new Bundle();
        if (m1997d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f24454b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        addExtras(bundle);
        if (m1999c() || !C6664ap.m684a(m2016a().getContentResolver())) {
            m1998d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m2013a(int i) {
        Bitmap a = m2016a();
        if (a != null) {
            mo26333a().setImageViewBitmap(i, a);
            return;
        }
        int b = C6501g.m1801b(m2016a(), this.f24450a);
        if (b != 0) {
            mo26333a().setImageViewResource(i, b);
        }
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a  reason: collision with other method in class */
    protected abstract boolean mo26333a();

    /* renamed from: a */
    protected final boolean m2012a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }

    /* renamed from: b */
    public AbstractNotification$BuilderC6456ep setContentText(CharSequence charSequence) {
        this.f24453b = charSequence;
        return this;
    }

    /* renamed from: b */
    protected abstract String mo2005b();

    /* renamed from: b */
    protected final void m2004b() {
        if (Build.VERSION.SDK_INT >= 11) {
            super.setContentTitle(this.f24449a);
            super.setContentText(this.f24453b);
            Bitmap bitmap = this.f24447a;
            if (bitmap != null) {
                super.setLargeIcon(bitmap);
            }
        }
    }

    /* renamed from: b */
    protected final boolean m2003b() {
        return this.f24452a;
    }
}
