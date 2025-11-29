package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class SHA1$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = SHA1.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.SHA-1", stringBuilder.toString());
        String str = McElieceCCA2KeyGenParameterSpec.SHA1;
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA1", str);
        configurableProvider.addAlgorithm("Alg.Alias.MessageDigest.SHA", str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.MessageDigest.");
        stringBuilder2.append(OIWObjectIdentifiers.idSHA1);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        str = stringBuilder.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append("$KeyGenerator");
        String str2 = "SHA1";
        addHMACAlgorithm(configurableProvider, str2, str, stringBuilder2.toString());
        addHMACAlias(configurableProvider, str2, PKCSObjectIdentifiers.id_hmacWithSHA1);
        addHMACAlias(configurableProvider, str2, IANAObjectIdentifiers.hmacSHA1);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str3 = "$SHA1Mac";
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACSHA1", stringBuilder.toString());
        str = "PBEWITHHMACSHA1";
        configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA", str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Alg.Alias.SecretKeyFactory.");
        stringBuilder2.append(OIWObjectIdentifiers.idSHA1);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.Mac.");
        stringBuilder.append(OIWObjectIdentifiers.idSHA1);
        configurableProvider.addAlgorithm(stringBuilder.toString(), "PBEWITHHMACSHA");
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithMacKeyFactory");
        configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHHMACSHA1", stringBuilder.toString());
    }
}
