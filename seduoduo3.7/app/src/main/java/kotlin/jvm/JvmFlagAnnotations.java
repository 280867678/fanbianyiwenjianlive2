package kotlin.jvm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.MustBeDocumented;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@MustBeDocumented
@Documented
@Retention(RetentionPolicy.SOURCE)
/* renamed from: kotlin.jvm.Strictfp */
/* loaded from: classes.dex */
public @interface JvmFlagAnnotations {
}
