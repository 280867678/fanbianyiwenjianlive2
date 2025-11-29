package com.tencent.tinker.android.p396dx.instruction;

import com.tencent.tinker.android.dex.DexException;
import com.tencent.tinker.android.dex.util.CompareUtils;
import com.tencent.tinker.android.p396dx.util.Hex;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.EOFException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.tencent.tinker.android.dx.instruction.InstructionComparator */
/* loaded from: classes5.dex */
public abstract class InstructionComparator {
    private final InstructionHolder[] insnHolders1;
    private final InstructionHolder[] insnHolders2;
    private final short[] insns1;
    private final short[] insns2;
    private final Set<String> visitedInsnAddrPairs;

    protected abstract boolean compareField(int i, int i2);

    protected abstract boolean compareMethod(int i, int i2);

    protected abstract boolean compareString(int i, int i2);

    protected abstract boolean compareType(int i, int i2);

    public InstructionComparator(short[] sArr, short[] sArr2) {
        this.insns1 = sArr;
        this.insns2 = sArr2;
        if (sArr != null) {
            this.insnHolders1 = readInstructionsIntoHolders(new ShortArrayCodeInput(sArr), sArr.length);
        } else {
            this.insnHolders1 = null;
        }
        if (sArr2 != null) {
            this.insnHolders2 = readInstructionsIntoHolders(new ShortArrayCodeInput(sArr2), sArr2.length);
        } else {
            this.insnHolders2 = null;
        }
        this.visitedInsnAddrPairs = new HashSet();
    }

