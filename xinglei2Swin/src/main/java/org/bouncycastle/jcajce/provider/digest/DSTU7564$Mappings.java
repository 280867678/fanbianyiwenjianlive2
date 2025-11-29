package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ua.UAObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class DSTU7564$Mappings extends DigestAlgorithmProvider {
    private static final String PREFIX = DSTU7564.class.getName();

    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str = "$Digest256";
        stringBuilder.append(str);
        configurableProvider.addAlgorithm("MessageDigest.DSTU7564-256", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str2 = "$Digest384";
        stringBuilder.append(str2);
        configurableProvider.addAlgorithm("MessageDigest.DSTU7564-384", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        String str3 = "$Digest512";
        stringBuilder.append(str3);
        configurableProvider.addAlgorithm("MessageDigest.DSTU7564-512", stringBuilder.toString());
        ASN1ObjectIdentifier aSN1ObjectIdentifier = UAObjectIdentifiers.dstu7564digest_256;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(PREFIX);
        stringBuilder2.append(str);
        str = stringBuilder2.toString();
        String str4 = "MessageDigest";
        configurableProvider.addAlgorithm(str4, aSN1ObjectIdentifier, str);
        aSN1ObjectIdentifier = UAObjectIdentifiers.dstu7564digest_384;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str2);
        configurableProvider.addAlgorithm(str4, aSN1ObjectIdentifier, stringBuilder3.toString());
        aSN1ObjectIdentifier = UAObjectIdentifiers.dstu7564digest_512;
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append(str3);
        configurableProvider.addAlgorithm(str4, aSN1ObjectIdentifier, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac256");
        String stringBuilder4 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator256");
        str2 = "DSTU7564-256";
        addHMACAlgorithm(configurableProvider, str2, stringBuilder4, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac384");
        stringBuilder4 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator384");
        str3 = "DSTU7564-384";
        addHMACAlgorithm(configurableProvider, str3, stringBuilder4, stringBuilder3.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append("$HashMac512");
        stringBuilder4 = stringBuilder.toString();
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(PREFIX);
        stringBuilder3.append("$KeyGenerator512");
        str4 = "DSTU7564-512";
        addHMACAlgorithm(configurableProvider, str4, stringBuilder4, stringBuilder3.toString());
        addHMACAlias(configurableProvider, str2, UAObjectIdentifiers.dstu7564mac_256);
        addHMACAlias(configurableProvider, str3, UAObjectIdentifiers.dstu7564mac_384);
        addHMACAlias(configurableProvider, str4, UAObjectIdentifiers.dstu7564mac_512);
    }
}
