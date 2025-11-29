package com.xiaomi.push;

import android.os.Bundle;

/* renamed from: com.xiaomi.push.ge */
/* loaded from: classes3.dex */
public class C16985ge extends AbstractC16959fj {

    /* renamed from: c */
    private EnumC16987b f53471c;

    /* renamed from: d */
    private String f53472d;

    /* renamed from: e */
    private int f53473e;

    /* renamed from: f */
    private EnumC16986a f53474f;

    /* renamed from: com.xiaomi.push.ge$a */
    /* loaded from: classes5.dex */
    public enum EnumC16986a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* renamed from: com.xiaomi.push.ge$b */
    /* loaded from: classes5.dex */
    public enum EnumC16987b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public C16985ge(Bundle bundle) {
        super(bundle);
        this.f53471c = EnumC16987b.available;
        this.f53472d = null;
        this.f53473e = Integer.MIN_VALUE;
        this.f53474f = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f53471c = EnumC16987b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f53472d = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f53473e = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f53474f = EnumC16986a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public C16985ge(EnumC16987b bVar) {
        this.f53471c = EnumC16987b.available;
        this.f53472d = null;
        this.f53473e = Integer.MIN_VALUE;
        this.f53474f = null;
        m20432a(bVar);
    }

    /* renamed from: a */
    public void m20434a(int i) {
        if (i < -128 || i > 128) {
            throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
        }
        this.f53473e = i;
    }

    /* renamed from: a */
    public void m20433a(EnumC16986a aVar) {
        this.f53474f = aVar;
    }

    /* renamed from: a */
    public void m20432a(EnumC16987b bVar) {
        if (bVar != null) {
            this.f53471c = bVar;
            return;
        }
        throw new NullPointerException("Type cannot be null");
    }

    /* renamed from: a */
    public void m20431a(String str) {
        this.f53472d = str;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: b */
    public Bundle mo20430b() {
        Bundle b = super.mo20430b();
        EnumC16987b bVar = this.f53471c;
        if (bVar != null) {
            b.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f53472d;
        if (str != null) {
            b.putString("ext_pres_status", str);
        }
        int i = this.f53473e;
        if (i != Integer.MIN_VALUE) {
            b.putInt("ext_pres_prio", i);
        }
        EnumC16986a aVar = this.f53474f;
        if (!(aVar == null || aVar == EnumC16986a.available)) {
            b.putString("ext_pres_mode", this.f53474f.toString());
        }
        return b;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: c */
    public String mo20429c() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (m20512t() != null) {
            sb.append(" xmlns=\"");
            sb.append(m20512t());
            sb.append("\"");
        }
        if (m20528k() != null) {
            sb.append(" id=\"");
            sb.append(m20528k());
            sb.append("\"");
        }
        if (m20524m() != null) {
            sb.append(" to=\"");
            sb.append(C16970ft.m20487a(m20524m()));
            sb.append("\"");
        }
        if (m20522n() != null) {
            sb.append(" from=\"");
            sb.append(C16970ft.m20487a(m20522n()));
            sb.append("\"");
        }
        if (m20526l() != null) {
            sb.append(" chid=\"");
            sb.append(C16970ft.m20487a(m20526l()));
            sb.append("\"");
        }
        if (this.f53471c != null) {
            sb.append(" type=\"");
            sb.append(this.f53471c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f53472d != null) {
            sb.append("<status>");
            sb.append(C16970ft.m20487a(this.f53472d));
            sb.append("</status>");
        }
        if (this.f53473e != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f53473e);
            sb.append("</priority>");
        }
        EnumC16986a aVar = this.f53474f;
        if (!(aVar == null || aVar == EnumC16986a.available)) {
            sb.append("<show>");
            sb.append(this.f53474f);
            sb.append("</show>");
        }
        sb.append(m20513s());
        C16962fm p = m20518p();
        if (p != null) {
            sb.append(p.m20507b());
        }
        sb.append("</presence>");
        return sb.toString();
    }
}
