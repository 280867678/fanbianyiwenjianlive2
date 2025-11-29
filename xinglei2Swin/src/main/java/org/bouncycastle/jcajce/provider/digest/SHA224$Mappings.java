package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class SHA224$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = SHA224.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.SHA-224", stringBuilder.toString());
        String str = McElieceCCA2KeyGenParameterSpec.SHA224;
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA224", str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.MessageDigest.");
        stringBuilder2.append(NISTObjectIdentifiers.id_sha224);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str2 = "$HashMac";
        stringBuilder.append(str2);
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA224", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str2);
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGenerator");
        String str3 = "SHA224";
        addHMACAlgorithm(configurableProvider, str3, str, stringBuilder2.toString());
        addHMACAlias(configurableProvider, str3, PKCSObjectIdentifiers.id_hmacWithSHA224);
    }
}
