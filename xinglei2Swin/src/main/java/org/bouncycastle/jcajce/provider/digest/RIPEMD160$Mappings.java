package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class RIPEMD160$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = RIPEMD160.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$Digest");
        configurableProvider.addAlgorithm("MessageDigest.RIPEMD160", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.MessageDigest.");
        stringBuilder.append(TeleTrusTObjectIdentifiers.ripemd160);
        String str = "RIPEMD160";
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator");
        addHMACAlgorithm(configurableProvider, str, stringBuilder2, stringBuilder3.toString());
        addHMACAlias(configurableProvider, str, IANAObjectIdentifiers.hmacRIPEMD160);
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithHmacKeyFactory");
        configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHHMACRIPEMD160", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$PBEWithHmac");
        configurableProvider.addAlgorithm("Mac.PBEWITHHMACRIPEMD160", stringBuilder.toString());
    }
}
