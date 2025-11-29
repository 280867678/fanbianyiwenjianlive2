package com.gg.ssp.net.x.d.a;

import com.gg.ssp.net.x.d.b.e;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* compiled from: HttpRequest */
public @interface a {
    String a() default "";

    String b();

    Class<? extends e> c() default com.gg.ssp.net.x.d.b.a.class;

    String[] d() default {""};

    String[] e() default {""};
}
