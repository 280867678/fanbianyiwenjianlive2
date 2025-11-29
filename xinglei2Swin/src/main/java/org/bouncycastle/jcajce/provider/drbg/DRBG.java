package org.bouncycastle.jcajce.provider.drbg;

import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.crypto.prng.EntropySourceProvider;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;

public class DRBG {
    private static final String PREFIX = "org.bouncycastle.jcajce.provider.drbg.DRBG";
    private static final String[][] initialEntropySourceNames = new String[][]{new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    private static class CoreSecureRandom extends SecureRandom {
        CoreSecureRandom(Object[] objArr) {
            super((SecureRandomSpi) objArr[1], (Provider) objArr[0]);
        }
    }

    public static class Default extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.createBaseRandom(true);

        protected byte[] engineGenerateSeed(int i) {
            return random.generateSeed(i);
        }

        protected void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        protected void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class HybridRandomProvider extends Provider {
        protected HybridRandomProvider() {
            super("BCHEP", 1.0d, "Bouncy Castle Hybrid Entropy Provider");
        }
    }

    private static class HybridSecureRandom extends SecureRandom {
        private final SecureRandom baseRandom = DRBG.createInitialEntropySource();
        private final SP800SecureRandom drbg = new SP800SecureRandomBuilder(new EntropySourceProvider() {
            public EntropySource get(int i) {
                return new SignallingEntropySource(i);
            }
        }).setPersonalizationString(Strings.toByteArray("Bouncy Castle Hybrid Entropy Source")).buildHMAC(new HMac(new SHA512Digest()), this.baseRandom.generateSeed(32), false);
        private final AtomicInteger samples = new AtomicInteger(0);
        private final AtomicBoolean seedAvailable = new AtomicBoolean(false);

        private class SignallingEntropySource implements EntropySource {
            private final int byteLength;
            private final AtomicReference entropy = new AtomicReference();
            private final AtomicBoolean scheduled = new AtomicBoolean(false);

            private class EntropyGatherer implements Runnable {
                private final int numBytes;

                EntropyGatherer(int i) {
                    this.numBytes = i;
                }

                private void sleep(long r1) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r0 = this;
                    java.lang.Thread.sleep(r1);	 Catch:{ InterruptedException -> 0x0004 }
                    goto L_0x000b;
                L_0x0004:
                    r1 = java.lang.Thread.currentThread();
                    r1.interrupt();
                L_0x000b:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.EntropyGatherer.sleep(long):void");
                }

                public void run() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r8 = this;
                    r0 = "org.bouncycastle.drbg.gather_pause_secs";
                    r0 = org.bouncycastle.util.Properties.getPropertyValue(r0);
                    r1 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
                    if (r0 == 0) goto L_0x0012;
                L_0x000a:
                    r0 = java.lang.Long.parseLong(r0);	 Catch:{ Exception -> 0x0012 }
                    r2 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
                    r1 = r0 * r2;
                L_0x0012:
                    r0 = r8.numBytes;
                    r0 = new byte[r0];
                    r3 = 0;
                    r4 = 0;
                L_0x0018:
                    r5 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r5 = r5.byteLength;
                    r6 = 8;
                    r5 = r5 / r6;
                    if (r4 >= r5) goto L_0x003b;
                L_0x0023:
                    r8.sleep(r1);
                    r5 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r5 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.this;
                    r5 = r5.baseRandom;
                    r5 = r5.generateSeed(r6);
                    r6 = r4 * 8;
                    r7 = r5.length;
                    java.lang.System.arraycopy(r5, r3, r0, r6, r7);
                    r4 = r4 + 1;
                    goto L_0x0018;
                L_0x003b:
                    r4 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r4 = r4.byteLength;
                    r5 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r5 = r5.byteLength;
                    r5 = r5 / r6;
                    r5 = r5 * 8;
                    r4 = r4 - r5;
                    if (r4 == 0) goto L_0x0063;
                L_0x004d:
                    r8.sleep(r1);
                    r1 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r1 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.this;
                    r1 = r1.baseRandom;
                    r1 = r1.generateSeed(r4);
                    r2 = r0.length;
                    r4 = r1.length;
                    r2 = r2 - r4;
                    r4 = r1.length;
                    java.lang.System.arraycopy(r1, r3, r0, r2, r4);
                L_0x0063:
                    r1 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r1 = r1.entropy;
                    r1.set(r0);
                    r0 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.this;
                    r0 = org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.this;
                    r0 = r0.seedAvailable;
                    r1 = 1;
                    r0.set(r1);
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.HybridSecureRandom.SignallingEntropySource.EntropyGatherer.run():void");
                }
            }

            SignallingEntropySource(int i) {
                this.byteLength = (i + 7) / 8;
            }

            public int entropySize() {
                return this.byteLength * 8;
            }

            public byte[] getEntropy() {
                byte[] bArr = (byte[]) this.entropy.getAndSet(null);
                if (bArr != null) {
                    if (bArr.length == this.byteLength) {
                        this.scheduled.set(false);
                        if (!this.scheduled.getAndSet(true)) {
                            Thread thread = new Thread(new EntropyGatherer(this.byteLength));
                            thread.setDaemon(true);
                            thread.start();
                        }
                        return bArr;
                    }
                }
                bArr = HybridSecureRandom.this.baseRandom.generateSeed(this.byteLength);
                if (this.scheduled.getAndSet(true)) {
                    Thread thread2 = new Thread(new EntropyGatherer(this.byteLength));
                    thread2.setDaemon(true);
                    thread2.start();
                }
                return bArr;
            }

            public boolean isPredictionResistant() {
                return true;
            }
        }

