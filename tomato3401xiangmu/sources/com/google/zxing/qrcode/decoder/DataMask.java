package com.google.zxing.qrcode.decoder;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public abstract class DataMask extends Enum<DataMask> {
    abstract boolean isMasked(int i, int i2);

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x30E9), method: com.google.zxing.qrcode.decoder.DataMask.unmaskBitMatrix(com.google.zxing.common.BitMatrix, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    final void unmaskBitMatrix(com.google.zxing.common.BitMatrix r5, int r6) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            if (r1 >= r6) goto L16
            r2 = 0
            if (r2 >= r6) goto L13
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x30E9)'
            return r0
            r2 = 54002442(0x338030a, float:5.407623E-37)
            r0 = r12521
            r0 = move-exception
            new android.support.constraint.motion.utils.HyperSpline.Cubic[][]{r258}
            goto L5
            int r1 = r1 + 1
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.DataMask.unmaskBitMatrix(com.google.zxing.common.BitMatrix, int):void");
    }
}
