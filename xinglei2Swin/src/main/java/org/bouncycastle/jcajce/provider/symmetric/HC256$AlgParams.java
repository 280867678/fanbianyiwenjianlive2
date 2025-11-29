package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class HC256$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "HC256 IV";
    }
}
