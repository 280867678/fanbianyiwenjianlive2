package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Keccak$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Keccak.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest224");
        configurableProvider.addAlgorithm("MessageDigest.KECCAK-224", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest288");
        configurableProvider.addAlgorithm("MessageDigest.KECCAK-288", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest256");
        configurableProvider.addAlgorithm("MessageDigest.KECCAK-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest384");
        configurableProvider.addAlgorithm("MessageDigest.KECCAK-384", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest512");
        configurableProvider.addAlgorithm("MessageDigest.KECCAK-512", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac224");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator224");
        addHMACAlgorithm(configurableProvider, "KECCAK224", stringBuilder2, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac256");
        stringBuilder2 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator256");
        addHMACAlgorithm(configurableProvider, "KECCAK256", stringBuilder2, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac288");
        stringBuilder2 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator288");
        addHMACAlgorithm(configurableProvider, "KECCAK288", stringBuilder2, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac384");
        stringBuilder2 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator384");
        addHMACAlgorithm(configurableProvider, "KECCAK384", stringBuilder2, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac512");
        stringBuilder2 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator512");
        addHMACAlgorithm(configurableProvider, "KECCAK512", stringBuilder2, stringBuilder3.toString());
    }
}
