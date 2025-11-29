package org.bouncycastle.jcajce.provider.symmetric.util;

import java.lang.reflect.Constructor;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.AEADCipher;

class BaseBlockCipher$AEADGenericBlockCipher implements BaseBlockCipher$GenericBlockCipher {
    private static final Constructor aeadBadTagConstructor;
    private AEADCipher cipher;

    static {
        Class loadClass = ClassUtil.loadClass(BaseBlockCipher.class, "javax.crypto.AEADBadTagException");
        aeadBadTagConstructor = loadClass != null ? findExceptionConstructor(loadClass) : null;
    }

    BaseBlockCipher$AEADGenericBlockCipher(AEADCipher aEADCipher) {
        this.cipher = aEADCipher;
    }

    private static java.lang.reflect.Constructor findExceptionConstructor(java.lang.Class r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 1;
        r0 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x000d }
        r1 = 0;	 Catch:{ Exception -> 0x000d }
        r2 = java.lang.String.class;	 Catch:{ Exception -> 0x000d }
        r0[r1] = r2;	 Catch:{ Exception -> 0x000d }
        r3 = r3.getConstructor(r0);	 Catch:{ Exception -> 0x000d }
        return r3;
    L_0x000d:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher.findExceptionConstructor(java.lang.Class):java.lang.reflect.Constructor");
    }

    public int doFinal(byte[] r5, int r6) throws java.lang.IllegalStateException, javax.crypto.BadPaddingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.cipher;	 Catch:{ InvalidCipherTextException -> 0x0007 }
        r5 = r0.doFinal(r5, r6);	 Catch:{ InvalidCipherTextException -> 0x0007 }
        return r5;
    L_0x0007:
        r5 = move-exception;
        r6 = aeadBadTagConstructor;
        if (r6 == 0) goto L_0x0022;
    L_0x000c:
        r0 = 0;
        r1 = 1;
        r1 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x001e }
        r2 = 0;	 Catch:{ Exception -> 0x001e }
        r3 = r5.getMessage();	 Catch:{ Exception -> 0x001e }
        r1[r2] = r3;	 Catch:{ Exception -> 0x001e }
        r6 = r6.newInstance(r1);	 Catch:{ Exception -> 0x001e }
        r6 = (javax.crypto.BadPaddingException) r6;	 Catch:{ Exception -> 0x001e }
        goto L_0x001f;
    L_0x001e:
        r6 = r0;
    L_0x001f:
        if (r6 == 0) goto L_0x0022;
    L_0x0021:
        throw r6;
    L_0x0022:
        r6 = new javax.crypto.BadPaddingException;
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher.doFinal(byte[], int):int");
    }

    public String getAlgorithmName() {
        AEADCipher aEADCipher = this.cipher;
        return aEADCipher instanceof AEADBlockCipher ? ((AEADBlockCipher) aEADCipher).getUnderlyingCipher().getAlgorithmName() : aEADCipher.getAlgorithmName();
    }

    public int getOutputSize(int i) {
        return this.cipher.getOutputSize(i);
    }

    public BlockCipher getUnderlyingCipher() {
        AEADCipher aEADCipher = this.cipher;
        return aEADCipher instanceof AEADBlockCipher ? ((AEADBlockCipher) aEADCipher).getUnderlyingCipher() : null;
    }

    public int getUpdateOutputSize(int i) {
        return this.cipher.getUpdateOutputSize(i);
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.cipher.init(z, cipherParameters);
    }

    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException {
        return this.cipher.processByte(b, bArr, i);
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        return this.cipher.processBytes(bArr, i, i2, bArr2, i3);
    }

    public void updateAAD(byte[] bArr, int i, int i2) {
        this.cipher.processAADBytes(bArr, i, i2);
    }

    public boolean wrapOnNoPadding() {
        return false;
    }
}
