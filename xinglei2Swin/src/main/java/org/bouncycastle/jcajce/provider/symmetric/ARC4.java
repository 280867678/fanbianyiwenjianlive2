package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class ARC4 {

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("RC4", 128, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX = ARC4.class.getName();

        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$Base");
            configurableProvider.addAlgorithm("Cipher.ARC4", stringBuilder.toString());
            String str = "Alg.Alias.Cipher";
            String str2 = "ARC4";
            configurableProvider.addAlgorithm(str, PKCSObjectIdentifiers.rc4, str2);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.ARCFOUR", str2);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.RC4", str2);
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator.ARC4", stringBuilder.toString());
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.RC4", str2);
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.1.2.840.113549.3.4", str2);
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$PBEWithSHAAnd128BitKeyFactory");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND128BITRC4", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$PBEWithSHAAnd40BitKeyFactory");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND40BITRC4", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            str2 = "Alg.Alias.AlgorithmParameters.";
            stringBuilder.append(str2);
            stringBuilder.append(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4);
            String str3 = "PKCS12PBE";
            configurableProvider.addAlgorithm(stringBuilder.toString(), str3);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4);
            configurableProvider.addAlgorithm(stringBuilder.toString(), str3);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND40BITRC4", str3);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITRC4", str3);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDRC4", str3);
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$PBEWithSHAAnd128Bit");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAAND128BITRC4", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$PBEWithSHAAnd40Bit");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAAND40BITRC4", stringBuilder.toString());
            str2 = "Alg.Alias.SecretKeyFactory";
            str3 = "PBEWITHSHAAND128BITRC4";
            configurableProvider.addAlgorithm(str2, PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, str3);
            String str4 = "PBEWITHSHAAND40BITRC4";
            configurableProvider.addAlgorithm(str2, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4, str4);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITRC4", str3);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND40BITRC4", str4);
            configurableProvider.addAlgorithm(str, PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, str3);
            configurableProvider.addAlgorithm(str, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4, str4);
        }
    }

    private ARC4() {
    }
}
