package com.google.android.exoplayer2.util;

import java.lang.annotation.Annotation;

/* loaded from: classes6.dex */
public final class hb0 implements gb0 {
    public static final gb0 OooO00o = new hb0();

    public static Annotation[] OooO00o(Annotation[] annotationArr) {
        if (ib0.OooOO0o(annotationArr, gb0.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = OooO00o;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return gb0.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof gb0;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + gb0.class.getName() + "()";
    }
}
