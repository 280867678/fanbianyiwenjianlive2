package com.bumptech.glide.load.p243a.p244a;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.a.a.e */
/* loaded from: classes.dex */
class ThumbnailStreamOpener {

    /* renamed from: a */
    private static final FileService f13723a = new FileService();

    /* renamed from: b */
    private final FileService f13724b;

    /* renamed from: c */
    private final ThumbnailQuery f13725c;

    /* renamed from: d */
    private final ArrayPool f13726d;

    /* renamed from: e */
    private final ContentResolver f13727e;

    /* renamed from: f */
    private final List<ImageHeaderParser> f13728f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThumbnailStreamOpener(List<ImageHeaderParser> list, ThumbnailQuery dVar, ArrayPool bVar, ContentResolver contentResolver) {
        this(list, f13723a, dVar, bVar, contentResolver);
    }

    ThumbnailStreamOpener(List<ImageHeaderParser> list, FileService aVar, ThumbnailQuery dVar, ArrayPool bVar, ContentResolver contentResolver) {
        this.f13724b = aVar;
        this.f13725c = dVar;
        this.f13726d = bVar;
        this.f13727e = contentResolver;
        this.f13728f = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m11102a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f13727e.openInputStream(uri);
                return ImageHeaderParserUtils.m10488b(this.f13728f, inputStream, this.f13726d);
            } finally {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e);
            }
            if (inputStream == null) {
                return -1;
            }
            try {
                inputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        }
    }

    /* renamed from: b */
    public InputStream m11100b(Uri uri) throws FileNotFoundException {
        String c = m11099c(uri);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        File a = this.f13724b.m11114a(c);
        if (!m11101a(a)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(a);
        try {
            return this.f13727e.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }

    /* renamed from: c */
    private String m11099c(Uri uri) {
        Cursor a = this.f13725c.mo11103a(uri);
        if (a != null) {
            try {
                if (a.moveToFirst()) {
                    return a.getString(0);
                }
            } finally {
                if (a != null) {
                    a.close();
                }
            }
        }
        if (a != null) {
            a.close();
        }
        return null;
    }

    /* renamed from: a */
    private boolean m11101a(File file) {
        return this.f13724b.m11115a(file) && 0 < this.f13724b.m11113b(file);
    }
}
