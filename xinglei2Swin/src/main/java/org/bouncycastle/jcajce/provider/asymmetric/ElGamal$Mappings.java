package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.elgamal.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class ElGamal$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        String str = "org.bouncycastle.jcajce.provider.asymmetric.elgamal.AlgorithmParameterGeneratorSpi";
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.ELGAMAL", str);
        configurableProvider.addAlgorithm("AlgorithmParameterGenerator.ElGamal", str);
        str = "org.bouncycastle.jcajce.provider.asymmetric.elgamal.AlgorithmParametersSpi";
        configurableProvider.addAlgorithm("AlgorithmParameters.ELGAMAL", str);
        configurableProvider.addAlgorithm("AlgorithmParameters.ElGamal", str);
        str = "org.bouncycastle.jcajce.provider.asymmetric.elgamal.CipherSpi$NoPadding";
        configurableProvider.addAlgorithm("Cipher.ELGAMAL", str);
        configurableProvider.addAlgorithm("Cipher.ElGamal", str);
        str = "ELGAMAL/PKCS1";
        configurableProvider.addAlgorithm("Alg.Alias.Cipher.ELGAMAL/ECB/PKCS1PADDING", str);
        configurableProvider.addAlgorithm("Alg.Alias.Cipher.ELGAMAL/NONE/PKCS1PADDING", str);
        str = "ELGAMAL";
        configurableProvider.addAlgorithm("Alg.Alias.Cipher.ELGAMAL/NONE/NOPADDING", str);
        configurableProvider.addAlgorithm("Cipher.ELGAMAL/PKCS1", "org.bouncycastle.jcajce.provider.asymmetric.elgamal.CipherSpi$PKCS1v1_5Padding");
        String str2 = "org.bouncycastle.jcajce.provider.asymmetric.elgamal.KeyFactorySpi";
        configurableProvider.addAlgorithm("KeyFactory.ELGAMAL", str2);
        configurableProvider.addAlgorithm("KeyFactory.ElGamal", str2);
        str2 = "org.bouncycastle.jcajce.provider.asymmetric.elgamal.KeyPairGeneratorSpi";
        configurableProvider.addAlgorithm("KeyPairGenerator.ELGAMAL", str2);
        configurableProvider.addAlgorithm("KeyPairGenerator.ElGamal", str2);
        registerOid(configurableProvider, OIWObjectIdentifiers.elGamalAlgorithm, str, new KeyFactorySpi());
        registerOidAlgorithmParameterGenerator(configurableProvider, OIWObjectIdentifiers.elGamalAlgorithm, str);
    }
}
