package com;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* compiled from: ۖۢۖۖۖۢۢۖۢۢۢۖۖۖۖۖۖۖۖۢۖۖۖۢۖۢۢۖۖۖ */
/* renamed from: com.eR */
/* loaded from: classes6.dex */
public class C4564eR implements AbstractC4562eP {

    /* renamed from: b */
    public static final String[] f13268b = {"_data"};

    /* renamed from: a */
    public final ContentResolver f13269a;

    public C4564eR(ContentResolver contentResolver) {
        this.f13269a = contentResolver;
    }

    @Override // com.AbstractC4562eP
    /* renamed from: a */
    public Cursor mo55412a(Uri uri) {
        return this.f13269a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f13268b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
    }
}
