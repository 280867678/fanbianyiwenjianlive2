package kotlin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.experimental.inferenceMarker;

/* compiled from: Inference.kt */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
@inferenceMarker
/* loaded from: classes.dex */
public @interface OverloadResolutionByLambdaReturnType {
}
