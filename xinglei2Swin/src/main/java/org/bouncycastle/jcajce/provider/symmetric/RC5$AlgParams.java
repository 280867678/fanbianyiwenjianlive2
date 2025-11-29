package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class RC5$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "RC5 IV";
    }
}
