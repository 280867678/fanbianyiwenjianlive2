package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.ProtoIdItem */
/* loaded from: classes.dex */
public final class ProtoIdItem extends IndexedItem {

    /* renamed from: b */
    public final Prototype f10134b;

    /* renamed from: c */
    public final CstString f10135c;

    /* renamed from: d */
    public TypeListItem f10136d;

    public ProtoIdItem(Prototype prototype) {
        if (prototype != null) {
            this.f10134b = prototype;
            this.f10135c = m34157a(prototype);
            StdTypeList d = prototype.m33743d();
            this.f10136d = d.size() == 0 ? null : new TypeListItem(d);
            return;
        }
        throw new NullPointerException("prototype == null");
    }

    /* renamed from: a */
    public static CstString m34157a(Prototype prototype) {
        StdTypeList d = prototype.m33743d();
        int size = d.size();
        StringBuilder sb = new StringBuilder(size + 1);
        sb.append(m34156a(prototype.m33742e()));
        for (int i = 0; i < size; i++) {
            sb.append(m34156a(d.getType(i)));
        }
        return new CstString(sb.toString());
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 12;
    }

    /* renamed from: a */
    public static char m34156a(Type type) {
        char charAt = type.m33720k().charAt(0);
        if (charAt == '[') {
            return 'L';
        }
        return charAt;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_PROTO_ID_ITEM;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        StringIdsSection p = dexFile.m34224p();
        TypeIdsSection q = dexFile.m34223q();
        MixedItemSection r = dexFile.m34222r();
        q.m34119b(this.f10134b.m33742e());
        p.m34127b(this.f10135c);
        TypeListItem typeListItem = this.f10136d;
        if (typeListItem != null) {
            this.f10136d = (TypeListItem) r.m34172b((MixedItemSection) typeListItem);
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int a = dexFile.m34224p().m34128a(this.f10135c);
        int a2 = dexFile.m34223q().m34121a(this.f10134b.m33742e());
        int c = OffsettedItem.m34166c(this.f10136d);
        if (annotatedOutput.mo33334e()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f10134b.m33742e().mo33264c());
            sb.append(" proto(");
            StdTypeList d = this.f10134b.m33743d();
            int size = d.size();
            for (int i = 0; i < size; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(d.getType(i).mo33264c());
            }
            sb.append(")");
            annotatedOutput.mo33342a(0, m34197g() + ' ' + sb.toString());
            annotatedOutput.mo33342a(4, "  shorty_idx:      " + Hex.m33305h(a) + " // " + this.f10135c.m33769q());
            annotatedOutput.mo33342a(4, "  return_type_idx: " + Hex.m33305h(a2) + " // " + this.f10134b.m33742e().mo33264c());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  parameters_off:  ");
            sb2.append(Hex.m33305h(c));
            annotatedOutput.mo33342a(4, sb2.toString());
        }
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(a2);
        annotatedOutput.writeInt(c);
    }
}
