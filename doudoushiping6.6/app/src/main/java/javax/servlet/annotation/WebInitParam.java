package javax.servlet.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface WebInitParam {
    /* renamed from: a */
    String m14921a();

    /* renamed from: b */
    String m14920b();

    /* renamed from: c */
    String m14919c() default "";
}
