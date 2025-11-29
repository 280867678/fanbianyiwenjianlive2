package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class RC6$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = RC6.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ECB");
        configurableProvider.addAlgorithm("Cipher.RC6", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$KeyGen";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.RC6", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParams");
        configurableProvider.addAlgorithm("AlgorithmParameters.RC6", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$GMAC");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str);
        str = stringBuilder3.toString();
        String str2 = "RC6";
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
