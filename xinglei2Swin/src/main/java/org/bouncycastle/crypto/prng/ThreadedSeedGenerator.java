package org.bouncycastle.crypto.prng;

public class ThreadedSeedGenerator {

    private class SeedGenerator implements Runnable {
        private volatile int counter;
        private volatile boolean stop;

        private SeedGenerator() {
            this.counter = 0;
            this.stop = false;
        }

        public byte[] generateSeed(int r1, boolean r2) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.crypto.prng.ThreadedSeedGenerator.SeedGenerator.generateSeed(int, boolean):byte[]
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r0 = new java.lang.Thread;
            r0.<init>(r6);
            r1 = new byte[r7];
            r2 = 0;
            r6.counter = r2;
            r6.stop = r2;
            r0.start();
            if (r8 == 0) goto L_0x0012;
            goto L_0x0014;
            r7 = r7 * 8;
            r0 = 0;
            r3 = 1;
            if (r2 >= r7) goto L_0x003d;
            r4 = r6.counter;
            if (r4 != r0) goto L_0x0024;
            r4 = 1;
            java.lang.Thread.sleep(r4);
            goto L_0x0018;
            goto L_0x0018;
            r0 = r6.counter;
            if (r8 == 0) goto L_0x002e;
            r3 = r0 & 255;
            r3 = (byte) r3;
            r1[r2] = r3;
            goto L_0x003a;
            r4 = r2 / 8;
            r5 = r1[r4];
            r3 = r5 << 1;
            r5 = r0 & 1;
            r3 = r3 | r5;
            r3 = (byte) r3;
            r1[r4] = r3;
            r2 = r2 + 1;
            goto L_0x0015;
            r6.stop = r3;
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.prng.ThreadedSeedGenerator.SeedGenerator.generateSeed(int, boolean):byte[]");
        }

        public void run() {
            while (!this.stop) {
                this.counter++;
            }
        }
    }

    public byte[] generateSeed(int i, boolean z) {
        return new SeedGenerator().generateSeed(i, z);
    }
}
