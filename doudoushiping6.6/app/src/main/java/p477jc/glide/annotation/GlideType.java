package p477jc.glide.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
/* renamed from: jc.glide.annotation.GlideType */
/* loaded from: classes3.dex */
public @interface GlideType {
    Class<?> value();
}
