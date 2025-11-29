package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCSKeyParameters;

public class SHA512$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = SHA512.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.SHA-512", stringBuilder.toString());
        String str = "SHA-512";
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512", str);
        StringBuilder stringBuilder2 = new StringBuilder();
        String str2 = "Alg.Alias.MessageDigest.";
        stringBuilder2.append(str2);
        stringBuilder2.append(NISTObjectIdentifiers.id_sha512);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$DigestT224");
        configurableProvider.addAlgorithm("MessageDigest.SHA-512/224", stringBuilder.toString());
        str = "SHA-512/224";
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512/224", str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(NISTObjectIdentifiers.id_sha512_224);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$DigestT256");
        configurableProvider.addAlgorithm("MessageDigest.SHA-512/256", stringBuilder.toString());
        str = SPHINCSKeyParameters.SHA512_256;
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA512256", str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(NISTObjectIdentifiers.id_sha512_256);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$OldSHA512");
        configurableProvider.addAlgorithm("Mac.OLDHMACSHA512", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str3 = "$HashMac";
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA512", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str3);
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGenerator");
        str2 = "SHA512";
        addHMACAlgorithm(configurableProvider, str2, str, stringBuilder2.toString());
        addHMACAlias(configurableProvider, str2, PKCSObjectIdentifiers.id_hmacWithSHA512);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMacT224");
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGeneratorT224");
        addHMACAlgorithm(configurableProvider, "SHA512/224", str, stringBuilder2.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMacT256");
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGeneratorT256");
        addHMACAlgorithm(configurableProvider, "SHA512/256", str, stringBuilder2.toString());
    }
}
