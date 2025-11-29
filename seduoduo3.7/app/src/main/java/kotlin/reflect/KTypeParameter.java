package kotlin.reflect;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: KTypeParameter.kt */
/* loaded from: classes.dex */
public interface KTypeParameter extends KClassifier {
    @NotNull
    /* renamed from: a */
    KVariance mo3822a();

    @NotNull
    String getName();

    @NotNull
    List<KType> getUpperBounds();
}
