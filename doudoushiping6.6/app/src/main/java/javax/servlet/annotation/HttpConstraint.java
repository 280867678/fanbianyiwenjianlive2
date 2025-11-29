package javax.servlet.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.servlet.annotation.ServletSecurity;

@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface HttpConstraint {
    /* renamed from: a */
    ServletSecurity.EmptyRoleSemantic m14945a() default ServletSecurity.EmptyRoleSemantic.PERMIT;

    /* renamed from: b */
    ServletSecurity.TransportGuarantee m14944b() default ServletSecurity.TransportGuarantee.NONE;

    /* renamed from: c */
    String[] m14943c() default {};
}
