package com.android.p331dx.dex.file;

import com.android.dex.Leb128;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.StringDataItem */
/* loaded from: classes.dex */
public final class StringDataItem extends OffsettedItem {

    /* renamed from: e */
    public final CstString f10149e;

    public StringDataItem(CstString cstString) {
        super(1, m34132a(cstString));
        this.f10149e = cstString;
    }

    /* renamed from: a */
    public static int m34132a(CstString cstString) {
        return Leb128.m35162a(cstString.m33771k()) + cstString.m33770p() + 1;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        ByteArray i = this.f10149e.m33773i();
        int k = this.f10149e.m33771k();
        if (annotatedOutput.mo33334e()) {
            int a = Leb128.m35162a(k);
            annotatedOutput.mo33342a(a, "utf16_size: " + Hex.m33305h(k));
            annotatedOutput.mo33342a(i.m33351c() + 1, this.f10149e.m33769q());
        }
        annotatedOutput.mo33267b(k);
        annotatedOutput.mo33268a(i);
        annotatedOutput.writeByte(0);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f10149e.m33769q();
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_STRING_DATA_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        return this.f10149e.compareTo(((StringDataItem) offsettedItem).f10149e);
    }
}
