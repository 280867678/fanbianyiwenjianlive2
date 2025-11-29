package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class TEA$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "TEA IV";
    }
}
