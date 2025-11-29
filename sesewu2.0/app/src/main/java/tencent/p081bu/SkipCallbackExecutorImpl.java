package tencent.p081bu;

import java.lang.annotation.Annotation;
import tencent.p583s1.outline;

/* renamed from: tencent.bu.e0 */
/* loaded from: classes.dex */
public final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {

    /* renamed from: a */
    public static final SkipCallbackExecutor f6264a = new SkipCallbackExecutorImpl();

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
        StringBuilder T = outline.m3646T("@");
        T.append(SkipCallbackExecutor.class.getName());
        T.append("()");
        return T.toString();
    }
}
