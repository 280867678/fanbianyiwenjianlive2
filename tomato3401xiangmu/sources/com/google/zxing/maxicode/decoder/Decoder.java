package com.google.zxing.maxicode.decoder;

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

    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x10E9), method: com.google.zxing.maxicode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.common.DecoderResult
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x10E9)'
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
    public com.google.zxing.common.DecoderResult decode(com.google.zxing.common.BitMatrix r8, java.util.Map<com.google.zxing.DecodeHintType, ?> r9) throws com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            r7 = this;
            com.google.zxing.maxicode.decoder.BitMatrixParser r9 = new com.google.zxing.maxicode.decoder.BitMatrixParser
            r9.<init>(r8)
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x10E9)'
            r0 = move-result
            r2060 = r530
            r3 = 10
            r4 = 10
            r5 = 0
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r9 = 0
            r0 = r8[r9]
            r6 = r0 & 15
            r0 = 2
            if (r6 == r0) goto L3f
            r0 = 3
            if (r6 == r0) goto L3f
            r0 = 4
            if (r6 == r0) goto L3f
            r0 = 5
            if (r6 != r0) goto L3a
            r2 = 20
            r3 = 68
            r4 = 56
            r5 = 1
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r5 = 2
            r0.correctErrors(r1, r2, r3, r4, r5)
            r0 = 78
            byte[] r0 = new byte[r0]
            goto L53
            com.google.zxing.FormatException.getFormatInstance()
            r8 = move-result
            throw r8
            r2 = 20
            r3 = 84
            r4 = 40
            r5 = 1
            r0 = r7
            r1 = r8
            r0.correctErrors(r1, r2, r3, r4, r5)
            r5 = 2
            r0.correctErrors(r1, r2, r3, r4, r5)
            r0 = 94
            byte[] r0 = new byte[r0]
            r1 = 10
            java.lang.System.arraycopy(r8, r9, r0, r9, r1)
            r9 = 20
            int r2 = r0.length
            int r2 = r2 - r1
            java.lang.System.arraycopy(r8, r9, r0, r1, r2)
            com.google.zxing.maxicode.decoder.DecodedBitStreamParser.decode(r0, r6)
            r8 = move-result
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.Decoder.decode(com.google.zxing.common.BitMatrix, java.util.Map):com.google.zxing.common.DecoderResult");
    }
}
