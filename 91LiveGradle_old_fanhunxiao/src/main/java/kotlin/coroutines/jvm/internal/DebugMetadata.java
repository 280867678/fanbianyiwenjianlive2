package kotlin.coroutines.jvm.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* compiled from: DebugMetadata.kt */
public @interface DebugMetadata {
    /* renamed from: c */
    String mo55994c() default "";

    /* renamed from: f */
    String mo55995f() default "";

    /* renamed from: l */
    int[] mo55996l() default {};

    /* renamed from: m */
    String mo55997m() default "";

    /* renamed from: v */
    int mo55998v() default 1;
}
