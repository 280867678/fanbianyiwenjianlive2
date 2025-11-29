package com.didi.drouter.annotation;

import androidx.annotation.Keep;
import com.google.android.exoplayer2.util.AbstractC2101z6;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Keep
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes6.dex */
public @interface Router {
    boolean hold() default false;

    String host() default "";

    Class<? extends AbstractC2101z6>[] interceptor() default {};

    String[] interceptorName() default {};

    String path() default "";

    int priority() default 0;

    String scheme() default "";

    int thread() default 0;

    String uri() default "";
}
