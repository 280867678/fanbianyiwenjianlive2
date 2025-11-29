package com.android.p331dx.dex.file;

import com.android.dex.DexIndexOverflowException;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.TypeIdsSection */
/* loaded from: classes.dex */
public final class TypeIdsSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<Type, TypeIdItem> f10153f = new TreeMap<>();

    public TypeIdsSection(DexFile dexFile) {
        super("type_ids", dexFile, 4);
    }

    /* renamed from: a */
    public IndexedItem m34123a(Constant constant) {
        if (constant != null) {
            m34142g();
            TypeIdItem typeIdItem = this.f10153f.get(((CstType) constant).m33762i());
            if (typeIdItem != null) {
                return typeIdItem;
            }
            throw new IllegalArgumentException("not found: " + constant);
        }
        throw new NullPointerException("cst == null");
    }

    /* renamed from: b */
    public synchronized TypeIdItem m34119b(Type type) {
        TypeIdItem typeIdItem;
        if (type != null) {
            m34141h();
            typeIdItem = this.f10153f.get(type);
            if (typeIdItem == null) {
                typeIdItem = new TypeIdItem(new CstType(type));
                this.f10153f.put(type, typeIdItem);
            }
        } else {
            throw new NullPointerException("type == null");
        }
        return typeIdItem;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10153f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        Iterator<? extends Item> it = mo34118d().iterator();
        int i = 0;
        while (it.hasNext()) {
            ((TypeIdItem) it.next()).m34200a(i);
            i++;
        }
    }

    /* renamed from: d */
    public void m34117d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10153f.size();
        int c = size == 0 ? 0 : m34145c();
        if (size <= 65536) {
            if (annotatedOutput.mo33334e()) {
                annotatedOutput.mo33342a(4, "type_ids_size:   " + Hex.m33305h(size));
                annotatedOutput.mo33342a(4, "type_ids_off:    " + Hex.m33305h(c));
            }
            annotatedOutput.writeInt(size);
            annotatedOutput.writeInt(c);
            return;
        }
        throw new DexIndexOverflowException(String.format("Too many type identifiers to fit in one dex file: %1$d; max is %2$d.%nYou may try using multi-dex. If multi-dex is enabled then the list of classes for the main dex list is too large.", Integer.valueOf(mo34118d().size()), 65536));
    }

    /* renamed from: a */
    public int m34121a(Type type) {
        if (type != null) {
            m34142g();
            TypeIdItem typeIdItem = this.f10153f.get(type);
            if (typeIdItem != null) {
                return typeIdItem.m34199e();
            }
            throw new IllegalArgumentException("not found: " + type);
        }
        throw new NullPointerException("type == null");
    }

    /* renamed from: b */
    public synchronized TypeIdItem m34120b(CstType cstType) {
        TypeIdItem typeIdItem;
        if (cstType != null) {
            m34141h();
            Type i = cstType.m33762i();
            typeIdItem = this.f10153f.get(i);
            if (typeIdItem == null) {
                typeIdItem = new TypeIdItem(cstType);
                this.f10153f.put(i, typeIdItem);
            }
        } else {
            throw new NullPointerException("type == null");
        }
        return typeIdItem;
    }

    /* renamed from: a */
    public int m34122a(CstType cstType) {
        if (cstType != null) {
            return m34121a(cstType.m33762i());
        }
        throw new NullPointerException("type == null");
    }
}
