package com.google.zxing.pdf417.detector;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class Detector {
    private static final int[] INDEXES_START_PATTERN = {0, 4, 1, 5};
    private static final int[] INDEXES_STOP_PATTERN = {6, 2, 7, 3};
    private static final int[] START_PATTERN = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] STOP_PATTERN = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.detect(com.google.zxing.BinaryBitmap, java.util.Map<com.google.zxing.DecodeHintType, ?>, boolean):com.google.zxing.pdf417.detector.PDF417DetectorResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.detect(com.google.zxing.BinaryBitmap, java.util.Map<com.google.zxing.DecodeHintType, ?>, boolean):com.google.zxing.pdf417.detector.PDF417DetectorResult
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
    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.detect(com.google.zxing.BinaryBitmap, java.util.Map<com.google.zxing.DecodeHintType, ?>, boolean):com.google.zxing.pdf417.detector.PDF417DetectorResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x10E9)'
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
    public static com.google.zxing.pdf417.detector.PDF417DetectorResult detect(com.google.zxing.BinaryBitmap r1, java.util.Map<com.google.zxing.DecodeHintType, ?> r2, boolean r3) throws com.google.zxing.NotFoundException {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r1 = move-result
            detect(r3, r1)
            r2 = move-result
            r2.isEmpty()
            r0 = move-result
            if (r0 == 0) goto L19
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r1 = move-result
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x10E9)'
            r0 = 65536(0x10000, float:9.18355E-41)
            detect(r3, r1)
            r2 = move-result
            com.google.zxing.pdf417.detector.PDF417DetectorResult r3 = new com.google.zxing.pdf417.detector.PDF417DetectorResult
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.detect(com.google.zxing.BinaryBitmap, java.util.Map, boolean):com.google.zxing.pdf417.detector.PDF417DetectorResult");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.detector.Detector.findGuardPattern(com.google.zxing.common.BitMatrix, int, int, int, boolean, int[], int[]):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x30E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0025: UNKNOWN(0x30E9), method: com.google.zxing.pdf417.detector.Detector.findGuardPattern(com.google.zxing.common.BitMatrix, int, int, int, boolean, int[], int[]):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0025: UNKNOWN(0x30E9)'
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
    private static int[] findGuardPattern(com.google.zxing.common.BitMatrix r9, int r10, int r11, int r12, boolean r13, int[] r14, int[] r15) {
        /*
            int r0 = r15.length
            r1 = 0
            java.util.Arrays.fill(r15, r1, r0, r1)
            r0 = 0
            // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x30E9)'
            return
            float r11 = r10 / r2
            if (r2 == 0) goto L17
            if (r10 <= 0) goto L17
            int r2 = r0 + 1
            r3 = 3
            if (r0 >= r3) goto L17
            int r10 = r10 + (-1)
            r0 = r2
            goto L6
            int r0 = r14.length
            r3 = r10
            r2 = r13
            r13 = 0
            r4 = 1054280253(0x3ed70a3d, float:0.42)
            r5 = 1061997773(0x3f4ccccd, float:0.8)
            r6 = 2
            r7 = 1
            if (r10 >= r12) goto L5f
            // decode failed: Unknown instruction: '0x0025: UNKNOWN(0x30E9)'
            return
            float r11 = r10 / r8
            if (r8 == r2) goto L31
            r4 = r15[r13]
            int r4 = r4 + r7
            r15[r13] = r4
            goto L5c
            int r8 = r0 + (-1)
            if (r13 != r8) goto L56
            patternMatchVariance(r15, r14, r5)
            r5 = move-result
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L44
            int[] r9 = new int[r6]
            r9[r1] = r3
            r9[r7] = r10
            return r9
            r4 = r15[r1]
            r5 = r15[r7]
            int r4 = r4 + r5
            int r3 = r3 + r4
            int r4 = r13 + (-1)
            java.lang.System.arraycopy(r15, r6, r15, r1, r4)
            r15[r4] = r1
            r15[r13] = r1
            int r13 = r13 + (-1)
            goto L58
            int r13 = r13 + 1
            r15[r13] = r7
            r2 = r2 ^ 1
            int r10 = r10 + 1
            goto L1b
            int r0 = r0 - r7
            if (r13 != r0) goto L72
            patternMatchVariance(r15, r14, r5)
            r9 = move-result
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 >= 0) goto L72
            int[] r9 = new int[r6]
            r9[r1] = r3
            int r10 = r10 - r7
            r9[r7] = r10
            return r9
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findGuardPattern(com.google.zxing.common.BitMatrix, int, int, int, boolean, int[], int[]):int[]");
    }

    /*  JADX ERROR: Failed to decode insn: 0x005D: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.findRowsWithPattern(com.google.zxing.common.BitMatrix, int, int, int, int, int[]):com.google.zxing.ResultPoint[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x005D: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0066: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.findRowsWithPattern(com.google.zxing.common.BitMatrix, int, int, int, int, int[]):com.google.zxing.ResultPoint[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0066: UNKNOWN(0x10E9)'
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
    private static com.google.zxing.ResultPoint[] findRowsWithPattern(com.google.zxing.common.BitMatrix r17, int r18, int r19, int r20, int r21, int[] r22) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findRowsWithPattern(com.google.zxing.common.BitMatrix, int, int, int, int, int[]):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.findVertices(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0023: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.findVertices(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0023: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002A: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.detector.Detector.findVertices(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002A: UNKNOWN(0x10E9)'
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
    private static com.google.zxing.ResultPoint[] findVertices(com.google.zxing.common.BitMatrix r9, int r10, int r11) {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            return r0
            r1546 = r4329
            r0 = 118095881(0x70a0009, float:1.0381976E-34)
            r0 = 8
            com.google.zxing.ResultPoint[] r8 = new com.google.zxing.ResultPoint[r0]
            int[] r5 = com.google.zxing.pdf417.detector.Detector.START_PATTERN
            r0 = r9
            r1 = r6
            r2 = r7
            r3 = r10
            r4 = r11
            findRowsWithPattern(r0, r1, r2, r3, r4, r5)
            r0 = move-result
            int[] r1 = com.google.zxing.pdf417.detector.Detector.INDEXES_START_PATTERN
            copyToResult(r8, r0, r1)
            r0 = 4
            r1 = r8[r0]
            if (r1 == 0) goto L2f
            r10 = r8[r0]
            // decode failed: Unknown instruction: '0x0023: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r10 = move-result
            int r11 = (int) r10
            r10 = r8[r0]
            // decode failed: Unknown instruction: '0x002A: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r10 = move-result
            int r10 = (int) r10
            r3 = r10
            r4 = r11
            int[] r5 = com.google.zxing.pdf417.detector.Detector.STOP_PATTERN
            r0 = r9
            r1 = r6
            r2 = r7
            findRowsWithPattern(r0, r1, r2, r3, r4, r5)
            r9 = move-result
            int[] r10 = com.google.zxing.pdf417.detector.Detector.INDEXES_STOP_PATTERN
            copyToResult(r8, r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findVertices(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void copyToResult(com.google.zxing.ResultPoint[] r3, com.google.zxing.ResultPoint[] r4, int[] r5) {
        /*
            r0 = 0
        L1:
            int r1 = r5.length
            if (r0 >= r1) goto Ld
            r1 = r5[r0]
            r2 = r4[r0]
            r3[r1] = r2
            int r0 = r0 + 1
            goto L1
        Ld:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.copyToResult(com.google.zxing.ResultPoint[], com.google.zxing.ResultPoint[], int[]):void");
    }

    private static float patternMatchVariance(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}
