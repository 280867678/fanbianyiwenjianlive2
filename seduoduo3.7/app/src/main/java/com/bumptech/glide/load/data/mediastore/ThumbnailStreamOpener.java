package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public class ThumbnailStreamOpener {

    /* renamed from: a */
    public static final FileService f11452a = new FileService();

    /* renamed from: b */
    public final FileService f11453b;

    /* renamed from: c */
    public final ThumbnailQuery f11454c;

    /* renamed from: d */
    public final ArrayPool f11455d;

    /* renamed from: e */
    public final ContentResolver f11456e;

    /* renamed from: f */
    public final List<ImageHeaderParser> f11457f;

    public ThumbnailStreamOpener(List<ImageHeaderParser> list, ThumbnailQuery thumbnailQuery, ArrayPool arrayPool, ContentResolver contentResolver) {
        this(list, f11452a, thumbnailQuery, arrayPool, contentResolver);
    }

    /* renamed from: a */
    public int m32975a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f11456e.openInputStream(uri);
                return ImageHeaderParserUtils.m33032a(this.f11457f, inputStream, this.f11455d);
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    @androidx.annotation.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m32973b(@androidx.annotation.NonNull android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            r1 = 0
            com.bumptech.glide.load.data.mediastore.ThumbnailQuery r2 = r6.f11454c     // Catch: java.lang.Throwable -> L24 java.lang.SecurityException -> L27
            android.database.Cursor r2 = r2.mo32976a(r7)     // Catch: java.lang.Throwable -> L24 java.lang.SecurityException -> L27
            if (r2 == 0) goto L1e
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.SecurityException -> L1c java.lang.Throwable -> L4a
            if (r3 == 0) goto L1e
            r3 = 0
            java.lang.String r7 = r2.getString(r3)     // Catch: java.lang.SecurityException -> L1c java.lang.Throwable -> L4a
            if (r2 == 0) goto L1b
            r2.close()
        L1b:
            return r7
        L1c:
            r3 = move-exception
            goto L29
        L1e:
            if (r2 == 0) goto L23
            r2.close()
        L23:
            return r1
        L24:
            r7 = move-exception
            r2 = r1
            goto L4b
        L27:
            r3 = move-exception
            r2 = r1
        L29:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a
            r4.<init>()     // Catch: java.lang.Throwable -> L4a
            java.lang.String r5 = "Failed to query for thumbnail for Uri: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L4a
            r4.append(r7)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L4a
            android.util.Log.d(r0, r7, r3)     // Catch: java.lang.Throwable -> L4a
        L44:
            if (r2 == 0) goto L49
            r2.close()
        L49:
            return r1
        L4a:
            r7 = move-exception
        L4b:
            if (r2 == 0) goto L50
            r2.close()
        L50:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.data.mediastore.ThumbnailStreamOpener.m32973b(android.net.Uri):java.lang.String");
    }

    /* renamed from: c */
    public InputStream m32972c(Uri uri) throws FileNotFoundException {
        String b = m32973b(uri);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        File a = this.f11453b.m32987a(b);
        if (!m32974a(a)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(a);
        try {
            return this.f11456e.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }

    public ThumbnailStreamOpener(List<ImageHeaderParser> list, FileService fileService, ThumbnailQuery thumbnailQuery, ArrayPool arrayPool, ContentResolver contentResolver) {
        this.f11453b = fileService;
        this.f11454c = thumbnailQuery;
        this.f11455d = arrayPool;
        this.f11456e = contentResolver;
        this.f11457f = list;
    }

    /* renamed from: a */
    public final boolean m32974a(File file) {
        return this.f11453b.m32988a(file) && 0 < this.f11453b.m32986b(file);
    }
}
