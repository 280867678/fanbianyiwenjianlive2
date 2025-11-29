package com;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* compiled from: ۢۢۖۖۖۖۖۢۢۢۢۢۢۢۖۖۖۖۢۖۢۖۖۖۖۖۖۢۖۢ */
/* renamed from: com.mr */
/* loaded from: classes6.dex */
public class C8504mr implements AbstractC4545dz {

    /* renamed from: b */
    public final AbstractC8544ne f27478b;

    /* renamed from: c */
    public final URL f27479c;

    /* renamed from: d */
    public final String f27480d;

    /* renamed from: e */
    public String f27481e;

    /* renamed from: f */
    public URL f27482f;

    /* renamed from: g */
    public volatile byte[] f27483g;

    /* renamed from: h */
    public int f27484h;

    public C8504mr(String str) {
        AbstractC8544ne neVar = AbstractC8544ne.f27587a;
        this.f27479c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f27480d = str;
            C11458rl.m33503a(neVar, "Argument must not be null");
            this.f27478b = neVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    /* renamed from: a */
    public String m42222a() {
        String str = this.f27480d;
        if (str != null) {
            return str;
        }
        URL url = this.f27479c;
        C11458rl.m33503a(url, "Argument must not be null");
        return url.toString();
    }

    /* renamed from: b */
    public URL m42221b() {
        if (this.f27482f == null) {
            if (TextUtils.isEmpty(this.f27481e)) {
                String str = this.f27480d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f27479c;
                    C11458rl.m33503a(url, "Argument must not be null");
                    str = url.toString();
                }
                this.f27481e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f27482f = new URL(this.f27481e);
        }
        return this.f27482f;
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (!(obj instanceof C8504mr)) {
            return false;
        }
        C8504mr mrVar = (C8504mr) obj;
        return m42222a().equals(mrVar.m42222a()) && this.f27478b.equals(mrVar.f27478b);
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        if (this.f27484h == 0) {
            int hashCode = m42222a().hashCode();
            this.f27484h = hashCode;
            this.f27484h = this.f27478b.hashCode() + (hashCode * 31);
        }
        return this.f27484h;
    }

    public String toString() {
        return m42222a();
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        if (this.f27483g == null) {
            this.f27483g = m42222a().getBytes(AbstractC4545dz.f13215a);
        }
        messageDigest.update(this.f27483g);
    }

    public C8504mr(URL url) {
        AbstractC8544ne neVar = AbstractC8544ne.f27587a;
        C11458rl.m33503a(url, "Argument must not be null");
        this.f27479c = url;
        this.f27480d = null;
        C11458rl.m33503a(neVar, "Argument must not be null");
        this.f27478b = neVar;
    }
}
