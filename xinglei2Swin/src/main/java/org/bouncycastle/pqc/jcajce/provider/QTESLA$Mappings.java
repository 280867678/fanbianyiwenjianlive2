package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import org.bouncycastle.pqc.jcajce.provider.qtesla.QTESLAKeyFactorySpi;

public class QTESLA$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm("KeyFactory.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.QTESLAKeyFactorySpi");
        configurableProvider.addAlgorithm("KeyPairGenerator.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.KeyPairGeneratorSpi");
        configurableProvider.addAlgorithm("Signature.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$qTESLA");
        String str = "QTESLA-P-I";
        addSignatureAlgorithm(configurableProvider, str, "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$PI", PQCObjectIdentifiers.qTESLA_p_I);
        String str2 = "QTESLA-P-III";
        addSignatureAlgorithm(configurableProvider, str2, "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$PIII", PQCObjectIdentifiers.qTESLA_p_III);
        AsymmetricKeyInfoConverter qTESLAKeyFactorySpi = new QTESLAKeyFactorySpi();
        registerOid(configurableProvider, PQCObjectIdentifiers.qTESLA_p_I, str, qTESLAKeyFactorySpi);
        registerOid(configurableProvider, PQCObjectIdentifiers.qTESLA_p_III, str2, qTESLAKeyFactorySpi);
    }
}
