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
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6644ac;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.xiaomi.push.eo */
/* loaded from: classes2.dex */
public class Notification$BuilderC6455eo extends AbstractNotification$BuilderC6456ep {

    /* renamed from: a */
    private PendingIntent f24441a;

    /* renamed from: b */
    private Bitmap f24443b;

    /* renamed from: c */
    private CharSequence f24445c;

    /* renamed from: a */
    private int f24440a = NTLMConstants.FLAG_UNIDENTIFIED_7;

    /* renamed from: b */
    private int f24442b = NTLMConstants.FLAG_UNIDENTIFIED_7;

    /* renamed from: c */
    private int f24444c = NTLMConstants.FLAG_UNIDENTIFIED_7;

    public Notification$BuilderC6455eo(Context context, int i, String str) {
        super(context, i, str);
    }

    /* renamed from: a */
    private Drawable m2022a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    /* renamed from: a */
    private void m2021a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            int a = m2014a(6.0f);
            remoteViews.setViewPadding(i, a, 0, a, 0);
        }
        int i4 = z ? -1 : -16777216;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC6456ep
    /* renamed from: a */
    public Notification$BuilderC6455eo mo26329a(Bitmap bitmap) {
        if (mo2005b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                AbstractC6188c.m3173a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f24443b = bitmap;
            }
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC6455eo m2020a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (mo2005b()) {
            this.f24445c = charSequence;
            this.f24441a = pendingIntent;
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC6455eo m2019a(String str) {
        if (mo2005b() && !TextUtils.isEmpty(str)) {
            try {
                this.f24442b = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC6188c.m3173a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    protected String mo26333a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a  reason: collision with other method in class */
    public void mo26333a() {
        Bitmap bitmap;
        RemoteViews remoteViews;
        boolean z;
        RemoteViews a;
        Drawable drawable;
        RemoteViews remoteViews2;
        if (mo2005b()) {
            super.mo26333a();
            Resources resources = mo26333a().getResources();
            String packageName = mo26333a().getPackageName();
            int a2 = m2025a(resources, "icon", "id", packageName);
            if (this.f24447a == null) {
                m2013a(a2);
            } else {
                mo26333a().setImageViewBitmap(a2, this.f24447a);
            }
            int a3 = m2025a(resources, "title", "id", packageName);
            int a4 = m2025a(resources, "content", "id", packageName);
            mo26333a().setTextViewText(a3, this.f24449a);
            mo26333a().setTextViewText(a4, this.f24453b);
            if (!TextUtils.isEmpty(this.f24445c)) {
                int a5 = m2025a(resources, "buttonContainer", "id", packageName);
                int a6 = m2025a(resources, "button", "id", packageName);
                int a7 = m2025a(resources, "buttonBg", "id", packageName);
                mo26333a().setViewVisibility(a5, 0);
                mo26333a().setTextViewText(a6, this.f24445c);
                mo26333a().setOnClickPendingIntent(a5, this.f24441a);
                if (this.f24442b != 16777216) {
                    int a8 = m2014a(70.0f);
                    int a9 = m2014a(29.0f);
                    mo26333a().setImageViewBitmap(a7, C6644ac.m787a(m2022a(this.f24442b, a8, a9, a9 / 2.0f)));
                    mo26333a().setTextColor(a6, m2013a(this.f24442b) ? -1 : -16777216);
                }
            }
            int a10 = m2025a(resources, "bg", "id", packageName);
            int a11 = m2025a(resources, "container", "id", packageName);
            if (this.f24440a != 16777216) {
                if (C6613l.m934a(mo26333a()) >= 10) {
                    remoteViews2 = mo26333a();
                    drawable = m2022a(this.f24440a, 984, 192, 30.0f);
                } else {
                    remoteViews2 = mo26333a();
                    drawable = m2022a(this.f24440a, 984, 192, 0.0f);
                }
                remoteViews2.setImageViewBitmap(a10, C6644ac.m787a(drawable));
                a = mo26333a();
                z = m2013a(this.f24440a);
            } else if (this.f24443b != null) {
                if (C6613l.m934a(mo26333a()) >= 10) {
                    remoteViews = mo26333a();
                    bitmap = m2008a(this.f24443b, 30.0f);
                } else {
                    remoteViews = mo26333a();
                    bitmap = this.f24443b;
                }
                remoteViews.setImageViewBitmap(a10, bitmap);
                if (this.f24451a != null && this.f24444c == 16777216) {
                    m2017c(this.f24451a.get("notification_image_text_color"));
                }
                int i = this.f24444c;
                z = i == 16777216 || !m2013a(i);
                a = mo26333a();
            } else {
                if (Build.VERSION.SDK_INT >= 24) {
                    mo26333a().setViewVisibility(a2, 8);
                    mo26333a().setViewVisibility(a10, 8);
                    try {
                        C6340bh.m2549a((Object) this, "setStyle", C6749t.m417a(mo26333a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception unused) {
                        AbstractC6188c.m3173a("load class DecoratedCustomViewStyle failed");
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("miui.customHeight", true);
                addExtras(bundle);
                setCustomContentView(mo26333a());
                return;
            }
            m2021a(a, a11, a3, a4, z);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("miui.customHeight", true);
            addExtras(bundle2);
            setCustomContentView(mo26333a());
            return;
        }
        mo2005b();
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    protected boolean mo26333a() {
        if (!C6613l.m933a(mo26333a())) {
            return false;
        }
        Resources resources = mo26333a().getResources();
        String packageName = mo26333a().getPackageName();
        return (m2025a(resources, "icon", "id", packageName) == 0 || m2025a(resources, "title", "id", packageName) == 0 || m2025a(resources, "content", "id", packageName) == 0) ? false : true;
    }

    /* renamed from: b */
    public Notification$BuilderC6455eo m2018b(String str) {
        if (mo2005b() && !TextUtils.isEmpty(str)) {
            try {
                this.f24440a = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC6188c.m3173a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC6456ep
    /* renamed from: b */
    protected String mo2005b() {
        return "notification_colorful_copy";
    }

    /* renamed from: c */
    public Notification$BuilderC6455eo m2017c(String str) {
        if (mo2005b() && !TextUtils.isEmpty(str)) {
            try {
                this.f24444c = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC6188c.m3173a("parse colorful notification image text color error");
            }
        }
        return this;
    }
}
