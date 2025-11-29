package kotlin.jvm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.MustBeDocumented;

@Target({ElementType.FIELD})
@MustBeDocumented
@Documented
@Retention(RetentionPolicy.CLASS)
/* renamed from: kotlin.jvm.JvmField */
/* loaded from: classes.dex */
public @interface JvmPlatformAnnotations {
}
