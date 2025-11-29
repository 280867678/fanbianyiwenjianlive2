package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class XSalsa20$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "XSalsa20 IV";
    }
}
