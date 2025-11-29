package com.google.zxing.common.reedsolomon;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class GenericGF {
    public static final GenericGF AZTEC_DATA_8;
    public static final GenericGF DATA_MATRIX_FIELD_256;
    private final int[] expTable;
    private final int generatorBase;
    private final int[] logTable;
    private final GenericGFPoly one;
    private final int primitive;
    private final int size;
    private final GenericGFPoly zero;
    public static final GenericGF AZTEC_DATA_12 = new GenericGF(4201, 4096, 1);
    public static final GenericGF AZTEC_DATA_10 = new GenericGF(1033, 1024, 1);
    public static final GenericGF AZTEC_DATA_6 = new GenericGF(67, 64, 1);
    public static final GenericGF AZTEC_PARAM = new GenericGF(19, 16, 1);
    public static final GenericGF QR_CODE_FIELD_256 = new GenericGF(285, 256, 0);
    public static final GenericGF MAXICODE_FIELD_64 = AZTEC_DATA_6;

    /*  JADX ERROR: Dependency scan failed at insn: 0x0004: CONST_CLASS r0
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
        	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
        */
    /*  JADX ERROR: Dependency scan failed at insn: 0x0006: INSTANCE_OF r0, r0
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
        	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x45E6), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x45E6)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0004: CONST_CLASS r0, method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:86)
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
    /*  JADX ERROR: Failed to decode insn: 0x0006: INSTANCE_OF r0, r0, method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:347)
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
    /*  JADX ERROR: Failed to decode insn: 0x000F: UNKNOWN(0x47E8), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000F: UNKNOWN(0x47E8)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x43E5), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x43E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002A: UNKNOWN(0x41E5), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002A: UNKNOWN(0x41E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x002C: UNKNOWN(0x42E5), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002C: UNKNOWN(0x42E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x003E: UNKNOWN(0x45E8), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003E: UNKNOWN(0x45E8)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0049: UNKNOWN(0x45E8), method: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0049: UNKNOWN(0x45E8)'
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
    public GenericGF(int r5, int r6, int r7) {
        /*
            r4 = this;
            r4.<init>()
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x45E6)'
            // decode failed: null
            // decode failed: null
            r0 = 2330861613967139(0x847e802856723, double:1.151598648671245E-308)
            int[] r7 = new int[r6]
            // decode failed: Unknown instruction: '0x000F: UNKNOWN(0x47E8)'
            r0 = move-result
            r7 = 0
            r0 = 1
            r1 = 0
            r2 = 1
            if (r1 >= r6) goto L25
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x43E5)'
            r0 = r587
            r696 = r25140
            r21175 = r984
            r12981 = r472
            r1 = r0
            goto L15
            r5 = 0
            int r1 = r6 + (-1)
            if (r5 >= r1) goto L35
            // decode failed: Unknown instruction: '0x002A: UNKNOWN(0x41E5)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x002C: UNKNOWN(0x42E5)'
            r0 = r580
            r5 = r1355
            r2 = r0
            int r5 = r5 + 1
            goto L26
            com.google.zxing.common.reedsolomon.GenericGFPoly r5 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            int[] r6 = new int[r0]
            r6[r7] = r7
            r5.<init>(r4, r6)
            // decode failed: Unknown instruction: '0x003E: UNKNOWN(0x45E8)'
            r0 = 25429282(0x1840522, float:4.8496507E-38)
            int[] r6 = new int[r0]
            r6[r7] = r0
            r5.<init>(r4, r6)
            // decode failed: Unknown instruction: '0x0049: UNKNOWN(0x45E8)'
            return r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.<init>(int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int addOrSubtract(int i, int i2) {
        return i ^ i2;
    }

    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x12E5), method: com.google.zxing.common.reedsolomon.GenericGF.buildMonomial(int, int):com.google.zxing.common.reedsolomon.GenericGFPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x12E5)'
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
    com.google.zxing.common.reedsolomon.GenericGFPoly buildMonomial(int r2, int r3) {
        /*
            r1 = this;
            if (r2 < 0) goto L14
            if (r3 != 0) goto L7
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x12E5)'
            r0 = 47710737(0x2d80211, float:3.1739534E-37)
            r1 = r8739
            float r2 = (float) r0
            r0 = 0
            r2[r0] = r3
            com.google.zxing.common.reedsolomon.GenericGFPoly r3 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            r3.<init>(r1, r2)
            return r3
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.buildMonomial(int, int):com.google.zxing.common.reedsolomon.GenericGFPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.common.reedsolomon.GenericGF.exp(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    int exp(int r2) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = r580
            switch-data {131072->0x10e9040a, 1->0xa0010, -336527360->0x5434050a, 196613->0x10e90032, 283312128->0xb0011, 983064->0x439040a, 131072->0x10e9002c, 1->0xb0010, -336199680->0x10e9040a, 196613->0xa0010, 283443200->0x54b1050a, 1114128->0x895e5, 131072->0x1010e9, 1->0x60a000b, -335937536->0xe20e9, 196613->0x60a006b, 283312128->0x1330e9, 983072->0x50a0365, 131072->0x896e5, 1->0xb30e9, -335609856->0x60c0546, 196613->0xb20e9, 283443200->0x20c0062, 1114132->0x1430e9, 327680->0x40c054a, 65538->0xb20e9, -335347712->0xb0c004b, 1441797->0x20e9c728, 70778880->0x20013, 820314128->0x20e9020c, 836960264->0x12000b, 853868576->0x10e9010c, 71565324->0xb0010, 1102119938->0x10e9020a, -16711208->0xa0010, 16778308->0x3235030a, 69338127->?, 275776056->0x24c0a22, 266013->0x5f70b1b, 197671->0x20700000, 65538->0xba0f41, -334888960->0xa220a27, 851973->0xb1b0187, 37224448->0x1cf4, 283443207->0xb5d2070, 38010892->0xa2700ba, 34537984->0x20e90b12, 38470178->0xb0000e, 255594608->0xc380c0a, 36110338->?, 327680->0x20e90008, 3->0xc10011, -334430208->0x20e90c0a, 1572869->0xc00012, 54001664->0x20e9000c, 70844438->0xca0012, 304611331->0x3c230a0c, 532709->0x4d02a9, 795109->0x1b120b0c, 50398020->0xb0c0a4d, 67175492->0xa220c11, 618873776->0xb1b0187, 81264672->0x1eb2, 1135935236->0xb5d2070, 50332484->0xa2700ba, 51512079->0xb0000, 197391->0x40003, 131073->?, -333971456->0x700005, 2424837->0x220000, 2228224->?, 18547290->0x30700008, 1689->0x9100b4a, 260317296->0x285a123, 568524816->0x13120212, 275841052->0x15120412, 69450->0x1ca435, 552141068->0x886e5, 1048654->0xd10e9, 2883859->0x70a0006, 4595945->0x20e947b0, 568524816->0x76000c, 552140832->0x20e905a3, 1048649->0x60000d, 2687251->0x7d8060a, 4595945->0x47b1ff0a, 283705360->0x701064b, 7->0x30638, 1114124->0x4d80512, 458752->?, 327683->0x30538, -333643776->0x220000, 3735557->?, 275775488->0x30700008, 266087->0x1400b4a, 3694625->0x881e5, 1172832303->0xb30e9, 1696661516->0x10c03a1, 87494674->0xb594070, 17956902->0xa0ca018, 17171012->0x20a0046, 2163257->0x30a0a46, 1379209746->0xb572070, 54788105->0xc0008, 54067718->0xb583070, 47710213->0xa0c00a8, -131596030->0x12350121, 610867->?, 42272035->?, 17105227->0x5440008, 542184->0x20e90200, 632356878->0x540012, 42292515->0x41b1040a, 542184->0xf013a, 542181->0x1090444, 1349603361->0x20a0544, 354815882->0xb3f2071, 1189609486->0x40a0054, 917512->0x109044b, 38470946->0x10202d8, 255594608->0x922e428, 86441989->0xa1b0187, 589824->0x02e6, 327682->0xb5d2070, -332464128->0x92700a9, 5308421->0x70000, 1894055936->0x30002, -2115698676->?, 552140812->0x1d0005, 1048577->0x10700000, 3670026->0x50f67, 283705408->0xc56e8, 458769->0x2690022, 3670026->0xfa01070, 135331843->0x50e80000, 1118441->0x50e50008, 655368->0x1220008, 196664->0x12120184, 1894057745->0x2852323, -1998258168->0x24b0412, 18939912->0x30700403, 557285921->0x3610b4a, 101122053->0xfdf2072, 1745321991->0xe0010, 287539489->0xa0000, -2111765883->0x30002, 850461473->?, 1383138066->0x4d0005, 825757578->?, -2078203135->0x10720008, 1131317->0x0feb, 33752209->0x934000a, 67109956->?, 50857284->0x10720008, 188686449->0x0feb, 67764308->0x1212010a, 50398283->0x207221b1, 16974808->0x100fe4, 136507176->0x1f000c, 1894056324->?, 812646412->0x10720008, 17304394->0x10feb, 136448017->?, 1770059->0x3220028, 1709->?, 255664240->0x2512000c, 136773640->0x2855523, 589824->0x24b0612, 131074->0x6d80605, -331218944->0x10e9ff01, 8126469->0x4000d, 1894055936->0x76b0070a, -2115698676->0xc20e9, 552140812->0x60a0064, 1048577->0x205064b, 3670026->0xb4a3070, 283705451->0x20e90543, 524305->0x300013, 3735562->?, 1894056028->0x20720008, 283705356->0x30fdf, 16->0x10101d8, 283705356->?, 524304->0x20720008, 552141066->0x900fe4, 1572878->0x91f090c, 1927610634->0x9110184, 552140812->0x90000, 1179665->0x50003, 34013450->?, 283734023->0x4a0005, 16->0x8380000, 283706122->0x70210041, 524304->0x3d80b1, 1127482378->0x20700034, 283705394->0x860b5b, 17->0x223010c, 54067978->0x3120285, 283705388->0xf8a5071, 16->0x4223237, 283706122->0x65e50184, 524304->0x3070000c, 1135674378->0x2540b4a, 816357->0x30e91212, 1052905->0x2840014, 84541440->0x20e9040c, 925929->0x14000c, 84541520->0x146010c, 1257705->0x10e90201, 67764564->0x1000f, 1323241->0x1221010c, 84673592->0x21228b1, 816869->0x98235, 733417->0x2000490, 51119158->0x407034b, 729321->0x10202d8, 34340914->?, 729321->0x58711821, 786512->0x7310f8a, 672319272->0x7220000, 44664867->0x81b024b, 38600978->0x0c07, 286392584->0xf3d2070, 17301581->0x7270087, 136448017->0x24b0722, 1770059->0xc08081b, 1526->0x20700000, 255664240->0x870f3d, 136773640->0x20727, 38471714->0x20002, 112001051->?, 544210944->0x40005, 528189->0x20700000, 395303->0x100f32, 131074->0x10000, -329842688->0x0000, 3407877->?, 1179648->0x60005, 460089->0x120000, 925929->0x2a50023, 84541444->0x12a20069, 286393615->0x20000, 1185075->0x10001, 542181->?, 34754849->0xb0005, 725045->0x10700000, 328516->0x10f67, 188686449->0x18f0022, 34209842->0xb841070, 16777432->0x10e80000, 34600488->0xe0008, 541413->0xc0000, 131140->0x30001, 557130273->?, 1139081235->0x530005, 820576268->0x10e90000, 5439507->0xb0013, 1139081226->0x10e9000c, 54788104->0xb000f, 544276739->0x38010c, 3148607->0x1380046, 30933002->0x20710044, -299368191->0xb00b61, 262159->0x1312020a, 2->0x3000444, -329187328->0x3010544, 589829->0x440612, 551878656->0x1440600, 18939912->0x1b10601, -16711208->0x21b331b0, 54800817->0x35b045b1, 51314944->0x13d25b3, 131072->0x53d0029, 1->0x3db0027, -328859648->0x34b00202, 196613->0x32230b0, 283443200->0x30700176, 1114120->0x5130ade, 131072->0x57350712, 1->0x892001a, -328597504->0x48b00207, 393221->0x19350912, 283443200->0xa920011, 2162696->0xab00209, -16777000->0xe30e9, 196623->0xa0a08ab, 1->0x50a38, -328335360->0x1630e9, 655365->0x9d80793, 551878656->?, 17956872->0x10707d8, 16777284->0x311e728, 262201->0xa2a0071, 987154->0xb0c0000, 459023->0x710b27, 196610->0x0a2a, -328073216->0xb270b0c, 2883589->0x70000, 104398848->0x0002, 1457848329->?, 283705356->0x270005, 393232->0x10e90000, 101778956->0x60014, 104009746->0x112000a, 85000195->0x1050244, 544997->0x3441312, 19071009->0x2350305, 34734725->0x30e9000b, 1114677->0x326000e, 807909->0x438040a, 546021->0x2d80005, 33817668->?, 1257705->0xd0232, 50987008->0x1050544, 33620811->0x23852b1, 16909016->0x20f0003, 102953000->0xa2a0071, 1357185412->0x50c0000, 812646412->0x710527, 17173322->0x0a2a, 919057->0x527050c, 196610->0x10000, -327417856->0x0001, 6029317->0x0000, -1058734080->0x10000, -773521396->0x0000, 552140812->0x10000, 1048577->0x10001, 3670026->?, 283705419->0x40005, 786449->0x10700000, 3735562->0x0f67, 283705406->0xd0000, 851985->0x30003, 3670026->?, 908591107->0x520005, 573669->0x10e90000, -572194527->0xa000f, -769589240->0x10e9000a, 33620880->0xa000e, -16579624->0x2071010a, 42283811->0xb0f58, 85066770->0x2071020a, 2037045->0x1c0f58, 83887684->0x493030a, 657786642->0x5930002, 143654935->0x20710103, 155453189->0x540f5b, -890959869->0x592040a, 189005836->0x52b10400, 820578061->0x20202db, 191496211->0x4010592, 544279050->0x3db53b1, 11078463->0x5120203, 155912458->0xb1c34, 131598339->0x30b35, -366477049->0x6220728, 17106392->0x30700176, 220389928->0xcb60ade, -1058733692->0x6220828, 812646412->0x30700176, 51186506->0x1060ade, -840626927->0x3120212, 283705356->0xb10e9, 851984->0xb120006, 219221260->0x181b35, 38472994->0xc122701, 112001051->0x100c35, 544210944->0xc30e9, 855869->0x80a0bca, 462119->?, 196611->0x54e90005, -326041600->0x43760017, 3211269->0x10c0bda, 87687168->?, 104398891->0x10b0bd8, 1172635657->?, 283705356->0xf0611, 327696->0x30004, 85001484->?, 540901->0x880005, 95420449->0x10e90000, 42292515->0xc0011, 20250898->0x10e9000a, 1122304017->0xc0010, 1139081228->0x222010a, 54788104->0x10e90224, 820576515->0xc0013, 103940115->0x10e9030a, 38470154->0xc0012, 30933253->0x3070040a, -265813759->0x4320ed1, 25429538->0x4120312, 803045->0x14350512, 189411440->?, 101778694->0x6940014, 38470946->0x17120604, 255594608->0x1a0639, 86441989->0x8120612, 131072->0x1310e9, 65538->0x90a000c, -325124096->0x109635, 393221->0x20609dc, 275775488->0x40939, 3943->0x2281912, 524776->0x40e90912, 458766->?, 131074->0x6d878b0, -324730880->?, 3932165->0x10505d8, 283705344->0x8120612, 393232->0x2b0635, 17956874->0x18c9e3, 540217874->0x9060994, 539164683->0x70939, 552141445->0x1140e9, 2490382->0x8d87582, 105580042->0x30e90108, 1114368->0x46b000b, 42533667->0x40e9090a, 546021->?, 987369->?, 67764228->0xa940018, 1524277->0x79b10906, 1376565->0xe9a33, 860393->0x20409dc, 67764262->0x40939, 787513->0x2281912, 546021->0x40e90912, 1122537->?, 67764260->0x10808d8, 16974923->0x10606d8, 16843224->0x5d8d628, 16909016->?, 20177960->0x8940014, 51445763->0x76b10604, 25757218->0x136833, 104529947->0x8120612, 544210944->0x1310e9, 396125->0x90a000c, 788007->0x99635, 65539->0x1140e9, -323813376->0x78b07582, 5767173->0x10606d8, -1340014592->0x5d8f428, 42271011->0x4d80105, 51511826->?, 5374773->0xb643071, 562405->0xb0c0ed2, 51053892->0x40b11, 1122537->0x30002, 67764308->?, 85071122->0x380005, 87365138->0x10700000, 1395785758->0x20f67, -1746599911->0x1110e9, 138674184->0xa0003, 820577547->0x80113, 75956243->0x2a1034, 148702986->0x900113, 137953543->0x261036, 131989509->0x10000dd, 52953351->0x220039, -33093667->0xb701071, 563429->0xc0003, 1257705->0x1020e8, 101320552->0xb672070, 17106392->0x30c0032, -1780096216->0x823e8, 552140808->0x1760322, 4849677->0x820e5, -1729820918->0x1410e9, 552140808->0xa0000, 6815761->0x821e5, 820577802->0x1110e9, 108331027->0x10a0001, 88802469->0xade3070, -1780153599->0x23e80103, 283705352->0xe000c, 327693->0xa100071, 87557386->0x30c0000, -1780154356->0x120327, 105119752->0x30002, 820577025->?, 73728019->0x740005, 72025098->0x80000, 64488193->0x1e50010, -1356332797->0x10e90010, 852241->0x1000f, 131076->0x2e5010a, -322633728->0x10e90010, 13041669->0x2000e, 283705344->0x1ea020a, 655376->0x110011, 283705354->0x1333030a, 720912->0x3e50059, 271909130->0x10e90010, -1224278011->0x3000c, 2047322887->0x4e5030a, 561381->0x10e90010, 1052905->0x4000b, 786432->0x31b3040a, 561637->0x59242b3, 921833->0x6920301, 17563649->0x7220402, -1425557753->0x30700176, 403143175->0x5670ade, -2147024633->0x16350612, 1052905->0x892003e, 34209802->0x9120306, 81470226->0x342935, 1110704652->0x4090a92, 283705467->0x3b350b12, 655377->0xcd8002a, 37290506->0xc920203, -1830485908->0xcd8060c, 283705352->?, 131088->0xb080d90, 283705868->0x4e350e12, 655376->0xfd80019, 552141578->0xf920204, 3801102->0xfd8090f, -1796930806->?, 552140808->0x110508, 3407889->0xe30e9, 283706122->0xf0a0cf5, 720912->0x70f38, }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.exp(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.common.reedsolomon.GenericGF.getGeneratorBase():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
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
    public int getGeneratorBase() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            r0 = 281483566645263(0x100020000000f, double:1.390713601482894E-309)
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.getGeneratorBase():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.common.reedsolomon.GenericGF.getOne():com.google.zxing.common.reedsolomon.GenericGFPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    com.google.zxing.common.reedsolomon.GenericGFPoly getOne() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            return r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.getOne():com.google.zxing.common.reedsolomon.GenericGFPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.common.reedsolomon.GenericGF.getSize():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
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
    public int getSize() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            boolean r0 = r0 instanceof android.content.res.TypedArray
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.getSize():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.common.reedsolomon.GenericGF.getZero():com.google.zxing.common.reedsolomon.GenericGFPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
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
    com.google.zxing.common.reedsolomon.GenericGFPoly getZero() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = 17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.getZero():com.google.zxing.common.reedsolomon.GenericGFPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x30E5), method: com.google.zxing.common.reedsolomon.GenericGF.inverse(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x30E5)'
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
    int inverse(int r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L10
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x30E5)'
            r0 = r12771
            boolean r0 = r0 instanceof 
            // error: 0x0005: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
            r0 = move-result
            r4 = r2[r4]
            int r1 = r1 - r4
            int r1 = r1 + (-1)
            r4 = r0[r1]
            return r4
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.inverse(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x10E5), method: com.google.zxing.common.reedsolomon.GenericGF.log(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x10E5)'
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
    int log(int r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L7
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x10E5)'
            r0 = move-result
            r2 = r0[r2]
            return r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.log(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x20E5), method: com.google.zxing.common.reedsolomon.GenericGF.multiply(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x20E5)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x24E3), method: com.google.zxing.common.reedsolomon.GenericGF.multiply(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x24E3)'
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
    int multiply(int r3, int r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L16
            if (r4 != 0) goto L5
            goto L16
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x20E5)'
            r0 = r8677
            r0 = move-result
            r3 = r1[r3]
            r4 = r1[r4]
            int r3 = r3 + r4
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x24E3)'
            boolean r0 = r0 instanceof 
            // error: 0x000f: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
            r15 = r15
            int r3 = r3 % r4
            r3 = r0[r3]
            return r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.multiply(int, int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x21E3), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x21E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x20E9), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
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
    /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x20E9), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x21E3), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x21E3)'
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
    /*  JADX ERROR: Failed to decode insn: 0x001D: UNKNOWN(0x20E9), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001D: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0020: UNKNOWN(0x10E9), method: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0020: UNKNOWN(0x10E9)'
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
    public java.lang.String toString() {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GF(0x"
            r0.<init>(r1)
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x21E3)'
            java.lang.Class<L> r0 = L.class
            short r15 = r1[r0]
            r1 = move-result
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x20E9)'
            r16[r0] = r0
            r1 = 44
            // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x20E9)'
            r0 = r16[r0]
            // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x21E3)'
            boolean r0 = r0 instanceof 
            // error: 0x0017: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
            char r0 = r16[r0]
            r1 = 41
            // decode failed: Unknown instruction: '0x001D: UNKNOWN(0x20E9)'
            r0 = r16[r0]
            // decode failed: Unknown instruction: '0x0020: UNKNOWN(0x10E9)'
            r0 = r0
            r0 = move-result
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.GenericGF.toString():java.lang.String");
    }

    static {
        GenericGF genericGF = new GenericGF(301, 256, 1);
        DATA_MATRIX_FIELD_256 = genericGF;
        AZTEC_DATA_8 = genericGF;
    }
}
