package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class RC6$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "RC6 IV";
    }
}
