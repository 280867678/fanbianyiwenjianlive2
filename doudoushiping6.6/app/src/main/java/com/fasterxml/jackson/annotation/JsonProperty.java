package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface JsonProperty {

    /* renamed from: a */
    public static final String f13899a = "";

    /* renamed from: b */
    public static final int f13900b = -1;

    /* loaded from: classes3.dex */
    public enum Access {
        AUTO,
        READ_ONLY,
        WRITE_ONLY,
        READ_WRITE
    }

    /* renamed from: a */
    String m54883a() default "";

    /* renamed from: b */
    boolean m54882b() default false;

    /* renamed from: c */
    int m54881c() default -1;

    /* renamed from: d */
    String m54880d() default "";

    /* renamed from: e */
    Access m54879e() default Access.AUTO;
}
