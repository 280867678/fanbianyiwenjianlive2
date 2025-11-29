package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class IES$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        String str = "org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi";
        configurableProvider.addAlgorithm("AlgorithmParameters.IES", str);
        configurableProvider.addAlgorithm("AlgorithmParameters.ECIES", str);
    }
}
