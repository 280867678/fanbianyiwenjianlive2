package p469k;

import java.lang.annotation.Annotation;

/* renamed from: k.x */
/* loaded from: classes2.dex */
final class C7755x implements AbstractC7754w {

    /* renamed from: a */
    private static final AbstractC7754w f30616a = new C7755x();

    C7755x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Annotation[] m245a(Annotation[] annotationArr) {
        if (C7756y.m233l(annotationArr, AbstractC7754w.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f30616a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return AbstractC7754w.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof AbstractC7754w;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + AbstractC7754w.class.getName() + "()";
    }
}
