package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.generators.Ed25519KeyPairGenerator;
import org.bouncycastle.crypto.generators.Ed448KeyPairGenerator;
import org.bouncycastle.crypto.generators.X25519KeyPairGenerator;
import org.bouncycastle.crypto.generators.X448KeyPairGenerator;
import org.bouncycastle.crypto.params.Ed25519KeyGenerationParameters;
import org.bouncycastle.crypto.params.Ed448KeyGenerationParameters;
import org.bouncycastle.crypto.params.X25519KeyGenerationParameters;
import org.bouncycastle.crypto.params.X448KeyGenerationParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;
import org.bouncycastle.jcajce.spec.XDHParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;

public class KeyPairGeneratorSpi extends java.security.KeyPairGeneratorSpi {
    private static final int Ed25519 = 1;
    private static final int Ed448 = 0;
    private static final int EdDSA = -1;
    private static final int X25519 = 3;
    private static final int X448 = 2;
    private static final int XDH = -2;
    private int algorithm;
    private AsymmetricCipherKeyPairGenerator generator;
    private boolean initialised;
    private SecureRandom secureRandom;

    public static final class Ed25519 extends KeyPairGeneratorSpi {
        public Ed25519() {
            super(1, new Ed25519KeyPairGenerator());
        }
    }

    public static final class Ed448 extends KeyPairGeneratorSpi {
        public Ed448() {
            super(0, new Ed448KeyPairGenerator());
        }
    }

    public static final class EdDSA extends KeyPairGeneratorSpi {
        public EdDSA() {
            super(-1, null);
        }
    }

    public static final class X25519 extends KeyPairGeneratorSpi {
        public X25519() {
            super(3, new X25519KeyPairGenerator());
        }
    }

    public static final class X448 extends KeyPairGeneratorSpi {
        public X448() {
            super(2, new X448KeyPairGenerator());
        }
    }

    public static final class XDH extends KeyPairGeneratorSpi {
        public XDH() {
            super(-2, null);
        }
    }

    KeyPairGeneratorSpi(int i, AsymmetricCipherKeyPairGenerator asymmetricCipherKeyPairGenerator) {
        this.algorithm = i;
        this.generator = asymmetricCipherKeyPairGenerator;
    }

    private void algorithmCheck(int i) throws InvalidAlgorithmParameterException {
        int i2 = this.algorithm;
        if (i2 != i) {
            String str = "parameterSpec for wrong curve type";
            if (i2 == 1 || i2 == 0) {
                throw new InvalidAlgorithmParameterException(str);
            }
            if (i2 == -1 && i != 1) {
                if (i != 0) {
                    throw new InvalidAlgorithmParameterException(str);
                }
            }
            i2 = this.algorithm;
            if (i2 == 3 || i2 == 2) {
                throw new InvalidAlgorithmParameterException(str);
            } else if (i2 == -2 && i != 3) {
                if (i != 2) {
                    throw new InvalidAlgorithmParameterException(str);
                }
            }
        }
    }

    private void initializeGenerator(String str) throws InvalidAlgorithmParameterException {
        int i;
        AsymmetricCipherKeyPairGenerator x25519KeyPairGenerator;
        if (!str.equalsIgnoreCase(EdDSAParameterSpec.Ed448)) {
            if (!str.equals(EdECObjectIdentifiers.id_Ed448.getId())) {
                if (!str.equalsIgnoreCase(EdDSAParameterSpec.Ed25519)) {
                    if (!str.equals(EdECObjectIdentifiers.id_Ed25519.getId())) {
                        if (!str.equalsIgnoreCase(XDHParameterSpec.X448)) {
                            if (!str.equals(EdECObjectIdentifiers.id_X448.getId())) {
                                if (str.equalsIgnoreCase(XDHParameterSpec.X25519) || str.equals(EdECObjectIdentifiers.id_X25519.getId())) {
                                    i = 3;
                                    algorithmCheck(3);
                                    x25519KeyPairGenerator = new X25519KeyPairGenerator();
                                    this.generator = x25519KeyPairGenerator;
                                    setupGenerator(i);
                                }
                                return;
                            }
                        }
                        i = 2;
                        algorithmCheck(2);
                        x25519KeyPairGenerator = new X448KeyPairGenerator();
                        this.generator = x25519KeyPairGenerator;
                        setupGenerator(i);
                    }
                }
                i = 1;
                algorithmCheck(1);
                x25519KeyPairGenerator = new Ed25519KeyPairGenerator();
                this.generator = x25519KeyPairGenerator;
                setupGenerator(i);
            }
        }
        i = 0;
        algorithmCheck(0);
        x25519KeyPairGenerator = new Ed448KeyPairGenerator();
        this.generator = x25519KeyPairGenerator;
        setupGenerator(i);
    }

