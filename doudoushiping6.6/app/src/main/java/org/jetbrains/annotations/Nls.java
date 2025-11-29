package org.jetbrains.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE, ElementType.PACKAGE})
@Documented
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes3.dex */
public @interface Nls {

    /* loaded from: classes3.dex */
    public enum Capitalization {
        NotSpecified,
        Title,
        Sentence
    }

    /* renamed from: a */
    Capitalization m2573a() default Capitalization.NotSpecified;
}
