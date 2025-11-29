package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Noekeon$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = Noekeon.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParams");
        configurableProvider.addAlgorithm("AlgorithmParameters.NOEKEON", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParamGen");
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.NOEKEON", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ECB");
        configurableProvider.addAlgorithm("Cipher.NOEKEON", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$KeyGen";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.NOEKEON", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$GMAC");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str);
        str = stringBuilder3.toString();
        String str2 = "NOEKEON";
        addGMacAlgorithm(configurableProvider, str2, stringBuilder2, str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Poly1305");
        stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(PREFIX);
        stringBuilder4.append("$Poly1305KeyGen");
        addPoly1305Algorithm(configurableProvider, str2, stringBuilder2, stringBuilder4.toString());
    }
}
