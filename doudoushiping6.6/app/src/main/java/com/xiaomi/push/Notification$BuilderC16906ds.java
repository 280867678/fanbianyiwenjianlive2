package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.xiaomi.push.ds */
/* loaded from: classes2.dex */
public class Notification$BuilderC16906ds extends AbstractNotification$BuilderC16909dv {

    /* renamed from: e */
    private Bitmap f53091e;

    /* renamed from: f */
    private Bitmap f53092f;

    /* renamed from: g */
    private int f53093g = 16777216;

    public Notification$BuilderC16906ds(Context context, String str) {
        super(context, str);
    }

    /* renamed from: a */
    public Notification$BuilderC16906ds m20788a(Bitmap bitmap) {
        if (m20758h() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                AbstractC16662c.m22023a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.f53091e = bitmap;
            }
        }
        return this;
    }

    /* renamed from: a */
    public Notification$BuilderC16906ds m20787a(String str) {
        if (m20758h() && !TextUtils.isEmpty(str)) {
            try {
                this.f53093g = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC16662c.m22023a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: a */
    protected String mo20774a() {
        return "notification_banner";
    }

    /* renamed from: b */
    public Notification$BuilderC16906ds m20786b(Bitmap bitmap) {
        if (m20758h() && bitmap != null) {
            this.f53092f = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: b */
    protected String mo20766b() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv
    /* renamed from: c */
    public AbstractNotification$BuilderC16909dv setLargeIcon(Bitmap bitmap) {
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
        return (m20785a(m20782e().getResources(), "bg", "id", m20782e().getPackageName()) == 0 || m20785a(resources, C17720u.f56303aa, "id", packageName) == 0 || m20785a(resources, "title", "id", packageName) == 0 || C17063it.m19707b(m20782e()) < 9) ? false : true;
    }

    @Override // com.xiaomi.push.AbstractNotification$BuilderC16909dv, com.xiaomi.push.Notification$BuilderC16907dt
    /* renamed from: d */
    public void mo20761d() {
        Bitmap bitmap;
        RemoteViews remoteViews;
        if (!m20758h() || this.f53091e == null) {
            m20760f();
            return;
        }
        super.mo20761d();
        Resources resources = m20782e().getResources();
        String packageName = m20782e().getPackageName();
        int a = m20785a(resources, "bg", "id", packageName);
        if (C17063it.m19707b(m20782e()) >= 10) {
            remoteViews = m20759g();
            bitmap = m20769a(this.f53091e, 30.0f);
        } else {
            remoteViews = m20759g();
            bitmap = this.f53091e;
        }
        remoteViews.setImageViewBitmap(a, bitmap);
        int a2 = m20785a(resources, C17720u.f56303aa, "id", packageName);
        if (this.f53092f != null) {
            m20759g().setImageViewBitmap(a2, this.f53092f);
        } else {
            m20772a(a2);
        }
        int a3 = m20785a(resources, "title", "id", packageName);
        m20759g().setTextViewText(a3, this.f53102b);
        if (this.f53104d != null && this.f53093g == 16777216) {
            m20787a(this.f53104d.get("notification_image_text_color"));
        }
        RemoteViews g = m20759g();
        int i = this.f53093g;
        g.setTextColor(a3, (i == 16777216 || !m20765b(i)) ? -1 : -16777216);
        setCustomContentView(m20759g());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }
}
