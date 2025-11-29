package javax.servlet.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.servlet.annotation.ServletSecurity;

@Documented
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface HttpMethodConstraint {
    /* renamed from: a */
    String m14942a();

    /* renamed from: b */
    ServletSecurity.EmptyRoleSemantic m14941b() default ServletSecurity.EmptyRoleSemantic.PERMIT;

    /* renamed from: c */
    ServletSecurity.TransportGuarantee m14940c() default ServletSecurity.TransportGuarantee.NONE;

    /* renamed from: d */
    String[] m14939d() default {};
}
