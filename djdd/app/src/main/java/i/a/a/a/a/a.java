package i.a.a.a.a;

import i.a.a.a.a.h.c;

/* compiled from: FormBodyPart.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f12556a;

    /* renamed from: b  reason: collision with root package name */
    private final b f12557b;

    /* renamed from: c  reason: collision with root package name */
    private final c f12558c;

    public a(String str, c cVar) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        } else if (cVar != null) {
            this.f12556a = str;
            this.f12558c = cVar;
            this.f12557b = new b();
            a(cVar);
            b(cVar);
            c(cVar);
        } else {
            throw new IllegalArgumentException("Body may not be null");
        }
    }

    public c a() {
        return this.f12558c;
    }

    public b b() {
        return this.f12557b;
    }

    public String c() {
        return this.f12556a;
    }

    public void a(String str, String str2) {
        if (str != null) {
            this.f12557b.a(new f(str, str2));
            return;
        }
        throw new IllegalArgumentException("Field name may not be null");
    }

    protected void b(c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.d());
        if (cVar.b() != null) {
            sb.append("; charset=");
            sb.append(cVar.b());
        }
        a("Content-Type", sb.toString());
    }

    protected void c(c cVar) {
        a(e.CONTENT_TRANSFER_ENC, cVar.a());
    }

    protected void a(c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(c());
        sb.append("\"");
        if (cVar.e() != null) {
            sb.append("; filename=\"");
            sb.append(cVar.e());
            sb.append("\"");
        }
        a(e.CONTENT_DISPOSITION, sb.toString());
    }
}
