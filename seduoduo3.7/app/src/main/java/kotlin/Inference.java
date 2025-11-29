package kotlin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.experimental.inferenceMarker;

@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.CLASS)
@inferenceMarker
/* renamed from: kotlin.BuilderInference */
/* loaded from: classes.dex */
public @interface Inference {
}
