package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.FixedPointCombMultiplier;
import org.bouncycastle.util.BigIntegers;

public class ECDSASigner implements ECConstants, DSAExt {
    private final DSAKCalculator kCalculator;
    private ECKeyParameters key;
    private SecureRandom random;

    public ECDSASigner() {
        this.kCalculator = new RandomDSAKCalculator();
    }

    public ECDSASigner(DSAKCalculator dSAKCalculator) {
        this.kCalculator = dSAKCalculator;
    }

    protected BigInteger calculateE(BigInteger bigInteger, byte[] bArr) {
        int bitLength = bigInteger.bitLength();
        int length = bArr.length * 8;
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        return bitLength < length ? bigInteger2.shiftRight(length - bitLength) : bigInteger2;
    }

    protected ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }

    public BigInteger[] generateSignature(byte[] bArr) {
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        BigInteger calculateE = calculateE(n, bArr);
        BigInteger d = ((ECPrivateKeyParameters) this.key).getD();
        if (this.kCalculator.isDeterministic()) {
            this.kCalculator.init(n, d, bArr);
        } else {
            this.kCalculator.init(n, this.random);
        }
        ECMultiplier createBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger nextK = this.kCalculator.nextK();
            BigInteger mod = createBasePointMultiplier.multiply(parameters.getG(), nextK).normalize().getAffineXCoord().toBigInteger().mod(n);
            if (!mod.equals(ECConstants.ZERO)) {
                if (!BigIntegers.modOddInverse(n, nextK).multiply(calculateE.add(d.multiply(mod))).mod(n).equals(ECConstants.ZERO)) {
                    return new BigInteger[]{mod, BigIntegers.modOddInverse(n, nextK).multiply(calculateE.add(d.multiply(mod))).mod(n)};
                }
            }
        }
    }

    protected ECFieldElement getDenominator(int i, ECPoint eCPoint) {
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
                return eCPoint.getZCoord(0).square();
            }
            if (!(i == 6 || i == 7)) {
                return null;
            }
        }
        return eCPoint.getZCoord(0);
    }

    public BigInteger getOrder() {
        return this.key.getParameters().getN();
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        ECKeyParameters eCKeyParameters;
        SecureRandom random;
        if (!z) {
            eCKeyParameters = (ECPublicKeyParameters) cipherParameters;
        } else if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.key = (ECPrivateKeyParameters) parametersWithRandom.getParameters();
            random = parametersWithRandom.getRandom();
            z = z && !this.kCalculator.isDeterministic();
            this.random = initSecureRandom(z, random);
        } else {
            eCKeyParameters = (ECPrivateKeyParameters) cipherParameters;
        }
        this.key = eCKeyParameters;
        random = null;
        if (!z) {
        }
        this.random = initSecureRandom(z, random);
    }

    protected SecureRandom initSecureRandom(boolean z, SecureRandom secureRandom) {
        return z ? CryptoServicesRegistrar.getSecureRandom(secureRandom) : null;
    }

    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        BigInteger calculateE = calculateE(n, bArr);
        if (bigInteger.compareTo(ECConstants.ONE) >= 0) {
            if (bigInteger.compareTo(n) < 0) {
                if (bigInteger2.compareTo(ECConstants.ONE) >= 0) {
                    if (bigInteger2.compareTo(n) < 0) {
                        bigInteger2 = BigIntegers.modOddInverseVar(n, bigInteger2);
                        ECPoint sumOfTwoMultiplies = ECAlgorithms.sumOfTwoMultiplies(parameters.getG(), calculateE.multiply(bigInteger2).mod(n), ((ECPublicKeyParameters) this.key).getQ(), bigInteger.multiply(bigInteger2).mod(n));
                        if (sumOfTwoMultiplies.isInfinity()) {
                            return false;
                        }
                        ECCurve curve = sumOfTwoMultiplies.getCurve();
                        if (curve != null) {
                            BigInteger cofactor = curve.getCofactor();
                            if (cofactor != null && cofactor.compareTo(ECConstants.EIGHT) <= 0) {
                                ECFieldElement denominator = getDenominator(curve.getCoordinateSystem(), sumOfTwoMultiplies);
                                if (!(denominator == null || denominator.isZero())) {
                                    ECFieldElement xCoord = sumOfTwoMultiplies.getXCoord();
                                    while (curve.isValidFieldElement(bigInteger)) {
                                        if (curve.fromBigInteger(bigInteger).multiply(denominator).equals(xCoord)) {
                                            return true;
                                        }
                                        bigInteger = bigInteger.add(n);
                                    }
                                    return false;
                                }
                            }
                        }
                        return sumOfTwoMultiplies.normalize().getAffineXCoord().toBigInteger().mod(n).equals(bigInteger);
                    }
                }
            }
        }
        return false;
    }
}
