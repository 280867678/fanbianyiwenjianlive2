package org.bouncycastle.jcajce.provider.symmetric.util;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.MacSpi;
import org.bouncycastle.crypto.Mac;

public class BaseMac extends MacSpi implements PBE {
    private static final Class gcmSpecClass = ClassUtil.loadClass(BaseMac.class, "javax.crypto.spec.GCMParameterSpec");
    private int keySize = ErrorCode.STARTDOWNLOAD_1;
    private Mac macEngine;
    private int pbeHash = 1;
    private int scheme = 2;

    protected BaseMac(Mac mac) {
        this.macEngine = mac;
    }

    protected BaseMac(Mac mac, int i, int i2, int i3) {
        this.macEngine = mac;
        this.scheme = i;
        this.pbeHash = i2;
        this.keySize = i3;
    }

    private static Hashtable copyMap(Map map) {
        Hashtable hashtable = new Hashtable();
        for (Object next : map.keySet()) {
            hashtable.put(next, map.get(next));
        }
        return hashtable;
    }

    protected byte[] engineDoFinal() {
        byte[] bArr = new byte[engineGetMacLength()];
        this.macEngine.doFinal(bArr, 0);
        return bArr;
    }

    protected int engineGetMacLength() {
        return this.macEngine.getMacSize();
    }

