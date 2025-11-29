package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class LMS$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm("KeyFactory.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyFactorySpi");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.KeyFactory.");
        stringBuilder.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
        String str = "LMS";
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        configurableProvider.addAlgorithm("KeyPairGenerator.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyPairGeneratorSpi");
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.KeyPairGenerator.");
        stringBuilder.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        configurableProvider.addAlgorithm("Signature.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSSignatureSpi$generic");
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.Signature.");
        stringBuilder.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
    }
}
