package javax.servlet.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import javax.servlet.DispatcherType;

@Target({ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface WebFilter {
    /* renamed from: a */
    String m14932a() default "";

    /* renamed from: b */
    String m14931b() default "";

    /* renamed from: c */
    WebInitParam[] m14930c() default {};

    /* renamed from: d */
    String m14929d() default "";

    /* renamed from: e */
    String m14928e() default "";

    /* renamed from: f */
    String m14927f() default "";

    /* renamed from: g */
    String[] m14926g() default {};

    /* renamed from: h */
    String[] m14925h() default {};

    /* renamed from: i */
    String[] m14924i() default {};

    /* renamed from: j */
    DispatcherType[] m14923j() default {DispatcherType.REQUEST};

    /* renamed from: k */
    boolean m14922k() default false;
}
