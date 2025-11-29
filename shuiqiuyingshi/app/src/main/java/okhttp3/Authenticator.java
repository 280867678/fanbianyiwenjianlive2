package okhttp3;

import java.io.IOException;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public interface Authenticator {
    public static final Authenticator NONE = $$Lambda$Authenticator$esJoevooYalsFzydukZpZJT5arU.INSTANCE;

    /* renamed from: okhttp3.Authenticator$-CC  reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Request lambda$static$0(Route route, Response response) throws IOException {
            return null;
        }
    }

    @Nullable
    Request authenticate(@Nullable Route route, Response response) throws IOException;
}
