package com.vivo.push.p424g;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;

/* renamed from: com.vivo.push.g.n */
/* loaded from: classes2.dex */
public final class DefaultNotifyLayoutAdapter implements BaseNotifyLayoutAdapter {

    /* renamed from: a */
    private Resources f19239a;

    /* renamed from: b */
    private String f19240b;

    @Override // com.vivo.push.p424g.BaseNotifyLayoutAdapter
    /* renamed from: a */
    public final void mo5158a(Context context) {
        this.f19240b = context.getPackageName();
        this.f19239a = context.getResources();
    }

    @Override // com.vivo.push.p424g.BaseNotifyLayoutAdapter
    /* renamed from: a */
    public final int mo5159a() {
        return this.f19239a.getIdentifier("push_notify", "layout", this.f19240b);
    }

    @Override // com.vivo.push.p424g.BaseNotifyLayoutAdapter
    /* renamed from: c */
    public final int mo5156c() {
        Resources resources;
        String str;
        if (Device.f19247g) {
            resources = this.f19239a;
            str = "notify_icon_rom30";
        } else if (Device.f19246f) {
            resources = this.f19239a;
            str = "notify_icon_rom20";
        } else {
            resources = this.f19239a;
            str = "notify_icon";
        }
        return resources.getIdentifier(str, "id", this.f19240b);
    }

    @Override // com.vivo.push.p424g.BaseNotifyLayoutAdapter
    /* renamed from: b */
    public final int mo5157b() {
        int i;
        try {
            i = ((Integer) C4596ad.m5213a("com.android.internal.R$color", "vivo_notification_title_text_color")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i > 0) {
            return this.f19239a.getColor(i);
        }
        if (Device.f19247g) {
            return -1;
        }
        if (!Device.f19246f) {
            return -16777216;
        }
        if (Device.f19247g) {
            return Color.parseColor("#ff999999");
        }
        return -1;
    }
}
