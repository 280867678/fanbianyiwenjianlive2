package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.gm.GMObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class SM3$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = SM3.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.SM3", stringBuilder.toString());
        String str = "SM3";
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SM3", str);
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.1.2.156.197.1.401", str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.MessageDigest.");
        stringBuilder2.append(GMObjectIdentifiers.sm3);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$HashMac");
        String stringBuilder3 = stringBuilder2.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(PREFIX);
        stringBuilder4.append("$KeyGenerator");
        addHMACAlgorithm(configurableProvider, str, stringBuilder3, stringBuilder4.toString());
        addHMACAlias(configurableProvider, str, GMObjectIdentifiers.hmac_sm3);
    }
}
