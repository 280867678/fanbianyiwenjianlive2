package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Twofish$Mappings extends SymmetricAlgorithmProvider {
    private static final String PREFIX = Twofish.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$ECB");
        configurableProvider.addAlgorithm("Cipher.Twofish", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$KeyGen";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("KeyGenerator.Twofish", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$AlgParams");
        configurableProvider.addAlgorithm("AlgorithmParameters.Twofish", stringBuilder.toString());
        String str2 = "PKCS12PBE";
        configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH", str2);
        configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH-CBC", str2);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithSHA");
        configurableProvider.addAlgorithm("Cipher.PBEWITHSHAANDTWOFISH-CBC", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithSHAKeyFactory");
        configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAANDTWOFISH-CBC", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$GMAC");
        str2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append(str);
        str = stringBuilder2.toString();
        String str3 = "Twofish";
        addGMacAlgorithm(configurableProvider, str3, str2, str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Poly1305");
        str2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$Poly1305KeyGen");
        addPoly1305Algorithm(configurableProvider, str3, str2, stringBuilder3.toString());
    }
}
