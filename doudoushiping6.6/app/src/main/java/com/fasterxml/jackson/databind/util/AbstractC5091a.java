package com.fasterxml.jackson.databind.util;

import java.lang.annotation.Annotation;

/* renamed from: com.fasterxml.jackson.databind.util.a */
/* loaded from: classes3.dex */
public interface AbstractC5091a {
    <A extends Annotation> A get(Class<A> cls);

    boolean has(Class<?> cls);

    boolean hasOneOf(Class<? extends Annotation>[] clsArr);

    int size();
}
