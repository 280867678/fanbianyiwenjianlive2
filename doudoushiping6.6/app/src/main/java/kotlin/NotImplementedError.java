package kotlin;

import io.fabric.sdk.android.services.settings.C17720u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m10020e = {"Lkotlin/NotImplementedError;", "Ljava/lang/Error;", "Lkotlin/Error;", C17720u.f56325aw, "", "(Ljava/lang/String;)V", "kotlin-stdlib"})
/* loaded from: classes.dex */
public final class NotImplementedError extends Error {
    public NotImplementedError() {
        this(null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotImplementedError(@AbstractC21186d String message) {
        super(message);
        C19563ae.m10736f(message, "message");
    }

    public /* synthetic */ NotImplementedError(String str, int i, C19599u uVar) {
        this((i & 1) != 0 ? "An operation is not implemented." : str);
    }
}
