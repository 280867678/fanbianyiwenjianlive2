package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstInterfaceMethodRef;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.MethodHandleItem */
/* loaded from: classes.dex */
public final class MethodHandleItem extends IndexedItem {

    /* renamed from: b */
    public final int f10113b = 8;

    /* renamed from: c */
    public final CstMethodHandle f10114c;

    public MethodHandleItem(CstMethodHandle cstMethodHandle) {
        this.f10114c = cstMethodHandle;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_METHOD_HANDLE_ITEM;
    }

    /* renamed from: b */
    public final int m34185b(DexFile dexFile) {
        Constant j = this.f10114c.m33789j();
        if (this.f10114c.m33788k()) {
            return dexFile.m34234f().m34204a((CstFieldRef) j);
        }
        if (this.f10114c.m33787p()) {
            if (j instanceof CstInterfaceMethodRef) {
                j = ((CstInterfaceMethodRef) j).m33815s();
            }
            return dexFile.m34228l().m34177a((CstBaseMethodRef) j);
        }
        throw new IllegalStateException("Unhandled invocation type");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 8;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        dexFile.m34229k().m34182b(this.f10114c);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int b = m34185b(dexFile);
        int i = this.f10114c.m33790i();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + this.f10114c.toString());
            annotatedOutput.mo33342a(2, "type:     " + Hex.m33308e(i) + (" // " + CstMethodHandle.m33794a(i)));
            annotatedOutput.mo33342a(2, "reserved: " + Hex.m33308e(0));
            String str = " // " + this.f10114c.m33789j().toString();
            if (this.f10114c.m33788k()) {
                annotatedOutput.mo33342a(2, "fieldId:  " + Hex.m33308e(b) + str);
            } else {
                annotatedOutput.mo33342a(2, "methodId: " + Hex.m33308e(b) + str);
            }
            annotatedOutput.mo33342a(2, "reserved: " + Hex.m33308e(0));
        }
        annotatedOutput.writeShort(i);
        annotatedOutput.writeShort(0);
        annotatedOutput.writeShort(m34185b(dexFile));
        annotatedOutput.writeShort(0);
    }
}
