package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.file.MapItem */
/* loaded from: classes.dex */
public final class MapItem extends OffsettedItem {

    /* renamed from: e */
    public final ItemType f10105e;

    /* renamed from: f */
    public final Section f10106f;

    /* renamed from: g */
    public final Item f10107g;

    /* renamed from: h */
    public final Item f10108h;

    /* renamed from: i */
    public final int f10109i;

    public MapItem(ItemType itemType, Section section, Item item, Item item2, int i) {
        super(4, 12);
        if (itemType == null) {
            throw new NullPointerException("type == null");
        } else if (section == null) {
            throw new NullPointerException("section == null");
        } else if (item == null) {
            throw new NullPointerException("firstItem == null");
        } else if (item2 == null) {
            throw new NullPointerException("lastItem == null");
        } else if (i > 0) {
            this.f10105e = itemType;
            this.f10106f = section;
            this.f10107g = item;
            this.f10108h = item2;
            this.f10109i = i;
        } else {
            throw new IllegalArgumentException("itemCount <= 0");
        }
    }

    /* renamed from: a */
    public static void m34193a(Section[] sectionArr, MixedItemSection mixedItemSection) {
        if (sectionArr == null) {
            throw new NullPointerException("sections == null");
        } else if (mixedItemSection.mo34118d().size() == 0) {
            ArrayList arrayList = new ArrayList(50);
            for (Section section : sectionArr) {
                ItemType itemType = null;
                Item item = null;
                Item item2 = null;
                int i = 0;
                for (Item item3 : section.mo34118d()) {
                    ItemType a = item3.mo34109a();
                    if (a != itemType) {
                        if (i != 0) {
                            arrayList.add(new MapItem(itemType, section, item, item2, i));
                        }
                        item = item3;
                        itemType = a;
                        i = 0;
                    }
                    i++;
                    item2 = item3;
                }
                if (i != 0) {
                    arrayList.add(new MapItem(itemType, section, item, item2, i));
                } else if (section == mixedItemSection) {
                    arrayList.add(new MapItem(mixedItemSection));
                }
            }
            mixedItemSection.m34174a((OffsettedItem) new UniformListItem(ItemType.TYPE_MAP_LIST, arrayList));
        } else {
            throw new IllegalArgumentException("mapSection.items().size() != 0");
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int i;
        int h = this.f10105e.m34195h();
        Item item = this.f10107g;
        if (item == null) {
            i = this.f10106f.m34145c();
        } else {
            i = this.f10106f.mo34114a(item);
        }
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34163g() + ' ' + this.f10105e.m34194i() + " map");
            annotatedOutput.mo33342a(2, "  type:   " + Hex.m33308e(h) + " // " + this.f10105e.toString());
            annotatedOutput.mo33342a(2, "  unused: 0");
            StringBuilder sb = new StringBuilder();
            sb.append("  size:   ");
            sb.append(Hex.m33305h(this.f10109i));
            annotatedOutput.mo33342a(4, sb.toString());
            annotatedOutput.mo33342a(4, "  offset: " + Hex.m33305h(i));
        }
        annotatedOutput.writeShort(h);
        annotatedOutput.writeShort(0);
        annotatedOutput.writeInt(this.f10109i);
        annotatedOutput.writeInt(i);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public final String mo34103h() {
        return toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(MapItem.class.getName());
        sb.append('{');
        sb.append(this.f10106f.toString());
        sb.append(' ');
        sb.append(this.f10105e.mo33264c());
        sb.append('}');
        return sb.toString();
    }

    public MapItem(Section section) {
        super(4, 12);
        if (section != null) {
            this.f10105e = ItemType.TYPE_MAP_LIST;
            this.f10106f = section;
            this.f10107g = null;
            this.f10108h = null;
            this.f10109i = 1;
            return;
        }
        throw new NullPointerException("section == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_MAP_ITEM;
    }
}
