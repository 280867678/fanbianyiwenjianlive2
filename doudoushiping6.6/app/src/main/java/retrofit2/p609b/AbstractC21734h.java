package retrofit2.p609b;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: retrofit2.b.h */
/* loaded from: classes3.dex */
public @interface AbstractC21734h {
    /* renamed from: a */
    String m392a();

    /* renamed from: b */
    String m391b() default "";

    /* renamed from: c */
    boolean m390c() default false;
}
