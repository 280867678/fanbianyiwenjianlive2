package com.google.zxing.pdf417;

import com.google.zxing.Writer;
import java.lang.reflect.Array;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class PDF417Writer implements Writer {
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromBitArray(byte[][], int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0011: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromBitArray(byte[][], int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0011: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x002B: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromBitArray(byte[][], int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002B: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private static com.google.zxing.common.BitMatrix bitMatrixFromBitArray(byte[][] r8, int r9) {
        /*
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            r1 = 0
            r2 = r8[r1]
            int r2 = r2.length
            int r3 = r9 * 2
            int r2 = r2 + r3
            int r4 = r8.length
            int r4 = r4 + r3
            r0.<init>(r2, r4)
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x10E9)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x0011: UNKNOWN(0x10E9)'
            return r0
            r2 = move-result
            int r2 = r2 - r9
            r3 = 1
            int r2 = r2 - r3
            r4 = r2
            r2 = 0
            int r5 = r8.length
            if (r2 >= r5) goto L36
            r5 = r8[r2]
            r6 = 0
            r7 = r8[r1]
            int r7 = r7.length
            if (r6 >= r7) goto L31
            r7 = r5[r6]
            if (r7 != r3) goto L2e
            int r7 = r6 + r9
            // decode failed: Unknown instruction: '0x002B: UNKNOWN(0x30E9)'
            r0 = 1136(0x470, double:5.613E-321)
            android.support.constraint.ConstraintLayout$LayoutParams r6 = android.support.constraint.ConstraintProperties.mParams
            goto L20
            int r2 = r2 + 1
            int r4 = r4 + (-1)
            goto L1a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromBitArray(byte[][], int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0031: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0031: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0037: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0037: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private static com.google.zxing.common.BitMatrix bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417 r4, java.lang.String r5, int r6, int r7, int r8, int r9) throws com.google.zxing.WriterException {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E9)'
            r0 = move-result
            int r6 = r0.mVerticalAlign
            r0 = move-result
            r0 = r0
            r5 = move-result
            r6 = 1
            r0 = 4
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x30E9)'
            r0 = move-result
            int r0 = android.support.constraint.R.drawable.abc_scrubber_control_to_pressed_mtrl_000
            r0 = 0
            if (r8 <= r7) goto L12
            r1 = 1
            goto L13
            r1 = 0
            r2 = r5[r0]
            int r2 = r2.length
            int r3 = r5.length
            if (r2 >= r3) goto L1b
            r2 = 1
            goto L1c
            r2 = 0
            if (r1 == r2) goto L24
            rotateArray(r5)
            r5 = move-result
            r1 = 1
            goto L25
            r1 = 0
            r0 = r5[r0]
            int r0 = r0.length
            int r7 = r7 / r0
            int r0 = r5.length
            int r8 = r8 / r0
            if (r7 >= r8) goto L2e
            goto L2f
            r7 = r8
            if (r7 <= r6) goto L46
            // decode failed: Unknown instruction: '0x0031: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r4 = move-result
            int r5 = r7 << 2
            // decode failed: Unknown instruction: '0x0037: UNKNOWN(0x30E9)'
            r0 = move-result
            r312.onTransitionTrigger(r313, r314, r315, r316)
            r4209 = r3719
            r0 = r0
            r4 = move-result
            bitMatrixFromBitArray(r4, r9)
            r4 = move-result
            return r4
            bitMatrixFromBitArray(r5, r9)
            r4 = move-result
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417Writer.bitMatrixFromEncoder(com.google.zxing.pdf417.encoder.PDF417, java.lang.String, int, int, int, int):com.google.zxing.common.BitMatrix");
    }

    private static byte[][] rotateArray(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(byte.class, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }
}
