package tencent.p429n2;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;
import tencent.p212g2.Key;

/* renamed from: tencent.n2.g */
/* loaded from: classes.dex */
public class GlideUrl implements Key {

    /* renamed from: b */
    public final AbstractC3357h f14198b;

    /* renamed from: c */
    public final URL f14199c;

    /* renamed from: d */
    public final String f14200d;

    /* renamed from: e */
    public String f14201e;

    /* renamed from: f */
    public URL f14202f;

    /* renamed from: g */
    public volatile byte[] f14203g;

    /* renamed from: h */
    public int f14204h;

    public GlideUrl(URL url) {
        AbstractC3357h hVar = AbstractC3357h.f14205a;
        Objects.requireNonNull(url, "Argument must not be null");
        this.f14199c = url;
        this.f14200d = null;
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f14198b = hVar;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        if (this.f14203g == null) {
            this.f14203g = m6896c().getBytes(Key.f9601a);
        }
        messageDigest.update(this.f14203g);
    }

    /* renamed from: c */
    public String m6896c() {
        String str = this.f14200d;
        if (str != null) {
            return str;
        }
        URL url = this.f14199c;
        Objects.requireNonNull(url, "Argument must not be null");
        return url.toString();
    }

    /* renamed from: d */
    public Map<String, String> m6895d() {
        return this.f14198b.mo6893a();
    }

    /* renamed from: e */
    public final String m6894e() {
        if (TextUtils.isEmpty(this.f14201e)) {
            String str = this.f14200d;
            if (TextUtils.isEmpty(str)) {
                URL url = this.f14199c;
                Objects.requireNonNull(url, "Argument must not be null");
                str = url.toString();
            }
            this.f14201e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f14201e;
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl gVar = (GlideUrl) obj;
        return m6896c().equals(gVar.m6896c()) && this.f14198b.equals(gVar.f14198b);
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        if (this.f14204h == 0) {
            int hashCode = m6896c().hashCode();
            this.f14204h = hashCode;
            this.f14204h = this.f14198b.hashCode() + (hashCode * 31);
        }
        return this.f14204h;
    }

    public String toString() {
        return m6896c();
    }

    public GlideUrl(String str) {
        AbstractC3357h hVar = AbstractC3357h.f14205a;
        this.f14199c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f14200d = str;
            Objects.requireNonNull(hVar, "Argument must not be null");
            this.f14198b = hVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
