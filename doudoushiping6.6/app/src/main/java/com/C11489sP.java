package com;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import arm.b8;
import java.io.FileNotFoundException;

/* compiled from: ۖۢۖۢۖۖۖۢۢۢۖۢۢۖۢۖۖۢۢۢۢۖۖۢۖۖۢۢۖۢ */
/* renamed from: com.sP */
/* loaded from: classes6.dex */
public class C11489sP extends b8<ParcelFileDescriptor> {
    public C11489sP(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* renamed from: a */
    public Class<ParcelFileDescriptor> m33445a() {
        return ParcelFileDescriptor.class;
    }

    /* renamed from: a */
    public void m33443a(Object obj) {
        ((ParcelFileDescriptor) obj).close();
    }

    /* renamed from: a */
    public Object m33444a(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor.getParcelFileDescriptor();
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
