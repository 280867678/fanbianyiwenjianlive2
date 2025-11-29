package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.FieldIdsSection */
/* loaded from: classes.dex */
public final class FieldIdsSection extends MemberIdsSection {

    /* renamed from: f */
    public final TreeMap<CstFieldRef, FieldIdItem> f10073f = new TreeMap<>();

    public FieldIdsSection(DexFile dexFile) {
        super("field_ids", dexFile);
    }

    /* renamed from: a */
    public IndexedItem m34205a(Constant constant) {
        if (constant != null) {
            m34142g();
            FieldIdItem fieldIdItem = this.f10073f.get((CstFieldRef) constant);
            if (fieldIdItem != null) {
                return fieldIdItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    /* renamed from: b */
    public synchronized FieldIdItem m34203b(CstFieldRef cstFieldRef) {
        FieldIdItem fieldIdItem;
        if (cstFieldRef != null) {
            m34141h();
            fieldIdItem = this.f10073f.get(cstFieldRef);
            if (fieldIdItem == null) {
                fieldIdItem = new FieldIdItem(cstFieldRef);
                this.f10073f.put(cstFieldRef, fieldIdItem);
            }
        } else {
            throw new NullPointerException("field == null");
        }
        return fieldIdItem;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10073f.values();
    }

    /* renamed from: d */
    public void m34202d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10073f.size();
        int c = size == 0 ? 0 : m34145c();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "field_ids_size:  " + Hex.m33305h(size));
            annotatedOutput.mo33342a(4, "field_ids_off:   " + Hex.m33305h(c));
        }
        annotatedOutput.writeInt(size);
        annotatedOutput.writeInt(c);
    }

    /* renamed from: a */
    public int m34204a(CstFieldRef cstFieldRef) {
        if (cstFieldRef != null) {
            m34142g();
            FieldIdItem fieldIdItem = this.f10073f.get(cstFieldRef);
            if (fieldIdItem != null) {
                return fieldIdItem.m34199e();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("ref == null");
    }
}
