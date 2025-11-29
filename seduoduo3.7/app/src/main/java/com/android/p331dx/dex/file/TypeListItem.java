package com.android.p331dx.dex.file;

import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.TypeListItem */
/* loaded from: classes.dex */
public final class TypeListItem extends OffsettedItem {

    /* renamed from: e */
    public final TypeList f10154e;

    public TypeListItem(TypeList typeList) {
        super(4, (typeList.size() * 2) + 4);
        this.f10154e = typeList;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_TYPE_LIST;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        TypeIdsSection q = dexFile.m34223q();
        int size = this.f10154e.size();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34163g() + " type_list");
            annotatedOutput.mo33342a(4, "  size: " + Hex.m33305h(size));
            for (int i = 0; i < size; i++) {
                Type type = this.f10154e.getType(i);
                int a = q.m34121a(type);
                annotatedOutput.mo33342a(2, "  " + Hex.m33308e(a) + " // " + type.mo33264c());
            }
        }
        annotatedOutput.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            annotatedOutput.writeShort(q.m34121a(this.f10154e.getType(i2)));
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        throw new RuntimeException("unsupported");
    }

    public int hashCode() {
        return StdTypeList.m33737a(this.f10154e);
    }

    /* renamed from: i */
    public TypeList m34115i() {
        return this.f10154e;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        TypeIdsSection q = dexFile.m34223q();
        int size = this.f10154e.size();
        for (int i = 0; i < size; i++) {
            q.m34119b(this.f10154e.getType(i));
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        return StdTypeList.m33736a(this.f10154e, ((TypeListItem) offsettedItem).f10154e);
    }
}
