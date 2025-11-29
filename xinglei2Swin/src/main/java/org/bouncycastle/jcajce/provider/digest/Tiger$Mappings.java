package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Tiger$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Tiger.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$Digest";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("MessageDigest.TIGER", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("MessageDigest.Tiger", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator");
        String str2 = "TIGER";
        addHMACAlgorithm(configurableProvider, str2, stringBuilder2, stringBuilder3.toString());
        addHMACAlias(configurableProvider, str2, IANAObjectIdentifiers.hmacTIGER);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithMacKeyFactory");
        configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHHMACTIGER", stringBuilder.toString());
    }
}
