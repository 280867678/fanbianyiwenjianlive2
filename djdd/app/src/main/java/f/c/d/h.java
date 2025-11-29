package f.c.d;

import f.b.c.d;
import java.io.Serializable;
import java.util.Map;

/* compiled from: MtopRequest.java */
/* loaded from: classes.dex */
public class h implements Serializable, e {

    /* renamed from: h  reason: collision with root package name */
    private static final long f11525h = -439476282014493612L;

    /* renamed from: a  reason: collision with root package name */
    private String f11526a;

    /* renamed from: b  reason: collision with root package name */
    private String f11527b;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11529d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11530e;

    /* renamed from: f  reason: collision with root package name */
    public Map<String, String> f11531f;

    /* renamed from: c  reason: collision with root package name */
    private String f11528c = "{}";

    /* renamed from: g  reason: collision with root package name */
    private String f11532g = "";

    public String a() {
        return this.f11526a;
    }

    public String b() {
        return this.f11528c;
    }

    public void c(String str) {
        this.f11527b = str;
    }

    public String d() {
        if (d.a(this.f11532g)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("MtopRequest [apiName=");
            sb.append(this.f11526a);
            sb.append(", version=");
            sb.append(this.f11527b);
            sb.append(", needEcode=");
            sb.append(this.f11529d);
            sb.append(", needSession=");
            sb.append(this.f11530e);
            sb.append("]");
            this.f11532g = sb.toString();
        }
        return this.f11532g;
    }

    public String e() {
        return this.f11527b;
    }

    public boolean f() {
        return d.c(this.f11526a) && d.c(this.f11527b) && d.c(this.f11528c);
    }

    public boolean g() {
        return this.f11529d;
    }

    public boolean h() {
        return this.f11530e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("MtopRequest [apiName=");
        sb.append(this.f11526a);
        sb.append(", version=");
        sb.append(this.f11527b);
        sb.append(", data=");
        sb.append(this.f11528c);
        sb.append(", needEcode=");
        sb.append(this.f11529d);
        sb.append(", needSession=");
        sb.append(this.f11530e);
        sb.append("]");
        return sb.toString();
    }

    public void a(String str) {
        this.f11526a = str;
    }

    public void b(String str) {
        this.f11528c = str;
    }

    public String c() {
        if (d.a(this.f11526a) || d.a(this.f11527b)) {
            return null;
        }
        return d.b(this.f11526a, this.f11527b);
    }

    public void a(boolean z) {
        this.f11529d = z;
    }

    public void b(boolean z) {
        this.f11530e = z;
    }
}
