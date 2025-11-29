package com.android.p331dx.dex.file;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: com.android.dx.dex.file.HeaderSection */
/* loaded from: classes.dex */
public final class HeaderSection extends UniformItemSection {

    /* renamed from: f */
    public final List<HeaderItem> f10074f;

    public HeaderSection(DexFile dexFile) {
        super(null, dexFile, 4);
        HeaderItem headerItem = new HeaderItem();
        headerItem.m34200a(0);
        this.f10074f = Collections.singletonList(headerItem);
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10074f;
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
    }
}
