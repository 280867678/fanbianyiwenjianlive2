package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class Rijndael$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "Rijndael IV";
    }
}
