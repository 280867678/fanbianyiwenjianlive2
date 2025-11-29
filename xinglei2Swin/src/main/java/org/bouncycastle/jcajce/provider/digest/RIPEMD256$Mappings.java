package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class RIPEMD256$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = RIPEMD256.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.RIPEMD256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.MessageDigest.");
        stringBuilder.append(TeleTrusTObjectIdentifiers.ripemd256);
        String str = "RIPEMD256";
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator");
        addHMACAlgorithm(configurableProvider, str, stringBuilder2, stringBuilder3.toString());
    }
}
