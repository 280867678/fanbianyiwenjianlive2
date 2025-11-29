package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import java.util.Collection;

/* renamed from: com.android.dx.dex.file.UniformItemSection */
/* loaded from: classes.dex */
public abstract class UniformItemSection extends Section {
    public UniformItemSection(String str, DexFile dexFile, int i) {
        super(str, dexFile, i);
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: a */
    public final int mo34114a(Item item) {
        IndexedItem indexedItem = (IndexedItem) item;
        return m34150a(indexedItem.m34199e() * indexedItem.mo34124d());
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: c */
    public final void mo34113c(AnnotatedOutput annotatedOutput) {
        DexFile b = m34148b();
        int a = m34151a();
        for (Item item : mo34118d()) {
            item.mo34125a(b, annotatedOutput);
            annotatedOutput.mo33265d(a);
        }
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: f */
    public final void mo34112f() {
        DexFile b = m34148b();
        mo34110j();
        for (Item item : mo34118d()) {
            item.mo34108a(b);
        }
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: i */
    public final int mo34111i() {
        Collection<? extends Item> d = mo34118d();
        int size = d.size();
        if (size == 0) {
            return 0;
        }
        return size * d.iterator().next().mo34124d();
    }

    /* renamed from: j */
    public abstract void mo34110j();
}
