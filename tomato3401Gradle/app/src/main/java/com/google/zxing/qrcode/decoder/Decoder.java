package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class Decoder {
    private final ReedSolomonDecoder rsDecoder;

    /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x50E5), method: com.google.zxing.qrcode.decoder.Decoder.correctErrors(byte[], int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x50E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0014: UNKNOWN(0x30E9), method: com.google.zxing.qrcode.decoder.Decoder.correctErrors(byte[], int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0014: UNKNOWN(0x30E9)'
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
    private void correctErrors(byte[] r6, int r7) throws com.google.zxing.ChecksumException {
        /*
            r5 = this;
            int r0 = r6.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = 0
            if (r3 >= r0) goto L10
            r4 = r6[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L5
            // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x50E5)'
            r0 = r25377
            int r3 = r3 - r7
            // decode failed: Unknown instruction: '0x0014: UNKNOWN(0x30E9)'
            r0 = move-result
            return r3
            if (r2 >= r7) goto L21
            r0 = r1[r2]
            byte r0 = (byte) r0
            r6[r2] = r0
            int r2 = r2 + 1
            goto L17
            com.google.zxing.ChecksumException.getChecksumInstance()
            r6 = move-result
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.correctErrors(byte[], int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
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
    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001C: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001C: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x10E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0031: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0031: UNKNOWN(0x10E9)'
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
    private com.google.zxing.common.DecoderResult decode(com.google.zxing.qrcode.decoder.BitMatrixParser r13, java.util.Map<com.google.zxing.DecodeHintType, ?> r14) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r12 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            return
            r0 = move-exception
            r0 = move-result
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
            r0 = move-exception
            r0 = move-exception
            r1 = move-result
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r1 = move-result
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-exception
            r13 = move-result
            com.google.zxing.qrcode.decoder.DataBlock.getDataBlocks(r13, r0, r1)
            r13 = move-result
            int r2 = r13.length
            r3 = 0
            r4 = 0
            r5 = 0
            if (r4 >= r2) goto L24
            r6 = r13[r4]
            // decode failed: Unknown instruction: '0x001C: UNKNOWN(0x10E9)'
            r0 = move-result
            r1546 = r26032
            int r4 = r4 + 1
            goto L18
            byte[] r2 = new byte[r5]
            int r4 = r13.length
            r5 = 0
            r6 = 0
            if (r5 >= r4) goto L4a
            r7 = r13[r5]
            // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r8 = move-result
            // decode failed: Unknown instruction: '0x0031: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r7 = move-result
            r12.correctErrors(r8, r7)
            r9 = r6
            r6 = 0
            if (r6 >= r7) goto L46
            int r10 = r9 + 1
            r11 = r8[r6]
            r2[r9] = r11
            int r6 = r6 + 1
            r9 = r10
            goto L3a
            int r5 = r5 + 1
            r6 = r9
            goto L29
            com.google.zxing.qrcode.decoder.DecodedBitStreamParser.decode(r2, r0, r1, r14)
            r13 = move-result
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.Decoder.decode(com.google.zxing.qrcode.decoder.BitMatrixParser, java.util.Map):com.google.zxing.common.DecoderResult");
    }
}
