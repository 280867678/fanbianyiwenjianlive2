package com;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* compiled from: ۖۢۖۖۢۢۖۢۖۖۖۖۢۢۢۖۖۢۢۖۢۖۢۖۖۖۖۖۖۢ */
/* renamed from: com.eQ */
/* loaded from: classes6.dex */
public class C4563eQ implements AbstractC4562eP {

    /* renamed from: b */
    public static final String[] f13266b = {"_data"};

    /* renamed from: a */
    public final ContentResolver f13267a;

    public C4563eQ(ContentResolver contentResolver) {
        this.f13267a = contentResolver;
    }

    @Override // com.AbstractC4562eP
    /* renamed from: a */
    public Cursor mo55412a(Uri uri) {
        return this.f13267a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f13266b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
    }
}
