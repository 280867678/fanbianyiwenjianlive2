package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.NameValuePair;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class BasicNameValuePair implements NameValuePair, Cloneable, Serializable {

    /* renamed from: a */
    public final String f44105a;

    /* renamed from: b */
    public final String f44106b;

    public BasicNameValuePair(String str, String str2) {
        Args.m475a(str, "Name");
        this.f44105a = str;
        this.f44106b = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NameValuePair)) {
            return false;
        }
        BasicNameValuePair basicNameValuePair = (BasicNameValuePair) obj;
        return this.f44105a.equals(basicNameValuePair.f44105a) && LangUtils.m430a(this.f44106b, basicNameValuePair.f44106b);
    }

    @Override // org.apache.http.NameValuePair
    public String getName() {
        return this.f44105a;
    }

    @Override // org.apache.http.NameValuePair
    public String getValue() {
        return this.f44106b;
    }

    public int hashCode() {
        return LangUtils.m432a(LangUtils.m432a(17, this.f44105a), this.f44106b);
    }

    public String toString() {
        if (this.f44106b == null) {
            return this.f44105a;
        }
        StringBuilder sb = new StringBuilder(this.f44105a.length() + 1 + this.f44106b.length());
        sb.append(this.f44105a);
        sb.append("=");
        sb.append(this.f44106b);
        return sb.toString();
    }
}
