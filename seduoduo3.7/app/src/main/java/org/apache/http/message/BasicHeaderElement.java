package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class BasicHeaderElement implements HeaderElement, Cloneable {

    /* renamed from: a */
    public final String f44067a;

    /* renamed from: b */
    public final String f44068b;

    /* renamed from: c */
    public final NameValuePair[] f44069c;

    public BasicHeaderElement(String str, String str2, NameValuePair[] nameValuePairArr) {
        Args.m475a(str, "Name");
        this.f44067a = str;
        this.f44068b = str2;
        if (nameValuePairArr != null) {
            this.f44069c = nameValuePairArr;
        } else {
            this.f44069c = new NameValuePair[0];
        }
    }

    @Override // org.apache.http.HeaderElement
    /* renamed from: a */
    public NameValuePair[] mo726a() {
        return (NameValuePair[]) this.f44069c.clone();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderElement)) {
            return false;
        }
        BasicHeaderElement basicHeaderElement = (BasicHeaderElement) obj;
        return this.f44067a.equals(basicHeaderElement.f44067a) && LangUtils.m430a(this.f44068b, basicHeaderElement.f44068b) && LangUtils.m429a((Object[]) this.f44069c, (Object[]) basicHeaderElement.f44069c);
    }

    @Override // org.apache.http.HeaderElement
    public String getName() {
        return this.f44067a;
    }

    @Override // org.apache.http.HeaderElement
    public int getParameterCount() {
        return this.f44069c.length;
    }

    @Override // org.apache.http.HeaderElement
    public String getValue() {
        return this.f44068b;
    }

    public int hashCode() {
        int a = LangUtils.m432a(LangUtils.m432a(17, this.f44067a), this.f44068b);
        for (NameValuePair nameValuePair : this.f44069c) {
            a = LangUtils.m432a(a, nameValuePair);
        }
        return a;
    }

    public String toString() {
        NameValuePair[] nameValuePairArr;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f44067a);
        if (this.f44068b != null) {
            sb.append("=");
            sb.append(this.f44068b);
        }
        for (NameValuePair nameValuePair : this.f44069c) {
            sb.append("; ");
            sb.append(nameValuePair);
        }
        return sb.toString();
    }

    @Override // org.apache.http.HeaderElement
    /* renamed from: a */
    public NameValuePair mo725a(int i) {
        return this.f44069c[i];
    }

    @Override // org.apache.http.HeaderElement
    /* renamed from: a */
    public NameValuePair mo724a(String str) {
        NameValuePair[] nameValuePairArr;
        Args.m475a(str, "Name");
        for (NameValuePair nameValuePair : this.f44069c) {
            if (nameValuePair.getName().equalsIgnoreCase(str)) {
                return nameValuePair;
            }
        }
        return null;
    }

    public BasicHeaderElement(String str, String str2) {
        this(str, str2, null);
    }
}
