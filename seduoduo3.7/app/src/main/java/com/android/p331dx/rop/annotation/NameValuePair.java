package com.android.p331dx.rop.annotation;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.rop.annotation.NameValuePair */
/* loaded from: classes.dex */
public final class NameValuePair implements Comparable<NameValuePair> {

    /* renamed from: a */
    public final CstString f10475a;

    /* renamed from: b */
    public final Constant f10476b;

    public NameValuePair(CstString cstString, Constant constant) {
        if (cstString == null) {
            throw new NullPointerException("name == null");
        } else if (constant != null) {
            this.f10475a = cstString;
            this.f10476b = constant;
        } else {
            throw new NullPointerException("value == null");
        }
    }

    /* renamed from: a */
    public int compareTo(NameValuePair nameValuePair) {
        int a = this.f10475a.compareTo(nameValuePair.f10475a);
        return a != 0 ? a : this.f10476b.compareTo(nameValuePair.f10476b);
    }

    /* renamed from: c */
    public Constant m34061c() {
        return this.f10476b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NameValuePair)) {
            return false;
        }
        NameValuePair nameValuePair = (NameValuePair) obj;
        return this.f10475a.equals(nameValuePair.f10475a) && this.f10476b.equals(nameValuePair.f10476b);
    }

    public int hashCode() {
        return (this.f10475a.hashCode() * 31) + this.f10476b.hashCode();
    }

    public String toString() {
        return this.f10475a.mo33264c() + ":" + this.f10476b;
    }

    /* renamed from: a */
    public CstString m34063a() {
        return this.f10475a;
    }
}
