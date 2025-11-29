package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class Salsa20$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "Salsa20 IV";
    }
}
