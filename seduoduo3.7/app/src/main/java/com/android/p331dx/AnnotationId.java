package com.android.p331dx;

/* renamed from: com.android.dx.AnnotationId */
/* loaded from: classes.dex */
public final class AnnotationId<D, V> {

    /* renamed from: com.android.dx.AnnotationId$Element */
    /* loaded from: classes.dex */
    public static final class Element {

        /* renamed from: a */
        public final String f9177a;

        /* renamed from: b */
        public final Object f9178b;

        public boolean equals(Object obj) {
            if (!(obj instanceof Element)) {
                return false;
            }
            Element element = (Element) obj;
            return this.f9177a.equals(element.f9177a) && this.f9178b.equals(element.f9178b);
        }

        public int hashCode() {
            return (this.f9177a.hashCode() * 31) + this.f9178b.hashCode();
        }

        public String toString() {
            return "[" + this.f9177a + ", " + this.f9178b + "]";
        }
    }
}
