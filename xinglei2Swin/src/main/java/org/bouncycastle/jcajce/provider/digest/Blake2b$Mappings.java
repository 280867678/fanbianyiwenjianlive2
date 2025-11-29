package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Blake2b$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Blake2b.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2b512");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-512", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        String str = "Alg.Alias.MessageDigest.";
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2b512);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2B-512");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2b384");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-384", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2b384);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2B-384");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2b256");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2b256);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2B-256");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2b160");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-160", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2b160);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2B-160");
    }
}
