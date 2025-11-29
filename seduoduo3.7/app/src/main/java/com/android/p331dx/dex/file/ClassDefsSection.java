package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.ClassDefsSection */
/* loaded from: classes.dex */
public final class ClassDefsSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<Type, ClassDefItem> f10011f = new TreeMap<>();

    /* renamed from: g */
    public ArrayList<ClassDefItem> f10012g = null;

    public ClassDefsSection(DexFile dexFile) {
        super("class_defs", dexFile, 4);
    }

    /* renamed from: a */
    public IndexedItem m34286a(Constant constant) {
        if (constant != null) {
            m34142g();
            ClassDefItem classDefItem = this.f10011f.get(((CstType) constant).m33762i());
            if (classDefItem != null) {
                return classDefItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        ArrayList<ClassDefItem> arrayList = this.f10012g;
        return arrayList != null ? arrayList : this.f10011f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        int size = this.f10011f.size();
        this.f10012g = new ArrayList<>(size);
        int i = 0;
        for (Type type : this.f10011f.keySet()) {
            i = m34285a(type, i, size - i);
        }
    }

    /* renamed from: d */
    public void m34284d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10011f.size();
        int c = size == 0 ? 0 : m34145c();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "class_defs_size: " + Hex.m33305h(size));
            annotatedOutput.mo33342a(4, "class_defs_off:  " + Hex.m33305h(c));
        }
        annotatedOutput.writeInt(size);
        annotatedOutput.writeInt(c);
    }

    /* renamed from: a */
    public void m34287a(ClassDefItem classDefItem) {
        try {
            Type i = classDefItem.m34288p().m33762i();
            m34141h();
            if (this.f10011f.get(i) == null) {
                this.f10011f.put(i, classDefItem);
                return;
            }
            throw new IllegalArgumentException("already added: " + i);
        } catch (NullPointerException unused) {
            throw new NullPointerException("clazz == null");
        }
    }

    /* renamed from: a */
    public final int m34285a(Type type, int i, int i2) {
        ClassDefItem classDefItem = this.f10011f.get(type);
        if (classDefItem == null || classDefItem.m34198f()) {
            return i;
        }
        if (i2 >= 0) {
            int i3 = i2 - 1;
            CstType k = classDefItem.m34289k();
            if (k != null) {
                i = m34285a(k.m33762i(), i, i3);
            }
            TypeList h = classDefItem.m34292h();
            int size = h.size();
            for (int i4 = 0; i4 < size; i4++) {
                i = m34285a(h.getType(i4), i, i3);
            }
            classDefItem.m34200a(i);
            this.f10012g.add(classDefItem);
            return i + 1;
        }
        throw new RuntimeException("class circularity with " + type);
    }
}
