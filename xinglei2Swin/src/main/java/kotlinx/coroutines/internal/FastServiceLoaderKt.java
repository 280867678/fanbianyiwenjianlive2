package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"ANDROID_DETECTED", "", "getANDROID_DETECTED", "()Z", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class FastServiceLoaderKt {
    private static final boolean ANDROID_DETECTED;

    static {
        Object constructor-impl;
        try {
            Companion companion = Result.Companion;
            constructor-impl = Result.constructor-impl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Companion companion2 = Result.Companion;
            constructor-impl = Result.constructor-impl(ResultKt.createFailure(th));
        }
        ANDROID_DETECTED = Result.isSuccess-impl(constructor-impl);
    }

    public static final boolean getANDROID_DETECTED() {
        return ANDROID_DETECTED;
    }
}
