package org.eclipse.jetty.http;

import java.io.UnsupportedEncodingException;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.C20978x;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;

/* renamed from: org.eclipse.jetty.http.b */
/* loaded from: classes.dex */
public class C20530b extends C20558p {

    /* renamed from: p */
    private final String f63334p;

    public C20530b(String str) {
        this.f63334p = str;
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: a */
    public String mo5628a() {
        if (this.f63740d == this.f63741e) {
            return null;
        }
        int i = this.f63741e - this.f63740d;
        return (i == 5 && this.f63738b[this.f63740d] == 104 && this.f63738b[this.f63740d + 1] == 116 && this.f63738b[this.f63740d + 2] == 116 && this.f63738b[this.f63740d + 3] == 112) ? "http" : (i == 6 && this.f63738b[this.f63740d] == 104 && this.f63738b[this.f63740d + 1] == 116 && this.f63738b[this.f63740d + 2] == 116 && this.f63738b[this.f63740d + 3] == 112 && this.f63738b[this.f63740d + 4] == 115) ? "https" : C20975u.m2963a(this.f63738b, this.f63740d, (this.f63741e - this.f63740d) - 1, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: b */
    public String mo5621b() {
        if (this.f63741e == this.f63745i) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63741e, this.f63745i - this.f63741e, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: c */
    public String mo5618c() {
        if (this.f63742f == this.f63743g) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63742f, this.f63743g - this.f63742f, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: d */
    public int mo5615d() {
        if (this.f63743g == this.f63745i) {
            return -1;
        }
        return C20976v.m2935a(this.f63738b, this.f63743g + 1, (this.f63745i - this.f63743g) - 1, 10);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: e */
    public String mo5614e() {
        if (this.f63745i == this.f63746j) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63745i, this.f63746j - this.f63745i, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: f */
    public String mo5613f() {
        if (this.f63745i == this.f63746j) {
            return null;
        }
        return C20977w.m2925a(this.f63738b, this.f63745i, this.f63746j - this.f63745i);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: g */
    public String mo5612g() {
        if (this.f63745i == this.f63747k) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63745i, this.f63747k - this.f63745i, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: h */
    public String mo5611h() {
        if (this.f63745i == this.f63749m) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63745i, this.f63749m - this.f63745i, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: i */
    public String mo5610i() {
        if (this.f63746j == this.f63747k) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63746j + 1, (this.f63747k - this.f63746j) - 1, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: j */
    public String mo5609j() {
        if (this.f63747k == this.f63748l) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63747k + 1, (this.f63748l - this.f63747k) - 1, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: k */
    public boolean mo5608k() {
        return this.f63748l > this.f63747k;
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: l */
    public String mo5607l() {
        if (this.f63748l == this.f63749m) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, this.f63748l + 1, (this.f63749m - this.f63748l) - 1, this.f63334p);
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: a */
    public void mo5625a(MultiMap multiMap) {
        if (this.f63747k != this.f63748l) {
            UrlEncoded.decodeTo(C20975u.m2963a(this.f63738b, this.f63747k + 1, (this.f63748l - this.f63747k) - 1, this.f63334p), multiMap, this.f63334p);
        }
    }

    @Override // org.eclipse.jetty.http.C20558p
    /* renamed from: a */
    public void mo5624a(MultiMap multiMap, String str) throws UnsupportedEncodingException {
        if (this.f63747k != this.f63748l) {
            if (str == null) {
                str = this.f63334p;
            }
            UrlEncoded.decodeTo(C20975u.m2963a(this.f63738b, this.f63747k + 1, (this.f63748l - this.f63747k) - 1, str), multiMap, str);
        }
    }

    @Override // org.eclipse.jetty.http.C20558p
    public String toString() {
        if (this.f63739c == null) {
            this.f63739c = C20975u.m2963a(this.f63738b, this.f63740d, this.f63749m - this.f63740d, this.f63334p);
        }
        return this.f63739c;
    }

    /* renamed from: a */
    public void m5769a(C20978x xVar) {
        xVar.m2919f().append(toString());
    }
}