    private void setupGenerator(int i) {
        AsymmetricCipherKeyPairGenerator asymmetricCipherKeyPairGenerator;
        KeyGenerationParameters ed448KeyGenerationParameters;
        this.initialised = true;
        if (i != -2) {
            if (i != -1) {
                if (i == 0) {
                    asymmetricCipherKeyPairGenerator = this.generator;
                    ed448KeyGenerationParameters = new Ed448KeyGenerationParameters(this.secureRandom);
                } else if (i != 1) {
                    if (i == 2) {
                        asymmetricCipherKeyPairGenerator = this.generator;
                        ed448KeyGenerationParameters = new X448KeyGenerationParameters(this.secureRandom);
                    } else if (i != 3) {
                        return;
                    }
                }
                asymmetricCipherKeyPairGenerator.init(ed448KeyGenerationParameters);
            }
            asymmetricCipherKeyPairGenerator = this.generator;
            ed448KeyGenerationParameters = new Ed25519KeyGenerationParameters(this.secureRandom);
            asymmetricCipherKeyPairGenerator.init(ed448KeyGenerationParameters);
        }
        asymmetricCipherKeyPairGenerator = this.generator;
        ed448KeyGenerationParameters = new X25519KeyGenerationParameters(this.secureRandom);
        asymmetricCipherKeyPairGenerator.init(ed448KeyGenerationParameters);
    }

    public KeyPair generateKeyPair() {
        if (this.generator != null) {
            if (!this.initialised) {
                setupGenerator(this.algorithm);
            }
            AsymmetricCipherKeyPair generateKeyPair = this.generator.generateKeyPair();
            int i = this.algorithm;
            return (i == -2 || i == 2 || i == 3) ? new KeyPair(new BCXDHPublicKey(generateKeyPair.getPublic()), new BCXDHPrivateKey(generateKeyPair.getPrivate())) : new KeyPair(new BCEdDSAPublicKey(generateKeyPair.getPublic()), new BCEdDSAPrivateKey(generateKeyPair.getPrivate()));
        } else {
            throw new IllegalStateException("generator not correctly initialized");
        }
    }

    public void initialize(int i, SecureRandom secureRandom) {
        int i2;
        this.secureRandom = secureRandom;
        String str = "key size not configurable";
        if (i == 255 || i == 256) {
            i = this.algorithm;
            i2 = 3;
            if (i != -2) {
                if (i == -1 || i == 1) {
                    algorithmCheck(1);
                    this.generator = new Ed25519KeyPairGenerator();
                    setupGenerator(1);
                    return;
                } else if (i != 3) {
                    throw new InvalidParameterException(str);
                }
            }
            algorithmCheck(3);
            this.generator = new X25519KeyPairGenerator();
        } else if (i == 448) {
            try {
                i = this.algorithm;
                i2 = 2;
                if (i != -2) {
                    if (i == -1 || i == 0) {
                        algorithmCheck(0);
                        this.generator = new Ed448KeyPairGenerator();
                        setupGenerator(0);
                        return;
                    } else if (i != 2) {
                        throw new InvalidParameterException(str);
                    }
                }
                algorithmCheck(2);
                this.generator = new X448KeyPairGenerator();
            } catch (InvalidAlgorithmParameterException e) {
                throw new InvalidParameterException(e.getMessage());
            }
        } else {
            throw new InvalidParameterException("unknown key size");
        }
        setupGenerator(i2);
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String name;
        this.secureRandom = secureRandom;
        if (algorithmParameterSpec instanceof ECGenParameterSpec) {
            name = ((ECGenParameterSpec) algorithmParameterSpec).getName();
        } else if (algorithmParameterSpec instanceof ECNamedCurveGenParameterSpec) {
            name = ((ECNamedCurveGenParameterSpec) algorithmParameterSpec).getName();
        } else if (algorithmParameterSpec instanceof EdDSAParameterSpec) {
            name = ((EdDSAParameterSpec) algorithmParameterSpec).getCurveName();
        } else if (algorithmParameterSpec instanceof XDHParameterSpec) {
            name = ((XDHParameterSpec) algorithmParameterSpec).getCurveName();
        } else {
            String nameFrom = ECUtil.getNameFrom(algorithmParameterSpec);
            if (nameFrom != null) {
                initializeGenerator(nameFrom);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("invalid parameterSpec: ");
            stringBuilder.append(algorithmParameterSpec);
            throw new InvalidAlgorithmParameterException(stringBuilder.toString());
        }
        initializeGenerator(name);
    }
}
