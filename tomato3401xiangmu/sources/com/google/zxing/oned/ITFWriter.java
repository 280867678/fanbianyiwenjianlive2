package com.google.zxing.oned;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class ITFWriter extends OneDimensionalCodeWriter {
    private static final int[] START_PATTERN = {1, 1, 1, 1};
    private static final int[] END_PATTERN = {3, 1, 1};
    private static final int[][] PATTERNS = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x20E9), method: com.google.zxing.oned.ITFWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map<com.google.zxing.EncodeHintType, ?>):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x20E9)'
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
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter, com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.ITF
            if (r3 != r0) goto L9
            super.encode(r2, r3, r4, r5, r6)
            r2 = move-result
            return r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r3)
            r3 = move-result
            java.lang.String r4 = "Can only encode ITF, but got "
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x20E9)'
            r0 = 0
            if (r0 < r0) goto L320
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001E: UNKNOWN(0x20E9), method: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001E: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002A: UNKNOWN(0x20E9), method: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002A: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0063: UNKNOWN(0x20E9), method: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0063: UNKNOWN(0x20E9)'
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
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(java.lang.String r14) {
        /*
            r13 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            goto L1
            return
            r0 = move-result
            int r1 = r0 % 2
            if (r1 != 0) goto L6b
            r1 = 80
            if (r0 > r1) goto L5a
            int r1 = r0 * 9
            int r1 = r1 + 9
            boolean[] r1 = new boolean[r1]
            int[] r2 = com.google.zxing.oned.ITFWriter.START_PATTERN
            r3 = 0
            r4 = 1
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r1, r3, r2, r4)
            r2 = move-result
            r5 = r2
            r2 = 0
            if (r2 >= r0) goto L54
            // decode failed: Unknown instruction: '0x001E: UNKNOWN(0x20E9)'
            r0 = move-result
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            r7 = 10
            java.lang.Character.digit(r6, r7)
            r6 = move-result
            int r8 = r2 + 1
            // decode failed: Unknown instruction: '0x002A: UNKNOWN(0x20E9)'
            r0 = move-result
            char r0 = (char) r0
            r8 = move-result
            java.lang.Character.digit(r8, r7)
            r8 = move-result
            int[] r7 = new int[r7]
            r9 = 0
            r10 = 5
            if (r9 >= r10) goto L4c
            int r10 = r9 * 2
            int[][] r11 = com.google.zxing.oned.ITFWriter.PATTERNS
            r12 = r11[r6]
            r12 = r12[r9]
            r7[r10] = r12
            int r10 = r10 + r4
            r11 = r11[r8]
            r11 = r11[r9]
            r7[r10] = r11
            int r9 = r9 + 1
            goto L35
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r1, r5, r7, r4)
            r6 = move-result
            int r5 = r5 + r6
            int r2 = r2 + 2
            goto L1c
            int[] r14 = com.google.zxing.oned.ITFWriter.END_PATTERN
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r1, r5, r14, r4)
            return r1
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r0)
            r0 = move-result
            java.lang.String r1 = "Requested contents should be less than 80 digits long, but got "
            // decode failed: Unknown instruction: '0x0063: UNKNOWN(0x20E9)'
            r0 = 0
            r0 = r0
            r0 = move-result
            r14.<init>(r0)
            throw r14
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The length of the input should be even"
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]");
    }
}
