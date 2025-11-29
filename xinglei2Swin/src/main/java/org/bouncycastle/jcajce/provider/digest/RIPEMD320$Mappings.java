package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class RIPEMD320$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = RIPEMD320.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.RIPEMD320", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator");
        addHMACAlgorithm(configurableProvider, "RIPEMD320", stringBuilder2, stringBuilder3.toString());
    }
}
