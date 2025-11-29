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
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17197e;
import com.xiaomi.push.service.C17216q;
import com.xiaomi.push.service.C17217r;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.dv */
/* loaded from: classes2.dex */
public abstract class AbstractNotification$BuilderC16909dv extends Notification$BuilderC16907dt {

    /* renamed from: a */
    protected Bitmap f53101a;

    /* renamed from: b */
    protected CharSequence f53102b;

    /* renamed from: c */
    protected CharSequence f53103c;

    /* renamed from: d */
    protected Map<String, String> f53104d;

    /* renamed from: e */
    private RemoteViews f53105e;

    /* renamed from: f */
    private boolean f53106f;

    /* renamed from: g */
    private int f53107g;

    /* renamed from: h */
    private String f53108h;

    /* renamed from: i */
    private boolean f53109i;

    public AbstractNotification$BuilderC16909dv(Context context, int i, String str) {
        super(context);
        this.f53108h = str;
        this.f53107g = i;
        m20756j();
    }

    public AbstractNotification$BuilderC16909dv(Context context, String str) {
        super(context);
        this.f53108h = str;
        m20756j();
    }

    /* renamed from: i */
    private boolean m20757i() {
        Map<String, String> map = this.f53104d;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    /* renamed from: j */
    private void m20756j() {
        int a = m20785a(m20782e().getResources(), m20754l(), C6639b.f21514j, m20782e().getPackageName());
        if (a != 0) {
            this.f53105e = new RemoteViews(m20782e().getPackageName(), a);
            this.f53106f = mo20763c();
            return;
        }
        AbstractC16662c.m22023a("create RemoteViews failed, no such layout resource was found");
    }

    /* renamed from: k */
    private void m20755k() {
        if (Build.VERSION.SDK_INT >= 11) {
            super.setContentTitle(this.f53102b);
            super.setContentText(this.f53103c);
        }
    }

    /* renamed from: l */
    private String m20754l() {
        this.f53109i = m20751o();
        return this.f53109i ? mo20766b() : mo20774a();
    }

    /* renamed from: m */
    private Bitmap m20753m() {
        return C17197e.m19219a(C16978g.m20446h(m20782e(), this.f53108h));
    }

    /* renamed from: n */
    private boolean m20752n() {
        return !TextUtils.isEmpty(mo20766b()) && !TextUtils.isEmpty(this.f53108h);
    }

    /* renamed from: o */
    private boolean m20751o() {
        return m20752n() && m20750p();
    }

    /* renamed from: p */
    private boolean m20750p() {
        List<StatusBarNotification> e;
        if (Build.VERSION.SDK_INT >= 20 && (e = C17216q.m19132a(m20782e(), this.f53108h).m19118e()) != null && !e.isEmpty()) {
            for (StatusBarNotification statusBarNotification : e) {
                if (statusBarNotification.getId() == this.f53107g) {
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
    public int m20773a(float f) {
        return (int) ((f * m20782e().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bitmap m20769a(Bitmap bitmap, float f) {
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

    @Override // com.xiaomi.push.Notification$BuilderC16907dt
    /* renamed from: a */
    public Notification$BuilderC16907dt mo20767a(Map<String, String> map) {
        this.f53104d = map;
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC16909dv addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC16909dv addAction(Notification.Action action) {
        return this;
    }

    /* renamed from: a */
    public AbstractNotification$BuilderC16909dv setContentTitle(CharSequence charSequence) {
        this.f53102b = charSequence;
        return this;
    }

    /* renamed from: a */
    protected abstract String mo20774a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m20772a(int i) {
        Bitmap m = m20753m();
        if (m != null) {
            m20759g().setImageViewBitmap(i, m);
            return;
        }
        int g = C16978g.m20447g(m20782e(), this.f53108h);
        if (g != 0) {
            m20759g().setImageViewResource(i, g);
        }
    }

    /* renamed from: b */
    public AbstractNotification$BuilderC16909dv setContentText(CharSequence charSequence) {
        this.f53103c = charSequence;
        return this;
    }

    /* renamed from: b */
    protected abstract String mo20766b();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m20765b(int i) {
        double red = Color.red(i);
        Double.isNaN(red);
        double green = Color.green(i);
        Double.isNaN(green);
        double d = (red * 0.299d) + (green * 0.587d);
        double blue = Color.blue(i);
        Double.isNaN(blue);
        return d + (blue * 0.114d) < 192.0d;
    }

    /* renamed from: c */
    public AbstractNotification$BuilderC16909dv setLargeIcon(Bitmap bitmap) {
        this.f53101a = bitmap;
        return this;
    }

    /* renamed from: c */
    protected abstract boolean mo20763c();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.Notification$BuilderC16907dt
    /* renamed from: d */
    public void mo20761d() {
        super.mo20761d();
        Bundle bundle = new Bundle();
        if (m20752n()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f53109i);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        addExtras(bundle);
        if (m20757i() || !C17217r.m19107b(m20782e().getContentResolver())) {
            m20755k();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final void m20760f() {
        if (Build.VERSION.SDK_INT >= 11) {
            super.setContentTitle(this.f53102b);
            super.setContentText(this.f53103c);
            Bitmap bitmap = this.f53101a;
            if (bitmap != null) {
                super.setLargeIcon(bitmap);
            }
        }
    }

    /* renamed from: g */
    public final RemoteViews m20759g() {
        return this.f53105e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final boolean m20758h() {
        return this.f53106f;
    }
}
