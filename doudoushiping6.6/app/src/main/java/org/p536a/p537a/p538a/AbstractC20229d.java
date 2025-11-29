package org.p536a.p537a.p538a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.jetbrains.annotations.AbstractC21185c;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: org.a.a.a.d */
/* loaded from: classes3.dex */
public @interface AbstractC20229d {
    @AbstractC21185c
    /* renamed from: a */
    String m7291a();

    @AbstractC21185c
    /* renamed from: b */
    String m7290b() default "";

    @AbstractC21185c
    /* renamed from: c */
    String m7289c() default "";
}
