package org.bouncycastle.pqc.crypto.lms;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
class HSS {

    /* loaded from: classes4.dex */
    static class PlaceholderLMSPrivateKey extends LMSPrivateKeyParameters {
        public PlaceholderLMSPrivateKey(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i, byte[] bArr, int i2, byte[] bArr2) {
            super(lMSigParameters, lMOtsParameters, i, bArr, i2, bArr2);
        }

        @Override // org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters
        LMOtsPrivateKey getNextOtsPrivateKey() {
            throw new RuntimeException("placeholder only");
        }

        @Override // org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters
        public LMSPublicKeyParameters getPublicKey() {
            throw new RuntimeException("placeholder only");
        }
    }

    HSS() {
    }

    public static HSSPrivateKeyParameters generateHSSKeyPair(HSSKeyGenerationParameters hSSKeyGenerationParameters) {
        int i;
        LMSPrivateKeyParameters[] lMSPrivateKeyParametersArr = new LMSPrivateKeyParameters[hSSKeyGenerationParameters.getDepth()];
        LMSSignature[] lMSSignatureArr = new LMSSignature[hSSKeyGenerationParameters.getDepth() - 1];
        byte[] bArr = new byte[32];
        hSSKeyGenerationParameters.getRandom().nextBytes(bArr);
        byte[] bArr2 = new byte[16];
        hSSKeyGenerationParameters.getRandom().nextBytes(bArr2);
        byte[] bArr3 = new byte[0];
        long j = 1;
        int i2 = 0;
        while (i2 < lMSPrivateKeyParametersArr.length) {
            if (i2 == 0) {
                lMSPrivateKeyParametersArr[i2] = new LMSPrivateKeyParameters(hSSKeyGenerationParameters.getLmsParameters()[i2].getLMSigParam(), hSSKeyGenerationParameters.getLmsParameters()[i2].getLMOTSParam(), 0, bArr2, 1 << hSSKeyGenerationParameters.getLmsParameters()[i2].getLMSigParam().getH(), bArr);
                i = i2;
                bArr3 = bArr3;
            } else {
                i = i2;
                bArr3 = bArr3;
                lMSPrivateKeyParametersArr[i] = new PlaceholderLMSPrivateKey(hSSKeyGenerationParameters.getLmsParameters()[i2].getLMSigParam(), hSSKeyGenerationParameters.getLmsParameters()[i2].getLMOTSParam(), -1, bArr3, 1 << hSSKeyGenerationParameters.getLmsParameters()[i2].getLMSigParam().getH(), bArr3);
            }
            j *= 1 << hSSKeyGenerationParameters.getLmsParameters()[i].getLMSigParam().getH();
            i2 = i + 1;
        }
        if (j == 0) {
            j = Long.MAX_VALUE;
        }
        return new HSSPrivateKeyParameters(hSSKeyGenerationParameters.getDepth(), Arrays.asList(lMSPrivateKeyParametersArr), Arrays.asList(lMSSignatureArr), 0L, j);
    }

    public static HSSSignature generateSignature(int i, LMSContext lMSContext) {
        return new HSSSignature(i - 1, lMSContext.getSignedPubKeys(), LMS.generateSign(lMSContext));
    }

    public static HSSSignature generateSignature(HSSPrivateKeyParameters hSSPrivateKeyParameters, byte[] bArr) {
        LMSPrivateKeyParameters lMSPrivateKeyParameters;
        LMSSignedPubKey[] lMSSignedPubKeyArr;
        int l = hSSPrivateKeyParameters.getL();
        synchronized (hSSPrivateKeyParameters) {
            rangeTestKeys(hSSPrivateKeyParameters);
            List<LMSPrivateKeyParameters> keys = hSSPrivateKeyParameters.getKeys();
            List<LMSSignature> sig = hSSPrivateKeyParameters.getSig();
            int i = l - 1;
            lMSPrivateKeyParameters = hSSPrivateKeyParameters.getKeys().get(i);
            lMSSignedPubKeyArr = new LMSSignedPubKey[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                lMSSignedPubKeyArr[i2] = new LMSSignedPubKey(sig.get(i2), keys.get(i3).getPublicKey());
                i2 = i3;
            }
            hSSPrivateKeyParameters.incIndex();
        }
        LMSContext withSignedPublicKeys = lMSPrivateKeyParameters.generateLMSContext().withSignedPublicKeys(lMSSignedPubKeyArr);
        withSignedPublicKeys.update(bArr, 0, bArr.length);
        return generateSignature(l, withSignedPublicKeys);
    }

