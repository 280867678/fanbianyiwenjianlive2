package org.bouncycastle.jcajce.provider.drbg;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class DRBG$Mappings extends AsymmetricAlgorithmProvider {
    public void configure(ConfigurableProvider configurableProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(DRBG.access$200());
        stringBuilder.append("$Default");
        configurableProvider.addAlgorithm("SecureRandom.DEFAULT", stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(DRBG.access$200());
        stringBuilder.append("$NonceAndIV");
        configurableProvider.addAlgorithm("SecureRandom.NONCEANDIV", stringBuilder.toString());
    }
}
