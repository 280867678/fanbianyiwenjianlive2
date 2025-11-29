package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Zuc$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = Zuc.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Zuc128");
        configurableProvider.addAlgorithm("Cipher.ZUC-128", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$KeyGen128");
        configurableProvider.addAlgorithm("KeyGenerator.ZUC-128", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$AlgParams";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("AlgorithmParameters.ZUC-128", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Zuc256");
        configurableProvider.addAlgorithm("Cipher.ZUC-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$KeyGen256");
        configurableProvider.addAlgorithm("KeyGenerator.ZUC-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("AlgorithmParameters.ZUC-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ZucMac128");
        configurableProvider.addAlgorithm("Mac.ZUC-128", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ZucMac256");
        configurableProvider.addAlgorithm("Mac.ZUC-256", stringBuilder.toString());
        configurableProvider.addAlgorithm("Alg.Alias.Mac.ZUC-256-128", "ZUC-256");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ZucMac256_64");
        configurableProvider.addAlgorithm("Mac.ZUC-256-64", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ZucMac256_32");
        configurableProvider.addAlgorithm("Mac.ZUC-256-32", stringBuilder.toString());
    }
}
