package com;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import arm.b8;
import java.io.FileNotFoundException;

/* compiled from: ۢۖۖۢۖۢۖۢۖۖۢۖۖۢۢۖۖۢۢۖۢۖۖۖۖۢۖۢۢۖ */
/* renamed from: com.mn */
/* loaded from: classes6.dex */
public final class C8500mn extends b8<AssetFileDescriptor> {
    public C8500mn(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* renamed from: a */
    public Class<AssetFileDescriptor> m42236a() {
        return AssetFileDescriptor.class;
    }

    /* renamed from: a */
    public void m42234a(Object obj) {
        ((AssetFileDescriptor) obj).close();
    }

    /* renamed from: a */
    public Object m42235a(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
