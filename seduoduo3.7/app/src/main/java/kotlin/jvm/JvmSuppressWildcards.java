package kotlin.jvm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.MustBeDocumented;

/* JADX WARN: Method from annotation default annotation not found: suppress */
/* compiled from: JvmPlatformAnnotations.kt */
@Target({ElementType.TYPE, ElementType.METHOD})
@MustBeDocumented
@Documented
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes.dex */
public @interface JvmSuppressWildcards {
}
