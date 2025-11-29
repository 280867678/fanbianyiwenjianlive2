package com.google.zxing.oned;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class UPCEWriter extends UPCEANWriter {
    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map<com.google.zxing.EncodeHintType, ?>):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x20E9)'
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
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter, com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.UPC_E
            if (r3 != r0) goto L9
            super.encode(r2, r3, r4, r5, r6)
            r2 = move-result
            return r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r3)
            r3 = move-result
            java.lang.String r4 = "Can only encode UPC_E, but got "
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x20E9)'
            r0 = 0
            if (r0 < r0) goto L320
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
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
    /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0042: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0045: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0045: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0048: UNKNOWN(0x10E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0048: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x004D: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004D: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0066: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0066: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0084: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0084: UNKNOWN(0x20E9)'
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
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(java.lang.String r10) {
        /*
            r9 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            goto L1
            r0 = move-result
            r0 = move-result
            r1 = 7
            if (r0 == r1) goto L35
            r2 = 8
            if (r0 != r2) goto L24
            com.google.zxing.oned.UPCEANReader.checkStandardUPCEANChecksum(r10)
            r0 = move-result
            if (r0 == 0) goto L12
            goto L4c
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Contents do not pass checksum"
            r10.<init>(r0)
            throw r10
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal contents"
            r10.<init>(r0)
            throw r10
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r0)
            r0 = move-result
            java.lang.String r1 = "Requested contents should be 8 digits long, but got "
            // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x20E9)'
            r0 = 0
            r0 = r0
            r0 = move-result
            r10.<init>(r0)
            throw r10
            com.google.zxing.oned.UPCEReader.convertUPCEtoUPCA(r10)
            r0 = move-result
            com.google.zxing.oned.UPCEANReader.getStandardUPCEANChecksum(r0)
            r0 = move-result
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            // decode failed: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
            r162[r0] = r0
            // decode failed: Unknown instruction: '0x0045: UNKNOWN(0x20E9)'
            char r0 = r2[r0]
            // decode failed: Unknown instruction: '0x0048: UNKNOWN(0x10E9)'
            r0 = r0
            r0 = r2572
            r0 = 0
            // decode failed: Unknown instruction: '0x004D: UNKNOWN(0x20E9)'
            r0 = move-result
            r0 = move-result
            r2 = move-result
            r3 = 10
            java.lang.Character.digit(r2, r3)
            r2 = move-result
            r4 = 1
            if (r2 == 0) goto L66
            if (r2 != r4) goto L5d
            goto L66
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Number system must be 0 or 1"
            r10.<init>(r0)
            throw r10
            // decode failed: Unknown instruction: '0x0066: UNKNOWN(0x20E9)'
            r0 = move-result
            java.lang.String r0 = "0.5"
            java.lang.Character.digit(r1, r3)
            r1 = move-result
            int[][] r5 = com.google.zxing.oned.UPCEReader.NUMSYS_AND_CHECK_DIGIT_PATTERNS
            r2 = r5[r2]
            r1 = r2[r1]
            r2 = 51
            boolean[] r2 = new boolean[r2]
            int[] r5 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r2, r0, r5, r4)
            r5 = move-result
            int r5 = r5 + r0
            r6 = r5
            r5 = 1
            r7 = 6
            if (r5 > r7) goto La0
            // decode failed: Unknown instruction: '0x0084: UNKNOWN(0x20E9)'
            r0 = move-result
            r0.AppCompatTheme_actionModeStyle = r0
            java.lang.Character.digit(r8, r3)
            r8 = move-result
            int r7 = r7 - r5
            int r7 = r1 >> r7
            r7 = r7 & r4
            if (r7 != r4) goto L94
            int r8 = r8 + 10
            int[][] r7 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            r7 = r7[r8]
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r2, r6, r7, r0)
            r7 = move-result
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto L81
            int[] r10 = com.google.zxing.oned.UPCEANReader.END_PATTERN
            com.google.zxing.oned.OneDimensionalCodeWriter.appendPattern(r2, r6, r10, r0)
            return r2
            r10 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEWriter.encode(java.lang.String):boolean[]");
    }
}
