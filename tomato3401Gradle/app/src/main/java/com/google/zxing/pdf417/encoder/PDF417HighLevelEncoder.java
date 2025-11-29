package com.google.zxing.pdf417.encoder;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class PDF417HighLevelEncoder {
    private static final byte[] TEXT_MIXED_RAW = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    private static final byte[] TEXT_PUNCTUATION_RAW = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};
    private static final byte[] MIXED = new byte[128];
    private static final byte[] PUNCTUATION = new byte[128];
    private static final Charset DEFAULT_ENCODING = StandardCharsets.ISO_8859_1;

    /* renamed from: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$pdf417$encoder$Compaction = null;
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0011: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0011: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x004E: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004E: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0061: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0061: UNKNOWN(0x20E9)'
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
    private static void encodeBinary(byte[] r10, int r11, int r12, int r13, java.lang.StringBuilder r14) {
        /*
            r0 = 1
            if (r12 != r0) goto Lb
            if (r13 != 0) goto Lb
            r13 = 913(0x391, float:1.28E-42)
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
            r0 = r222[r0]
            goto L1a
            int r13 = r12 % 6
            if (r13 != 0) goto L15
            r13 = 924(0x39c, float:1.295E-42)
            // decode failed: Unknown instruction: '0x0011: UNKNOWN(0x20E9)'
            r0 = r222[r0]
            goto L1a
            r13 = 901(0x385, float:1.263E-42)
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x20E9)'
            r0 = r222[r0]
            r13 = 6
            if (r12 < r13) goto L57
            r0 = 5
            char[] r1 = new char[r0]
            r2 = r11
            int r3 = r11 + r12
            int r3 = r3 - r2
            if (r3 < r13) goto L58
            r3 = 0
            r5 = 0
            r6 = r3
            r3 = 0
            if (r3 >= r13) goto L3b
            r4 = 8
            long r6 = r6 << r4
            int r4 = r2 + r3
            r4 = r10[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r8 = (long) r4
            long r6 = r6 + r8
            int r3 = r3 + 1
            goto L2b
            if (r5 >= r0) goto L49
            r3 = 900(0x384, double:4.447E-321)
            long r8 = r6 % r3
            int r9 = (int) r8
            char r8 = (char) r9
            r1[r5] = r8
            long r6 = r6 / r3
            int r5 = r5 + 1
            goto L3b
            r3 = 4
            if (r3 < 0) goto L54
            char r4 = r1[r3]
            // decode failed: Unknown instruction: '0x004E: UNKNOWN(0x20E9)'
            r0 = r78[r0]
            int r3 = r3 + 0
            goto L4a
            int r2 = r2 + 6
            goto L21
            r2 = r11
            int r13 = r11 + r12
            if (r2 >= r13) goto L67
            r13 = r10[r2]
            r13 = r13 & 255(0xff, float:3.57E-43)
            char r13 = (char) r13
            // decode failed: Unknown instruction: '0x0061: UNKNOWN(0x20E9)'
            r0 = r222[r0]
            int r2 = r2 + 1
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeBinary(byte[], int, int, int, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001F: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001F: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0024: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0024: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002F: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002F: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0034: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0034: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x20E9)'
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
    private static void encodingECI(int r2, java.lang.StringBuilder r3) throws com.google.zxing.WriterException {
        /*
            r0 = 900(0x384, float:1.261E-42)
            if (r2 < 0) goto L10
            if (r2 >= r0) goto L10
            r0 = 927(0x39f, float:1.299E-42)
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x20E9)'
            r0 = r3[r0]
            char r2 = (char) r2
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
            r0 = r35[r0]
            r1 = 810900(0xc5f94, float:1.136313E-39)
            if (r2 >= r1) goto L28
            r1 = 926(0x39e, float:1.298E-42)
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x20E9)'
            r0 = r19[r0]
            int r1 = r2 / 900
            int r1 = r1 + (-1)
            char r1 = (char) r1
            // decode failed: Unknown instruction: '0x001F: UNKNOWN(0x20E9)'
            r0 = r19[r0]
            int r2 = r2 % r0
            char r2 = (char) r2
            // decode failed: Unknown instruction: '0x0024: UNKNOWN(0x20E9)'
            r0 = r35[r0]
            r8.getDrawable(r1)
            r0 = move-result
            if (r2 >= r0) goto L38
            r0 = 925(0x39d, float:1.296E-42)
            // decode failed: Unknown instruction: '0x002F: UNKNOWN(0x20E9)'
            r0 = r3[r0]
            int r1 = r1 - r2
            char r2 = (char) r1
            // decode failed: Unknown instruction: '0x0034: UNKNOWN(0x20E9)'
            r0 = r35[r0]
            r3.<clinit>()
            java.lang.String.valueOf(r2)
            r2 = move-result
            java.lang.String r0 = "ECI number not in valid range from 0..811799, but was "
            // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x20E9)'
            r0 = 0
            boolean r0 = r0 instanceof com.google.zxing.qrcode.decoder.DataMask.AnonymousClass4
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodingECI(int, java.lang.StringBuilder):void");
    }

    private static boolean isAlphaLower(char c) {
        if (c != ' ') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    private static boolean isAlphaUpper(char c) {
        if (c != ' ') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private static boolean isText(char c) {
        if (c == '\t' || c == '\n' || c == '\r') {
            return true;
        }
        return c >= ' ' && c <= '~';
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    static {
        /*
            r0 = 30
            byte[] r1 = new byte[r0]
            r1 = {x004e: FILL_ARRAY_DATA  , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0} // fill-array
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_MIXED_RAW = r1
            byte[] r0 = new byte[r0]
            r0 = {x0062: FILL_ARRAY_DATA  , data: [59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0} // fill-array
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_PUNCTUATION_RAW = r0
            r0 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r0]
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED = r1
            byte[] r0 = new byte[r0]
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION = r0
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.ISO_8859_1
            com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.DEFAULT_ENCODING = r0
            byte[] r0 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED
            r1 = -1
            java.util.Arrays.fill(r0, r1)
            r0 = 0
            r2 = 0
        L26:
            byte[] r3 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_MIXED_RAW
            int r4 = r3.length
            if (r2 >= r4) goto L37
            r3 = r3[r2]
            if (r3 <= 0) goto L34
            byte[] r4 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.MIXED
            byte r5 = (byte) r2
            r4[r3] = r5
        L34:
            int r2 = r2 + 1
            goto L26
        L37:
            byte[] r2 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION
            java.util.Arrays.fill(r2, r1)
        L3c:
            byte[] r1 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.TEXT_PUNCTUATION_RAW
            int r2 = r1.length
            if (r0 >= r2) goto L4d
            r1 = r1[r0]
            if (r1 <= 0) goto L4a
            byte[] r2 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.PUNCTUATION
            byte r3 = (byte) r0
            r2[r1] = r3
        L4a:
            int r0 = r0 + 1
            goto L3c
        L4d:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.<clinit>():void");
    }

    private static boolean isMixed(char c) {
        return MIXED[c] != -1;
    }

    private static boolean isPunctuation(char c) {
        return PUNCTUATION[c] != -1;
    }

    private static int determineConsecutiveDigitCount(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (isDigit(charAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        return (r1 - r7) - r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int determineConsecutiveTextCount(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = i;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            int i3 = 0;
            while (i3 < 13 && isDigit(charAt) && i2 < length) {
                i3++;
                i2++;
                if (i2 < length) {
                    charAt = charSequence.charAt(i2);
                }
            }
            if (i3 <= 0) {
                if (!isText(charSequence.charAt(i2))) {
                    break;
                }
                i2++;
            }
        }
        return i2 - i;
    }
}
