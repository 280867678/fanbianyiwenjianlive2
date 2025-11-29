package tencent.p243h2;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;

/* renamed from: tencent.h2.h */
/* loaded from: classes.dex */
public class FileDescriptorAssetPathFetcher extends AssetPathFetcher<ParcelFileDescriptor> {
    public FileDescriptorAssetPathFetcher(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ParcelFileDescriptor> mo102a() {
        return ParcelFileDescriptor.class;
    }

    @Override // tencent.p243h2.AssetPathFetcher
    /* renamed from: c */
    public void mo8355c(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.close();
    }

    @Override // tencent.p243h2.AssetPathFetcher
    /* renamed from: d */
    public ParcelFileDescriptor mo8354d(AssetManager assetManager, String str) {
        return assetManager.openFd(str).getParcelFileDescriptor();
    }
}
