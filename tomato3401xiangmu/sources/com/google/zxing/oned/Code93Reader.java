package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class Code93Reader extends OneDReader {
    private static final char[] ALPHABET = null;
    private static final int ASTERISK_ENCODING = 0;
    static final int[] CHARACTER_ENCODINGS = null;
    private final int[] counters;
    private final StringBuilder decodeRowResult;

    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x20E9), method: com.google.zxing.oned.Code93Reader.checkOneChecksum(java.lang.CharSequence, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x20E9)'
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
    private static void checkOneChecksum(java.lang.CharSequence r6, int r7, int r8) throws com.google.zxing.ChecksumException {
        /*
            int r0 = r7 + (-1)
            r1 = 1
            r2 = 0
            r3 = 1
            if (r0 < 0) goto L1c
            r6.charAt(r0)
            r4 = move-result
            java.lang.String r5 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*"
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x20E9)'
            monitor-exit(r0)
            r0 = r10[r4]
            int r4 = r4 * r3
            int r2 = r2 + r4
            int r3 = r3 + r1
            if (r3 <= r8) goto L19
            r3 = 1
            int r0 = r0 + (-1)
            goto L5
            r6.charAt(r7)
            r6 = move-result
            char[] r7 = com.google.zxing.oned.Code93Reader.ALPHABET
            int r2 = r2 % 47
            char r7 = r7[r2]
            if (r6 != r7) goto L29
            com.google.zxing.ChecksumException.getChecksumInstance()
            r6 = move-result
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.checkOneChecksum(java.lang.CharSequence, int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x008F: UNKNOWN(0x20E9), method: com.google.zxing.oned.Code93Reader.decodeExtended(java.lang.CharSequence):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x008F: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0098: UNKNOWN(0x20E9), method: com.google.zxing.oned.Code93Reader.decodeExtended(java.lang.CharSequence):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0098: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x009F: UNKNOWN(0x10E9), method: com.google.zxing.oned.Code93Reader.decodeExtended(java.lang.CharSequence):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x009F: UNKNOWN(0x10E9)'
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
    private static java.lang.String decodeExtended(java.lang.CharSequence r9) throws com.google.zxing.FormatException {
        /*
            r9.length()
            r0 = move-result
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
            r3 = 0
            if (r3 >= r0) goto L9f
            r9.charAt(r3)
            r4 = move-result
            r5 = 97
            if (r4 < r5) goto L98
            r5 = 100
            if (r4 > r5) goto L98
            int r5 = r0 + (-1)
            if (r3 >= r5) goto L93
            int r3 = r3 + 1
            r9.charAt(r3)
            r5 = move-result
            r6 = 79
            r7 = 90
            r8 = 65
            switch(r4) {
            // error: 0x0029: SWITCH  (r4 I:??)no payload
            r4 = 0
            goto L8f
            if (r5 < r8) goto L36
            if (r5 > r7) goto L36
            int r5 = r5 + 32
            goto L88
            com.google.zxing.FormatException.getFormatInstance()
            r9 = move-result
            throw r9
            if (r5 < r8) goto L42
            if (r5 > r6) goto L42
            int r5 = r5 + (-32)
            goto L88
            if (r5 != r7) goto L47
            r4 = 58
            goto L8f
            com.google.zxing.FormatException.getFormatInstance()
            r9 = move-result
            throw r9
            if (r5 < r8) goto L55
            r4 = 69
            if (r5 > r4) goto L55
            int r5 = r5 + (-38)
            goto L88
            r4 = 70
            if (r5 < r4) goto L60
            r4 = 74
            if (r5 > r4) goto L60
            int r5 = r5 + (-11)
            goto L88
            r4 = 75
            if (r5 < r4) goto L69
            if (r5 > r6) goto L69
            int r5 = r5 + 16
            goto L88
            r4 = 80
            if (r5 < r4) goto L74
            r4 = 83
            if (r5 > r4) goto L74
            int r5 = r5 + 43
            goto L88
            r4 = 84
            if (r5 < r4) goto L7d
            if (r5 > r7) goto L7d
            r4 = 127(0x7f, float:1.78E-43)
            goto L8f
            com.google.zxing.FormatException.getFormatInstance()
            r9 = move-result
            throw r9
            if (r5 < r8) goto L8a
            if (r5 > r7) goto L8a
            int r5 = r5 + (-64)
            char r4 = (char) r5
            goto L8f
            com.google.zxing.FormatException.getFormatInstance()
            r9 = move-result
            throw r9
            // decode failed: Unknown instruction: '0x008F: UNKNOWN(0x20E9)'
            r0 = r0[r0]
            goto L9b
            com.google.zxing.FormatException.getFormatInstance()
            r9 = move-result
            throw r9
            // decode failed: Unknown instruction: '0x0098: UNKNOWN(0x20E9)'
            r0 = r0[r0]
            int r3 = r3 + 1
            goto Lb
            // decode failed: Unknown instruction: '0x009F: UNKNOWN(0x10E9)'
            r0 = r0
            r0 = r0
            r9 = move-result
            return r9
            switch-data {97->0x0059, 98->0x0023, 99->0x0012, 100->0x0006, }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.decodeExtended(java.lang.CharSequence):java.lang.String");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]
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
    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x20E9), method: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0xC3E5), method: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0xC3E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x20E9), method: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x20E9)'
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
    private int[] findAsteriskPattern(com.google.zxing.common.BitArray r13) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = 655373(0xa000d, float:9.18373E-40)
            r1 = 0
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x20E9)'
            r0 = 0
            monitor-enter(r0)
            r2 = move-result
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0xC3E5)'
            r0 = r8305
            int r15 = r15 << r0
            r0 = -15387(0xffffffffffffc3e5, float:NaN)
            r0 = r13345
            r7 = r2
            r5 = 0
            r6 = 0
            if (r2 >= r0) goto L52
            // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x20E9)'
            return r0
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            r9 = 1
            if (r8 == r5) goto L23
            r8 = r3[r6]
            int r8 = r8 + r9
            r3[r6] = r8
            goto L4f
            int r8 = r4 + (-1)
            if (r6 != r8) goto L49
            toPattern(r3)
            r8 = move-result
            int r10 = com.google.zxing.oned.Code93Reader.ASTERISK_ENCODING
            r11 = 2
            if (r8 != r10) goto L37
            int[] r13 = new int[r11]
            r13[r1] = r7
            r13[r9] = r2
            return r13
            r8 = r3[r1]
            r10 = r3[r9]
            int r8 = r8 + r10
            int r7 = r7 + r8
            int r8 = r6 + (-1)
            java.lang.System.arraycopy(r3, r11, r3, r1, r8)
            r3[r8] = r1
            r3[r6] = r1
            int r6 = r6 + (-1)
            goto L4b
            int r6 = r6 + 1
            r3[r6] = r9
            r5 = r5 ^ 1
            int r2 = r2 + 1
            goto L14
            com.google.zxing.NotFoundException.getNotFoundInstance()
            r13 = move-result
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code93Reader.findAsteriskPattern(com.google.zxing.common.BitArray):int[]");
    }

    private static int toPattern(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int round = Math.round((iArr[i4] * 9.0f) / i);
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i4 & 1) == 0) {
                int i5 = i3;
                for (int i6 = 0; i6 < round; i6++) {
                    i5 = (i5 << 1) | 1;
                }
                i3 = i5;
            } else {
                i3 <<= round;
            }
        }
        return i3;
    }

    private static char patternToChar(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = CHARACTER_ENCODINGS;
            if (i2 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i2] == i) {
                return ALPHABET[i2];
            } else {
                i2++;
            }
        }
    }

    private static void checkChecksums(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        checkOneChecksum(charSequence, length - 2, 20);
        checkOneChecksum(charSequence, length - 1, 15);
    }
}
