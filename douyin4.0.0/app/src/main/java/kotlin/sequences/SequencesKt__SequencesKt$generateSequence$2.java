package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m3940d2 = {"<anonymous>", ExifInterface.f6164ex, "", "invoke", "()Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 16})
/* loaded from: classes2.dex */
final class SequencesKt__SequencesKt$generateSequence$2 extends Lambda implements Functions<T> {
    final /* synthetic */ Object $seed;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$generateSequence$2(Object obj) {
        super(0);
        this.$seed = obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Functions
    @Nullable
    public final T invoke() {
        return this.$seed;
    }
}
