package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class SM4$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = SM4.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParams");
        configurableProvider.addAlgorithm("AlgorithmParameters.SM4", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParamGen");
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.SM4", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ECB");
        configurableProvider.addAlgorithm("Cipher.SM4", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$KeyGen";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.SM4", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$CMAC");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str);
        String str2 = "SM4";
        addCMacAlgorithm(configurableProvider, str2, stringBuilder2, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$GMAC");
        stringBuilder2 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str);
        addGMacAlgorithm(configurableProvider, str2, stringBuilder2, stringBuilder3.toString());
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
