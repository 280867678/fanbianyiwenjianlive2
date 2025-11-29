package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Blake2s$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Blake2s.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2s256");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        String str = "Alg.Alias.MessageDigest.";
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2s256);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2S-256");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2s224");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-224", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2s224);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2S-224");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2s160");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-160", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2s160);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2S-160");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Blake2s128");
        configurableProvider.addAlgorithm("MessageDigest.BLAKE2S-128", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(MiscObjectIdentifiers.id_blake2s128);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "BLAKE2S-128");
    }
}
