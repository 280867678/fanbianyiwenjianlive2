package com.google.zxing.common;

/*  JADX ERROR: NullPointerException in pass: ClassModifier
    java.lang.NullPointerException
    	at jadx.core.utils.BlockUtils.collectAllInsns(BlockUtils.java:966)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(ClassModifier.java:229)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(ClassModifier.java:151)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:61)
    */
/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class BitArray implements Cloneable {
    private int[] bits;
    private int size;

    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x10E6), method: com.google.zxing.common.BitArray.<init>():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x10E6)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x10E8), method: com.google.zxing.common.BitArray.<init>():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x10E8)'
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
    public BitArray() {
        /*
            r1 = this;
            r1.<init>()
            r0 = 0
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x10E6)'
            r0 = move-result
            r0 = 1
            int[] r0 = new int[r0]
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x10E8)'
            r0 = r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x01E6), method: com.google.zxing.common.BitArray.<init>(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x01E6)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x01E8), method: com.google.zxing.common.BitArray.<init>(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x01E8)'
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
    public BitArray(int r1) {
        /*
            r0 = this;
            r0.<init>()
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x01E6)'
            r0 = move-result
            makeArray(r1)
            r1 = move-result
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x01E8)'
            r0 = r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>(int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x01E8), method: com.google.zxing.common.BitArray.<init>(int[], int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x01E8)'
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
    BitArray(int[] r1, int r2) {
        /*
            r0 = this;
            r0.<init>()
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x01E8)'
            r0 = r742
            r0 = move-result
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.<init>(int[], int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E5), method: com.google.zxing.common.BitArray.ensureCapacity(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x30E5), method: com.google.zxing.common.BitArray.ensureCapacity(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x30E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x34E8), method: com.google.zxing.common.BitArray.ensureCapacity(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x34E8)'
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
    private void ensureCapacity(int r4) {
        /*
            r3 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E5)'
            r0 = r33
            int r0 = r0 << 5
            if (r4 <= r0) goto L14
            makeArray(r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x30E5)'
            r0 = r289
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x34E8)'
            r0 = r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.ensureCapacity(int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E3), method: com.google.zxing.common.BitArray.appendBit(boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x45E5), method: com.google.zxing.common.BitArray.appendBit(boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x45E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x45E3), method: com.google.zxing.common.BitArray.appendBit(boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x45E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001B: UNKNOWN(0x45E6), method: com.google.zxing.common.BitArray.appendBit(boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001B: UNKNOWN(0x45E6)'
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
    public void appendBit(boolean r5) {
        /*
            r4 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
            r0 = move-result
            r1 = 1
            int r0 = r0 + r1
            r4.ensureCapacity(r0)
            if (r5 == 0) goto L18
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x45E5)'
            r0 = r16611
            r0 = move-result
            int r2 = r0 / 32
            r3 = r5[r2]
            r0 = r0 & 31
            int r0 = r1 << r0
            r0 = r0 | r3
            r5[r2] = r0
            // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x45E3)'
            r0 = move-result
            int r5 = r5 + r1
            // decode failed: Unknown instruction: '0x001B: UNKNOWN(0x45E6)'
            r0 = move-result
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBit(boolean):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E3), method: com.google.zxing.common.BitArray.appendBitArray(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x31E3), method: com.google.zxing.common.BitArray.appendBitArray(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x31E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x20E9), method: com.google.zxing.common.BitArray.appendBitArray(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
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
    public void appendBitArray(com.google.zxing.common.BitArray r4) {
        /*
            r3 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x31E3)'
            r0 = move-result
            int r1 = r1 + r0
            r3.ensureCapacity(r1)
            r1 = 0
            if (r1 >= r0) goto L15
            // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
            return r0
            r0 = 552141322(0x20e9020a, float:3.9473085E-19)
            r0 = move-result
            com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder r0 = new com.google.zxing.oned.rss.expanded.decoders.AI013x0x1xDecoder[r0]
            r1 = r0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBitArray(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x20E3), method: com.google.zxing.common.BitArray.appendBits(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x20E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x20E9), method: com.google.zxing.common.BitArray.appendBits(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x20E9)'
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
    public void appendBits(int r3, int r4) {
        /*
            r2 = this;
            if (r4 < 0) goto L1f
            r0 = 32
            if (r4 > r0) goto L1f
            // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x20E3)'
            r0 = move-result
            int r0 = r0 + r4
            r2.ensureCapacity(r0)
            if (r4 <= 0) goto L1e
            int r0 = r4 + (-1)
            int r0 = r3 >> r0
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L17
            goto L18
            r1 = 0
            // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x20E9)'
            r0 = move-result
            r0 = 0
            int r4 = r4 + (-1)
            goto Lc
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Num bits must be between 0 and 32"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.appendBits(int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E5), method: com.google.zxing.common.BitArray.clear():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x43E5), method: com.google.zxing.common.BitArray.clear():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x43E5)'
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
    public void clear() {
        /*
            r4 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E5)'
            r0 = r33
            r1 = 0
            r2 = 0
            if (r2 >= r0) goto Le
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x43E5)'
            r0 = r331
            r728 = r258
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.clear():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x31E5), method: com.google.zxing.common.BitArray.clone():com.google.zxing.common.BitArray
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x31E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000A: UNKNOWN(0x32E3), method: com.google.zxing.common.BitArray.clone():com.google.zxing.common.BitArray
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000A: UNKNOWN(0x32E3)'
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
    public com.google.zxing.common.BitArray clone() {
        /*
            r3 = this;
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x31E5)'
            r0 = r4329
            r0 = r0
            r1 = move-result
            int[] r1 = (int[]) r1
            // decode failed: Unknown instruction: '0x000A: UNKNOWN(0x32E3)'
            r0 = move-result
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.clone():com.google.zxing.common.BitArray");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.common.BitArray.clone():java.lang.Object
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
    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            return r0
            r0 = r0
            r0 = move-result
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.clone():java.lang.Object");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x30E3), method: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x30E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000A: UNKNOWN(0x42E3), method: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000A: UNKNOWN(0x42E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x30E5), method: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x30E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0014: UNKNOWN(0x0040), method: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0014: UNKNOWN(0x0040)'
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
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.zxing.common.BitArray
            r1 = 0
            if (r0 != 0) goto L6
            return r1
            com.google.zxing.common.BitArray r4 = (com.google.zxing.common.BitArray) r4
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x30E3)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x000A: UNKNOWN(0x42E3)'
            r0 = move-result
            if (r0 != r2) goto L1a
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x30E5)'
            r0 = r17637
            r0 = r8305
            int r15 = r15 % r0
            // decode failed: Unknown instruction: '0x0014: UNKNOWN(0x0040)'
            r4 = move-result
            if (r4 == 0) goto L1a
            r4 = 1
            return r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x20E5), method: com.google.zxing.common.BitArray.get(int):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x20E5)'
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
    public boolean get(int r3) {
        /*
            r2 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x20E5)'
            r0 = r475
            r68 = r256
            r3 = r3 & 31
            r1 = 1
            int r3 = r1 << r3
            r3 = r3 & r0
            if (r3 == 0) goto Lf
            return r1
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.get(int):boolean");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.common.BitArray.getBitArray():int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    public int[] getBitArray() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = r17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getBitArray():int[]");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E3), method: com.google.zxing.common.BitArray.getNextSet(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x31E5), method: com.google.zxing.common.BitArray.getNextSet(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x31E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x34E5), method: com.google.zxing.common.BitArray.getNextSet(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x34E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001C: UNKNOWN(0x34E3), method: com.google.zxing.common.BitArray.getNextSet(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001C: UNKNOWN(0x34E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0029: UNKNOWN(0x34E3), method: com.google.zxing.common.BitArray.getNextSet(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0029: UNKNOWN(0x34E3)'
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
    public int getNextSet(int r4) {
        /*
            r3 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
            r0 = move-result
            if (r4 < r0) goto L5
            return r0
            int r0 = r4 / 32
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x31E5)'
            r0 = r324
            r0 = r0
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            int r4 = r4 - r2
            int r4 = ~r4
            r4 = r4 & r1
            if (r4 != 0) goto L22
            int r0 = r0 + 1
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x34E5)'
            r0 = r16673
            if (r0 != r1) goto L1f
            // decode failed: Unknown instruction: '0x001C: UNKNOWN(0x34E3)'
            r0 = move-result
            return r4
            r4 = r4[r0]
            goto L13
            int r0 = r0 << 5
            java.lang.Integer.numberOfTrailingZeros(r4)
            r4 = move-result
            int r0 = r0 + r4
            // decode failed: Unknown instruction: '0x0029: UNKNOWN(0x34E3)'
            r0 = move-result
            if (r0 <= r4) goto L2e
            return r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getNextSet(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E3), method: com.google.zxing.common.BitArray.getNextUnset(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x31E5), method: com.google.zxing.common.BitArray.getNextUnset(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x31E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x34E5), method: com.google.zxing.common.BitArray.getNextUnset(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x34E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001D: UNKNOWN(0x34E3), method: com.google.zxing.common.BitArray.getNextUnset(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001D: UNKNOWN(0x34E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002B: UNKNOWN(0x34E3), method: com.google.zxing.common.BitArray.getNextUnset(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002B: UNKNOWN(0x34E3)'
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
    public int getNextUnset(int r4) {
        /*
            r3 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
            r0 = move-result
            if (r4 < r0) goto L5
            return r0
            int r0 = r4 / 32
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x31E5)'
            r0 = r324
            r0 = r0
            int r1 = ~r1
            r4 = r4 & 31
            r2 = 1
            int r4 = r2 << r4
            int r4 = r4 - r2
            int r4 = ~r4
            r4 = r4 & r1
            if (r4 != 0) goto L24
            int r0 = r0 + 1
            // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x34E5)'
            r0 = r16673
            if (r0 != r1) goto L20
            // decode failed: Unknown instruction: '0x001D: UNKNOWN(0x34E3)'
            r0 = move-result
            return r4
            r4 = r4[r0]
            int r4 = ~r4
            goto L14
            int r0 = r0 << 5
            java.lang.Integer.numberOfTrailingZeros(r4)
            r4 = move-result
            int r0 = r0 + r4
            // decode failed: Unknown instruction: '0x002B: UNKNOWN(0x34E3)'
            r0 = move-result
            if (r0 <= r4) goto L30
            return r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getNextUnset(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.common.BitArray.getSize():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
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
    public int getSize() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            r0 = move-result
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getSize():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.common.BitArray.getSizeInBytes():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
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
    public int getSizeInBytes() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            r0 = move-result
            int r0 = r0 + 7
            int r0 = r0 / 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.getSizeInBytes():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x20E3), method: com.google.zxing.common.BitArray.hashCode():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x20E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x21E5), method: com.google.zxing.common.BitArray.hashCode():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x21E5)'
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
    public int hashCode() {
        /*
            r2 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x20E3)'
            r0 = move-result
            int r0 = r0 * 31
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x21E5)'
            r0 = r4209
            long r15 = r15 + r0
            r0 = r0
            r1 = move-result
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.hashCode():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x80E3), method: com.google.zxing.common.BitArray.isRange(int, int, boolean):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x80E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0028: UNKNOWN(0x86E5), method: com.google.zxing.common.BitArray.isRange(int, int, boolean):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0028: UNKNOWN(0x86E5)'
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
    public boolean isRange(int r9, int r10, boolean r11) {
        /*
            r8 = this;
            if (r10 < r9) goto L38
            if (r9 < 0) goto L38
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x80E3)'
            r0 = move-result
            if (r10 > r0) goto L38
            r0 = 1
            if (r10 != r9) goto Lc
            return r0
            int r10 = r10 + (-1)
            int r1 = r9 / 32
            int r2 = r10 / 32
            r3 = r1
            if (r3 > r2) goto L37
            r4 = 0
            r5 = 31
            if (r3 <= r1) goto L1c
            r6 = 0
            goto L1e
            r6 = r9 & 31
            if (r3 >= r2) goto L21
            goto L22
            r5 = r5 & r10
            r7 = 2
            int r5 = r7 << r5
            int r6 = r0 << r6
            int r5 = r5 - r6
            // decode failed: Unknown instruction: '0x0028: UNKNOWN(0x86E5)'
            r0 = r1604
            r22197 = r2872
            r552 = r1298
            if (r6 == r5) goto L34
            return r4
            int r3 = r3 + 1
            goto L13
            return r0
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.isRange(int, int, boolean):boolean");
    }

    /*  JADX ERROR: Dependency scan failed at insn: 0x001A: IGET r5, r5
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.fillFieldData(SectionReader.java:195)
        	at jadx.plugins.input.dex.sections.SectionReader.getFieldRef(SectionReader.java:183)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsField(DexInsnData.java:131)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:104)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
        	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0xD0E5), method: com.google.zxing.common.BitArray.reverse():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0xD0E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0xD1E3), method: com.google.zxing.common.BitArray.reverse():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0xD1E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0011: UNKNOWN(0xD6E5), method: com.google.zxing.common.BitArray.reverse():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0011: UNKNOWN(0xD6E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001A: IGET r5, r5, method: com.google.zxing.common.BitArray.reverse():void
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.fillFieldData(SectionReader.java:195)
        	at jadx.plugins.input.dex.sections.SectionReader.getFieldRef(SectionReader.java:183)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsField(DexInsnData.java:131)
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:360)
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
    /*  JADX ERROR: Failed to decode insn: 0x0051: UNKNOWN(0xD1E3), method: com.google.zxing.common.BitArray.reverse():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0051: UNKNOWN(0xD1E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0072: UNKNOWN(0xD0E8), method: com.google.zxing.common.BitArray.reverse():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0072: UNKNOWN(0xD0E8)'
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
    public void reverse() {
        /*
            r13 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0xD0E5)'
            r0 = r33
            int[] r0 = new int[r0]
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0xD1E3)'
            r0 = move-result
            r2 = 1
            int r1 = r1 - r2
            int r1 = r1 / 32
            int r3 = r1 + 1
            r4 = 0
            r5 = 0
            if (r5 >= r3) goto L51
            // decode failed: Unknown instruction: '0x0011: UNKNOWN(0xD6E5)'
            r0 = r1604
            r26241 = r2212
            r2583 = r21845
            // decode failed: null
            long r6 = r6 & r10
            long r6 = r6 << r2
            long r6 = r6 | r8
            r8 = 2
            long r9 = r6 >> r8
            r11 = 858993459(0x33333333, double:4.24399158E-315)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 4
            long r9 = r6 >> r8
            r11 = 252645135(0xf0f0f0f, double:1.24823282E-315)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 8
            long r9 = r6 >> r8
            r11 = 16711935(0xff00ff, double:8.256793E-317)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            r8 = 16
            long r9 = r6 >> r8
            r11 = 65535(0xffff, double:3.23786E-319)
            long r9 = r9 & r11
            long r6 = r6 & r11
            long r6 = r6 << r8
            long r6 = r6 | r9
            int r8 = r1 - r5
            int r7 = (int) r6
            r0[r8] = r7
            int r5 = r5 + 1
            goto Lf
            // decode failed: Unknown instruction: '0x0051: UNKNOWN(0xD1E3)'
            r0 = move-result
            int r5 = r3 << 5
            if (r1 == r5) goto L72
            int r5 = r5 - r1
            r1 = r0[r4]
            int r1 = r1 >>> r5
            r4 = r1
            r1 = 1
            if (r1 >= r3) goto L6f
            r6 = r0[r1]
            int r7 = 32 - r5
            int r7 = r6 << r7
            r4 = r4 | r7
            int r7 = r1 + (-1)
            r0[r7] = r4
            int r4 = r6 >>> r5
            int r1 = r1 + 1
            goto L5d
            int r3 = r3 - r2
            r0[r3] = r4
            // decode failed: Unknown instruction: '0x0072: UNKNOWN(0xD0E8)'
            r0 = r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.reverse():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E5), method: com.google.zxing.common.BitArray.set(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E5)'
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
    public void set(int r5) {
        /*
            r4 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E5)'
            r0 = r475
            r32 = r580
            switch-data {319954693->0x5030598, 319954694->0x54b25b6, 319954695->0x0100, 319954696->0x40000, 319954697->0x0003, 319954698->?, 319954699->0x70005, 319954700->0x10e50000, 319954701->0x2db0008, 319954702->0x34b2002, 319954703->0x0200, 319954704->0xb0000, 319954705->0x0005, 319954706->?, 319954707->0x270005, 319954708->0x120000, 319954709->0x7127101, 319954710->0x23a735, 319954711->0x1121301, 319954712->0x4130212, 319954713->0x41350008, 319954714->0x20e90013, 319954715->0x360010, 319954716->0x438040a, 319954717->0x4d90008, 319954718->0x15120701, 319954719->0x4050498, 319954720->0x3d842b6, 319954721->0x1d80103, 319954722->?, 319954723->0x7090190, 319954724->0x24f228d, 319954725->0x7d80108, 319954726->0x31010107, 319954727->0xde28, 319954728->0x60000, 319954729->0x20002, 319954730->?, 319954731->0x220005, 319954732->0x40e30000, 319954733->0x51e3000c, 319954734->0x1033000c, 319954735->0x120015, 319954736->0x841e5, 319954737->0x20351221, 319954738->0x244000e, 319954739->0x53e50001, 319954740->0x3440008, 319954741->0x32b70003, 319954742->0x1024b, 319954743->0x10000d8, 319954744->0xf028, 319954745->0x24b0522, 319954746->0xd5b001b, 319954747->0x20700000, 319954748->0x50f3d, 319954749->0x20527, 319954750->0x30002, 319954751->?, 319954752->0x40005, 319954753->0x30700000, 319954754->0x1100ade, 319954755->0x3000e, 319954756->0x20003, 319954757->?, 319954758->0x230005, 319954759->0x10700000, 319954760->0x0f67, 319954761->0x17013d, 319954762->0x15023d, 319954763->0x1401e6, 319954764->0xc02e6, 319954765->0x1f0101d8, 319954766->0x200101db, 319954767->0x1001e6, 319954768->0x1001e3, 319954769->0x2010192, 319954770->0x2851123, 319954771->0x801e8, 319954772->0x122000e, 319954773->0x21b024b, 319954774->0x039c, 319954775->0xf3d2070, 319954776->0x1270021, 319954777->0x50000, 319954778->0x10005, 319954779->?, 319954780->0xc0005, 319954781->0x10700000, 319954782->0x0f67, 319954783->0x1401e6, 319954784->0xc02e6, 319954785->0x1003e6, 319954786->0x804e8, 319954787->0x9000e, 319954788->0x20004, 319954789->?, 319954790->0x320005, 319954791->0x220000, 319954792->0x51e3025a, 319954793->0x52e3000c, 319954794->0x2d80014, 319954795->0x1920102, 319954796->0x20700201, 319954797->0x100f83, 319954798->0x2120112, 319954799->0xc53e3, 319954800->0x1c3235, 319954801->0x54e30312, 319954802->0x43350014, 319954803->0x30e90011, 319954804->0x235000e, 319954805->0x438040a, 319954806->0x64070004, 319954807->0x74070228, 319954808->0x4e20e9, 319954809->0x3d80000, 319954810->?, 319954811->0x4e20e9, 319954812->0x2d80080, 319954813->?, 319954814->0x710e9, 319954815->0x60c0000, 319954816->0x50611, 319954817->0x0001, 319954818->?, 319954819->0xf0005, 319954820->0x40e50000, 319954821->0x210008, 319954822->0x2120112, 319954823->0x90235, 319954824->0x843e5, 319954825->0x203014b, 319954826->0x10202d8, 319954827->0xf828, 319954828->0x60000, 319954829->0x50001, 319954830->?, 319954831->0x140005, 319954832->0x220000, 319954833->0x51e30176, 319954834->0x52e30014, 319954835->0x53e3000c, 319954836->0x54e50010, 319954837->0x10e90008, 319954838->0x40000, 319954839->0x41f040c, 319954840->0x54700285, 319954841->0x32100adf, 319954842->0x20011, 319954843->0x0001, 319954844->?, 319954845->0x50005, 319954846->0x10e90000, 319954847->0x1000c, 319954848->0x11000c, 319954849->0x50000, 319954850->0x20002, 319954851->?, 319954852->0x270005, 319954853->0x40200000, 319954854->0x1120176, 319954855->0x30039, 319954856->0x41f010f, 319954857->0x30e30176, 319954858->0x42e30014, 319954859->0x20330014, 319954860->0x30e3001a, 319954861->0x42e3000c, 319954862->0x2033000c, 319954863->0x30e30014, 319954864->0x42e30010, 319954865->0x20330010, 319954866->0x30e5000e, 319954867->0x44e50008, 319954868->0x20710008, 319954869->0x400fb4, 319954870->0x438040a, 319954871->0x14120004, 319954872->0x10f040f, 319954873->0x60000, 319954874->0x0003, 319954875->?, 319954876->0x140005, 319954877->0x30e30000, 319954878->0x5920010, 319954879->0xdb0005, 319954880->0x5b02004, 319954881->0x830e5, 319954882->0x5000144, 319954883->0x1f0404dd, 319954884->0x4981212, 319954885->0x14b70402, 319954886->0x500044b, 319954887->0x40000, 319954888->0x0003, 319954889->?, 319954890->0x160005, 319954891->0x10e30000, 319954892->0x3920010, 319954893->0xdb0003, 319954894->0x3b02002, 319954895->0x810e5, 319954896->0x3000344, 319954897->0x1f0202dd, 319954898->0x203029a, 319954899->0x32b51312, 319954900->0x30238, 319954901->0x212030f, 319954902->0x7020f, 319954903->0x0001, 319954904->?, 319954905->0x330005, 319954906->0x60e50000, 319954907->0x210008, 319954908->0x10b11112, 319954909->0xb003a, 319954910->0x862e5, 319954911->0x20244, 319954912->0x50239, 319954913->?, 319954914->0x3bf628, 319954915->0x120004, 319954916->0x62e30011, 319954917->0x3930010, 319954918->0x2940200, 319954919->0x2e00200, 319954920->0x64e50502, 319954921->0x440008, 319954922->0x4130004, 319954923->0x59a001f, 319954924->0x5390400, 319954925->0x4d80005, 319954926->?, 319954927->0x201242b0, 319954928->0x2850023, 319954929->0x24b0412, 319954930->0x34b0400, 319954931->0x110100, 319954932->0xd0000, 319954933->0x0001, 319954934->?, 319954935->0x6c0005, 319954936->?, 319954937->?, 319954938->?, 319954939->0x15010312, 319954940->0x101f412, 319954941->?, 319954942->0x6035000c, 319954943->0x46010046, 319954944->0x12012401, 319954945->?, 319954946->0x71350010, 319954947->?, 319954948->0x7920008, 319954949->0x17b00007, 319954950->0x7080744, 319954951->0x2c0738, 319954952->0x35035, 319954953->0x60370501, 319954954->0x6010003, 319954955->0x50108e0, 319954956->0x1f0913, 319954957->0x102835, 319954958->0xbd90a12, 319954959->0xb981f0a, 319954960->0xb390b07, 319954961->0xad80005, 319954962->?, 319954963->0x2a358ab0, 319954964->?, 319954965->0x1f080ad8, 319954966->0xe4a37, 319954967->0x9070a9a, 319954968->0x50a39, 319954969->?, 319954970->0x790fa28, 319954971->0x47370908, 319954972->0x74010003, 319954973->0x10101d8, 319954974->0xd8c728, 319954975->0x21010100, 319954976->0x64014201, 319954977->0x1234b928, 319954978->0x54350018, 319954979->0x14280003, 319954980->0x234012, 319954981->0x14b0285, 319954982->0x13120300, 319954983->0x300054b, 319954984->0x12b12612, 319954985->0x24b32b0, 319954986->0x31120600, 319954987->0x34b054b1, 319954988->0x100044b, 319954989->0x120011, 319954990->0x20011, 319954991->0x0001, 319954992->?, 319954993->0x30005, 319954994->0x10e30000, 319954995->0xf000c, 319954996->0x70000, 319954997->0x0001, 319954998->?, 319954999->0x330005, 319955000->0x120000, 319955001->0x62e50112, 319955002->0x23210008, 319955003->0x93135, 319955004->0x1020244, 319955005->0x50239, 319955006->0x10101d8, 319955007->0x62e5f528, 319955008->0x23210008, 319955009->0x43133, 319955010->0x110012, 319955011->0x1063e3, 319955012->0x3010493, 319955013->0x3010394, 319955014->0x50303e0, 319955015->0x1020144, 319955016->0x5d90212, 319955017->0x5981f02, 319955018->0x5390501, 319955019->0x2d80005, 319955020->?, 319955021->0x211223b0, 319955022->0x2851123, 319955023->0x1034b, 319955024->0x44b1012, 319955025->0x1110001, 319955026->0x20000, 319955027->0x0001, 319955028->?, 319955029->0x30005, 319955030->0x10e30000, 319955031->0xf0014, 319955032->0x30000, 319955033->0x10001, 319955034->?, 319955035->0x190005, 319955036->0x20e30000, 319955037->0x1da0014, 319955038->0x1b01f00, 319955039->0x1f0101da, 319955040->0xc20e3, 319955041->0x1da01b0, 319955042->0x20e31f01, 319955043->0x1b00010, 319955044->0x1f0101da, 319955045->0x820e5, 319955046->0xfbb1071, 319955047->0xa0000, 319955048->0x10f01b0, 319955049->0x60000, 319955050->0x20001, 319955051->?, 319955052->0x340005, 319955053->0x10e90000, 319955054->0x50014, 319955055->0x10e9000a, 319955056->0x50011, 319955057->0x222010a, 319955058->0x20700175, 319955059->0x20ac5, 319955060->0x1750322, 319955061->0xac52070, 319955062->0x120003, 319955063->0x10104d8, 319955064->0x20404db, 319955065->0x1c4035, 319955066->0x1230e9, 319955067->0x20c0205, 319955068->?, 319955069->0x30e904b1, 319955070->0x3450012, 319955071->0x10e9030c, 319955072->0x20017, 319955073->0x1710e9, 319955074->0x30e90003, 319955075->0x3050018, 319955076->0x1830e9, 319955077->0xd80245, 319955078->?, 319955079->0x60000, 319955080->0x0003, 319955081->?, 319955082->0x140005, 319955083->0x30e30000, 319955084->0x5920010, 319955085->0xdb0005, 319955086->0x5b02004, 319955087->0x830e5, 319955088->0x5000144, 319955089->0x1f0404dd, 319955090->0x4981212, 319955091->0x14b60402, 319955092->0x500044b, 319955093->0xc0000, 319955094->0x20005, 319955095->?, 319955096->0x4c0005, 319955097->0x93a0000, 319955098->0x83a0043, 319955099->0xb3d0041, 319955100->0xa3d0036, 319955101->?, 319955102->0x70e39bb0, 319955103->0xb36000c, 319955104->0x70e30025, 319955105->0xa360014, 319955106->?, 319955107->0x70e3001e, 319955108->0x920010, 319955109->?, 319955110->0x14a135, 319955111->0x872e5, 319955112->0x200103db, 319955113->0x44403b0, 319955114->0x5dd0302, 319955115->0x16121f01, 319955116->0x5060598, 319955117->0x44b54b6, 319955118->0x1d80302, 319955119->?, 319955120->0x10909d8, 319955121->0xe328, 319955122->0x24b0822, 319955123->0xe17091b, 319955124->0x20700000, 319955125->0x980f3d, 319955126->0x8220827, 319955127->0x91b024b, 319955128->0x06e3, 319955129->0xf3d2070, 319955130->0x8270098, 319955131->0x24b0822, 319955132->0xaed091b, 319955133->0x20700000, 319955134->0x980f3d, 319955135->0x60827, 319955136->0x50003, 319955137->?, 319955138->0xf0005, 319955139->0x10e90000, 319955140->0x50011, 319955141->0x30e5050c, 319955142->0x31e30008, 319955143->0x4920010, 319955144->0x2120104, 319955145->0xf8a5171, 319955146->0x4025, 319955147->0x30000, 319955148->0x0001, 319955149->?, 319955150->0xb0005, 319955151->0x1b0000, 319955152->0x0fe2, 319955153->0x2b011b, 319955154->0x30e90000, 319955155->0x1020019, 319955156->0x11000c, 319955157->0x40000, 319955158->0x40003, 319955159->?, 319955160->0x80005, 319955161->0x1b0000, 319955162->0x000d, 319955163->0xae04070, 319955164->0x20c0321, 319955165->0x20211, 319955166->0x10002, 319955167->?, 319955168->0x60005, 319955169->0x10700000, 319955170->0x0f67, 319955171->0x801e8, 319955172->0x3000e, 319955173->0x0001, 319955174->?, 319955175->0xc0005, 319955176->0x20e50000, 319955177->0x210008, 319955178->0x1021e3, 319955179->0xda10b1, 319955180->0x21e30800, 319955181->0x10b1000c, 319955182->0x2000f, 319955183->0x0001, 319955184->?, 319955185->0x30005, 319955186->0x10e30000, 319955187->0xf000c, 319955188->0x20000, 319955189->0x0001, 319955190->?, 319955191->0x30005, 319955192->0x10e30000, 319955193->0xf0010, 319955194->0xa0000, 319955195->0x20002, 319955196->?, 319955197->0x720005, 319955198->0x93d0000, 319955199->0x130068, 319955200->0x9360020, 319955201->0x10e90064, 319955202->0x8000b, 319955203->0x936000a, 319955204->?, 319955205->0x112000c, 319955206->0xff0213, 319955207->0x80313, 319955208->0x29003d, 319955209->0x80000d9, 319955210->0x40935, 319955211->0x2289401, 319955212->0x40b10401, 319955213->0x80405d9, 319955214->0x5020599, 319955215->?, 319955216->?, 319955217->0x6480010, 319955218->0x65b50706, 319955219->0x50099, 319955220->?, 319955221->0x45b0000c, 319955222->0xc85e6, 319955223->0xc84e3, 319955224->0xa3433, 319955225->0xc81e6, 319955226->0x10707d8, 319955227->0x1087e6, 319955228->0x120228, 319955229->0x2a093d, 319955230->0x133934, 319955231->0x80000e0, 319955232->0x881e5, 319955233->0x1084e3, 319955234->0x4010148, 319955235->0x10b621b5, 319955236->0x10404d8, 319955237->0x1084e6, 319955238->?, 319955239->0x93dee28, 319955240->?, 319955241->0x3020199, 319955242->?, 319955243->0x882e5, 319955244->0x1084e3, 319955245->0x4020248, 319955246->0x31b921b5, 319955247->?, 319955248->?, 319955249->0xc81e6, 319955250->0x22000f, 319955251->0x1071024b, 319955252->0x90f7e, 319955253->0x2070090c, 319955254->0x900f3d, 319955255->0x100027, 319955256->0x50000, 319955257->?, 319955258->0x3100005, 319955259->0x220000, 319955260->0x21120178, 319955261->0x2851223, 319955262->0x2f30226, 319955263->0x3120000, 319955264->0x2ca3423, 319955265->0x582051b, 319955266->0x54700000, 319955267->0x23500afb, 319955268->0x12540069, 319955269->0x1780022, 319955270->0x2851223, 319955271->0x2e90226, 319955272->0x41b0000, 319955273->0x0724, 319955274->0x2ca1024, 319955275->0x40c0004, 319955276->0x61b1512, 319955277->0x0733, 319955278->0xafb5470, 319955279->0x692560, 319955280->0x221257, 319955281->0x21b0178, 319955282->0x072b, 319955283->0x2ca1024, 319955284->0x20c0002, 319955285->0x61b4412, 319955286->0x073a, 319955287->0xafa5270, 319955288->0x694160, 319955289->0x22125e, 319955290->0x21b0178, 319955291->0x072c, 319955292->0x2ca1024, 319955293->0x20c0002, 319955294->0x71b5612, 319955295->0x073b, 319955296->0x52703812, 319955297->0x68700afa, 319955298->0x125f0069, 319955299->0x1780022, 319955300->0x72d021b, 319955301->0x10240000, 319955302->0x202ca, 319955303->0x6712020c, 319955304->0x73c081b, 319955305->0x52700000, 319955306->0x74800afa, 319955307->0x12600069, 319955308->0x1780022, 319955309->0x72e021b, 319955310->0x10240000, 319955311->0x202ca, 319955312->0x7812020c, 319955313->0x73d091b, 319955314->0x52700000, 319955315->?, 319955316->0x12610069, 319955317->0x1780022, 319955318->0x72f021b, 319955319->0x10240000, 319955320->0x202ca, 319955321->0x913020c, 319955322->0xa1b0008, 319955323->0x073e, 319955324->0xafa5270, 319955325->0x6997a0, 319955326->0x221262, 319955327->0x21b0178, 319955328->0x0730, 319955329->0x2ca1024, 319955330->0x20c0002, 319955331->0x90a13, 319955332->0x73f0b1b, 319955333->0x52700000, 319955334->?, 319955335->0x12630069, 319955336->0x1780022, 319955337->0x731021b, 319955338->0x10240000, 319955339->0x202ca, 319955340->0xb13020c, 319955341->0xc1b000a, 319955342->0x0740, 319955343->0xafa5270, 319955344->0x69b9c0, 319955345->0x221264, 319955346->0x21b0178, 319955347->0x0732, 319955348->0x2ca1024, 319955349->0x20c0002, 319955350->0xb0c13, 319955351->0x7410d1b, 319955352->0x52700000, 319955353->?, 319955354->0x12650069, 319955355->0x1780022, 319955356->0x725021b, 319955357->0x10240000, 319955358->0x202ca, 319955359->0xd13020c, 319955360->0xe1b000c, 319955361->0x0734, 319955362->0xafa5270, 319955363->0x69dbe0, 319955364->0x221258, 319955365->0x21b0178, 319955366->0x0726, 319955367->0x2ca1024, 319955368->0x20c0002, 319955369->0xd0e13, 319955370->0x7350f1b, 319955371->0x52700000, 319955372->?, 319955373->0x12590069, 319955374->0x1780022, 319955375->0x727021b, 319955376->0x10240000, 319955377->0x202ca, 319955378->0xf13020c, 319955379->0xc1b000f, 319955380->0x0736, 319955381->0xafa5270, 319955382->0x69fdc0, 319955383->0x22125a, 319955384->0x21b0178, 319955385->0x0728, 319955386->0x2ca1024, 319955387->0x20c0002, 319955388->0x100c13, 319955389->0x7370d1b, 319955390->0x52700000, 319955391->?, 319955392->0x125b0069, 319955393->0x1780022, 319955394->0x729021b, 319955395->0x10240000, 319955396->0x202ca, 319955397->0xd1b020c, 319955398->0x0738, 319955399->0xe0e13, 319955400->0x110b13, 319955401->0xafa5270, 319955402->0x69bed0, 319955403->0x22125c, 319955404->0x21b0178, 319955405->0x072a, 319955406->0x2ca1024, 319955407->0x20c0002, 319955408->0x7390b1b, 319955409->0xd130000, 319955410->0x52700012, 319955411->?, 319955412->0x125d0069, 319955413->0x1780022, 319955414->0xd58021b, 319955415->0x10240000, 319955416->0x202ca, 319955417->0xb1b020c, 319955418->0x0d13, 319955419->0x140d13, 319955420->0xafa5270, 319955421->0x69dcb0, 319955422->0x221267, 319955423->0x21b0178, 319955424->0x201e, 319955425->0x2ca1024, 319955426->0x20c0002, 319955427->0x57e0b1b, 319955428->0xd130000, 319955429->0xe130011, 319955430->0x52700015, 319955431->?, 319955432->0x12500069, 319955433->0x1780022, 319955434->0x201f021b, 319955435->0x10240000, 319955436->0x202ca, 319955437->0xb1b020c, 319955438->0x057f, 319955439->0x120d13, 319955440->0x160e13, 319955441->0xafa5270, 319955442->0x69edb0, 319955443->0x221251, 319955444->0x21b0178, 319955445->0x2020, 319955446->0x2ca1024, 319955447->0x20c0002, 319955448->0x5800b1b, 319955449->0xd130000, 319955450->0xe130013, 319955451->0x52700017, 319955452->?, 319955453->0x12520069, 319955454->0x1780022, 319955455->0x2021021b, 319955456->0x10240000, 319955457->0x202ca, 319955458->0xb1b020c, 319955459->0x0581, 319955460->0x140d13, 319955461->0x180e13, 319955462->0xafa5270, 319955463->0x69edb0, 319955464->0x221253, 319955465->0x21b0178, 319955466->0x0e9f, 319955467->0xea50b1b, 319955468->0x20240000, 319955469->0xb202ca, 319955470->0xb1b020c, 319955471->0x0ea6, 319955472->0x150d13, 319955473->0x190e13, 319955474->0xafa5270, 319955475->0x69edb0, 319955476->0x221269, 319955477->0x21b0178, 319955478->0x0ea0, 319955479->0x2ca1024, 319955480->0x20c0002, 319955481->0xea10b1b, 319955482->0xd130000, 319955483->0xe130016, 319955484->0x5270001a, 319955485->?, 319955486->0x12680069, 319955487->0x1780022, 319955488->0x2851223, 319955489->0x13d0226, 319955490->0xb1b0000, 319955491->0x0e99, 319955492->0x2ca1024, 319955493->0xb0c000b, 319955494->0x1ba0d1b, 319955495->0xe130000, 319955496->0x5b700017, 319955497->0x2ed00afb, 319955498->0x124e0069, 319955499->0x1780022, 319955500->0x38e021b, 319955501->0xb130000, 319955502->0xd130018, 319955503->0x4070001c, 319955504->?, 319955505->0x124f0069, 319955506->0x1780022, 319955507->0x695021b, 319955508->0xb1b0000, 319955509->0x062b, 319955510->0x6960d1b, 319955511->0x30240000, 319955512->0xdb202ca, 319955513->0xb1b020c, 319955514->0x0694, 319955515->0x190d13, 319955516->0x1d0e13, 319955517->0xafa5270, 319955518->0x69edb0, 319955519->0x221256, 319955520->0x21b0178, 319955521->0x062a, 319955522->0x2ca1024, 319955523->0x20c0002, 319955524->0x62d0b1b, 319955525->0xd130000, 319955526->0xe13001a, 319955527->0x5270001e, 319955528->?, 319955529->0x12550069, 319955530->0x1b0013, 319955531->0x2a80023, 319955532->0x12540262, 319955533->0x300024d, 319955534->0x12570262, 319955535->0x500024d, 319955536->0x125e0262, 319955537->0x100024d, 319955538->0x125f0162, 319955539->0x14d3212, 319955540->0x1620200, 319955541->0x14d1260, 319955542->0x1620400, 319955543->0x14d1261, 319955544->0x1620600, 319955545->0x14d1262, 319955546->0x1620700, 319955547->0x14d1263, 319955548->0x1620800, 319955549->0x14d1264, 319955550->0x1620900, 319955551->0x14d1265, 319955552->0x1620a00, 319955553->0x2131258, 319955554->0x14d000a, 319955555->0x1620200, 319955556->0x2131259, 319955557->0x14d000b, 319955558->0x1620200, 319955559->0x213125a, 319955560->0x14d000c, 319955561->0x1620200, 319955562->0x213125b, 319955563->0x14d000d, 319955564->0x1620200, 319955565->0x213125c, 319955566->0x14d000e, 319955567->0x1620200, 319955568->0x14d125d, 319955569->0x1620f00, 319955570->0x14d1267, 319955571->0x1620c00, 319955572->0x2131250, 319955573->0x14d0011, 319955574->0x1620200, 319955575->0x2131251, 319955576->0x14d0012, 319955577->0x1620200, 319955578->0x2131252, 319955579->0x14d0013, 319955580->0x1620200, 319955581->0x2131253, 319955582->0x14d0014, 319955583->0x1620200, 319955584->0x2131269, 319955585->0x14d0015, 319955586->0x1620200, 319955587->0x2131268, 319955588->0x14d0016, 319955589->0x1620200, 319955590->0x213124e, 319955591->0x14d0017, 319955592->0x1620200, 319955593->0x213124f, 319955594->0x14d0018, 319955595->0x1620200, 319955596->0x2131256, 319955597->0x14d0019, 319955598->0x1620200, 319955599->0x2131255, 319955600->0x14d001a, 319955601->0x690200, 319955602->0x22124d, 319955603->0x10700271, 319955604->0x0fd0, 319955605->0x126a0069, 319955606->0x2710022, 319955607->0xfd01070, 319955608->0x690000, 319955609->0x711266, 319955610->0x0b00, 319955611->0x121000c, 319955612->0x12350212, 319955613->0x4460034, 319955614->0x45e50200, 319955615->0x56210014, 319955616->0x67350712, 319955617->0x8440010, 319955618->0x9620705, 319955619->0x1071126a, 319955620->0x80f4b, 319955621->0x3072080c, 319955622->0x4890ff5, 319955623->0x10707d8, 319955624->0x562f128, 319955625->0x10e91266, 319955626->0x4000e, 319955627->0x3072060c, 319955628->0x4650ff5, 319955629->0x1045e5, 319955630->0x7125621, 319955631->0xc6735, 319955632->0x7050846, 319955633->0x12660962, 319955634->0xff53072, 319955635->0x7d80489, 319955636->?, 319955637->0x10202d8, 319955638->0xcd28, 319955639->0x3000000, 319955640->0x20004, 319955641->0x0000, 319955642->0x20000, 319955643->0x3000000, 319955644->0x20004, 319955645->0x10000, 319955646->0x30000, 319955647->0x3000000, 319955648->0x20004, 319955649->0x1b0000, 319955650->0xaa0000, 319955651->0x60000, 319955652->0x50004, 319955653->?, 319955654->0xc0005, 319955655->0x10120000, 319955656->0x2850023, 319955657->0x54b0112, 319955658->0x15230100, 319955659->0x557002ca, 319955660->0x4320afb, 319955661->0x5000e, 319955662->0x30005, 319955663->?, 319955664->0xe0005, 319955665->0x30700000, 319955666->0x2100f2e, 319955667->0x11231112, 319955668->0x2120285, 319955669->0x201034b, 319955670->0x1401e8, 319955671->0x1004e8, 319955672->0x5000e, 319955673->0x30005, 319955674->?, 319955675->0x80005, 319955676->0x30700000, 319955677->0x2100f2e, 319955678->0x1403e8, 319955679->0x1004e8, 319955680->0x2000e, 319955681->0x20001, 319955682->?, 319955683->0x90005, 319955684->0x620000, 319955685->0x20721266, 319955686->0x100ff4, 319955687->0x11f010c, 319955688->0x1110178, 319955689->0x20000, 319955690->0x20001, 319955691->?, 319955692->0x180005, 319955693->0x13a0000, 319955694->0x130013, 319955695->0x1350384, 319955696->0x62000f, 319955697->0x1071126a, 319955698->0x10f4b, 319955699->0x2072010c, 319955700->0x100ff4, 319955701->0x11f010c, 319955702->0x1110178, 319955703->0xa100071, 319955704->0x10c0000, 319955705->0x20127, 319955706->0x20001, 319955707->?, 319955708->0x90005, 319955709->0x1c0000, 319955710->0x20710178, 319955711->0x100f30, 319955712->0x11f010c, 319955713->0x1110178, 319955714->0x10000, 319955715->0x0000, 319955716->?, 319955717->0x90005, 319955718->0x620000, 319955719->0x10e9124d, 319955720->0x0000, 319955721->0x1f000c, 319955722->0x1102a8, 319955723->0x30000, 319955724->0x0001, 319955725->?, 319955726->0x60005, 319955727->0x20e50000, 319955728->0x1120014, 319955729->0x1000044, 319955730->0xc000f, 319955731->0x70005, 319955732->?, 319955733->0xb0005, 319955734->?, 319955735->0x7007f612, 319955736->?, 319955737->?, 319955738->0xb020776, 319955739->0xe0000, 319955740->0x70000, 319955741->0x10007, 319955742->?, 319955743->0x190005, 319955744->0x10700000, 319955745->0x0f67, 319955746->0x1401e8, 319955747->0x40139, 319955748->0x4280112, 319955749->0x1da1121, 319955750->0x1e60801, 319955751->0x2e8001c, 319955752->0x3e80018, 319955753->0x4e80008, 319955754->0x6e6000c, 319955755->0x5e60020, 319955756->0xe0024, 319955757->0x20000, 319955758->0x0001, 319955759->?, 319955760->0x30005, 319955761->0x10e50000, 319955762->0x110008, 319955763->0x20000, 319955764->0x0001, 319955765->?, 319955766->0x30005, 319955767->0x10e50000, 319955768->0x11000c, 319955769->0x20000, 319955770->0x0001, 319955771->?, 319955772->0x30005, 319955773->0x10e30000, 319955774->0xf001c, 319955775->0x20000, 319955776->0x0001, 319955777->?, 319955778->0x30005, 319955779->0x10e50000, 319955780->0x110010, 319955781->0x20000, 319955782->0x0001, 319955783->?, 319955784->0x30005, 319955785->0x10e50000, 319955786->0x110014, 319955787->0x20000, 319955788->0x0001, 319955789->?, 319955790->0x30005, 319955791->0x10e30000, 319955792->0xf0020, 319955793->0x20000, 319955794->0x0001, 319955795->?, 319955796->0x30005, 319955797->0x10e30000, 319955798->0xf0024, 319955799->0x20000, 319955800->0x0001, 319955801->?, 319955802->0x30005, 319955803->0x10e50000, 319955804->0x110018, 319955805->0x20000, 319955806->0x0001, 319955807->?, 319955808->0xc0005, 319955809->0x10e30000, 319955810->0x3a0020, 319955811->0x10e30008, 319955812->0x3a0024, 319955813->0x10120004, 319955814->0x12000f, 319955815->0x2000f, 319955816->0x0002, 319955817->0x0000, 319955818->0x10000, 319955819->0x0000, 319955820->0x20000, 319955821->0x0002, 319955822->0x0000, 319955823->0x10000, 319955824->0x0000, 319955825->0x20000, 319955826->0x0002, 319955827->?, 319955828->0x30005, 319955829->0x1e60000, 319955830->0x001c, 319955831->0x20000, 319955832->0x0002, 319955833->?, 319955834->0x30005, 319955835->0x1e80000, 319955836->0x0010, 319955837->0x10000, 319955838->0x10001, 319955839->?, 319955840->0x40005, 319955841->0x10700000, 319955842->0x0b1e, 319955843->0x190000, 319955844->0x100014, 319955845->?, 319955846->0xd0005, 319955847->0x10770000, 319955848->0x90b2c, 319955849->0x5107000c, 319955850->0x73016207, 319955851->0x50e98401, 319955852->?, 319955853->0x11000c, 319955854->0xd0000, 319955855->0x30005, 319955856->?, 319955857->0x530005, 319955858->0xa3d0000, 319955859->0xb3d004e, 319955860->0x22004c, 319955861->0x30700176, 319955862->0xba00ade, 319955863->0x20a0ada, 319955864->0x284aa23, 319955865->0x2120112, 319955866->0x3eb235, 319955867->0x2482a321, 319955868->0x3f000515, 319955869->0x61254c6, 319955870->0xf3635, 319955871->0x20607db, 319955872->0x57c67782, 319955873->0x60a074b, 319955874->0x10607d8, 319955875->0x70a044b, 319955876->0x20606d8, 319955877->0x20e9f228, 319955878->0xac000d, 319955879->0xc142071, 319955880->0x41200a9, 319955881->0x1d3435, 319955882->0x40a0544, 319955883->0x6d85587, 319955884->0x6440104, 319955885->0x6687060a, 319955886->0xe30e9, 319955887->0x50a0659, 319955888->0x70538, 319955889->0x20405db, 319955890->0x1630e9, 319955891->0x4d80250, 319955892->?, 319955893->0xa2a0071, 319955894->0x90c0000, 319955895->0x2d80927, 319955896->?, 319955897->0x710011, 319955898->0x0a2a, 319955899->0x927090c, 319955900->0x2f0000, 319955901->0x130000, 319955902->0x1010001, 319955903->0x4504b9, 319955904->0x30000, 319955905->0x10003, 319955906->?, 319955907->0x80005, 319955908->0x10700000, 319955909->0x0f67, 319955910->0x801e8, 319955911->0xc02e8, 319955912->0x2000e, 319955913->0x0001, 319955914->?, 319955915->0x30005, 319955916->0x10e50000, 319955917->0x110008, 319955918->0x20000, 319955919->0x0001, 319955920->?, 319955921->0x30005, 319955922->0x10e50000, 319955923->0x11000c, 319955924->0x10000, 319955925->0x0000, 319955926->?, 319955927->0x60005, 319955928->0x120000, 319955929->0x2810023, 319955930->0x12770069, 319955931->0x20000, 319955932->0x20002, 319955933->?, 319955934->0xe0005, 319955935->0x20700000, 319955936->0x1009eb, 319955937->0x12770162, 319955938->0x1001e8, 319955939->0x200113, 319955940->0x2851123, 319955941->0xc01e8, 319955942->0xa000e, 319955943->0x0001, 319955944->?, 319955945->0x5a0005, 319955946->?, 319955947->0x2120112, 319955948->0x4120312, 319955949->0x2350512, 319955950->0x6440012, 319955951->0x36370209, 319955952->0x3440005, 319955953->0x25010209, 319955954->0x2090644, 319955955->0x44637, 319955956->0x2090444, 319955957->0x10202d8, 319955958->0x212ef28, 319955959->0x1350312, 319955960->0x6910011, 319955961->0x7440501, 319955962->0x7920109, 319955963->0x7920607, 319955964->0x37370607, 319955965->0x12010004, 319955966->0x1d87301, 319955967->?, 319955968->0x52537, 319955969->0x25015801, 319955970->0x1918201, 319955971->0xdb0502, 319955972->0x1371000, 319955973->0xd80021, 319955974->?, 319955975->?, 319955976->0x175037, 319955977->0x5000691, 319955978->0x6060692, 319955979->0x20791, 319955980->0x7060692, 319955981->0x90744, 319955982->0x7040791, 319955983->0x7060692, 319955984->0x43637, 319955985->0x63010101, 319955986->?, 319955987->0x9e0ea28, 319955988->0x90f0301, 319955989->0xa2a0071, 319955990->0x90c0000, 319955991->0x40927, 319955992->0x0002, 319955993->?, 319955994->0x170005, 319955995->0x20e50000, 319955996->0x210010, 319955997->0x63035, 319955998->0x2813323, 319955999->0x1023e8, 319956000->0x120312, 319956001->0x200113, 319956002->0x91035, 319956003->0xc21e5, 319956004->0x1034b, 319956005->0x10000d8, 319956006->0xf628, 319956007->0x30000, 319956008->0x20002, 319956009->?, 319956010->0x60005, 319956011->0x220000, 319956012->0x2070017c, 319956013->0x200b17, 319956014->0xd0011, 319956015->0x30001, 319956016->?, 319956017->0x5f0005, 319956018->0x10e90000, 319956019->0xc000f, 319956020->0x10e9000c, 319956021->0x000e, 319956022->0x10e9010a, 319956023->0x000b, 319956024->0x322020a, 319956025->0x30700176, 319956026->0x2130ade, 319956027->0xb1c2070, 319956028->?, 319956029->0x1512000c, 319956030->0x57121612, 319956031->0x237635, 319956032->0x6020892, 319956033->?, 319956034->0x30e90010, 319956035->0x980000d, 319956036->0x9e0080c, 319956037->0x79b30201, 319956038->0x50107db, 319956039->0x109735, 319956040->0x7080a48, 319956041->0xffaad5, 319956042->0x30a0ae1, 319956043->0xa040b44, 319956044->0xb4b5bb0, 319956045->0x7d80a04, 319956046->?, 319956047->0x10606d8, 319956048->0x1071dd28, 319956049->0x40b19, 319956050->0x10e9040a, 319956051->0x000c, 319956052->0x512000c, 319956053->0x26350612, 319956054->0x7920018, 319956055->0x8120106, 319956056->0x101835, 319956057->0x8070990, 319956058->0x9000948, 319956059->0xff99d5, 319956060->0x54935, 319956061->0x1630e9, 319956062->0x8d80683, 319956063->?, 319956064->0x10606d8, 319956065->0x311e928, 319956066->0xc0000, 319956067->0x20003, 319956068->?, 319956069->0x710005, 319956070->0x10e90000, 319956071->0x9000f, 319956072->0x10e9000c, 319956073->0x000e, 319956074->0xb38010a, 319956075->0x10e9000d, 319956076->0xb0014, 319956077->0x1235020a, 319956078->0x5280003, 319956079->0xe10e9, 319956080->0x628000b, 319956081->0x1750b22, 319956082->0xac52070, 319956083->0x2070001b, 319956084->0x190b1c, 319956085->0x1092e5, 319956086->0xd30e9, 319956087->0xa0c02a0, 319956088->0xc90e5, 319956089->0x3120212, 319956090->0x15123412, 319956091->0x101335, 319956092->0x30a0648, 319956093->0xff66d5, 319956094->0x30604e1, 319956095->0x4000644, 319956096->0x64b56b0, 319956097->0x3d80400, 319956098->?, 319956099->0xb191071, 319956100->0xa0000, 319956101->0x104135, 319956102->0x311235, 319956103->0x20a0348, 319956104->0xff33d5, 319956105->0x50335, 319956106->0x1820e9, 319956107->0x2d8002b, 319956108->?, 319956109->0x20a0248, 319956110->0xff22d5, 319956111->0x50a0348, 319956112->0xff33d5, 319956113->0x12122401, 319956114->?, 319956115->0x176235, 319956116->0x10206d8, 319956117->0x60a0748, 319956118->0xff77d5, 319956119->0x20308e0, 319956120->0x78b148b1, 319956121->0x20808db, 319956122->0x50835, 319956123->0x1820e9, 319956124->0x3401002b, 319956125->0x73016201, 319956126->0xb11e828, 319956127->0x10000, 319956128->0x10000, 319956129->?, 319956130->0x80005, 319956131->0x220000, 319956132->0x1070017a, 319956133->0x0b10, 319956134->0x127a0069, 319956135->0x10000, 319956136->0x10001, 319956137->?, 319956138->0x40005, 319956139->0x10700000, 319956140->0x0f67, 319956141->0xb0000, 319956142->0x0002, 319956143->?, 319956144->0x860005, 319956145->0x10e90000, 319956146->0x90014, 319956147->0x10e9000a, 319956148->0x90011, 319956149->0x112090a, 319956150->0x3121212, 319956151->?, 319956152->?, 319956153->0x395335, 319956154->0x370438, 319956155->0x30a0444, 319956156->0x5d84487, 319956157->0x8440103, 319956158->?, 319956159->0x287434, 319956160->0x260436, 319956161->0x247834, 319956162->0x229836, 319956163->0x67433, 319956164->0x30a064b, 319956165->0xa281412, 319956166->0x80433, 319956167->?, 319956168->0x44b4482, 319956169->?, 319956170->0x78330412, 319956171->0x64b0006, 319956172->0x1412050a, 319956173->?, 319956174->0x4d80008, 319956175->0x4482ff09, 319956176->0x50a044b, 319956177->0x3d8f728, 319956178->?, 319956179->0xa2a0071, 319956180->0x90c0000, 319956181->?, 319956182->?, 319956183->0x33a1412, 319956184->0x4380039, 319956185->0x4440037, 319956186->0x4487030a, 319956187->0x10305d8, 319956188->0x50a0844, 319956189->0x74348887, 319956190->0x4360028, 319956191->0x78340026, 319956192->?, 319956193->0x74330022, }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.set(int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.common.BitArray.setBulk(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    public void setBulk(int r2, int r3) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = r731
            r32 = r843
            switch-data {}
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.setBulk(int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x20E9), method: com.google.zxing.common.BitArray.toBytes(int, byte[], int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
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
    public void toBytes(int r7, byte[] r8, int r9, int r10) {
        /*
            r6 = this;
            r0 = 0
            r1 = r7
            r7 = 0
            if (r7 >= r10) goto L26
            r3 = r1
            r1 = 0
            r2 = 0
            r4 = 8
            if (r1 >= r4) goto L1d
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
            return r0
            if (r0 > r0) goto L418
            if (r4 == 0) goto L18
            int r4 = 7 - r1
            r5 = 1
            int r4 = r5 << r4
            r2 = r2 | r4
            int r3 = r3 + 1
            int r1 = r1 + 1
            goto L8
            int r1 = r9 + r7
            byte r2 = (byte) r2
            r8[r1] = r2
            int r7 = r7 + 1
            r1 = r3
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.toBytes(int, byte[], int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E3), method: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x51E3), method: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x51E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x41E5), method: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x41E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x53E5), method: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x53E5)'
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
    public void xor(com.google.zxing.common.BitArray r5) {
        /*
            r4 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x51E3)'
            r0 = move-result
            if (r0 != r1) goto L19
            r0 = 0
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x41E5)'
            r0 = r4641
            if (r0 >= r2) goto L18
            r2 = r1[r0]
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x53E5)'
            r0 = r836
            r12983 = r587
            r0 = r0
            int r0 = r0 + 1
            goto L7
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Sizes don't match"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.BitArray.xor(com.google.zxing.common.BitArray):void");
    }

    private static int[] makeArray(int i) {
        return new int[(i + 31) / 32];
    }
}
