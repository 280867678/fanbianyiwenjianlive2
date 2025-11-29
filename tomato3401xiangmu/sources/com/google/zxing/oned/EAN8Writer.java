package com.google.zxing.oned;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class EAN8Writer extends UPCEANWriter {
    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map<com.google.zxing.EncodeHintType, ?>):com.google.zxing.common.BitMatrix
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
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_8
            if (r3 != r0) goto L9
            super.encode(r2, r3, r4, r5, r6)
            r2 = move-result
            return r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r3)
            r3 = move-result
            java.lang.String r4 = "Can only encode EAN_8, but got "
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x20E9)'
            r0 = 0
            if (r0 < r0) goto L320
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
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
    /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x003E: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003E: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0044: UNKNOWN(0x10E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0044: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x005C: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x005C: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x007A: UNKNOWN(0x20E9), method: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x007A: UNKNOWN(0x20E9)'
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
    public boolean[] encode(java.lang.String r9) {
        /*
            r8 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            goto L1
            r10 = r28946
            if (r0 == r1) goto L35
            r2 = 8
            if (r0 != r2) goto L24
            com.google.zxing.oned.UPCEANReader.checkStandardUPCEANChecksum(r9)
            r0 = move-result
            if (r0 == 0) goto L12
            goto L48
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Contents do not pass checksum"
            r9.<init>(r0)
            throw r9
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal contents"
            r9.<init>(r0)
            throw r9
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r0)
            r0 = move-result
            java.lang.String r1 = "Requested contents should be 8 digits long, but got "
            // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x20E9)'
            r0 = 0
            r0 = r0
            r0 = move-result
            r9.<init>(r0)
            throw r9
            com.google.zxing.oned.UPCEANReader.getStandardUPCEANChecksum(r9)
            r0 = move-result
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            // decode failed: Unknown instruction: '0x003E: UNKNOWN(0x20E9)'
            r146[r0] = r0
            // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x20E9)'
            char r0 = r2[r0]
            // decode failed: Unknown instruction: '0x0044: UNKNOWN(0x10E9)'
            r0 = r0
            r0 = r2316
            r0 = 67
            boolean[] r0 = new boolean[r0]
            int[] r2 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            r3 = 1
            r4 = 0
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r0, r4, r2, r3)
            r2 = move-result
            int r2 = r2 + r4
            r5 = r2
            r2 = 0
            r6 = 3
            r7 = 10
            if (r2 > r6) goto L70
            // decode failed: Unknown instruction: '0x005C: UNKNOWN(0x20E9)'
            r0 = move-result
            goto L668
            java.lang.Character.digit(r6, r7)
            r6 = move-result
            int[][] r7 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            r6 = r7[r6]
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r0, r5, r6, r4)
            r6 = move-result
            int r5 = r5 + r6
            int r2 = r2 + 1
            goto L57
            int[] r2 = com.google.zxing.oned.UPCEANReader.MIDDLE_PATTERN
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r0, r5, r2, r4)
            r2 = move-result
            int r5 = r5 + r2
            r2 = 4
            if (r2 > r1) goto L8e
            // decode failed: Unknown instruction: '0x007A: UNKNOWN(0x20E9)'
            r0 = move-result
            goto L486
            java.lang.Character.digit(r4, r7)
            r4 = move-result
            int[][] r6 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            r4 = r6[r4]
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r0, r5, r4, r3)
            r4 = move-result
            int r5 = r5 + r4
            int r2 = r2 + 1
            goto L78
            int[] r9 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r0, r5, r9, r3)
            return r0
            r9 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]");
    }
}
