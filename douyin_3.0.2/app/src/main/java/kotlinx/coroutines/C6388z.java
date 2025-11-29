package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletableDeferred.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m3936d2 = {"CompletableDeferred", "Lkotlinx/coroutines/CompletableDeferred;", ExifInterface.f4753er, "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/CompletableDeferred;", "parent", "Lkotlinx/coroutines/Job;", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.z */
/* loaded from: classes2.dex */
public final class C6388z {
    @NotNull
    /* renamed from: a */
    public static final <T> CompletableDeferred<T> m1950a(@Nullable Job cdVar) {
        return new CompletableDeferredImpl(cdVar);
    }

    /* renamed from: a */
    public static /* synthetic */ CompletableDeferred m1949a(Job cdVar, int i, Object obj) {
        if ((i & 1) != 0) {
            cdVar = null;
        }
        return m1950a(cdVar);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> CompletableDeferred<T> m1951a(T t) {
        CompletableDeferredImpl yVar = new CompletableDeferredImpl(null);
        yVar.mo1956a((CompletableDeferredImpl) t);
        return yVar;
    }
}
