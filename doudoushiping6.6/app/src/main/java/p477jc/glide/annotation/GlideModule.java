package p477jc.glide.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
/* renamed from: jc.glide.annotation.GlideModule */
/* loaded from: classes3.dex */
public @interface GlideModule {
    String glideName() default "GlideApp";
}
