package com.seven.movie.hotfix.pack.signing;

import com.seven.movie.hotfix.pack.signing.Keygen.KeyStoreProvider;
import java.security.Key;
import java.security.PrivateKey;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/security/PrivateKey;", "invoke"}, k = 3, mv = {1, 4, 0})
final class Keygen$KeyStoreProvider$key$2 extends Lambda implements Function0<PrivateKey> {
    final /* synthetic */ KeyStoreProvider this$0;

    Keygen$KeyStoreProvider$key$2(KeyStoreProvider keyStoreProvider) {
        this.this$0 = keyStoreProvider;
        super(0);
    }

    @NotNull
    public final PrivateKey invoke() {
        Key key = this.this$0.getKs().getKey("goodsee", Keygen.Companion.getPASSWORD());
        if (key != null) {
            return (PrivateKey) key;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.security.PrivateKey");
    }
}
