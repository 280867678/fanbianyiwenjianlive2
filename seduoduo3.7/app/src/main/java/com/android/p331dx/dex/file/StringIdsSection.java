package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.StringIdsSection */
/* loaded from: classes.dex */
public final class StringIdsSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<CstString, StringIdItem> f10152f = new TreeMap<>();

    public StringIdsSection(DexFile dexFile) {
        super("string_ids", dexFile, 4);
    }

    /* renamed from: a */
    public IndexedItem m34129a(Constant constant) {
        if (constant != null) {
            m34142g();
            StringIdItem stringIdItem = this.f10152f.get((CstString) constant);
            if (stringIdItem != null) {
                return stringIdItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    /* renamed from: b */
    public StringIdItem m34127b(CstString cstString) {
        return m34130a(new StringIdItem(cstString));
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10152f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        int i = 0;
        for (StringIdItem stringIdItem : this.f10152f.values()) {
            stringIdItem.m34200a(i);
            i++;
        }
    }

    /* renamed from: d */
    public void m34126d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10152f.size();
        int c = size == 0 ? 0 : m34145c();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "string_ids_size: " + Hex.m33305h(size));
            annotatedOutput.mo33342a(4, "string_ids_off:  " + Hex.m33305h(c));
        }
        annotatedOutput.writeInt(size);
        annotatedOutput.writeInt(c);
    }

    /* renamed from: a */
    public synchronized StringIdItem m34130a(StringIdItem stringIdItem) {
        if (stringIdItem != null) {
            m34141h();
            CstString h = stringIdItem.m34131h();
            StringIdItem stringIdItem2 = this.f10152f.get(h);
            if (stringIdItem2 != null) {
                return stringIdItem2;
            }
            this.f10152f.put(h, stringIdItem);
            return stringIdItem;
        }
        throw new NullPointerException("string == null");
    }

    /* renamed from: a */
    public int m34128a(CstString cstString) {
        if (cstString != null) {
            m34142g();
            StringIdItem stringIdItem = this.f10152f.get(cstString);
            if (stringIdItem != null) {
                return stringIdItem.m34199e();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("string == null");
    }
}
