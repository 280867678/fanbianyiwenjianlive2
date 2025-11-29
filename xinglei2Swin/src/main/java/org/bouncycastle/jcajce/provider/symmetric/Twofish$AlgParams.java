package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class Twofish$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "Twofish IV";
    }
}
