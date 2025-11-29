package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.MethodIdsSection */
/* loaded from: classes.dex */
public final class MethodIdsSection extends MemberIdsSection {

    /* renamed from: f */
    public final TreeMap<CstBaseMethodRef, MethodIdItem> f10116f = new TreeMap<>();

    public MethodIdsSection(DexFile dexFile) {
        super("method_ids", dexFile);
    }

    /* renamed from: a */
    public IndexedItem m34178a(Constant constant) {
        if (constant != null) {
            m34142g();
            MethodIdItem methodIdItem = this.f10116f.get((CstBaseMethodRef) constant);
            if (methodIdItem != null) {
                return methodIdItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    /* renamed from: b */
    public synchronized MethodIdItem m34176b(CstBaseMethodRef cstBaseMethodRef) {
        MethodIdItem methodIdItem;
        if (cstBaseMethodRef != null) {
            m34141h();
            methodIdItem = this.f10116f.get(cstBaseMethodRef);
            if (methodIdItem == null) {
                methodIdItem = new MethodIdItem(cstBaseMethodRef);
                this.f10116f.put(cstBaseMethodRef, methodIdItem);
            }
        } else {
            throw new NullPointerException("method == null");
        }
        return methodIdItem;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10116f.values();
    }

    /* renamed from: d */
    public void m34175d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10116f.size();
        int c = size == 0 ? 0 : m34145c();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "method_ids_size: " + Hex.m33305h(size));
            annotatedOutput.mo33342a(4, "method_ids_off:  " + Hex.m33305h(c));
        }
        annotatedOutput.writeInt(size);
        annotatedOutput.writeInt(c);
    }

    /* renamed from: a */
    public int m34177a(CstBaseMethodRef cstBaseMethodRef) {
        if (cstBaseMethodRef != null) {
            m34142g();
            MethodIdItem methodIdItem = this.f10116f.get(cstBaseMethodRef);
            if (methodIdItem != null) {
                return methodIdItem.m34199e();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("ref == null");
    }
}
