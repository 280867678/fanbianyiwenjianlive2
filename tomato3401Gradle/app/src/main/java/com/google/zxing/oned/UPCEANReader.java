package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public abstract class UPCEANReader extends OneDReader {
    private final StringBuilder decodeRowStringBuffer;
    private final EANManufacturerOrgSupport eanManSupport;
    private final UPCEANExtensionSupport extensionReader;
    static final int[] START_END_PATTERN = {1, 1, 1};
    static final int[] MIDDLE_PATTERN = {1, 1, 1, 1, 1};
    static final int[] END_PATTERN = {1, 1, 1, 1, 1, 1};
    static final int[][] L_PATTERNS = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
    static final int[][] L_AND_G_PATTERNS = new int[20];

    /*  JADX ERROR: Failed to decode insn: 0x000A: UNKNOWN(0x20E8), method: com.google.zxing.oned.UPCEANReader.<init>():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000A: UNKNOWN(0x20E8)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0011: UNKNOWN(0x20E8), method: com.google.zxing.oned.UPCEANReader.<init>():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0011: UNKNOWN(0x20E8)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x20E8), method: com.google.zxing.oned.UPCEANReader.<init>():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x20E8)'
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
    protected UPCEANReader() {
        /*
            r2 = this;
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 20
            r0.<init>(r1)
            // decode failed: Unknown instruction: '0x000A: UNKNOWN(0x20E8)'
            r0 = r34
            long r1 = r1 << r0
            r0.<init>()
            // decode failed: Unknown instruction: '0x0011: UNKNOWN(0x20E8)'
            return r0
            com.google.zxing.oned.EANManufacturerOrgSupport r0 = new com.google.zxing.oned.EANManufacturerOrgSupport
            r0.<init>()
            // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x20E8)'
            r0 = move-result
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.<init>():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]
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
    /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0015: UNKNOWN(0x20E9), method: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0015: UNKNOWN(0x20E9)'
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
    private static int[] findGuardPattern(com.google.zxing.common.BitArray r9, int r10, boolean r11, int[] r12, int[] r13) throws com.google.zxing.NotFoundException {
        /*
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = 655369(0xa0009, float:9.18368E-40)
            if (r11 == 0) goto Lb
            // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x20E9)'
            r0 = 169(0xa9, float:2.37E-43)
            r10 = move-result
            goto Lf
            // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
            r0 = 0
            float r0 = r10 / r10
            int r1 = r12.length
            r2 = 0
            r4 = r10
            r3 = 0
            if (r10 >= r0) goto L57
            // decode failed: Unknown instruction: '0x0015: UNKNOWN(0x20E9)'
            return r0
            float r0 = r10 / r5
            r6 = 1
            if (r5 == r11) goto L22
            r5 = r13[r3]
            int r5 = r5 + r6
            r13[r3] = r5
            goto L54
            int r5 = r1 + (-1)
            if (r3 != r5) goto L4e
            r5 = 1060320051(0x3f333333, float:0.7)
            com.google.zxing.oned.OneDReader.patternMatchVariance(r13, r12, r5)
            r5 = move-result
            r7 = 1056293519(0x3ef5c28f, float:0.48)
            r8 = 2
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L3c
            int[] r9 = new int[r8]
            r9[r2] = r4
            r9[r6] = r10
            return r9
            r5 = r13[r2]
            r7 = r13[r6]
            int r5 = r5 + r7
            int r4 = r4 + r5
            int r5 = r3 + (-1)
            java.lang.System.arraycopy(r13, r8, r13, r2, r5)
            r13[r5] = r2
            r13[r3] = r2
            int r3 = r3 + (-1)
            goto L50
            int r3 = r3 + 1
            r13[r3] = r6
            r11 = r11 ^ 1
            int r10 = r10 + 1
            goto L13
            com.google.zxing.NotFoundException.getNotFoundInstance()
            r9 = move-result
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0023: UNKNOWN(0x40E9), method: com.google.zxing.oned.UPCEANReader.findStartGuardPattern(com.google.zxing.common.BitArray):int[]
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0023: UNKNOWN(0x40E9)'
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
    static int[] findStartGuardPattern(com.google.zxing.common.BitArray r7) throws com.google.zxing.NotFoundException {
        /*
            int[] r0 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int r0 = r0.length
            int[] r0 = new int[r0]
            r1 = 0
            r2 = 0
            r3 = r2
            r2 = 0
            r4 = 0
            if (r2 != 0) goto L29
            int[] r3 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int r3 = r3.length
            java.util.Arrays.fill(r0, r1, r3, r1)
            int[] r3 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            findGuardPattern(r7, r4, r1, r3, r0)
            r3 = move-result
            r4 = r3[r1]
            r5 = 1
            r5 = r3[r5]
            int r6 = r5 - r4
            int r6 = r4 - r6
            if (r6 < 0) goto L27
            // decode failed: Unknown instruction: '0x0023: UNKNOWN(0x40E9)'
            r0 = 5223(0x1467, double:2.5805E-320)
            r2 = move-result
            r4 = r5
            goto La
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.findStartGuardPattern(com.google.zxing.common.BitArray):int[]");
    }

    protected abstract int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb) throws NotFoundException;

    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x54E9), method: com.google.zxing.oned.UPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map<com.google.zxing.DecodeHintType, ?>):com.google.zxing.Result
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x54E9)'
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
    @Override // com.google.zxing.oned.OneDReader
    public com.google.zxing.Result decodeRow(int r2, com.google.zxing.common.BitArray r3, java.util.Map<com.google.zxing.DecodeHintType, ?> r4) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r1 = this;
            findStartGuardPattern(r3)
            r0 = move-result
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x54E9)'
            return r0
            int r3 = r0.length
            r2 = move-result
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    abstract BarcodeFormat getBarcodeFormat();

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    static {
        /*
            r0 = 3
            int[] r1 = new int[r0]
            r1 = {x009c: FILL_ARRAY_DATA  , data: [1, 1, 1} // fill-array
            com.google.zxing.oned.UPCEANReader.START_END_PATTERN = r1
            r1 = 5
            int[] r2 = new int[r1]
            r2 = {x00a6: FILL_ARRAY_DATA  , data: [1, 1, 1, 1, 1} // fill-array
            com.google.zxing.oned.UPCEANReader.MIDDLE_PATTERN = r2
            r2 = 6
            int[] r3 = new int[r2]
            r3 = {x00b4: FILL_ARRAY_DATA  , data: [1, 1, 1, 1, 1, 1} // fill-array
            com.google.zxing.oned.UPCEANReader.END_PATTERN = r3
            r3 = 10
            int[][] r4 = new int[r3]
            r5 = 4
            int[] r6 = new int[r5]
            r6 = {x00c4: FILL_ARRAY_DATA  , data: [3, 2, 1, 1} // fill-array
            r7 = 0
            r4[r7] = r6
            int[] r6 = new int[r5]
            r6 = {x00d0: FILL_ARRAY_DATA  , data: [2, 2, 2, 1} // fill-array
            r8 = 1
            r4[r8] = r6
            int[] r6 = new int[r5]
            r6 = {x00dc: FILL_ARRAY_DATA  , data: [2, 1, 2, 2} // fill-array
            r9 = 2
            r4[r9] = r6
            int[] r6 = new int[r5]
            r6 = {x00e8: FILL_ARRAY_DATA  , data: [1, 4, 1, 1} // fill-array
            r4[r0] = r6
            int[] r0 = new int[r5]
            r0 = {x00f4: FILL_ARRAY_DATA  , data: [1, 1, 3, 2} // fill-array
            r4[r5] = r0
            int[] r0 = new int[r5]
            r0 = {x0100: FILL_ARRAY_DATA  , data: [1, 2, 3, 1} // fill-array
            r4[r1] = r0
            int[] r0 = new int[r5]
            r0 = {x010c: FILL_ARRAY_DATA  , data: [1, 1, 1, 4} // fill-array
            r4[r2] = r0
            int[] r0 = new int[r5]
            r0 = {x0118: FILL_ARRAY_DATA  , data: [1, 3, 1, 2} // fill-array
            r1 = 7
            r4[r1] = r0
            int[] r0 = new int[r5]
            r0 = {x0124: FILL_ARRAY_DATA  , data: [1, 2, 1, 3} // fill-array
            r1 = 8
            r4[r1] = r0
            int[] r0 = new int[r5]
            r0 = {x0130: FILL_ARRAY_DATA  , data: [3, 1, 1, 2} // fill-array
            r1 = 9
            r4[r1] = r0
            com.google.zxing.oned.UPCEANReader.L_PATTERNS = r4
            r0 = 20
            int[][] r1 = new int[r0]
            com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS = r1
            int[][] r1 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            int[][] r2 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            java.lang.System.arraycopy(r1, r7, r2, r7, r3)
        L7a:
            if (r3 >= r0) goto L9a
            int[][] r1 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            int r2 = r3 + (-10)
            r1 = r1[r2]
            int r2 = r1.length
            int[] r2 = new int[r2]
            r4 = 0
        L86:
            int r5 = r1.length
            if (r4 >= r5) goto L93
            int r5 = r1.length
            int r5 = r5 - r4
            int r5 = r5 - r8
            r5 = r1[r5]
            r2[r4] = r5
            int r4 = r4 + 1
            goto L86
        L93:
            int[][] r1 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            r1[r3] = r2
            int r3 = r3 + 1
            goto L7a
        L9a:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.<clinit>():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean checkChecksum(String str) throws FormatException {
        return checkStandardUPCEANChecksum(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean checkStandardUPCEANChecksum(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return getStandardUPCEANChecksum(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getStandardUPCEANChecksum(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    int[] decodeEnd(BitArray bitArray, int i) throws NotFoundException {
        return findGuardPattern(bitArray, i, false, START_END_PATTERN);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] findGuardPattern(BitArray bitArray, int i, boolean z, int[] iArr) throws NotFoundException {
        return findGuardPattern(bitArray, i, z, iArr, new int[iArr.length]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int decodeDigit(BitArray bitArray, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        OneDReader.recordPattern(bitArray, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float patternMatchVariance = OneDReader.patternMatchVariance(iArr, iArr2[i3], 0.7f);
            if (patternMatchVariance < f) {
                i2 = i3;
                f = patternMatchVariance;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
