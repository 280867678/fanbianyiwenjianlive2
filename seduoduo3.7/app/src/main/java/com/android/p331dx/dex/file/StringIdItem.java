package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.StringIdItem */
/* loaded from: classes.dex */
public final class StringIdItem extends IndexedItem implements Comparable {

    /* renamed from: b */
    public final CstString f10150b;

    /* renamed from: c */
    public StringDataItem f10151c;

    public StringIdItem(CstString cstString) {
        if (cstString != null) {
            this.f10150b = cstString;
            this.f10151c = null;
            return;
        }
        throw new NullPointerException("value == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_STRING_ID_ITEM;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f10150b.compareTo(((StringIdItem) obj).f10150b);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StringIdItem)) {
            return false;
        }
        return this.f10150b.equals(((StringIdItem) obj).f10150b);
    }

    /* renamed from: h */
    public CstString m34131h() {
        return this.f10150b;
    }

    public int hashCode() {
        return this.f10150b.hashCode();
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        if (this.f10151c == null) {
            MixedItemSection o = dexFile.m34225o();
            this.f10151c = new StringDataItem(this.f10150b);
            o.m34174a((OffsettedItem) this.f10151c);
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int e = this.f10151c.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + this.f10150b.m33777a(100));
            StringBuilder sb = new StringBuilder();
            sb.append("  string_data_off: ");
            sb.append(Hex.m33305h(e));
            annotatedOutput.mo33342a(4, sb.toString());
        }
        annotatedOutput.writeInt(e);
    }
}
