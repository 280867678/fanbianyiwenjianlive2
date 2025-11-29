package com.android.dex;

/* loaded from: classes.dex */
public final class Annotation implements Comparable<Annotation> {

    /* renamed from: a */
    public final Dex f9085a;

    /* renamed from: b */
    public final byte f9086b;

    /* renamed from: c */
    public final EncodedValue f9087c;

    /* renamed from: a */
    public EncodedValueReader m35203a() {
        return new EncodedValueReader(this.f9087c, 29);
    }

    /* renamed from: c */
    public int m35201c() {
        EncodedValueReader a = m35203a();
        a.m35164c();
        return a.m35167a();
    }

    public String toString() {
        if (this.f9085a == null) {
            return ((int) this.f9086b) + " " + m35201c();
        }
        return ((int) this.f9086b) + " " + this.f9085a.m35187e().get(m35201c());
    }

    /* renamed from: a */
    public int compareTo(Annotation annotation) {
        return this.f9087c.compareTo(annotation.f9087c);
    }
}
