package g.a.a.j;

import g.a.a.h.a;
import g.a.a.h.c;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final a f3522a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3523b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f3524c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f3525d;

    /* renamed from: e  reason: collision with root package name */
    public c f3526e;

    /* renamed from: f  reason: collision with root package name */
    public c f3527f;

    /* renamed from: g  reason: collision with root package name */
    public c f3528g;
    public c h;
    public c i;
    public volatile String j;
    public volatile String k;
    public volatile String l;

    public e(a aVar, String str, String[] strArr, String[] strArr2) {
        this.f3522a = aVar;
        this.f3523b = str;
        this.f3524c = strArr;
        this.f3525d = strArr2;
    }

    public c a() {
        if (this.h == null) {
            String str = this.f3523b;
            String[] strArr = this.f3525d;
            int i = d.f3521a;
            String str2 = '\"' + str + '\"';
            StringBuilder sb = new StringBuilder("DELETE FROM ");
            sb.append(str2);
            if (strArr != null && strArr.length > 0) {
                sb.append(" WHERE ");
                d.a(sb, str2, strArr);
            }
            c g2 = this.f3522a.g(sb.toString());
            synchronized (this) {
                if (this.h == null) {
                    this.h = g2;
                }
            }
            if (this.h != g2) {
                g2.close();
            }
        }
        return this.h;
    }

    public c b() {
        if (this.f3527f == null) {
            c g2 = this.f3522a.g(d.b("INSERT OR REPLACE INTO ", this.f3523b, this.f3524c));
            synchronized (this) {
                if (this.f3527f == null) {
                    this.f3527f = g2;
                }
            }
            if (this.f3527f != g2) {
                g2.close();
            }
        }
        return this.f3527f;
    }

    public c c() {
        if (this.f3526e == null) {
            c g2 = this.f3522a.g(d.b("INSERT INTO ", this.f3523b, this.f3524c));
            synchronized (this) {
                if (this.f3526e == null) {
                    this.f3526e = g2;
                }
            }
            if (this.f3526e != g2) {
                g2.close();
            }
        }
        return this.f3526e;
    }

    public String d() {
        if (this.j == null) {
            this.j = d.c(this.f3523b, "T", this.f3524c, false);
        }
        return this.j;
    }

    public String e() {
        if (this.k == null) {
            StringBuilder sb = new StringBuilder(d());
            sb.append("WHERE ");
            d.a(sb, "T", this.f3525d);
            this.k = sb.toString();
        }
        return this.k;
    }

    public c f() {
        if (this.f3528g == null) {
            String str = this.f3523b;
            String[] strArr = this.f3524c;
            String[] strArr2 = this.f3525d;
            int i = d.f3521a;
            String str2 = '\"' + str + '\"';
            StringBuilder sb = new StringBuilder("UPDATE ");
            sb.append(str2);
            sb.append(" SET ");
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str3 = strArr[i2];
                sb.append('\"');
                sb.append(str3);
                sb.append('\"');
                sb.append("=?");
                if (i2 < strArr.length - 1) {
                    sb.append(',');
                }
            }
            sb.append(" WHERE ");
            d.a(sb, str2, strArr2);
            c g2 = this.f3522a.g(sb.toString());
            synchronized (this) {
                if (this.f3528g == null) {
                    this.f3528g = g2;
                }
            }
            if (this.f3528g != g2) {
                g2.close();
            }
        }
        return this.f3528g;
    }
}
