package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;

public class McEliece$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        String str = "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceCCA2KeyPairGeneratorSpi";
        configurableProvider.addAlgorithm("KeyPairGenerator.McElieceKobaraImai", str);
        configurableProvider.addAlgorithm("KeyPairGenerator.McEliecePointcheval", str);
        configurableProvider.addAlgorithm("KeyPairGenerator.McElieceFujisaki", str);
        configurableProvider.addAlgorithm("KeyPairGenerator.McEliece", "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceKeyPairGeneratorSpi");
        configurableProvider.addAlgorithm("KeyPairGenerator.McEliece-CCA2", str);
        str = "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceCCA2KeyFactorySpi";
        configurableProvider.addAlgorithm("KeyFactory.McElieceKobaraImai", str);
        configurableProvider.addAlgorithm("KeyFactory.McEliecePointcheval", str);
        configurableProvider.addAlgorithm("KeyFactory.McElieceFujisaki", str);
        String str2 = "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceKeyFactorySpi";
        configurableProvider.addAlgorithm("KeyFactory.McEliece", str2);
        configurableProvider.addAlgorithm("KeyFactory.McEliece-CCA2", str);
        StringBuilder stringBuilder = new StringBuilder();
        String str3 = "KeyFactory.";
        stringBuilder.append(str3);
        stringBuilder.append(PQCObjectIdentifiers.mcElieceCca2);
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(PQCObjectIdentifiers.mcEliece);
        configurableProvider.addAlgorithm(stringBuilder2.toString(), str2);
        configurableProvider.addAlgorithm("Cipher.McEliece", "org.bouncycastle.pqc.jcajce.provider.mceliece.McEliecePKCSCipherSpi$McEliecePKCS");
        configurableProvider.addAlgorithm("Cipher.McEliecePointcheval", "org.bouncycastle.pqc.jcajce.provider.mceliece.McEliecePointchevalCipherSpi$McEliecePointcheval");
        configurableProvider.addAlgorithm("Cipher.McElieceKobaraImai", "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceKobaraImaiCipherSpi$McElieceKobaraImai");
        configurableProvider.addAlgorithm("Cipher.McElieceFujisaki", "org.bouncycastle.pqc.jcajce.provider.mceliece.McElieceFujisakiCipherSpi$McElieceFujisaki");
    }
}
