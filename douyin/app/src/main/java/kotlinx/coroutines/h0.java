package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletionHandler.common.kt */
/* loaded from: classes2.dex */
public final class h0 {
    public static final /* synthetic */ <T> boolean a(@NotNull Function1<? super Throwable, Unit> isHandlerOf) {
        Intrinsics.checkParameterIsNotNull(isHandlerOf, "$this$isHandlerOf");
        Intrinsics.reifiedOperationMarker(3, ExifInterface.d5);
        return isHandlerOf instanceof Object;
    }
}