        HybridSecureRandom() {
            super(null, new HybridRandomProvider());
        }

        public byte[] generateSeed(int i) {
            byte[] bArr = new byte[i];
            if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed(null);
            }
            this.drbg.nextBytes(bArr);
            return bArr;
        }

        public void setSeed(long j) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(j);
            }
        }

        public void setSeed(byte[] bArr) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(bArr);
            }
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.createBaseRandom(false);

        protected byte[] engineGenerateSeed(int i) {
            return random.generateSeed(i);
        }

        protected void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        protected void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class URLSeededSecureRandom extends SecureRandom {
        private final InputStream seedStream;

        URLSeededSecureRandom(final URL url) {
            super(null, new HybridRandomProvider());
            this.seedStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() {
                public java.io.InputStream run() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r2 = this;
                    r0 = r3;	 Catch:{ IOException -> 0x0007 }
                    r0 = r0.openStream();	 Catch:{ IOException -> 0x0007 }
                    return r0;
                L_0x0007:
                    r0 = new java.lang.IllegalStateException;
                    r1 = "unable to open random source";
                    r0.<init>(r1);
                    throw r0;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededSecureRandom.1.run():java.io.InputStream");
                }
            });
        }

        private int privilegedRead(final byte[] bArr, final int i, final int i2) {
            return ((Integer) AccessController.doPrivileged(new PrivilegedAction<Integer>() {
                public java.lang.Integer run() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r4 = this;
                    r0 = org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededSecureRandom.this;	 Catch:{ IOException -> 0x0015 }
                    r0 = r0.seedStream;	 Catch:{ IOException -> 0x0015 }
                    r1 = r2;	 Catch:{ IOException -> 0x0015 }
                    r2 = r3;	 Catch:{ IOException -> 0x0015 }
                    r3 = r4;	 Catch:{ IOException -> 0x0015 }
                    r0 = r0.read(r1, r2, r3);	 Catch:{ IOException -> 0x0015 }
                    r0 = java.lang.Integer.valueOf(r0);	 Catch:{ IOException -> 0x0015 }
                    return r0;
                L_0x0015:
                    r0 = new java.lang.InternalError;
                    r1 = "unable to read random source";
                    r0.<init>(r1);
                    throw r0;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededSecureRandom.2.run():java.lang.Integer");
                }
            })).intValue();
        }

        public byte[] generateSeed(int i) {
            byte[] bArr;
            synchronized (this) {
                bArr = new byte[i];
                int i2 = 0;
                while (i2 != bArr.length) {
                    int privilegedRead = privilegedRead(bArr, i2, bArr.length - i2);
                    if (privilegedRead <= -1) {
                        break;
                    }
                    i2 += privilegedRead;
                }
                if (i2 == bArr.length) {
                } else {
                    throw new InternalError("unable to fully read random source");
                }
            }
            return bArr;
        }

        public void setSeed(long j) {
        }

        public void setSeed(byte[] bArr) {
        }
    }

    private static SecureRandom createBaseRandom(boolean z) {
        if (Properties.getPropertyValue("org.bouncycastle.drbg.entropysource") != null) {
            EntropySourceProvider createEntropySource = createEntropySource();
            EntropySource entropySource = createEntropySource.get(128);
            byte[] entropy = entropySource.getEntropy();
            return new SP800SecureRandomBuilder(createEntropySource).setPersonalizationString(z ? generateDefaultPersonalizationString(entropy) : generateNonceIVPersonalizationString(entropy)).buildHash(new SHA512Digest(), Arrays.concatenate(entropySource.getEntropy(), entropySource.getEntropy()), z);
        }
        SecureRandom hybridSecureRandom = new HybridSecureRandom();
        byte[] generateSeed = hybridSecureRandom.generateSeed(16);
        return new SP800SecureRandomBuilder(hybridSecureRandom, true).setPersonalizationString(z ? generateDefaultPersonalizationString(generateSeed) : generateNonceIVPersonalizationString(generateSeed)).buildHash(new SHA512Digest(), hybridSecureRandom.generateSeed(32), z);
    }

    private static java.security.SecureRandom createCoreSecureRandom() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "securerandom.source";
        r1 = java.security.Security.getProperty(r0);
        if (r1 != 0) goto L_0x0012;
    L_0x0008:
        r0 = new org.bouncycastle.jcajce.provider.drbg.DRBG$CoreSecureRandom;
        r1 = findSource();
        r0.<init>(r1);
        return r0;
    L_0x0012:
        r0 = java.security.Security.getProperty(r0);	 Catch:{ Exception -> 0x0021 }
        r1 = new org.bouncycastle.jcajce.provider.drbg.DRBG$URLSeededSecureRandom;	 Catch:{ Exception -> 0x0021 }
        r2 = new java.net.URL;	 Catch:{ Exception -> 0x0021 }
        r2.<init>(r0);	 Catch:{ Exception -> 0x0021 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0021 }
        return r1;
    L_0x0021:
        r0 = new org.bouncycastle.jcajce.provider.drbg.DRBG$CoreSecureRandom;
        r1 = findSource();
        r0.<init>(r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.createCoreSecureRandom():java.security.SecureRandom");
    }

    private static EntropySourceProvider createEntropySource() {
        final String propertyValue = Properties.getPropertyValue("org.bouncycastle.drbg.entropysource");
        return (EntropySourceProvider) AccessController.doPrivileged(new PrivilegedAction<EntropySourceProvider>() {
            public EntropySourceProvider run() {
                try {
                    return (EntropySourceProvider) ClassUtil.loadClass(DRBG.class, propertyValue).newInstance();
                } catch (Throwable e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("entropy source ");
                    stringBuilder.append(propertyValue);
                    stringBuilder.append(" not created: ");
                    stringBuilder.append(e.getMessage());
                    throw new IllegalStateException(stringBuilder.toString(), e);
                }
            }
        });
    }

    private static SecureRandom createInitialEntropySource() {
        return ((Boolean) AccessController.doPrivileged(new PrivilegedAction<Boolean>() {
            public java.lang.Boolean run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r4 = this;
                r0 = 0;
                r1 = java.security.SecureRandom.class;	 Catch:{ Exception -> 0x0015 }
                r2 = "getInstanceStrong";	 Catch:{ Exception -> 0x0015 }
                r3 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x0015 }
                r1 = r1.getMethod(r2, r3);	 Catch:{ Exception -> 0x0015 }
                if (r1 == 0) goto L_0x000f;	 Catch:{ Exception -> 0x0015 }
            L_0x000d:
                r1 = 1;	 Catch:{ Exception -> 0x0015 }
                goto L_0x0010;	 Catch:{ Exception -> 0x0015 }
            L_0x000f:
                r1 = 0;	 Catch:{ Exception -> 0x0015 }
            L_0x0010:
                r0 = java.lang.Boolean.valueOf(r1);	 Catch:{ Exception -> 0x0015 }
                return r0;
            L_0x0015:
                r0 = java.lang.Boolean.valueOf(r0);
                return r0;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.1.run():java.lang.Boolean");
            }
        })).booleanValue() ? (SecureRandom) AccessController.doPrivileged(new PrivilegedAction<SecureRandom>() {
            public java.security.SecureRandom run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r4 = this;
                r0 = java.security.SecureRandom.class;	 Catch:{ Exception -> 0x0015 }
                r1 = "getInstanceStrong";	 Catch:{ Exception -> 0x0015 }
                r2 = 0;	 Catch:{ Exception -> 0x0015 }
                r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0015 }
                r0 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x0015 }
                r1 = 0;	 Catch:{ Exception -> 0x0015 }
                r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0015 }
                r0 = r0.invoke(r1, r2);	 Catch:{ Exception -> 0x0015 }
                r0 = (java.security.SecureRandom) r0;	 Catch:{ Exception -> 0x0015 }
                return r0;
            L_0x0015:
                r0 = org.bouncycastle.jcajce.provider.drbg.DRBG.createCoreSecureRandom();
                return r0;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.2.run():java.security.SecureRandom");
            }
        }) : createCoreSecureRandom();
    }

    private static final java.lang.Object[] findSource() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = 0;
    L_0x0002:
        r2 = initialEntropySourceNames;
        r3 = r2.length;
        if (r1 >= r3) goto L_0x0029;
    L_0x0007:
        r2 = r2[r1];
        r3 = 2;
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x0026 }
        r4 = r2[r0];	 Catch:{ all -> 0x0026 }
        r4 = java.lang.Class.forName(r4);	 Catch:{ all -> 0x0026 }
        r4 = r4.newInstance();	 Catch:{ all -> 0x0026 }
        r3[r0] = r4;	 Catch:{ all -> 0x0026 }
        r4 = 1;	 Catch:{ all -> 0x0026 }
        r2 = r2[r4];	 Catch:{ all -> 0x0026 }
        r2 = java.lang.Class.forName(r2);	 Catch:{ all -> 0x0026 }
        r2 = r2.newInstance();	 Catch:{ all -> 0x0026 }
        r3[r4] = r2;	 Catch:{ all -> 0x0026 }
        return r3;
    L_0x0026:
        r1 = r1 + 1;
        goto L_0x0002;
    L_0x0029:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.drbg.DRBG.findSource():java.lang.Object[]");
    }

    private static byte[] generateDefaultPersonalizationString(byte[] bArr) {
        return Arrays.concatenate(Strings.toByteArray("Default"), bArr, Pack.longToBigEndian(Thread.currentThread().getId()), Pack.longToBigEndian(System.currentTimeMillis()));
    }

    private static byte[] generateNonceIVPersonalizationString(byte[] bArr) {
        return Arrays.concatenate(Strings.toByteArray("Nonce"), bArr, Pack.longToLittleEndian(Thread.currentThread().getId()), Pack.longToLittleEndian(System.currentTimeMillis()));
    }
}
