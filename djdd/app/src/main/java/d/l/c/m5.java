package d.l.c;

import android.os.Bundle;

/* loaded from: classes.dex */
public class m5 extends k5 {
    private b o;
    private String p;
    private int q;
    private a r;

    /* loaded from: classes.dex */
    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* loaded from: classes.dex */
    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public m5(Bundle bundle) {
        super(bundle);
        this.o = b.available;
        this.p = null;
        this.q = Integer.MIN_VALUE;
        this.r = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.o = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.p = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.q = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.r = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public m5(b bVar) {
        this.o = b.available;
        this.p = null;
        this.q = Integer.MIN_VALUE;
        this.r = null;
        a(bVar);
    }

    @Override // d.l.c.k5
    /* renamed from: a */
    public Bundle mo5839a() {
        Bundle a2 = super.mo5839a();
        b bVar = this.o;
        if (bVar != null) {
            a2.putString("ext_pres_type", bVar.toString());
        }
        String str = this.p;
        if (str != null) {
            a2.putString("ext_pres_status", str);
        }
        int i2 = this.q;
        if (i2 != Integer.MIN_VALUE) {
            a2.putInt("ext_pres_prio", i2);
        }
        a aVar = this.r;
        if (!(aVar == null || aVar == a.available)) {
            a2.putString("ext_pres_mode", aVar.toString());
        }
        return a2;
    }

    @Override // d.l.c.k5
    /* renamed from: a  reason: collision with other method in class */
    public String mo5839a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (i() != null) {
            sb.append(" xmlns=\"");
            sb.append(i());
            sb.append("\"");
        }
        if (c() != null) {
            sb.append(" id=\"");
            sb.append(c());
            sb.append("\"");
        }
        if (e() != null) {
            sb.append(" to=\"");
            sb.append(v5.a(e()));
            sb.append("\"");
        }
        if (f() != null) {
            sb.append(" from=\"");
            sb.append(v5.a(f()));
            sb.append("\"");
        }
        if (d() != null) {
            sb.append(" chid=\"");
            sb.append(v5.a(d()));
            sb.append("\"");
        }
        if (this.o != null) {
            sb.append(" type=\"");
            sb.append(this.o);
            sb.append("\"");
        }
        sb.append(">");
        if (this.p != null) {
            sb.append("<status>");
            sb.append(v5.a(this.p));
            sb.append("</status>");
        }
        if (this.q != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.q);
            sb.append("</priority>");
        }
        a aVar = this.r;
        if (!(aVar == null || aVar == a.available)) {
            sb.append("<show>");
            sb.append(this.r);
            sb.append("</show>");
        }
        sb.append(h());
        o5 a2 = a();
        if (a2 != null) {
            sb.append(a2.m5861a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i2) {
        if (i2 < -128 || i2 > 128) {
            throw new IllegalArgumentException("Priority value " + i2 + " is not valid. Valid range is -128 through 128.");
        }
        this.q = i2;
    }

    public void a(a aVar) {
        this.r = aVar;
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.o = bVar;
            return;
        }
        throw new NullPointerException("Type cannot be null");
    }

    @Override // d.l.c.k5
    public void a(String str) {
        this.p = str;
    }
}