    protected void engineInit(java.security.Key r9, java.security.spec.AlgorithmParameterSpec r10) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        if (r9 == 0) goto L_0x0201;
    L_0x0002:
        r0 = r9 instanceof org.bouncycastle.jcajce.PKCS12Key;
        if (r0 == 0) goto L_0x00d7;
    L_0x0006:
        r0 = r9;	 Catch:{ Exception -> 0x00cf }
        r0 = (javax.crypto.SecretKey) r0;	 Catch:{ Exception -> 0x00cf }
        r1 = r10;	 Catch:{ Exception -> 0x00c7 }
        r1 = (javax.crypto.spec.PBEParameterSpec) r1;	 Catch:{ Exception -> 0x00c7 }
        r2 = r0 instanceof javax.crypto.interfaces.PBEKey;
        if (r2 == 0) goto L_0x0022;
    L_0x0010:
        if (r1 != 0) goto L_0x0022;
    L_0x0012:
        r1 = new javax.crypto.spec.PBEParameterSpec;
        r2 = r0;
        r2 = (javax.crypto.interfaces.PBEKey) r2;
        r3 = r2.getSalt();
        r2 = r2.getIterationCount();
        r1.<init>(r3, r2);
    L_0x0022:
        r2 = 1;
        r3 = r8.macEngine;
        r3 = r3.getAlgorithmName();
        r4 = "GOST";
        r3 = r3.startsWith(r4);
        r4 = 2;
        r5 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        r6 = 160; // 0xa0 float:2.24E-43 double:7.9E-322;
        if (r3 == 0) goto L_0x0039;
    L_0x0036:
        r2 = 6;
        goto L_0x00c2;
    L_0x0039:
        r3 = r8.macEngine;
        r7 = r3 instanceof org.bouncycastle.crypto.macs.HMac;
        if (r7 == 0) goto L_0x00c0;
    L_0x003f:
        r3 = r3.getAlgorithmName();
        r7 = "SHA-1";
        r3 = r3.startsWith(r7);
        if (r3 != 0) goto L_0x00c0;
    L_0x004b:
        r2 = r8.macEngine;
        r2 = r2.getAlgorithmName();
        r3 = "SHA-224";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x005d;
    L_0x0059:
        r2 = 7;
        r5 = 224; // 0xe0 float:3.14E-43 double:1.107E-321;
        goto L_0x00c2;
    L_0x005d:
        r2 = r8.macEngine;
        r2 = r2.getAlgorithmName();
        r3 = "SHA-256";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x006d;
    L_0x006b:
        r2 = 4;
        goto L_0x00c2;
    L_0x006d:
        r2 = r8.macEngine;
        r2 = r2.getAlgorithmName();
        r3 = "SHA-384";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x0080;
    L_0x007b:
        r2 = 8;
        r5 = 384; // 0x180 float:5.38E-43 double:1.897E-321;
        goto L_0x00c2;
    L_0x0080:
        r2 = r8.macEngine;
        r2 = r2.getAlgorithmName();
        r3 = "SHA-512";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x0093;
    L_0x008e:
        r2 = 9;
        r5 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
        goto L_0x00c2;
    L_0x0093:
        r2 = r8.macEngine;
        r2 = r2.getAlgorithmName();
        r3 = "RIPEMD160";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x00a3;
    L_0x00a1:
        r2 = 2;
        goto L_0x00c0;
    L_0x00a3:
        r9 = new java.security.InvalidAlgorithmParameterException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r0 = "no PKCS12 mapping for HMAC: ";
        r10.append(r0);
        r0 = r8.macEngine;
        r0 = r0.getAlgorithmName();
        r10.append(r0);
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x00c0:
        r5 = 160; // 0xa0 float:2.24E-43 double:7.9E-322;
    L_0x00c2:
        r0 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEMacParameters(r0, r4, r2, r5, r1);
        goto L_0x0107;
    L_0x00c7:
        r9 = new java.security.InvalidAlgorithmParameterException;
        r10 = "PKCS12 requires a PBEParameterSpec";
        r9.<init>(r10);
        throw r9;
    L_0x00cf:
        r9 = new java.security.InvalidKeyException;
        r10 = "PKCS12 requires a SecretKey/PBEKey";
        r9.<init>(r10);
        throw r9;
    L_0x00d7:
        r0 = r9 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
        if (r0 == 0) goto L_0x00fa;
    L_0x00db:
        r0 = r9;
        r0 = (org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey) r0;
        r1 = r0.getParam();
        if (r1 == 0) goto L_0x00e9;
    L_0x00e4:
        r0 = r0.getParam();
        goto L_0x0107;
    L_0x00e9:
        r1 = r10 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r1 == 0) goto L_0x00f2;
    L_0x00ed:
        r0 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEMacParameters(r0, r10);
        goto L_0x0107;
    L_0x00f2:
        r9 = new java.security.InvalidAlgorithmParameterException;
        r10 = "PBE requires PBE parameters to be set.";
        r9.<init>(r10);
        throw r9;
    L_0x00fa:
        r0 = r10 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r0 != 0) goto L_0x01e2;
    L_0x00fe:
        r0 = new org.bouncycastle.crypto.params.KeyParameter;
        r1 = r9.getEncoded();
        r0.<init>(r1);
    L_0x0107:
        r1 = r0 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r1 == 0) goto L_0x0115;
    L_0x010b:
        r1 = r0;
        r1 = (org.bouncycastle.crypto.params.ParametersWithIV) r1;
        r1 = r1.getParameters();
        r1 = (org.bouncycastle.crypto.params.KeyParameter) r1;
        goto L_0x0118;
    L_0x0115:
        r1 = r0;
        r1 = (org.bouncycastle.crypto.params.KeyParameter) r1;
    L_0x0118:
        r2 = r10 instanceof org.bouncycastle.jcajce.spec.AEADParameterSpec;
        if (r2 == 0) goto L_0x0131;
    L_0x011c:
        r10 = (org.bouncycastle.jcajce.spec.AEADParameterSpec) r10;
        r0 = new org.bouncycastle.crypto.params.AEADParameters;
        r9 = r10.getMacSizeInBits();
        r2 = r10.getNonce();
        r10 = r10.getAssociatedData();
        r0.<init>(r1, r9, r2, r10);
        goto L_0x01a1;
    L_0x0131:
        r2 = r10 instanceof javax.crypto.spec.IvParameterSpec;
        if (r2 == 0) goto L_0x0141;
    L_0x0135:
        r0 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r10 = (javax.crypto.spec.IvParameterSpec) r10;
        r9 = r10.getIV();
        r0.<init>(r1, r9);
        goto L_0x01a1;
    L_0x0141:
        r2 = r10 instanceof javax.crypto.spec.RC2ParameterSpec;
        if (r2 == 0) goto L_0x015e;
    L_0x0145:
        r0 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r9 = new org.bouncycastle.crypto.params.RC2Parameters;
        r1 = r1.getKey();
        r10 = (javax.crypto.spec.RC2ParameterSpec) r10;
        r2 = r10.getEffectiveKeyBits();
        r9.<init>(r1, r2);
        r10 = r10.getIV();
        r0.<init>(r9, r10);
        goto L_0x01a1;
    L_0x015e:
        r2 = r10 instanceof org.bouncycastle.jcajce.spec.SkeinParameterSpec;
        if (r2 == 0) goto L_0x017e;
    L_0x0162:
        r9 = new org.bouncycastle.crypto.params.SkeinParameters$Builder;
        r10 = (org.bouncycastle.jcajce.spec.SkeinParameterSpec) r10;
        r10 = r10.getParameters();
        r10 = copyMap(r10);
        r9.<init>(r10);
        r10 = r1.getKey();
        r9 = r9.setKey(r10);
        r0 = r9.build();
        goto L_0x01a1;
    L_0x017e:
        if (r10 != 0) goto L_0x018a;
    L_0x0180:
        r0 = new org.bouncycastle.crypto.params.KeyParameter;
        r9 = r9.getEncoded();
        r0.<init>(r9);
        goto L_0x01a1;
    L_0x018a:
        r9 = gcmSpecClass;
        if (r9 == 0) goto L_0x019d;
    L_0x018e:
        r2 = r10.getClass();
        r9 = r9.isAssignableFrom(r2);
        if (r9 == 0) goto L_0x019d;
    L_0x0198:
        r0 = org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractAeadParameters(r1, r10);
        goto L_0x01a1;
    L_0x019d:
        r9 = r10 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r9 == 0) goto L_0x01c3;
    L_0x01a1:
        r9 = r8.macEngine;	 Catch:{ Exception -> 0x01a7 }
        r9.init(r0);	 Catch:{ Exception -> 0x01a7 }
        return;
    L_0x01a7:
        r9 = move-exception;
        r10 = new java.security.InvalidAlgorithmParameterException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "cannot initialize MAC: ";
        r0.append(r1);
        r9 = r9.getMessage();
        r0.append(r9);
        r9 = r0.toString();
        r10.<init>(r9);
        throw r10;
    L_0x01c3:
        r9 = new java.security.InvalidAlgorithmParameterException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "unknown parameter type: ";
        r0.append(r1);
        r10 = r10.getClass();
        r10 = r10.getName();
        r0.append(r10);
        r10 = r0.toString();
        r9.<init>(r10);
        throw r9;
    L_0x01e2:
        r9 = new java.security.InvalidAlgorithmParameterException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "inappropriate parameter type: ";
        r0.append(r1);
        r10 = r10.getClass();
        r10 = r10.getName();
        r0.append(r10);
        r10 = r0.toString();
        r9.<init>(r10);
        throw r9;
    L_0x0201:
        r9 = new java.security.InvalidKeyException;
        r10 = "key is null";
        r9.<init>(r10);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseMac.engineInit(java.security.Key, java.security.spec.AlgorithmParameterSpec):void");
    }

    protected void engineReset() {
        this.macEngine.reset();
    }

    protected void engineUpdate(byte b) {
        this.macEngine.update(b);
    }

    protected void engineUpdate(byte[] bArr, int i, int i2) {
        this.macEngine.update(bArr, i, i2);
    }
}
