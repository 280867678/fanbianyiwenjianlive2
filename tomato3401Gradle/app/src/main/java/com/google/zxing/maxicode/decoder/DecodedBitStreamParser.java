package com.google.zxing.maxicode.decoder;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
    */
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class DecodedBitStreamParser {
    private static final String[] SETS = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    /*  JADX ERROR: Failed to decode insn: 0x0011: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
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
    /*  JADX ERROR: Failed to decode insn: 0x0024: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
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
    /*  JADX ERROR: Failed to decode insn: 0x0038: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0038: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x004C: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004C: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0060: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0060: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0074: UNKNOWN(0x20E9), method: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0074: UNKNOWN(0x20E9)'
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
    private static java.lang.String getPostCode3(byte[] r5) {
        /*
            r0 = 6
            char[] r1 = new char[r0]
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r3 = 0
            r2 = r2[r3]
            byte[] r4 = new byte[r0]
            r4 = {ul} // fill-array
            getInt(r5, r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x0011: UNKNOWN(0x20E9)'
            r0 = move-result
            r2 = move-result
            r1[r3] = r2
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r2 = r2[r3]
            byte[] r4 = new byte[r0]
            r4 = {ul} // fill-array
            getInt(r5, r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x0024: UNKNOWN(0x20E9)'
            r0 = move-result
            r2 = move-result
            r4 = 1
            r1[r4] = r2
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r2 = r2[r3]
            byte[] r4 = new byte[r0]
            r4 = {ul} // fill-array
            getInt(r5, r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x0038: UNKNOWN(0x20E9)'
            r0 = move-result
            r2 = move-result
            r4 = 2
            r1[r4] = r2
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r2 = r2[r3]
            byte[] r4 = new byte[r0]
            r4 = {ul} // fill-array
            getInt(r5, r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x004C: UNKNOWN(0x20E9)'
            r0 = move-result
            r2 = move-result
            r4 = 3
            r1[r4] = r2
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r2 = r2[r3]
            byte[] r4 = new byte[r0]
            r4 = {ul} // fill-array
            getInt(r5, r4)
            r4 = move-result
            // decode failed: Unknown instruction: '0x0060: UNKNOWN(0x20E9)'
            r0 = move-result
            r2 = move-result
            r4 = 4
            r1[r4] = r2
            java.lang.String[] r2 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r2 = r2[r3]
            byte[] r0 = new byte[r0]
            r0 = {ul} // fill-array
            getInt(r5, r0)
            r5 = move-result
            // decode failed: Unknown instruction: '0x0074: UNKNOWN(0x20E9)'
            r0 = move-result
            int r0 = r0.abc_ratingbar_small_material
            r0 = 5
            r1[r0] = r5
            java.lang.String.valueOf(r1)
            r5 = move-result
            return r5
            fill-array 0x0080: FILL_ARRAY_DATA  , data: [39, 40, 41, 42, 31, 32]
            fill-array 0x0088: FILL_ARRAY_DATA  , data: [33, 34, 35, 36, 25, 26]
            fill-array 0x0090: FILL_ARRAY_DATA  , data: [27, 28, 29, 30, 19, 20]
            fill-array 0x0098: FILL_ARRAY_DATA  , data: [21, 22, 23, 24, 13, 14]
            fill-array 0x00a0: FILL_ARRAY_DATA  , data: [15, 16, 17, 18, 7, 8]
            fill-array 0x00a8: FILL_ARRAY_DATA  , data: [9, 10, 11, 12, 1, 2]
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String");
    }

    private static int getBit(int i, byte[] bArr) {
        int i2 = i - 1;
        return ((1 << (5 - (i2 % 6))) & bArr[i2 / 6]) == 0 ? 0 : 1;
    }

    private static int getInt(byte[] bArr, byte[] bArr2) {
        if (bArr2.length != 0) {
            int i = 0;
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                i += getBit(bArr2[i2], bArr) << ((bArr2.length - i2) - 1);
            }
            return i;
        }
        throw new IllegalArgumentException();
    }

    private static int getCountry(byte[] bArr) {
        return getInt(bArr, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38});
    }

    private static int getServiceClass(byte[] bArr) {
        return getInt(bArr, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52});
    }

    private static int getPostCode2Length(byte[] bArr) {
        return getInt(bArr, new byte[]{39, 40, 41, 42, 31, 32});
    }

    private static int getPostCode2(byte[] bArr) {
        return getInt(bArr, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
    }
}
