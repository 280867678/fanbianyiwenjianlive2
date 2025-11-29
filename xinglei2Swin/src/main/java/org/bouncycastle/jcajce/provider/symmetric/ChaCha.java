package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class ChaCha {

    public static class KeyGen7539 extends BaseKeyGenerator {
        public KeyGen7539() {
            super("ChaCha7539", 256, new CipherKeyGenerator());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("ChaCha", 128, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX = ChaCha.class.getName();

        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$Base");
            configurableProvider.addAlgorithm("Cipher.CHACHA", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator.CHACHA", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$Base7539");
            configurableProvider.addAlgorithm("Cipher.CHACHA7539", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$KeyGen7539");
            configurableProvider.addAlgorithm("KeyGenerator.CHACHA7539", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.CHACHA7539", stringBuilder.toString());
            String str = "CHACHA7539";
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.CHACHA20", str);
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20", str);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.CHACHA20", str);
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20-POLY1305", str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Alg.Alias.KeyGenerator.");
            stringBuilder2.append(PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305);
            configurableProvider.addAlgorithm(stringBuilder2.toString(), str);
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$BaseCC20P1305");
            configurableProvider.addAlgorithm("Cipher.CHACHA20-POLY1305", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(PREFIX);
            stringBuilder.append("$AlgParamsCC1305");
            configurableProvider.addAlgorithm("AlgorithmParameters.CHACHA20-POLY1305", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("Alg.Alias.Cipher.");
            stringBuilder.append(PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305);
            String str2 = "CHACHA20-POLY1305";
            configurableProvider.addAlgorithm(stringBuilder.toString(), str2);
            stringBuilder = new StringBuilder();
            stringBuilder.append("Alg.Alias.AlgorithmParameters.");
            stringBuilder.append(PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305);
            configurableProvider.addAlgorithm(stringBuilder.toString(), str2);
            stringBuilder = new StringBuilder();
            stringBuilder.append("Alg.Alias.Cipher.OID.");
            stringBuilder.append(PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305);
            configurableProvider.addAlgorithm(stringBuilder.toString(), str2);
            stringBuilder = new StringBuilder();
            stringBuilder.append("Alg.Alias.AlgorithmParameters.OID.");
            stringBuilder.append(PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305);
            configurableProvider.addAlgorithm(stringBuilder.toString(), str2);
        }
    }

    private ChaCha() {
    }
}
