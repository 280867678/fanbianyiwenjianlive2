package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import java.lang.reflect.Array;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    private BitMatrix matrix;

    private static int cap(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x30E9), method: com.google.zxing.common.HybridBinarizer.thresholdBlock(byte[], int, int, int, int, com.google.zxing.common.BitMatrix):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x30E9)'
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
    private static void thresholdBlock(byte[] r7, int r8, int r9, int r10, int r11, com.google.zxing.common.BitMatrix r12) {
        /*
            int r0 = r9 * r11
            int r0 = r0 + r8
            r1 = 0
            r2 = r0
            r0 = 0
            r3 = 8
            if (r0 >= r3) goto L23
            r4 = 0
            if (r4 >= r3) goto L1f
            int r5 = r2 + r4
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 > r10) goto L1c
            int r5 = r8 + r4
            int r6 = r9 + r0
            // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x30E9)'
            r0 = 1628(0x65c, double:8.043E-321)
            int r4 = r4 + 1
            goto Lb
            int r0 = r0 + 1
            int r2 = r2 + r11
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.thresholdBlock(byte[], int, int, int, int, com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x80E5), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x80E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x10E9), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x10E9), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x10E9), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x10E9), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x003A: UNKNOWN(0x80E8), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003A: UNKNOWN(0x80E8)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x80E8), method: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x80E8)'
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
    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public com.google.zxing.common.BitMatrix getBlackMatrix() throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x80E5)'
            r0 = 196664(0x30038, float:2.75585E-40)
            return r0
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x10E9)'
            return r0
            r0 = r12
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
            return
            r4 = move-result
            // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
            r0 = move-result
            r5 = move-result
            r1 = 40
            if (r4 < r1) goto L3d
            if (r5 < r1) goto L3d
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x10E9)'
            r0 = move-result
            r1 = move-result
            int r0 = r4 >> 3
            r2 = r4 & 7
            if (r2 == 0) goto L23
            int r0 = r0 + 1
            r2 = r0
            int r0 = r5 >> 3
            r3 = r5 & 7
            if (r3 == 0) goto L2c
            int r0 = r0 + 1
            r3 = r0
            calculateBlackPoints(r1, r2, r3, r4, r5)
            r6 = move-result
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            r0.<init>(r4, r5)
            r7 = r0
            calculateThresholdForBlock(r1, r2, r3, r4, r5, r6, r7)
            // decode failed: Unknown instruction: '0x003A: UNKNOWN(0x80E8)'
            r0 = 275711784(0x106f0728, float:4.7139952E-29)
            java.lang.String r11 = "\u0005"
            r0 = move-result
            // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x80E8)'
            r0 = 1343717(0x1480e5, float:1.882949E-39)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix");
    }

    public HybridBinarizer(LuminanceSource luminanceSource) {
        super(luminanceSource);
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public Binarizer createBinarizer(LuminanceSource luminanceSource) {
        return new HybridBinarizer(luminanceSource);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void calculateThresholdForBlock(byte[] r17, int r18, int r19, int r20, int r21, int[][] r22, com.google.zxing.common.BitMatrix r23) {
        /*
            r0 = r18
            r1 = r19
            int r2 = r21 + (-8)
            int r9 = r20 + (-8)
            r10 = 0
            r11 = 0
        La:
            if (r11 >= r1) goto L61
            int r3 = r11 << 3
            if (r3 <= r2) goto L12
            r12 = r2
            goto L13
        L12:
            r12 = r3
        L13:
            int r3 = r1 + (-3)
            r13 = 2
            int r14 = cap(r11, r13, r3)
            r15 = 0
        L1b:
            if (r15 >= r0) goto L5e
            int r3 = r15 << 3
            if (r3 <= r9) goto L23
            r4 = r9
            goto L24
        L23:
            r4 = r3
        L24:
            int r3 = r0 + (-3)
            int r3 = cap(r15, r13, r3)
            r5 = -2
            r6 = 0
        L2c:
            if (r5 > r13) goto L4f
            int r7 = r14 + r5
            r7 = r22[r7]
            int r8 = r3 + (-2)
            r8 = r7[r8]
            int r16 = r3 + (-1)
            r16 = r7[r16]
            int r8 = r8 + r16
            r16 = r7[r3]
            int r8 = r8 + r16
            int r16 = r3 + 1
            r16 = r7[r16]
            int r8 = r8 + r16
            int r16 = r3 + 2
            r7 = r7[r16]
            int r8 = r8 + r7
            int r6 = r6 + r8
            int r5 = r5 + 1
            goto L2c
        L4f:
            int r6 = r6 / 25
            r3 = r17
            r5 = r12
            r7 = r20
            r8 = r23
            thresholdBlock(r3, r4, r5, r6, r7, r8)
            int r15 = r15 + 1
            goto L1b
        L5e:
            int r11 = r11 + 1
            goto La
        L61:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.calculateThresholdForBlock(byte[], int, int, int, int, int[][], com.google.zxing.common.BitMatrix):void");
    }

    private static int[][] calculateBlackPoints(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = 8;
        int i6 = i4 - 8;
        int i7 = i3 - 8;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i2, i);
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = i8 << 3;
            if (i9 > i6) {
                i9 = i6;
            }
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                if (i11 > i7) {
                    i11 = i7;
                }
                int i12 = (i9 * i3) + i11;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 255;
                while (i13 < i5) {
                    int i17 = i14;
                    int i18 = 0;
                    while (i18 < i5) {
                        int i19 = bArr[i12 + i18] & 255;
                        i17 += i19;
                        if (i19 < i16) {
                            i16 = i19;
                        }
                        if (i19 > i15) {
                            i15 = i19;
                        }
                        i18++;
                        i5 = 8;
                    }
                    if (i15 - i16 > 24) {
                        i13++;
                        i12 += i3;
                        i5 = 8;
                        while (i13 < 8) {
                            for (int i20 = 0; i20 < 8; i20++) {
                                i17 += bArr[i12 + i20] & 255;
                            }
                            i13++;
                            i12 += i3;
                        }
                    } else {
                        i5 = 8;
                    }
                    i14 = i17;
                    i13++;
                    i12 += i3;
                }
                int i21 = i14 >> 6;
                if (i15 - i16 <= 24) {
                    i21 = i16 / 2;
                    if (i8 > 0 && i10 > 0) {
                        int i22 = i8 - 1;
                        int i23 = i10 - 1;
                        int i24 = ((iArr[i22][i10] + (iArr[i8][i23] * 2)) + iArr[i22][i23]) / 4;
                        if (i16 < i24) {
                            i21 = i24;
                        }
                    }
                }
                iArr[i8][i10] = i21;
            }
        }
        return iArr;
    }
}
