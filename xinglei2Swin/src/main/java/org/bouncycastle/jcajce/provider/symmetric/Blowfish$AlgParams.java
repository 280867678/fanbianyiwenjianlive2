package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class Blowfish$AlgParams extends IvAlgorithmParameters {
    protected String engineToString() {
        return "Blowfish IV";
    }
}
