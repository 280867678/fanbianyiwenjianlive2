package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7363v;
import org.jetbrains.annotations.NotNull;

/* compiled from: Zip.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "R", "invoke", "()[Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$1"}, m3939k = 3, m3938mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$1 extends Lambda implements Functions<T[]> {
    final /* synthetic */ C7363v.C7367d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$1(C7363v.C7367d dVar) {
        super(0);
        this.this$0 = dVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T[], java.lang.Object[]] */
    @Override // kotlin.jvm.functions.Functions
    @NotNull
    public final T[] invoke() {
        int length = this.this$0.f35990a.length;
        Intrinsics.reifiedOperationMarker(0, "T?");
        return new Object[length];
    }
}
