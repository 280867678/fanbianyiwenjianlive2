package com.google.zxing.pdf417;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class PDF417ResultMetadata {
    private boolean lastSegment;

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10EF), method: com.google.zxing.pdf417.PDF417ResultMetadata.isLastSegment():boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10EF)'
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
    public boolean isLastSegment() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10EF)'
            r0 = r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417ResultMetadata.isLastSegment():boolean");
    }

    public void setAddressee(String str) {
    }

    public void setChecksum(int i) {
    }

    public void setFileId(String str) {
    }

    public void setFileName(String str) {
    }

    public void setFileSize(long j) {
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01EB), method: com.google.zxing.pdf417.PDF417ResultMetadata.setLastSegment(boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01EB)'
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
    public void setLastSegment(boolean r1) {
        /*
            r0 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01EB)'
            r0 = r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.PDF417ResultMetadata.setLastSegment(boolean):void");
    }

    @Deprecated
    public void setOptionalData(int[] iArr) {
    }

    public void setSegmentCount(int i) {
    }

    public void setSegmentIndex(int i) {
    }

    public void setSender(String str) {
    }

    public void setTimestamp(long j) {
    }
}
