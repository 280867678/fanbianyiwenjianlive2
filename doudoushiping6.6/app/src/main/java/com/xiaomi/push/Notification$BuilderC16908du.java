package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17197e;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.xiaomi.push.du */
/* loaded from: classes2.dex */
public class Notification$BuilderC16908du extends AbstractNotification$BuilderC16909dv {

    /* renamed from: f */
    private Bitmap f53096f;

    /* renamed from: g */
    private CharSequence f53097g;

    /* renamed from: h */
    private PendingIntent f53098h;

    /* renamed from: e */
    private int f53095e = 16777216;

    /* renamed from: i */
    private int f53099i = 16777216;

    /* renamed from: j */
    private int f53100j = 16777216;

    public Notification$BuilderC16908du(Context context, int i, String str) {
        super(context, i, str);
    }

    /* renamed from: a */
    private Drawable m20781a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    /* renamed from: a */
    private void m20779a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            int a = m20773a(6.0f);
            remoteViews.setViewPadding(i, a, 0, a, 0);
        }
        int i4 = z ? -1 : -16777216;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    /* renamed from: a */
    public Notification$BuilderC16908du m20780a(Bitmap bitmap) {
        if (m20758h() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                AbstractC16662c.m22023a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f53096f = bitmap;
            }
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC16908du m20778a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m20758h()) {
            this.f53097g = charSequence;
            this.f53098h = pendingIntent;
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC16908du m20777a(String str) {
        if (m20758h() && !TextUtils.isEmpty(str)) {
            try {
                this.f53099i = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC16662c.m22023a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: a */
    protected String mo20774a() {
        return "notification_colorful";
    }

    /* renamed from: b */
    public Notification$BuilderC16908du m20776b(String str) {
        if (m20758h() && !TextUtils.isEmpty(str)) {
            try {
                this.f53095e = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC16662c.m22023a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: b */
    protected String mo20766b() {
        return "notification_colorful_copy";
    }

    /* renamed from: c */
    public Notification$BuilderC16908du m20775c(String str) {
        if (m20758h() && !TextUtils.isEmpty(str)) {
            try {
                this.f53100j = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC16662c.m22023a("parse colorful notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: c */
    protected boolean mo20763c() {
        if (!C17063it.m19710a(m20782e())) {
            return false;
        }
        Resources resources = m20782e().getResources();
        String packageName = m20782e().getPackageName();
        return (m20785a(resources, C17720u.f56303aa, "id", packageName) == 0 || m20785a(resources, "title", "id", packageName) == 0 || m20785a(resources, C16398a.f51310e, "id", packageName) == 0) ? false : true;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv, com.xiaomi.push.Notification$BuilderC16907dt
    /* renamed from: d */
    public void mo20761d() {
        Bitmap bitmap;
        RemoteViews remoteViews;
        boolean z;
        RemoteViews g;
        Drawable drawable;
        RemoteViews remoteViews2;
        if (m20758h()) {
            super.mo20761d();
            Resources resources = m20782e().getResources();
            String packageName = m20782e().getPackageName();
            int a = m20785a(resources, C17720u.f56303aa, "id", packageName);
            if (this.f53101a == null) {
                m20772a(a);
            } else {
                m20759g().setImageViewBitmap(a, this.f53101a);
            }
            int a2 = m20785a(resources, "title", "id", packageName);
            int a3 = m20785a(resources, C16398a.f51310e, "id", packageName);
            m20759g().setTextViewText(a2, this.f53102b);
            m20759g().setTextViewText(a3, this.f53103c);
            if (!TextUtils.isEmpty(this.f53097g)) {
                int a4 = m20785a(resources, "buttonContainer", "id", packageName);
                int a5 = m20785a(resources, "button", "id", packageName);
                int a6 = m20785a(resources, "buttonBg", "id", packageName);
                m20759g().setViewVisibility(a4, 0);
                m20759g().setTextViewText(a5, this.f53097g);
                m20759g().setOnClickPendingIntent(a4, this.f53098h);
                if (this.f53099i != 16777216) {
                    int a7 = m20773a(70.0f);
                    int a8 = m20773a(29.0f);
                    m20759g().setImageViewBitmap(a6, C17197e.m19219a(m20781a(this.f53099i, a7, a8, a8 / 2.0f)));
                    m20759g().setTextColor(a5, m20765b(this.f53099i) ? -1 : -16777216);
                }
            }
            int a9 = m20785a(resources, "bg", "id", packageName);
            int a10 = m20785a(resources, "container", "id", packageName);
            if (this.f53095e != 16777216) {
                if (C17063it.m19707b(m20782e()) >= 10) {
                    remoteViews2 = m20759g();
                    drawable = m20781a(this.f53095e, 984, 192, 30.0f);
                } else {
                    remoteViews2 = m20759g();
                    drawable = m20781a(this.f53095e, 984, 192, 0.0f);
                }
                remoteViews2.setImageViewBitmap(a9, C17197e.m19219a(drawable));
                g = m20759g();
                z = m20765b(this.f53095e);
            } else if (this.f53096f != null) {
                if (C17063it.m19707b(m20782e()) >= 10) {
                    remoteViews = m20759g();
                    bitmap = m20769a(this.f53096f, 30.0f);
                } else {
                    remoteViews = m20759g();
                    bitmap = this.f53096f;
                }
                remoteViews.setImageViewBitmap(a9, bitmap);
                if (this.f53104d != null && this.f53100j == 16777216) {
                    m20775c(this.f53104d.get("notification_image_text_color"));
                }
                int i = this.f53100j;
                z = i == 16777216 || !m20765b(i);
                g = m20759g();
            } else {
                if (Build.VERSION.SDK_INT >= 24) {
                    m20759g().setViewVisibility(a, 8);
                    m20759g().setViewVisibility(a9, 8);
                    try {
                        C16793an.m21382a((Object) this, "setStyle", C17076je.m19647a(m20782e(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception unused) {
                        AbstractC16662c.m22023a("load class DecoratedCustomViewStyle failed");
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("miui.customHeight", true);
                addExtras(bundle);
                setCustomContentView(m20759g());
                return;
            }
            m20779a(g, a10, a2, a3, z);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("miui.customHeight", true);
            addExtras(bundle2);
            setCustomContentView(m20759g());
            return;
        }
        m20760f();
    }
}
