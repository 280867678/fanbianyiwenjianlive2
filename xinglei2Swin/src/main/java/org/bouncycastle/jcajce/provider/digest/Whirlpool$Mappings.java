package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.iso.ISOIECObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Whirlpool$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = Whirlpool.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$Digest";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("MessageDigest.WHIRLPOOL", stringBuilder.toString());
        ASN1ObjectIdentifier aSN1ObjectIdentifier = ISOIECObjectIdentifiers.whirlpool;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append(str);
        configurableProvider.addAlgorithm("MessageDigest", aSN1ObjectIdentifier, stringBuilder2.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac");
        String stringBuilder3 = stringBuilder.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(PREFIX);
        stringBuilder4.append("$KeyGenerator");
        addHMACAlgorithm(configurableProvider, "WHIRLPOOL", stringBuilder3, stringBuilder4.toString());
    }
}
