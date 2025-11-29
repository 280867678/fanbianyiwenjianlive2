package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.HeaderItem */
/* loaded from: classes.dex */
public final class HeaderItem extends IndexedItem {
    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_HEADER_ITEM;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 112;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int c = dexFile.m34230j().m34145c();
        Section h = dexFile.m34232h();
        Section i = dexFile.m34231i();
        int c2 = h.m34145c();
        int c3 = (i.m34145c() + i.mo34111i()) - c2;
        String a = dexFile.m34235e().m34599a();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(8, "magic: " + new CstString(a).m33769q());
            annotatedOutput.mo33342a(4, "checksum");
            annotatedOutput.mo33342a(20, "signature");
            annotatedOutput.mo33342a(4, "file_size:       " + Hex.m33305h(dexFile.m34233g()));
            annotatedOutput.mo33342a(4, "header_size:     " + Hex.m33305h(112));
            annotatedOutput.mo33342a(4, "endian_tag:      " + Hex.m33305h(305419896));
            annotatedOutput.mo33342a(4, "link_size:       0");
            annotatedOutput.mo33342a(4, "link_off:        0");
            annotatedOutput.mo33342a(4, "map_off:         " + Hex.m33305h(c));
        }
        for (int i2 = 0; i2 < 8; i2++) {
            annotatedOutput.writeByte(a.charAt(i2));
        }
        annotatedOutput.mo33269a(24);
        annotatedOutput.writeInt(dexFile.m34233g());
        annotatedOutput.writeInt(112);
        annotatedOutput.writeInt(305419896);
        annotatedOutput.mo33269a(8);
        annotatedOutput.writeInt(c);
        dexFile.m34224p().m34126d(annotatedOutput);
        dexFile.m34223q().m34117d(annotatedOutput);
        dexFile.m34227m().m34152d(annotatedOutput);
        dexFile.m34234f().m34202d(annotatedOutput);
        dexFile.m34228l().m34175d(annotatedOutput);
        dexFile.m34236d().m34284d(annotatedOutput);
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "data_size:       " + Hex.m33305h(c3));
            annotatedOutput.mo33342a(4, "data_off:        " + Hex.m33305h(c2));
        }
        annotatedOutput.writeInt(c3);
        annotatedOutput.writeInt(c2);
    }
}
