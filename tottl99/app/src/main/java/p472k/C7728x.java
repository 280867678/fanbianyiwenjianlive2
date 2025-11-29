package p472k;

import java.lang.annotation.Annotation;

/* renamed from: k.x */
/* loaded from: classes2.dex */
final class C7728x implements AbstractC7727w {

    /* renamed from: a */
    private static final AbstractC7727w f27767a = new C7728x();

    C7728x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Annotation[] m32607a(Annotation[] annotationArr) {
        if (C7729y.m32619l(annotationArr, AbstractC7727w.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f27767a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return AbstractC7727w.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof AbstractC7727w;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + AbstractC7727w.class.getName() + "()";
    }
}
