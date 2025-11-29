package com.google.zxing.qrcode;

import com.google.zxing.Writer;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class QRCodeWriter implements Writer {
    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.qrcode.QRCodeWriter.renderResult(com.google.zxing.qrcode.encoder.QRCode, int, int, int):com.google.zxing.common.BitMatrix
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
    /*  JADX ERROR: Failed to decode insn: 0x003C: UNKNOWN(0x30E9), method: com.google.zxing.qrcode.QRCodeWriter.renderResult(com.google.zxing.qrcode.encoder.QRCode, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003C: UNKNOWN(0x30E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0042: UNKNOWN(0x5CE9), method: com.google.zxing.qrcode.QRCodeWriter.renderResult(com.google.zxing.qrcode.encoder.QRCode, int, int, int):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0042: UNKNOWN(0x5CE9)'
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
    private static com.google.zxing.common.BitMatrix renderResult(com.google.zxing.qrcode.encoder.QRCode r9, int r10, int r11, int r12) {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r2316 = r2360
            short r0 = r233[r16]
            return r0
            r10 = r4329
            return
            r266 = r4626
            int r12 = r12 << r2
            int r3 = r0 + r12
            int r12 = r12 + r1
            java.lang.Math.max(r10, r3)
            r10 = move-result
            java.lang.Math.max(r11, r12)
            r11 = move-result
            int r3 = r10 / r3
            int r12 = r11 / r12
            java.lang.Math.min(r3, r12)
            r12 = move-result
            int r3 = r0 * r12
            int r3 = r10 - r3
            int r3 = r3 / 2
            int r4 = r1 * r12
            int r4 = r11 - r4
            int r4 = r4 / 2
            com.google.zxing.common.BitMatrix r5 = new com.google.zxing.common.BitMatrix
            r5.<init>(r10, r11)
            r10 = 0
            r11 = 0
            if (r11 >= r1) goto L4d
            r7 = r3
            r6 = 0
            if (r6 >= r0) goto L49
            // decode failed: Unknown instruction: '0x003C: UNKNOWN(0x30E9)'
            r0 = move-result
            android.support.constraint.R.styleable.AppCompatTheme_actionModeStyle = r11
            if (r8 != r2) goto L45
            // decode failed: Unknown instruction: '0x0042: UNKNOWN(0x5CE9)'
            r0 = 107070581(0x661c475, double:5.28998958E-316)
            r51120 = r61992
            int r11 = r11 + 1
            int r4 = r4 + r12
            goto L36
            return r5
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.QRCodeWriter.renderResult(com.google.zxing.qrcode.encoder.QRCode, int, int, int):com.google.zxing.common.BitMatrix");
    }
}
