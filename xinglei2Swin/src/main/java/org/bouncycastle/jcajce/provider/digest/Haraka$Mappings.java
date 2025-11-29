package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Haraka$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Haraka.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest256");
        configurableProvider.addAlgorithm("MessageDigest.HARAKA-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest512");
        configurableProvider.addAlgorithm("MessageDigest.HARAKA-512", stringBuilder.toString());
    }
}
