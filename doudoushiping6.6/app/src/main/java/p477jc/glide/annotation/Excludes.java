package p477jc.glide.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jc.glide.annotation.Excludes */
/* loaded from: classes3.dex */
public @interface Excludes {
    Class<?>[] value();
}
