package com.google.zxing;

import java.util.List;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* JADX WARN: Enum visitor error
java.lang.NullPointerException
	at jadx.core.utils.InsnUtils.searchInsn(InsnUtils.java:132)
	at jadx.core.dex.visitors.EnumVisitor.usesValuesField(EnumVisitor.java:477)
	at jadx.core.dex.visitors.EnumVisitor.removeEnumMethods(EnumVisitor.java:436)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:179)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:77)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes5.dex */
public final class DecodeHintType extends Enum<DecodeHintType> {
    OTHER(Object.class),
    PURE_BARCODE(Void.class),
    POSSIBLE_FORMATS(List.class),
    TRY_HARDER(Void.class),
    CHARACTER_SET(String.class),
    ALLOWED_LENGTHS(int[].class),
    ASSUME_CODE_39_CHECK_DIGIT(Void.class),
    ASSUME_GS1(Void.class),
    RETURN_CODABAR_START_END(Void.class),
    NEED_RESULT_POINT_CALLBACK(ResultPointCallback.class),
    ALLOWED_EAN_EXTENSIONS(int[].class);
    
    private final Class<?> valueType;

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x03E8), method: com.google.zxing.DecodeHintType.<init>(java.lang.String, int, java.lang.Class):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x03E8)'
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
    private DecodeHintType(java.lang.Class r3) {
        /*
            r0 = this;
            r0.<init>(r1, r2)
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x03E8)'
            return r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.<init>(java.lang.String, int, java.lang.Class):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.DecodeHintType.getValueType():java.lang.Class<?>
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    public java.lang.Class<?> getValueType() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            return r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.DecodeHintType.getValueType():java.lang.Class");
    }
}
