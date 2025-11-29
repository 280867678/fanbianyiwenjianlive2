package org.bouncycastle.crypto.examples;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;

public class DESExample {
    private PaddedBufferedBlockCipher cipher = null;
    private boolean encrypt = true;
    private BufferedInputStream in = null;
    private byte[] key = null;
    private BufferedOutputStream out = null;

    public DESExample(java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "]";
        r6.<init>();
        r1 = 1;
        r6.encrypt = r1;
        r2 = 0;
        r6.cipher = r2;
        r6.in = r2;
        r6.out = r2;
        r6.key = r2;
        r6.encrypt = r10;
        r3 = new java.io.BufferedInputStream;	 Catch:{ FileNotFoundException -> 0x0020 }
        r4 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x0020 }
        r4.<init>(r7);	 Catch:{ FileNotFoundException -> 0x0020 }
        r3.<init>(r4);	 Catch:{ FileNotFoundException -> 0x0020 }
        r6.in = r3;	 Catch:{ FileNotFoundException -> 0x0020 }
        goto L_0x003c;
    L_0x0020:
        r3 = java.lang.System.err;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Input file not found [";
        r4.append(r5);
        r4.append(r7);
        r4.append(r0);
        r7 = r4.toString();
        r3.println(r7);
        java.lang.System.exit(r1);
    L_0x003c:
        r7 = new java.io.BufferedOutputStream;	 Catch:{ IOException -> 0x0049 }
        r3 = new java.io.FileOutputStream;	 Catch:{ IOException -> 0x0049 }
        r3.<init>(r8);	 Catch:{ IOException -> 0x0049 }
        r7.<init>(r3);	 Catch:{ IOException -> 0x0049 }
        r6.out = r7;	 Catch:{ IOException -> 0x0049 }
        goto L_0x0065;
    L_0x0049:
        r7 = java.lang.System.err;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Output file not created [";
        r3.append(r4);
        r3.append(r8);
        r3.append(r0);
        r8 = r3.toString();
        r7.println(r8);
        java.lang.System.exit(r1);
    L_0x0065:
        r7 = 0;
        if (r10 == 0) goto L_0x00bc;
    L_0x0068:
        r8 = new java.security.SecureRandom;	 Catch:{ Exception -> 0x0077 }
        r8.<init>();	 Catch:{ Exception -> 0x0077 }
        r10 = "www.bouncycastle.org";	 Catch:{ Exception -> 0x0078 }
        r10 = r10.getBytes();	 Catch:{ Exception -> 0x0078 }
        r8.setSeed(r10);	 Catch:{ Exception -> 0x0078 }
        goto L_0x0082;
    L_0x0077:
        r8 = r2;
    L_0x0078:
        r10 = java.lang.System.err;	 Catch:{ IOException -> 0x00b2 }
        r2 = "Hmmm, no SHA1PRNG, you need the Sun implementation";	 Catch:{ IOException -> 0x00b2 }
        r10.println(r2);	 Catch:{ IOException -> 0x00b2 }
        java.lang.System.exit(r1);	 Catch:{ IOException -> 0x00b2 }
    L_0x0082:
        r10 = new org.bouncycastle.crypto.KeyGenerationParameters;	 Catch:{ IOException -> 0x00b2 }
        r2 = 192; // 0xc0 float:2.69E-43 double:9.5E-322;	 Catch:{ IOException -> 0x00b2 }
        r10.<init>(r8, r2);	 Catch:{ IOException -> 0x00b2 }
        r8 = new org.bouncycastle.crypto.generators.DESedeKeyGenerator;	 Catch:{ IOException -> 0x00b2 }
        r8.<init>();	 Catch:{ IOException -> 0x00b2 }
        r8.init(r10);	 Catch:{ IOException -> 0x00b2 }
        r8 = r8.generateKey();	 Catch:{ IOException -> 0x00b2 }
        r6.key = r8;	 Catch:{ IOException -> 0x00b2 }
        r8 = new java.io.BufferedOutputStream;	 Catch:{ IOException -> 0x00b2 }
        r10 = new java.io.FileOutputStream;	 Catch:{ IOException -> 0x00b2 }
        r10.<init>(r9);	 Catch:{ IOException -> 0x00b2 }
        r8.<init>(r10);	 Catch:{ IOException -> 0x00b2 }
        r10 = r6.key;	 Catch:{ IOException -> 0x00b2 }
        r10 = org.bouncycastle.util.encoders.Hex.encode(r10);	 Catch:{ IOException -> 0x00b2 }
        r2 = r10.length;	 Catch:{ IOException -> 0x00b2 }
        r8.write(r10, r7, r2);	 Catch:{ IOException -> 0x00b2 }
        r8.flush();	 Catch:{ IOException -> 0x00b2 }
        r8.close();	 Catch:{ IOException -> 0x00b2 }
        goto L_0x00f2;
    L_0x00b2:
        r7 = java.lang.System.err;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r10 = "Could not decryption create key file [";
        goto L_0x00df;
    L_0x00bc:
        r8 = new java.io.BufferedInputStream;	 Catch:{ IOException -> 0x00d6 }
        r10 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x00d6 }
        r10.<init>(r9);	 Catch:{ IOException -> 0x00d6 }
        r8.<init>(r10);	 Catch:{ IOException -> 0x00d6 }
        r10 = r8.available();	 Catch:{ IOException -> 0x00d6 }
        r2 = new byte[r10];	 Catch:{ IOException -> 0x00d6 }
        r8.read(r2, r7, r10);	 Catch:{ IOException -> 0x00d6 }
        r7 = org.bouncycastle.util.encoders.Hex.decode(r2);	 Catch:{ IOException -> 0x00d6 }
        r6.key = r7;	 Catch:{ IOException -> 0x00d6 }
        goto L_0x00f2;
    L_0x00d6:
        r7 = java.lang.System.err;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r10 = "Decryption key file not found, or not valid [";
    L_0x00df:
        r8.append(r10);
        r8.append(r9);
        r8.append(r0);
        r8 = r8.toString();
        r7.println(r8);
        java.lang.System.exit(r1);
    L_0x00f2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.examples.DESExample.<init>(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public static void main(String[] strArr) {
        String str;
        if (strArr.length < 2) {
            DESExample dESExample = new DESExample();
            PrintStream printStream = System.err;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Usage: java ");
            stringBuilder.append(DESExample.class.getName());
            stringBuilder.append(" infile outfile [keyfile]");
            printStream.println(stringBuilder.toString());
            System.exit(1);
        }
        boolean z = false;
        String str2 = strArr[0];
        String str3 = strArr[1];
        if (strArr.length > 2) {
            str = strArr[2];
        } else {
            str = "deskey.dat";
            z = true;
        }
        new DESExample(str2, str3, str, z).process();
    }

    private void performDecrypt(byte[] r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.cipher;
        r1 = new org.bouncycastle.crypto.params.KeyParameter;
        r1.<init>(r10);
        r10 = 0;
        r0.init(r10, r1);
        r0 = new java.io.BufferedReader;
        r1 = new java.io.InputStreamReader;
        r2 = r9.in;
        r1.<init>(r2);
        r0.<init>(r1);
        r1 = 0;
    L_0x0018:
        r2 = r0.readLine();	 Catch:{ IOException -> 0x004b }
        if (r2 == 0) goto L_0x003d;	 Catch:{ IOException -> 0x004b }
    L_0x001e:
        r4 = org.bouncycastle.util.encoders.Hex.decode(r2);	 Catch:{ IOException -> 0x004b }
        r1 = r9.cipher;	 Catch:{ IOException -> 0x004b }
        r2 = r4.length;	 Catch:{ IOException -> 0x004b }
        r1 = r1.getOutputSize(r2);	 Catch:{ IOException -> 0x004b }
        r1 = new byte[r1];	 Catch:{ IOException -> 0x004b }
        r3 = r9.cipher;	 Catch:{ IOException -> 0x004b }
        r5 = 0;	 Catch:{ IOException -> 0x004b }
        r6 = r4.length;	 Catch:{ IOException -> 0x004b }
        r8 = 0;	 Catch:{ IOException -> 0x004b }
        r7 = r1;	 Catch:{ IOException -> 0x004b }
        r2 = r3.processBytes(r4, r5, r6, r7, r8);	 Catch:{ IOException -> 0x004b }
        if (r2 <= 0) goto L_0x0018;	 Catch:{ IOException -> 0x004b }
    L_0x0037:
        r3 = r9.out;	 Catch:{ IOException -> 0x004b }
        r3.write(r1, r10, r2);	 Catch:{ IOException -> 0x004b }
        goto L_0x0018;
    L_0x003d:
        r0 = r9.cipher;	 Catch:{ CryptoException -> 0x004f }
        r0 = r0.doFinal(r1, r10);	 Catch:{ CryptoException -> 0x004f }
        if (r0 <= 0) goto L_0x004f;	 Catch:{ CryptoException -> 0x004f }
    L_0x0045:
        r2 = r9.out;	 Catch:{ CryptoException -> 0x004f }
        r2.write(r1, r10, r0);	 Catch:{ CryptoException -> 0x004f }
        goto L_0x004f;
    L_0x004b:
        r10 = move-exception;
        r10.printStackTrace();
    L_0x004f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.examples.DESExample.performDecrypt(byte[]):void");
    }

    private void performEncrypt(byte[] r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r10.cipher;
        r1 = new org.bouncycastle.crypto.params.KeyParameter;
        r1.<init>(r11);
        r11 = 1;
        r0.init(r11, r1);
        r11 = r10.cipher;
        r0 = 47;
        r11 = r11.getOutputSize(r0);
        r7 = new byte[r0];
        r11 = new byte[r11];
    L_0x0017:
        r1 = r10.in;	 Catch:{ IOException -> 0x0056 }
        r8 = 0;	 Catch:{ IOException -> 0x0056 }
        r4 = r1.read(r7, r8, r0);	 Catch:{ IOException -> 0x0056 }
        r9 = 10;	 Catch:{ IOException -> 0x0056 }
        if (r4 <= 0) goto L_0x003e;	 Catch:{ IOException -> 0x0056 }
    L_0x0022:
        r1 = r10.cipher;	 Catch:{ IOException -> 0x0056 }
        r3 = 0;	 Catch:{ IOException -> 0x0056 }
        r6 = 0;	 Catch:{ IOException -> 0x0056 }
        r2 = r7;	 Catch:{ IOException -> 0x0056 }
        r5 = r11;	 Catch:{ IOException -> 0x0056 }
        r1 = r1.processBytes(r2, r3, r4, r5, r6);	 Catch:{ IOException -> 0x0056 }
        if (r1 <= 0) goto L_0x0017;	 Catch:{ IOException -> 0x0056 }
    L_0x002e:
        r1 = org.bouncycastle.util.encoders.Hex.encode(r11, r8, r1);	 Catch:{ IOException -> 0x0056 }
        r2 = r10.out;	 Catch:{ IOException -> 0x0056 }
        r3 = r1.length;	 Catch:{ IOException -> 0x0056 }
        r2.write(r1, r8, r3);	 Catch:{ IOException -> 0x0056 }
        r1 = r10.out;	 Catch:{ IOException -> 0x0056 }
        r1.write(r9);	 Catch:{ IOException -> 0x0056 }
        goto L_0x0017;
    L_0x003e:
        r0 = r10.cipher;	 Catch:{ CryptoException -> 0x005a }
        r0 = r0.doFinal(r11, r8);	 Catch:{ CryptoException -> 0x005a }
        if (r0 <= 0) goto L_0x005a;	 Catch:{ CryptoException -> 0x005a }
    L_0x0046:
        r11 = org.bouncycastle.util.encoders.Hex.encode(r11, r8, r0);	 Catch:{ CryptoException -> 0x005a }
        r0 = r10.out;	 Catch:{ CryptoException -> 0x005a }
        r1 = r11.length;	 Catch:{ CryptoException -> 0x005a }
        r0.write(r11, r8, r1);	 Catch:{ CryptoException -> 0x005a }
        r11 = r10.out;	 Catch:{ CryptoException -> 0x005a }
        r11.write(r9);	 Catch:{ CryptoException -> 0x005a }
        goto L_0x005a;
    L_0x0056:
        r11 = move-exception;
        r11.printStackTrace();
    L_0x005a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.examples.DESExample.performEncrypt(byte[]):void");
    }

    private void process() {
        this.cipher = new PaddedBufferedBlockCipher(new CBCBlockCipher(new DESedeEngine()));
        if (this.encrypt) {
            performEncrypt(this.key);
        } else {
            performDecrypt(this.key);
        }
        try {
            this.in.close();
            this.out.flush();
            this.out.close();
        } catch (IOException e) {
            PrintStream printStream = System.err;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exception closing resources: ");
            stringBuilder.append(e.getMessage());
            printStream.println(stringBuilder.toString());
        }
    }
}
