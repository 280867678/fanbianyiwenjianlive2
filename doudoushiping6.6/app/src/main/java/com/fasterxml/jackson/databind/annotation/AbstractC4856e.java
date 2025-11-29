package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.databind.annotation.e */
/* loaded from: classes3.dex */
public @interface AbstractC4856e {

    /* renamed from: a */
    public static final String f14518a = "build";

    /* renamed from: b */
    public static final String f14519b = "with";

    /* renamed from: a */
    String m53823a() default "build";

    /* renamed from: b */
    String m53822b() default "with";

    /* renamed from: com.fasterxml.jackson.databind.annotation.e$a */
    /* loaded from: classes3.dex */
    public static class C4857a {

        /* renamed from: a */
        public final String f14520a;

        /* renamed from: b */
        public final String f14521b;

        public C4857a(AbstractC4856e eVar) {
            this(eVar.m53823a(), eVar.m53822b());
        }

        public C4857a(String str, String str2) {
            this.f14520a = str;
            this.f14521b = str2;
        }
    }
}
