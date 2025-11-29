package tencent.p243h2;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import tencent.p583s1.outline;

/* renamed from: tencent.h2.a */
/* loaded from: classes.dex */
public final class AssetFileDescriptorLocalUriFetcher extends LocalUriFetcher<AssetFileDescriptor> {
    public AssetFileDescriptorLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<AssetFileDescriptor> mo102a() {
        return AssetFileDescriptor.class;
    }

    @Override // tencent.p243h2.LocalUriFetcher
    /* renamed from: c */
    public void mo8353c(AssetFileDescriptor assetFileDescriptor) {
        assetFileDescriptor.close();
    }

    @Override // tencent.p243h2.LocalUriFetcher
    /* renamed from: d */
    public AssetFileDescriptor mo8352d(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor;
        }
        throw new FileNotFoundException(outline.m3664B("FileDescriptor is null for: ", uri));
    }
}