    public static void incrementIndex(HSSPrivateKeyParameters hSSPrivateKeyParameters) {
        synchronized (hSSPrivateKeyParameters) {
            rangeTestKeys(hSSPrivateKeyParameters);
            hSSPrivateKeyParameters.incIndex();
            hSSPrivateKeyParameters.getKeys().get(hSSPrivateKeyParameters.getL() - 1).incIndex();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        if (r2 >= r0) goto L_0x008f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
        r7.replaceConsumedKey(r2);
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void rangeTestKeys(org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters r7) {
        /*
            monitor-enter(r7)
            long r0 = r7.getIndex()     // Catch: all -> 0x0091
            long r2 = r7.getIndexLimit()     // Catch: all -> 0x0091
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0034
            org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException r0 = new org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException     // Catch: all -> 0x0091
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x0091
            r1.<init>()     // Catch: all -> 0x0091
            java.lang.String r2 = "hss private key"
            r1.append(r2)     // Catch: all -> 0x0091
            boolean r2 = r7.isShard()     // Catch: all -> 0x0091
            if (r2 == 0) goto L_0x0022
            java.lang.String r2 = " shard"
            goto L_0x0024
        L_0x0022:
            java.lang.String r2 = ""
        L_0x0024:
            r1.append(r2)     // Catch: all -> 0x0091
            java.lang.String r2 = " is exhausted"
            r1.append(r2)     // Catch: all -> 0x0091
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x0091
            r0.<init>(r1)     // Catch: all -> 0x0091
            throw r0     // Catch: all -> 0x0091
        L_0x0034:
            int r0 = r7.getL()     // Catch: all -> 0x0091
            java.util.List r1 = r7.getKeys()     // Catch: all -> 0x0091
            r2 = r0
        L_0x003d:
            int r3 = r2 + (-1)
            java.lang.Object r4 = r1.get(r3)     // Catch: all -> 0x0091
            org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters r4 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r4     // Catch: all -> 0x0091
            int r4 = r4.getIndex()     // Catch: all -> 0x0091
            java.lang.Object r5 = r1.get(r3)     // Catch: all -> 0x0091
            org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters r5 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r5     // Catch: all -> 0x0091
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r5 = r5.getSigParameters()     // Catch: all -> 0x0091
            int r5 = r5.getH()     // Catch: all -> 0x0091
            r6 = 1
            int r5 = r6 << r5
            if (r4 != r5) goto L_0x0087
            if (r3 != 0) goto L_0x0085
            org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException r0 = new org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException     // Catch: all -> 0x0091
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x0091
            r1.<init>()     // Catch: all -> 0x0091
            java.lang.String r2 = "hss private key"
            r1.append(r2)     // Catch: all -> 0x0091
            boolean r2 = r7.isShard()     // Catch: all -> 0x0091
            if (r2 == 0) goto L_0x0073
            java.lang.String r2 = " shard"
            goto L_0x0075
        L_0x0073:
            java.lang.String r2 = ""
        L_0x0075:
            r1.append(r2)     // Catch: all -> 0x0091
            java.lang.String r2 = " is exhausted the maximum limit for this HSS private key"
            r1.append(r2)     // Catch: all -> 0x0091
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x0091
            r0.<init>(r1)     // Catch: all -> 0x0091
            throw r0     // Catch: all -> 0x0091
        L_0x0085:
            r2 = r3
            goto L_0x003d
        L_0x0087:
            if (r2 >= r0) goto L_0x008f
            r7.replaceConsumedKey(r2)     // Catch: all -> 0x0091
            int r2 = r2 + 1
            goto L_0x0087
        L_0x008f:
            monitor-exit(r7)     // Catch: all -> 0x0091
            return
        L_0x0091:
            r0 = move-exception
            monitor-exit(r7)     // Catch: all -> 0x0091
            goto L_0x0095
        L_0x0094:
            throw r0
        L_0x0095:
            goto L_0x0094
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.HSS.rangeTestKeys(org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters):void");
    }

    public static boolean verifySignature(HSSPublicKeyParameters hSSPublicKeyParameters, HSSSignature hSSSignature, byte[] bArr) {
        int i = hSSSignature.getlMinus1();
        int i2 = i + 1;
        if (i2 != hSSPublicKeyParameters.getL()) {
            return false;
        }
        LMSSignature[] lMSSignatureArr = new LMSSignature[i2];
        LMSPublicKeyParameters[] lMSPublicKeyParametersArr = new LMSPublicKeyParameters[i];
        for (int i3 = 0; i3 < i; i3++) {
            lMSSignatureArr[i3] = hSSSignature.getSignedPubKey()[i3].getSignature();
            lMSPublicKeyParametersArr[i3] = hSSSignature.getSignedPubKey()[i3].getPublicKey();
        }
        lMSSignatureArr[i] = hSSSignature.getSignature();
        LMSPublicKeyParameters lMSPublicKey = hSSPublicKeyParameters.getLMSPublicKey();
        for (int i4 = 0; i4 < i; i4++) {
            if (!LMS.verifySignature(lMSPublicKey, lMSSignatureArr[i4], lMSPublicKeyParametersArr[i4].toByteArray())) {
                return false;
            }
            try {
                lMSPublicKey = lMSPublicKeyParametersArr[i4];
            } catch (Exception e) {
                throw new IllegalStateException(e.getMessage(), e);
            }
        }
        return LMS.verifySignature(lMSPublicKey, lMSSignatureArr[i], bArr);
    }
}
