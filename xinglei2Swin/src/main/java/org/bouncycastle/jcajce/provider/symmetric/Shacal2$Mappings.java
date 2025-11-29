package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Shacal2$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = Shacal2.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$CMAC");
        configurableProvider.addAlgorithm("Mac.Shacal-2CMAC", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$ECB";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("Cipher.Shacal2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("Cipher.SHACAL-2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        str = "$KeyGen";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.Shacal2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str2 = "$AlgParamGen";
        stringBuilder.append(str2);
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.Shacal2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str3 = "$AlgParams";
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("AlgorithmParameters.Shacal2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.SHACAL-2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str2);
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.SHACAL-2", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("AlgorithmParameters.SHACAL-2", stringBuilder.toString());
    }
}
