package com.android.p331dx.dex.file;

import com.android.p331dx.dex.file.OffsettedItem;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.List;

/* renamed from: com.android.dx.dex.file.UniformListItem */
/* loaded from: classes.dex */
public final class UniformListItem<T extends OffsettedItem> extends OffsettedItem {

    /* renamed from: e */
    public final ItemType f10155e;

    /* renamed from: f */
    public final List<T> f10156f;

    public UniformListItem(ItemType itemType, List<T> list) {
        super(m34107a(list), m34104b(list));
        if (itemType != null) {
            this.f10156f = list;
            this.f10155e = itemType;
            return;
        }
        throw new NullPointerException("itemType == null");
    }

    /* renamed from: a */
    public static int m34107a(List<? extends OffsettedItem> list) {
        try {
            return Math.max(4, list.get(0).m34164f());
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("items.size() == 0");
        } catch (NullPointerException unused2) {
            throw new NullPointerException("items == null");
        }
    }

    /* renamed from: b */
    public static int m34104b(List<? extends OffsettedItem> list) {
        return (list.size() * list.get(0).mo34124d()) + m34107a(list);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public final String mo34103h() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{");
        boolean z = true;
        for (T t : this.f10156f) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(t.mo34103h());
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: i */
    public final List<T> m34102i() {
        return this.f10156f;
    }

    /* renamed from: j */
    public final int m34101j() {
        return m34164f();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(UniformListItem.class.getName());
        sb.append(this.f10156f);
        return sb.toString();
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        int j = i + m34101j();
        int i2 = -1;
        boolean z = true;
        int i3 = -1;
        for (T t : this.f10156f) {
            int d = t.mo34124d();
            if (z) {
                i3 = t.m34164f();
                i2 = d;
                z = false;
            } else if (d != i2) {
                throw new UnsupportedOperationException("item size mismatch");
            } else if (t.m34164f() != i3) {
                throw new UnsupportedOperationException("item alignment mismatch");
            }
            j = t.m34167a(section, j) + d;
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return this.f10155e;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        for (T t : this.f10156f) {
            t.mo34108a(dexFile);
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int size = this.f10156f.size();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34163g() + " " + m34196c());
            StringBuilder sb = new StringBuilder();
            sb.append("  size: ");
            sb.append(Hex.m33305h(size));
            annotatedOutput.mo33342a(4, sb.toString());
        }
        annotatedOutput.writeInt(size);
        for (T t : this.f10156f) {
            t.mo34125a(dexFile, annotatedOutput);
        }
    }
}
