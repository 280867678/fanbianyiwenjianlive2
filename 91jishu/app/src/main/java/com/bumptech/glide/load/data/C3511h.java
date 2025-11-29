package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;

/* renamed from: com.bumptech.glide.load.data.h */
/* loaded from: classes.dex */
public class C3511h extends AbstractC3501b<ParcelFileDescriptor> {
    public C3511h(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: a */
    public Class<ParcelFileDescriptor> mo7547a() {
        return ParcelFileDescriptor.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3501b
    /* renamed from: f */
    public void mo13969c(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3501b
    /* renamed from: g */
    public ParcelFileDescriptor mo13968d(AssetManager assetManager, String str) {
        return assetManager.openFd(str).getParcelFileDescriptor();
    }
}
