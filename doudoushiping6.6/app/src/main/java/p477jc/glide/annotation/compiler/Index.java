package p477jc.glide.annotation.compiler;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: jc.glide.annotation.compiler.Index */
/* loaded from: classes3.dex */
@interface Index {
    String[] extensions() default {};

    String[] modules() default {};
}
