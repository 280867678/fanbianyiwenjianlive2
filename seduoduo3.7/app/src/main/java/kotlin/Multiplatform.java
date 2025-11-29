package kotlin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.MustBeDocumented;

@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@MustBeDocumented
@Experimental
@RequiresOptIn
@Documented
@Retention(RetentionPolicy.CLASS)
/* renamed from: kotlin.ExperimentalMultiplatform */
/* loaded from: classes.dex */
public @interface Multiplatform {
}
