package p475k;

import java.lang.annotation.Annotation;

/* renamed from: k.x */
/* loaded from: classes2.dex */
final class C8121x implements AbstractC8120w {

    /* renamed from: a */
    private static final AbstractC8120w f31488a = new C8121x();

    C8121x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Annotation[] m277a(Annotation[] annotationArr) {
        if (C8122y.m265l(annotationArr, AbstractC8120w.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f31488a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return AbstractC8120w.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof AbstractC8120w;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + AbstractC8120w.class.getName() + "()";
    }
}
