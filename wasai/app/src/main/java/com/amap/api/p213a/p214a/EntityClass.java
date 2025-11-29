package com.amap.api.p213a.p214a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.amap.api.a.a.hf */
/* loaded from: classes.dex */
public @interface EntityClass {
    /* renamed from: a */
    String m14729a();

    /* renamed from: b */
    boolean m14728b() default false;
}