    private InstructionHolder[] readInstructionsIntoHolders(ShortArrayCodeInput shortArrayCodeInput, int i) {
        shortArrayCodeInput.reset();
        final InstructionHolder[] instructionHolderArr = new InstructionHolder[i];
        try {
            new InstructionReader(shortArrayCodeInput).accept(new InstructionVisitor(null) { // from class: com.tencent.tinker.android.dx.instruction.InstructionComparator.1
                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitZeroRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitOneRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = 1;
                    instructionHolder.f46597a = i7;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitTwoRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7, int i8) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = 2;
                    instructionHolder.f46597a = i7;
                    instructionHolder.f46598b = i8;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitThreeRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7, int i8, int i9) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = 3;
                    instructionHolder.f46597a = i7;
                    instructionHolder.f46598b = i8;
                    instructionHolder.f46599c = i9;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitFourRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7, int i8, int i9, int i10) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = 4;
                    instructionHolder.f46597a = i7;
                    instructionHolder.f46598b = i8;
                    instructionHolder.f46599c = i9;
                    instructionHolder.f46600d = i10;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitFiveRegisterInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7, int i8, int i9, int i10, int i11) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = 5;
                    instructionHolder.f46597a = i7;
                    instructionHolder.f46598b = i8;
                    instructionHolder.f46599c = i9;
                    instructionHolder.f46600d = i10;
                    instructionHolder.f46601e = i11;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitRegisterRangeInsn(int i2, int i3, int i4, int i5, int i6, long j, int i7, int i8) {
                    InstructionHolder instructionHolder = new InstructionHolder();
                    instructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    instructionHolder.address = i2;
                    instructionHolder.opcode = i3;
                    instructionHolder.index = i4;
                    instructionHolder.target = i6;
                    instructionHolder.literal = j;
                    instructionHolder.registerCount = i8;
                    instructionHolder.f46597a = i7;
                    instructionHolderArr[i2] = instructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitSparseSwitchPayloadInsn(int i2, int i3, int[] iArr, int[] iArr2) {
                    SparseSwitchPayloadInsntructionHolder sparseSwitchPayloadInsntructionHolder = new SparseSwitchPayloadInsntructionHolder();
                    sparseSwitchPayloadInsntructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    sparseSwitchPayloadInsntructionHolder.address = i2;
                    sparseSwitchPayloadInsntructionHolder.opcode = i3;
                    sparseSwitchPayloadInsntructionHolder.keys = iArr;
                    sparseSwitchPayloadInsntructionHolder.targets = iArr2;
                    instructionHolderArr[i2] = sparseSwitchPayloadInsntructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitPackedSwitchPayloadInsn(int i2, int i3, int i4, int[] iArr) {
                    PackedSwitchPayloadInsntructionHolder packedSwitchPayloadInsntructionHolder = new PackedSwitchPayloadInsntructionHolder();
                    packedSwitchPayloadInsntructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    packedSwitchPayloadInsntructionHolder.address = i2;
                    packedSwitchPayloadInsntructionHolder.opcode = i3;
                    packedSwitchPayloadInsntructionHolder.firstKey = i4;
                    packedSwitchPayloadInsntructionHolder.targets = iArr;
                    instructionHolderArr[i2] = packedSwitchPayloadInsntructionHolder;
                }

                @Override // com.tencent.tinker.android.p396dx.instruction.InstructionVisitor
                public void visitFillArrayDataPayloadInsn(int i2, int i3, Object obj, int i4, int i5) {
                    FillArrayDataPayloadInstructionHolder fillArrayDataPayloadInstructionHolder = new FillArrayDataPayloadInstructionHolder();
                    fillArrayDataPayloadInstructionHolder.insnFormat = InstructionCodec.getInstructionFormat(i3);
                    fillArrayDataPayloadInstructionHolder.address = i2;
                    fillArrayDataPayloadInstructionHolder.opcode = i3;
                    fillArrayDataPayloadInstructionHolder.data = obj;
                    fillArrayDataPayloadInstructionHolder.size = i4;
                    fillArrayDataPayloadInstructionHolder.elementWidth = i5;
                    instructionHolderArr[i2] = fillArrayDataPayloadInstructionHolder;
                }
            });
            return instructionHolderArr;
        } catch (EOFException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0099, code lost:
        r0 = r12.insnHolders2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009c, code lost:
        if (r3 >= r0.length) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a2, code lost:
        if (r0[r3] == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a4, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a7, code lost:
        if (r4 != r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00aa, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean compare() {
        /*
            Method dump skipped, instructions count: 173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.android.p396dx.instruction.InstructionComparator.compare():boolean");
    }

    public boolean isSameInstruction(int i, int i2) {
        InstructionHolder instructionHolder = this.insnHolders1[i];
        InstructionHolder instructionHolder2 = this.insnHolders2[i2];
        if (instructionHolder == null && instructionHolder2 == null) {
            return true;
        }
        if (instructionHolder == null || instructionHolder2 == null || instructionHolder.opcode != instructionHolder2.opcode) {
            return false;
        }
        int i3 = instructionHolder.opcode;
        int i4 = instructionHolder.insnFormat;
        if (!(i4 == 2 || i4 == 11)) {
            if (i4 != 13) {
                if (!(i4 == 15 || i4 == 21 || i4 == 7)) {
                    if (i4 != 8) {
                        if (i4 != 18) {
                            if (!(i4 == 19 || i4 == 23 || i4 == 24)) {
                                switch (i4) {
                                    case 26:
                                        FillArrayDataPayloadInstructionHolder fillArrayDataPayloadInstructionHolder = (FillArrayDataPayloadInstructionHolder) instructionHolder;
                                        FillArrayDataPayloadInstructionHolder fillArrayDataPayloadInstructionHolder2 = (FillArrayDataPayloadInstructionHolder) instructionHolder2;
                                        if (!(fillArrayDataPayloadInstructionHolder.elementWidth == fillArrayDataPayloadInstructionHolder2.elementWidth && fillArrayDataPayloadInstructionHolder.size == fillArrayDataPayloadInstructionHolder2.size)) {
                                            return false;
                                        }
                                        int i5 = fillArrayDataPayloadInstructionHolder.elementWidth;
                                        if (i5 == 1) {
                                            return CompareUtils.uArrCompare((byte[]) fillArrayDataPayloadInstructionHolder.data, (byte[]) fillArrayDataPayloadInstructionHolder2.data) == 0;
                                        }
                                        if (i5 == 2) {
                                            return CompareUtils.uArrCompare((short[]) fillArrayDataPayloadInstructionHolder.data, (short[]) fillArrayDataPayloadInstructionHolder2.data) == 0;
                                        }
                                        if (i5 == 4) {
                                            return CompareUtils.uArrCompare((int[]) fillArrayDataPayloadInstructionHolder.data, (int[]) fillArrayDataPayloadInstructionHolder2.data) == 0;
                                        }
                                        if (i5 == 8) {
                                            return CompareUtils.sArrCompare((long[]) fillArrayDataPayloadInstructionHolder.data, (long[]) fillArrayDataPayloadInstructionHolder2.data) == 0;
                                        }
                                        throw new DexException("bogus element_width: " + Hex.m26442u2(i5));
                                    case 27:
                                        PackedSwitchPayloadInsntructionHolder packedSwitchPayloadInsntructionHolder = (PackedSwitchPayloadInsntructionHolder) instructionHolder;
                                        PackedSwitchPayloadInsntructionHolder packedSwitchPayloadInsntructionHolder2 = (PackedSwitchPayloadInsntructionHolder) instructionHolder2;
                                        if (!(packedSwitchPayloadInsntructionHolder.firstKey == packedSwitchPayloadInsntructionHolder2.firstKey && packedSwitchPayloadInsntructionHolder.targets.length == packedSwitchPayloadInsntructionHolder2.targets.length)) {
                                            return false;
                                        }
                                        int length = packedSwitchPayloadInsntructionHolder.targets.length;
                                        for (int i6 = 0; i6 < length; i6++) {
                                            if (!isSameInstruction(packedSwitchPayloadInsntructionHolder.targets[i6], packedSwitchPayloadInsntructionHolder2.targets[i6])) {
                                                return false;
                                            }
                                        }
                                        return true;
                                    case 28:
                                        SparseSwitchPayloadInsntructionHolder sparseSwitchPayloadInsntructionHolder = (SparseSwitchPayloadInsntructionHolder) instructionHolder;
                                        SparseSwitchPayloadInsntructionHolder sparseSwitchPayloadInsntructionHolder2 = (SparseSwitchPayloadInsntructionHolder) instructionHolder2;
                                        if (!(CompareUtils.uArrCompare(sparseSwitchPayloadInsntructionHolder.keys, sparseSwitchPayloadInsntructionHolder2.keys) == 0 && sparseSwitchPayloadInsntructionHolder.targets.length == sparseSwitchPayloadInsntructionHolder2.targets.length)) {
                                            return false;
                                        }
                                        int length2 = sparseSwitchPayloadInsntructionHolder.targets.length;
                                        for (int i7 = 0; i7 < length2; i7++) {
                                            if (!isSameInstruction(sparseSwitchPayloadInsntructionHolder.targets[i7], sparseSwitchPayloadInsntructionHolder2.targets[i7])) {
                                                return false;
                                            }
                                        }
                                        return true;
                                    default:
                                        return instructionHolder.literal == instructionHolder2.literal && instructionHolder.registerCount == instructionHolder2.registerCount && instructionHolder.f46597a == instructionHolder2.f46597a && instructionHolder.f46598b == instructionHolder2.f46598b && instructionHolder.f46599c == instructionHolder2.f46599c && instructionHolder.f46600d == instructionHolder2.f46600d && instructionHolder.f46601e == instructionHolder2.f46601e;
                                }
                            }
                        }
                    }
                }
            }
            return compareIndex(i3, instructionHolder.index, instructionHolder2.index);
        }
        if (this.visitedInsnAddrPairs.add(i + C16737c.f52603s + i2)) {
            return isSameInstruction(instructionHolder.target, instructionHolder2.target);
        }
        return true;
    }

    private boolean compareIndex(int i, int i2, int i3) {
        int instructionIndexType = InstructionCodec.getInstructionIndexType(i);
        if (instructionIndexType == 2) {
            return compareType(i2, i3);
        }
        if (instructionIndexType == 3) {
            return compareString(i2, i3);
        }
        if (instructionIndexType == 4) {
            return compareMethod(i2, i3);
        }
        if (instructionIndexType != 5) {
            return i2 == i3;
        }
        return compareField(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.tinker.android.dx.instruction.InstructionComparator$InstructionHolder */
    /* loaded from: classes5.dex */
    public static class InstructionHolder {

        /* renamed from: a */
        int f46597a;
        int address;

        /* renamed from: b */
        int f46598b;

        /* renamed from: c */
        int f46599c;

        /* renamed from: d */
        int f46600d;

        /* renamed from: e */
        int f46601e;
        int index;
        int insnFormat;
        long literal;
        int opcode;
        int registerCount;
        int target;

        private InstructionHolder() {
            this.insnFormat = 0;
            this.address = -1;
            this.opcode = -1;
            this.index = 0;
            this.target = 0;
            this.literal = 0L;
            this.registerCount = 0;
            this.f46597a = 0;
            this.f46598b = 0;
            this.f46599c = 0;
            this.f46600d = 0;
            this.f46601e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.tinker.android.dx.instruction.InstructionComparator$SparseSwitchPayloadInsntructionHolder */
    /* loaded from: classes5.dex */
    public static class SparseSwitchPayloadInsntructionHolder extends InstructionHolder {
        int[] keys;
        int[] targets;

        private SparseSwitchPayloadInsntructionHolder() {
            super();
            this.keys = null;
            this.targets = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.tinker.android.dx.instruction.InstructionComparator$PackedSwitchPayloadInsntructionHolder */
    /* loaded from: classes5.dex */
    public static class PackedSwitchPayloadInsntructionHolder extends InstructionHolder {
        int firstKey;
        int[] targets;

        private PackedSwitchPayloadInsntructionHolder() {
            super();
            this.firstKey = 0;
            this.targets = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.tinker.android.dx.instruction.InstructionComparator$FillArrayDataPayloadInstructionHolder */
    /* loaded from: classes5.dex */
    public static class FillArrayDataPayloadInstructionHolder extends InstructionHolder {
        Object data;
        int elementWidth;
        int size;

        private FillArrayDataPayloadInstructionHolder() {
            super();
            this.data = null;
            this.size = 0;
            this.elementWidth = 0;
        }
    }
}
