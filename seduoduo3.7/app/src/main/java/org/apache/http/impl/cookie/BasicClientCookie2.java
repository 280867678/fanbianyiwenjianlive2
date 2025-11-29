package org.apache.http.impl.cookie;

import java.util.Date;
import org.apache.http.cookie.SetCookie2;

/* loaded from: classes3.dex */
public class BasicClientCookie2 extends BasicClientCookie implements SetCookie2 {

    /* renamed from: k */
    public String f43829k;

    /* renamed from: l */
    public int[] f43830l;

    /* renamed from: m */
    public boolean f43831m;

    public BasicClientCookie2(String str, String str2) {
        super(str, str2);
    }

    @Override // org.apache.http.cookie.SetCookie2
    /* renamed from: a */
    public void mo883a(int[] iArr) {
        this.f43830l = iArr;
    }

    @Override // org.apache.http.cookie.SetCookie2
    /* renamed from: b */
    public void mo882b(boolean z) {
        this.f43831m = z;
    }

    @Override // org.apache.http.impl.cookie.BasicClientCookie, org.apache.http.cookie.Cookie
    /* renamed from: c */
    public int[] mo881c() {
        return this.f43830l;
    }

    @Override // org.apache.http.impl.cookie.BasicClientCookie
    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie2 basicClientCookie2 = (BasicClientCookie2) super.clone();
        int[] iArr = this.f43830l;
        if (iArr != null) {
            basicClientCookie2.f43830l = (int[]) iArr.clone();
        }
        return basicClientCookie2;
    }

    @Override // org.apache.http.cookie.SetCookie2
    /* renamed from: d */
    public void mo880d(String str) {
        this.f43829k = str;
    }

    @Override // org.apache.http.impl.cookie.BasicClientCookie, org.apache.http.cookie.Cookie
    /* renamed from: a */
    public boolean mo884a(Date date) {
        return this.f43831m || super.mo884a(date);
    }
}
