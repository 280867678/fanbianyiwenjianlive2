package retrofit2;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
public final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {

    /* renamed from: a */
    public static final SkipCallbackExecutor f44614a = new SkipCallbackExecutorImpl();

    /* renamed from: a */
    public static Annotation[] m148a(Annotation[] annotationArr) {
        if (Utils.m133a(annotationArr, (Class<? extends Annotation>) SkipCallbackExecutor.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f44614a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return SkipCallbackExecutor.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof SkipCallbackExecutor;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + SkipCallbackExecutor.class.getName() + "()";
    }
}
