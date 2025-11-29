package org.xutils.image;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.image.a */
/* loaded from: classes.dex */
public final class C21615a {

    /* renamed from: a */
    public final String f67093a;

    /* renamed from: b */
    public final ImageOptions f67094b;

    public C21615a(String str, ImageOptions imageOptions) {
        this.f67093a = str;
        this.f67094b = imageOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21615a aVar = (C21615a) obj;
        if (!this.f67093a.equals(aVar.f67093a)) {
            return false;
        }
        return this.f67094b.equals(aVar.f67094b);
    }

    public int hashCode() {
        return (this.f67093a.hashCode() * 31) + this.f67094b.hashCode();
    }

    public String toString() {
        return this.f67093a + this.f67094b.toString();
    }
}
