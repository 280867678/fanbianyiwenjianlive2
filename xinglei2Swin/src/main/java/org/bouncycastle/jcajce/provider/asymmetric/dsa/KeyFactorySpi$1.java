package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.spec.InvalidKeySpecException;

class KeyFactorySpi$1 extends InvalidKeySpecException {
    final /* synthetic */ KeyFactorySpi this$0;
    final /* synthetic */ Exception val$e;

    KeyFactorySpi$1(KeyFactorySpi keyFactorySpi, String str, Exception exception) {
        this.this$0 = keyFactorySpi;
        this.val$e = exception;
        super(str);
    }

    public Throwable getCause() {
        return this.val$e;
    }
}
