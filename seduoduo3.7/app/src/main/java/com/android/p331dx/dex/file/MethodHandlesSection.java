package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstMethodHandle;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.MethodHandlesSection */
/* loaded from: classes.dex */
public final class MethodHandlesSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<CstMethodHandle, MethodHandleItem> f10115f = new TreeMap<>();

    public MethodHandlesSection(DexFile dexFile) {
        super("method_handles", dexFile, 8);
    }

    /* renamed from: a */
    public IndexedItem m34184a(Constant constant) {
        if (constant != null) {
            m34142g();
            MethodHandleItem methodHandleItem = this.f10115f.get((CstMethodHandle) constant);
            if (methodHandleItem != null) {
                return methodHandleItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    /* renamed from: b */
    public void m34182b(CstMethodHandle cstMethodHandle) {
        if (cstMethodHandle != null) {
            m34141h();
            if (this.f10115f.get(cstMethodHandle) == null) {
                this.f10115f.put(cstMethodHandle, new MethodHandleItem(cstMethodHandle));
                return;
            }
            return;
        }
        throw new NullPointerException("methodHandle == null");
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10115f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        int i = 0;
        for (MethodHandleItem methodHandleItem : this.f10115f.values()) {
            i++;
            methodHandleItem.m34200a(i);
        }
    }

    /* renamed from: a */
    public int m34183a(CstMethodHandle cstMethodHandle) {
        return this.f10115f.get(cstMethodHandle).m34199e();
    }
}
