package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE.CompositeKeyInfoConverter;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class COMPOSITE$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        String str = "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory";
        configurableProvider.addAlgorithm("KeyFactory.COMPOSITE", str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("KeyFactory.");
        stringBuilder.append(MiscObjectIdentifiers.id_alg_composite);
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        stringBuilder = new StringBuilder();
        stringBuilder.append("KeyFactory.OID.");
        stringBuilder.append(MiscObjectIdentifiers.id_alg_composite);
        configurableProvider.addAlgorithm(stringBuilder.toString(), str);
        COMPOSITE.access$002(new CompositeKeyInfoConverter(configurableProvider));
        configurableProvider.addKeyInfoConverter(MiscObjectIdentifiers.id_alg_composite, COMPOSITE.access$000());
    }
}
