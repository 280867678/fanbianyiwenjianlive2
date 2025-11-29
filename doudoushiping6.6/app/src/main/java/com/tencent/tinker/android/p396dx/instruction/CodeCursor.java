package com.tencent.tinker.android.p396dx.instruction;

import com.tencent.tinker.android.utils.SparseIntArray;

/* renamed from: com.tencent.tinker.android.dx.instruction.CodeCursor */
/* loaded from: classes5.dex */
public abstract class CodeCursor {
    private final SparseIntArray baseAddressMap = new SparseIntArray();
    private int cursor = 0;

    public final int cursor() {
        return this.cursor;
    }

    public final int baseAddressForCursor() {
        int indexOfKey = this.baseAddressMap.indexOfKey(this.cursor);
        if (indexOfKey < 0) {
            return this.cursor;
        }
        return this.baseAddressMap.valueAt(indexOfKey);
    }

    public final void setBaseAddress(int i, int i2) {
        this.baseAddressMap.put(i, i2);
    }

    public void reset() {
        this.baseAddressMap.clear();
        this.cursor = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void advance(int i) {
        this.cursor += i;
    }
}
