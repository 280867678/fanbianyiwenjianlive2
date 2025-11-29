package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lokhttp3/Protocol$Companion;", "", "()V", "get", "Lokhttp3/Protocol;", "protocol", "", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Protocol$Companion {
    private Protocol$Companion() {
    }

    @JvmStatic
    @NotNull
    public final Protocol get(@NotNull String str) throws IOException {
        Intrinsics.checkParameterIsNotNull(str, "protocol");
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.HTTP_1_0))) {
            return Protocol.HTTP_1_0;
        }
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.HTTP_1_1))) {
            return Protocol.HTTP_1_1;
        }
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.H2_PRIOR_KNOWLEDGE))) {
            return Protocol.H2_PRIOR_KNOWLEDGE;
        }
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.HTTP_2))) {
            return Protocol.HTTP_2;
        }
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.SPDY_3))) {
            return Protocol.SPDY_3;
        }
        if (Intrinsics.areEqual((Object) str, Protocol.access$getProtocol$p(Protocol.QUIC))) {
            return Protocol.QUIC;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected protocol: ");
        stringBuilder.append(str);
        throw new IOException(stringBuilder.toString());
    }
}
