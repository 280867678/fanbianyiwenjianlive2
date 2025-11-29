package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi.Ed25519;
import org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi.Ed448;
import org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi.X25519;
import org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi.X448;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class EdEC$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm("KeyFactory.XDH", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$XDH");
        configurableProvider.addAlgorithm("KeyFactory.X448", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$X448");
        configurableProvider.addAlgorithm("KeyFactory.X25519", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$X25519");
        configurableProvider.addAlgorithm("KeyFactory.EDDSA", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$EdDSA");
        configurableProvider.addAlgorithm("KeyFactory.ED448", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$Ed448");
        configurableProvider.addAlgorithm("KeyFactory.ED25519", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyFactorySpi$Ed25519");
        configurableProvider.addAlgorithm("Signature.EDDSA", "org.bouncycastle.jcajce.provider.asymmetric.edec.SignatureSpi$EdDSA");
        configurableProvider.addAlgorithm("Signature.ED448", "org.bouncycastle.jcajce.provider.asymmetric.edec.SignatureSpi$Ed448");
        configurableProvider.addAlgorithm("Signature.ED25519", "org.bouncycastle.jcajce.provider.asymmetric.edec.SignatureSpi$Ed25519");
        String str = "Alg.Alias.Signature";
        configurableProvider.addAlgorithm(str, EdECObjectIdentifiers.id_Ed448, "ED448");
        configurableProvider.addAlgorithm(str, EdECObjectIdentifiers.id_Ed25519, "ED25519");
        configurableProvider.addAlgorithm("KeyPairGenerator.EDDSA", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$EdDSA");
        String str2 = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$Ed448";
        configurableProvider.addAlgorithm("KeyPairGenerator.ED448", str2);
        str = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$Ed25519";
        configurableProvider.addAlgorithm("KeyPairGenerator.ED25519", str);
        String str3 = "KeyPairGenerator";
        configurableProvider.addAlgorithm(str3, EdECObjectIdentifiers.id_Ed448, str2);
        configurableProvider.addAlgorithm(str3, EdECObjectIdentifiers.id_Ed25519, str);
        configurableProvider.addAlgorithm("KeyAgreement.XDH", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$XDH");
        str2 = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448";
        configurableProvider.addAlgorithm("KeyAgreement.X448", str2);
        str = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519";
        configurableProvider.addAlgorithm("KeyAgreement.X25519", str);
        String str4 = "KeyAgreement";
        configurableProvider.addAlgorithm(str4, EdECObjectIdentifiers.id_X448, str2);
        configurableProvider.addAlgorithm(str4, EdECObjectIdentifiers.id_X25519, str);
        configurableProvider.addAlgorithm("KeyAgreement.X25519WITHSHA256CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519withSHA256CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X25519WITHSHA384CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519withSHA384CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X25519WITHSHA512CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519withSHA512CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X448WITHSHA256CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448withSHA256CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X448WITHSHA384CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448withSHA384CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X448WITHSHA512CKDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448withSHA512CKDF");
        configurableProvider.addAlgorithm("KeyAgreement.X25519WITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519withSHA256KDF");
        configurableProvider.addAlgorithm("KeyAgreement.X448WITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448withSHA512KDF");
        configurableProvider.addAlgorithm("KeyAgreement.X25519UWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X25519UwithSHA256KDF");
        configurableProvider.addAlgorithm("KeyAgreement.X448UWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyAgreementSpi$X448UwithSHA512KDF");
        configurableProvider.addAlgorithm("KeyPairGenerator.XDH", "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$XDH");
        str2 = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$X448";
        configurableProvider.addAlgorithm("KeyPairGenerator.X448", str2);
        str = "org.bouncycastle.jcajce.provider.asymmetric.edec.KeyPairGeneratorSpi$X25519";
        configurableProvider.addAlgorithm("KeyPairGenerator.X25519", str);
        configurableProvider.addAlgorithm(str3, EdECObjectIdentifiers.id_X448, str2);
        configurableProvider.addAlgorithm(str3, EdECObjectIdentifiers.id_X25519, str);
        String str5 = "XDH";
        registerOid(configurableProvider, EdECObjectIdentifiers.id_X448, str5, new X448());
        registerOid(configurableProvider, EdECObjectIdentifiers.id_X25519, str5, new X25519());
        str5 = "EDDSA";
        registerOid(configurableProvider, EdECObjectIdentifiers.id_Ed448, str5, new Ed448());
        registerOid(configurableProvider, EdECObjectIdentifiers.id_Ed25519, str5, new Ed25519());
    }
}
