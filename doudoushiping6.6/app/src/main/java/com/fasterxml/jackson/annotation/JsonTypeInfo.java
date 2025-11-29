package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface JsonTypeInfo {

    /* renamed from: com.fasterxml.jackson.annotation.JsonTypeInfo$As */
    /* loaded from: classes3.dex */
    public enum EnumC4733As {
        PROPERTY,
        WRAPPER_OBJECT,
        WRAPPER_ARRAY,
        EXTERNAL_PROPERTY,
        EXISTING_PROPERTY
    }

    @Deprecated
    /* renamed from: com.fasterxml.jackson.annotation.JsonTypeInfo$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC4735a {
    }

    /* renamed from: a */
    EnumC4734Id m54874a();

    /* renamed from: b */
    EnumC4733As m54873b() default EnumC4733As.PROPERTY;

    /* renamed from: c */
    String m54872c() default "";

    /* renamed from: d */
    Class<?> m54871d() default JsonTypeInfo.class;

    /* renamed from: e */
    boolean m54870e() default false;

    /* renamed from: com.fasterxml.jackson.annotation.JsonTypeInfo$Id */
    /* loaded from: classes3.dex */
    public enum EnumC4734Id {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        NAME("@type"),
        CUSTOM(null);
        
        private final String _defaultPropertyName;

        EnumC4734Id(String str) {
            this._defaultPropertyName = str;
        }

        public String getDefaultPropertyName() {
            return this._defaultPropertyName;
        }
    }
}
