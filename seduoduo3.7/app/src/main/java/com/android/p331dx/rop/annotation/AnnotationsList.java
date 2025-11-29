package com.android.p331dx.rop.annotation;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.rop.annotation.AnnotationsList */
/* loaded from: classes.dex */
public final class AnnotationsList extends FixedSizeList {

    /* renamed from: c */
    public static final AnnotationsList f10474c = new AnnotationsList(0);

    public AnnotationsList(int i) {
        super(i);
    }

    /* renamed from: a */
    public static AnnotationsList m34064a(AnnotationsList annotationsList, AnnotationsList annotationsList2) {
        int size = annotationsList.size();
        if (size == annotationsList2.size()) {
            AnnotationsList annotationsList3 = new AnnotationsList(size);
            for (int i = 0; i < size; i++) {
                annotationsList3.m34065a(i, Annotations.m34068a(annotationsList.get(i), annotationsList2.get(i)));
            }
            annotationsList3.mo33273j();
            return annotationsList3;
        }
        throw new IllegalArgumentException("list1.size() != list2.size()");
    }

    public Annotations get(int i) {
        return (Annotations) m33318c(i);
    }

    /* renamed from: a */
    public void m34065a(int i, Annotations annotations) {
        annotations.m33271p();
        m33322a(i, (Object) annotations);
    }
}
