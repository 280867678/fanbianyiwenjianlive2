package javax.servlet.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface MultipartConfig {
    /* renamed from: a */
    String m14938a() default "";

    /* renamed from: b */
    long m14937b() default -1;

    /* renamed from: c */
    long m14936c() default -1;

    /* renamed from: d */
    int m14935d() default 0;
}
