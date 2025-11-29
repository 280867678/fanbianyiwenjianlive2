package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.xiaomi.push.em */
/* loaded from: classes2.dex */
public class Notification$BuilderC6453em extends AbstractNotification$BuilderC6456ep {

    /* renamed from: a */
    private int f24436a = NTLMConstants.FLAG_UNIDENTIFIED_7;

    /* renamed from: b */
    private Bitmap f24437b;

    /* renamed from: c */
    private Bitmap f24438c;

    public Notification$BuilderC6453em(Context context, String str) {
        super(context, str);
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC6456ep
    /* renamed from: a */
    public Notification$BuilderC6453em mo26329a(Bitmap bitmap) {
        if (mo2005b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                AbstractC6188c.m3173a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.f24437b = bitmap;
            }
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC6453em m2028a(String str) {
        if (mo2005b() && !TextUtils.isEmpty(str)) {
            try {
                this.f24436a = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC6188c.m3173a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC6456ep
    /* renamed from: a  reason: collision with other method in class */
    public AbstractNotification$BuilderC6456ep setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    protected String mo26333a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a  reason: collision with other method in class */
    public void mo26333a() {
        Bitmap bitmap;
        RemoteViews remoteViews;
        if (!mo2005b() || this.f24437b == null) {
            mo2005b();
            return;
        }
        super.mo26333a();
        Resources resources = mo26333a().getResources();
        String packageName = mo26333a().getPackageName();
        int a = m2025a(resources, "bg", "id", packageName);
        if (C6613l.m934a(mo26333a()) >= 10) {
            remoteViews = mo26333a();
            bitmap = m2008a(this.f24437b, 30.0f);
        } else {
            remoteViews = mo26333a();
            bitmap = this.f24437b;
        }
        remoteViews.setImageViewBitmap(a, bitmap);
        int a2 = m2025a(resources, "icon", "id", packageName);
        if (this.f24438c != null) {
            mo26333a().setImageViewBitmap(a2, this.f24438c);
        } else {
            m2013a(a2);
        }
        int a3 = m2025a(resources, "title", "id", packageName);
        mo26333a().setTextViewText(a3, this.f24449a);
        if (this.f24451a != null && this.f24436a == 16777216) {
            m2028a(this.f24451a.get("notification_image_text_color"));
        }
        RemoteViews a4 = mo26333a();
        int i = this.f24436a;
        a4.setTextColor(a3, (i == 16777216 || !m2013a(i)) ? -1 : -16777216);
        setCustomContentView(mo26333a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.Notification$BuilderC6454en
    /* renamed from: a */
    protected boolean mo26333a() {
        if (!C6613l.m933a(mo26333a())) {
            return false;
        }
        Resources resources = mo26333a().getResources();
        String packageName = mo26333a().getPackageName();
        return (m2025a(mo26333a().getResources(), "bg", "id", mo26333a().getPackageName()) == 0 || m2025a(resources, "icon", "id", packageName) == 0 || m2025a(resources, "title", "id", packageName) == 0 || C6613l.m934a(mo26333a()) < 9) ? false : true;
    }

    /* renamed from: b */
    public Notification$BuilderC6453em m2027b(Bitmap bitmap) {
        if (mo2005b() && bitmap != null) {
            this.f24438c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC6456ep
    /* renamed from: b */
    protected String mo2005b() {
        return null;
    }
}
