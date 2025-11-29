package tencent.p579rs;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: i */
/* JADX WARN: Method from annotation default annotation not found: n */
/* JADX WARN: Method from annotation default annotation not found: s */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.rs.d */
/* loaded from: classes.dex */
public @interface DebugMetadata {
    /* renamed from: c */
    String m3699c() default "";

    /* renamed from: f */
    String m3698f() default "";

    /* renamed from: l */
    int[] m3697l() default {};

    /* renamed from: m */
    String m3696m() default "";

    /* renamed from: v */
    int m3695v() default 1;
}
