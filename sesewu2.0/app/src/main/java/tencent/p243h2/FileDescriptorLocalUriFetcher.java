package tencent.p243h2;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import tencent.p583s1.outline;

/* renamed from: tencent.h2.i */
/* loaded from: classes.dex */
public class FileDescriptorLocalUriFetcher extends LocalUriFetcher<ParcelFileDescriptor> {
    public FileDescriptorLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ParcelFileDescriptor> mo102a() {
        return ParcelFileDescriptor.class;
    }

    @Override // tencent.p243h2.LocalUriFetcher
    /* renamed from: c */
    public void mo8353c(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.close();
    }

    @Override // tencent.p243h2.LocalUriFetcher
    /* renamed from: d */
    public ParcelFileDescriptor mo8352d(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor.getParcelFileDescriptor();
        }
        throw new FileNotFoundException(outline.m3664B("FileDescriptor is null for: ", uri));
    }
}
