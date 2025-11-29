package com.google.zxing;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class MultiFormatWriter implements Writer {

    /* renamed from: com.google.zxing.MultiFormatWriter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$BarcodeFormat = null;
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x10E9), method: com.google.zxing.MultiFormatWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map<com.google.zxing.EncodeHintType, ?>):com.google.zxing.common.BitMatrix
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x10E9)'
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
    @Override // com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r8, com.google.zxing.BarcodeFormat r9, int r10, int r11, java.util.Map<com.google.zxing.EncodeHintType, ?> r12) throws com.google.zxing.WriterException {
        /*
            r7 = this;
            int[] r0 = com.google.zxing.MultiFormatWriter.AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x10E9)'
            return r0
            r266 = r68
            switch-data {108->0x24d0822, 109->0x10ca1071, 110->0x90c0009, 111->0xc670a1b, 112->0x20e90000, 113->0x9a0012, 114->0x2070090c, 115->0x981076, 116->0x220827, 117->0x10700168, 118->0x0b51, 119->0x224828, 120->0x1070018b, 121->0x0c5a, 122->0x224228, 123->0x107001ae, 124->0x0d2f, 125->0x223c28, 126->0x107001eb, 127->0x0e83, 128->0x223628, 129->0x107001bc, 130->0x0d79, 131->0x223028, 132->0x107001b1, 133->0x0d3a, 134->0x222a28, 135->0x107001b5, 136->0x0d56, 137->0x222428, 138->0x107001b3, 139->0x0d48, 140->0x221e28, 141->0x10700206, 142->0x0f57, 143->0x221828, 144->0x107001c2, 145->0x0d97, 146->0x221228, 147->0x107001b7, 148->0x0d61, 149->0x220c28, 150->0x107001c9, }
            long r13 = r13 & r0
            goto L69
            com.google.zxing.oned.EAN8Writer r0 = new com.google.zxing.oned.EAN8Writer
            r0.<init>()
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.encode(r2, r3, r4, r5, r6)
            r8 = move-result
            return r8
            switch-data {1->0x005c, 2->0x0056, 3->0x0050, 4->0x004a, 5->0x0044, 6->0x003e, 7->0x0038, 8->0x0032, 9->0x002c, 10->0x0026, 11->0x0020, 12->0x001a, 13->0x0014, }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }
}
