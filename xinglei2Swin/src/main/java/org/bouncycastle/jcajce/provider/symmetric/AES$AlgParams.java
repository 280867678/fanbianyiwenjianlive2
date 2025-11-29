package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class AES$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "AES IV";
    }
}
