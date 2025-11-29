package com.xiaomi.push;

import android.os.Bundle;

/* renamed from: com.xiaomi.push.ge */
/* loaded from: classes2.dex */
public class C6508ge extends AbstractC6506gc {

    /* renamed from: a */
    private int f24721a;

    /* renamed from: a */
    private EnumC6509a f24722a;

    /* renamed from: a */
    private EnumC6510b f24723a;

    /* renamed from: b */
    private String f24724b;

    /* renamed from: com.xiaomi.push.ge$a */
    /* loaded from: classes2.dex */
    public enum EnumC6509a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* renamed from: com.xiaomi.push.ge$b */
    /* loaded from: classes2.dex */
    public enum EnumC6510b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public C6508ge(Bundle bundle) {
        super(bundle);
        this.f24723a = EnumC6510b.available;
        this.f24724b = null;
        this.f24721a = Integer.MIN_VALUE;
        this.f24722a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f24723a = EnumC6510b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f24724b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f24721a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f24722a = EnumC6509a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public C6508ge(EnumC6510b bVar) {
        this.f24723a = EnumC6510b.available;
        this.f24724b = null;
        this.f24721a = Integer.MIN_VALUE;
        this.f24722a = null;
        m1751a(bVar);
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public Bundle mo26343a() {
        Bundle a = super.mo26343a();
        EnumC6510b bVar = this.f24723a;
        if (bVar != null) {
            a.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f24724b;
        if (str != null) {
            a.putString("ext_pres_status", str);
        }
        int i = this.f24721a;
        if (i != Integer.MIN_VALUE) {
            a.putInt("ext_pres_prio", i);
        }
        EnumC6509a aVar = this.f24722a;
        if (!(aVar == null || aVar == EnumC6509a.available)) {
            a.putString("ext_pres_mode", this.f24722a.toString());
        }
        return a;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a  reason: collision with other method in class */
    public String mo26343a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (m1757p() != null) {
            sb.append(" xmlns=\"");
            sb.append(m1757p());
            sb.append("\"");
        }
        if (m1768j() != null) {
            sb.append(" id=\"");
            sb.append(m1768j());
            sb.append("\"");
        }
        if (m1765l() != null) {
            sb.append(" to=\"");
            sb.append(C6520gn.m1727a(m1765l()));
            sb.append("\"");
        }
        if (m1763m() != null) {
            sb.append(" from=\"");
            sb.append(C6520gn.m1727a(m1763m()));
            sb.append("\"");
        }
        if (m1767k() != null) {
            sb.append(" chid=\"");
            sb.append(C6520gn.m1727a(m1767k()));
            sb.append("\"");
        }
        if (this.f24723a != null) {
            sb.append(" type=\"");
            sb.append(this.f24723a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f24724b != null) {
            sb.append("<status>");
            sb.append(C6520gn.m1727a(this.f24724b));
            sb.append("</status>");
        }
        if (this.f24721a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f24721a);
            sb.append("</priority>");
        }
        EnumC6509a aVar = this.f24722a;
        if (!(aVar == null || aVar == EnumC6509a.available)) {
            sb.append("<show>");
            sb.append(this.f24722a);
            sb.append("</show>");
        }
        sb.append(m1759o());
        C6512gg a = mo26343a();
        if (a != null) {
            sb.append(a.m1748a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    /* renamed from: a */
    public void m1753a(int i) {
        if (i < -128 || i > 128) {
            throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
        }
        this.f24721a = i;
    }

    /* renamed from: a */
    public void m1752a(EnumC6509a aVar) {
        this.f24722a = aVar;
    }

    /* renamed from: a */
    public void m1751a(EnumC6510b bVar) {
        if (bVar != null) {
            this.f24723a = bVar;
            return;
        }
        throw new NullPointerException("Type cannot be null");
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public void mo1750a(String str) {
        this.f24724b = str;
    }
}
