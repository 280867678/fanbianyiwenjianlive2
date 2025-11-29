package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class SHA256$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = SHA256.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.SHA-256", stringBuilder.toString());
        String str = "SHA-256";
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA256", str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.MessageDigest.");
        stringBuilder2.append(NISTObjectIdentifiers.id_sha256);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithMacKeyFactory");
        configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHHMACSHA256", stringBuilder.toString());
        str = "PBEWITHHMACSHA256";
        configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA-256", str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.SecretKeyFactory.");
        stringBuilder2.append(NISTObjectIdentifiers.id_sha256);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str2 = "$HashMac";
        stringBuilder.append(str2);
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str2);
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGenerator");
        String str3 = "SHA256";
        addHMACAlgorithm(configurableProvider, str3, str, stringBuilder2.toString());
        addHMACAlias(configurableProvider, str3, PKCSObjectIdentifiers.id_hmacWithSHA256);
        addHMACAlias(configurableProvider, str3, NISTObjectIdentifiers.id_sha256);
    }
}
