package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.rop.code.InsnList */
/* loaded from: classes.dex */
public final class InsnList extends FixedSizeList {
    public InsnList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34009a(int i, Insn insn) {
        m33322a(i, (Object) insn);
    }

    public Insn get(int i) {
        return (Insn) m33318c(i);
    }

    /* renamed from: r */
    public Insn m34006r() {
        return get(size() - 1);
    }

    /* renamed from: a */
    public void m34008a(Insn.Visitor visitor) {
        int size = size();
        for (int i = 0; i < size; i++) {
            get(i).mo33852a(visitor);
        }
    }

    /* renamed from: a */
    public boolean m34007a(InsnList insnList) {
        int size;
        if (insnList == null || (size = size()) != insnList.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).mo33854a(insnList.get(i))) {
                return false;
            }
        }
        return true;
    }
}
