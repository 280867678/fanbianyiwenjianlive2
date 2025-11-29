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
public @interface WebServlet {
    /* renamed from: a */
    String m14917a() default "";

    /* renamed from: b */
    String[] m14916b() default {};

    /* renamed from: c */
    String[] m14915c() default {};

    /* renamed from: d */
    int m14914d() default -1;

    /* renamed from: e */
    WebInitParam[] m14913e() default {};

    /* renamed from: f */
    boolean m14912f() default false;

    /* renamed from: g */
    String m14911g() default "";

    /* renamed from: h */
    String m14910h() default "";

    /* renamed from: i */
    String m14909i() default "";

    /* renamed from: j */
    String m14908j() default "";
}
