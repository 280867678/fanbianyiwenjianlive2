package com.google.zxing.maxicode;

import com.google.zxing.Reader;
import com.google.zxing.ResultPoint;
import com.google.zxing.maxicode.decoder.Decoder;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class MaxiCodeReader implements Reader {
    private static final ResultPoint[] NO_POINTS = new ResultPoint[0];
    private final Decoder decoder;

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.maxicode.MaxiCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix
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
    /*  JADX ERROR: Failed to decode insn: 0x0035: UNKNOWN(0x30E9), method: com.google.zxing.maxicode.MaxiCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0035: UNKNOWN(0x30E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x003B: UNKNOWN(0x30E9), method: com.google.zxing.maxicode.MaxiCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003B: UNKNOWN(0x30E9)'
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
    private static com.google.zxing.common.BitMatrix extractPureBits(com.google.zxing.common.BitMatrix r14) throws com.google.zxing.NotFoundException {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            return r0
            return
            r0 = move-result
            if (r0 == 0) goto L45
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r3 = r0[r3]
            r4 = 2
            r5 = r0[r4]
            r6 = 3
            r0 = r0[r6]
            com.google.zxing.common.BitMatrix r6 = new com.google.zxing.common.BitMatrix
            r7 = 33
            r8 = 30
            r6.<init>(r8, r7)
            r9 = 0
            if (r9 >= r7) goto L44
            int r10 = r9 * r0
            int r11 = r0 / 2
            int r10 = r10 + r11
            int r10 = r10 / r7
            int r10 = r10 + r3
            r11 = 0
            if (r11 >= r8) goto L41
            int r12 = r11 * r5
            int r13 = r5 / 2
            int r12 = r12 + r13
            r13 = r9 & 1
            int r13 = r13 * r5
            int r13 = r13 / r4
            int r12 = r12 + r13
            int r12 = r12 / r8
            int r12 = r12 + r2
            // decode failed: Unknown instruction: '0x0035: UNKNOWN(0x30E9)'
            return
            double r10 = r10 / r0
            r12 = move-result
            if (r12 == 0) goto L3e
            // decode failed: Unknown instruction: '0x003B: UNKNOWN(0x30E9)'
            r0 = 2486(0x9b6, double:1.2282E-320)
            int r11 = r11 + 1
            goto L26
            int r9 = r9 + 1
            goto L1c
            return r6
            com.google.zxing.NotFoundException.getNotFoundInstance()
            r14 = move-result
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.MaxiCodeReader.extractPureBits(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }

    @Override // com.google.zxing.Reader
    public void reset() {
    }
}
