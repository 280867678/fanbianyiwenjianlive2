package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class SM4$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "SM4 IV";
    }
}
