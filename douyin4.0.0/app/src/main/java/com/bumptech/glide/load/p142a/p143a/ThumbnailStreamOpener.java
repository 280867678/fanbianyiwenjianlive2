package com.bumptech.glide.load.p142a.p143a;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.a.a.e */
/* loaded from: classes.dex */
class ThumbnailStreamOpener {

    /* renamed from: a */
    private static final String f13208a = "ThumbStreamOpener";

    /* renamed from: b */
    private static final FileService f13209b = new FileService();

    /* renamed from: c */
    private final FileService f13210c;

    /* renamed from: d */
    private final ThumbnailQuery f13211d;

    /* renamed from: e */
    private final ArrayPool f13212e;

    /* renamed from: f */
    private final ContentResolver f13213f;

    /* renamed from: g */
    private final List<ImageHeaderParser> f13214g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThumbnailStreamOpener(List<ImageHeaderParser> list, ThumbnailQuery dVar, ArrayPool bVar, ContentResolver contentResolver) {
        this(list, f13209b, dVar, bVar, contentResolver);
    }

    ThumbnailStreamOpener(List<ImageHeaderParser> list, FileService aVar, ThumbnailQuery dVar, ArrayPool bVar, ContentResolver contentResolver) {
        this.f13210c = aVar;
        this.f13211d = dVar;
        this.f13212e = bVar;
        this.f13213f = contentResolver;
        this.f13214g = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m28442a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f13213f.openInputStream(uri);
                return ImageHeaderParserUtils.m28401b(this.f13214g, inputStream, this.f13212e);
            } finally {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e) {
            if (Log.isLoggable(f13208a, 3)) {
                Log.d(f13208a, "Failed to open uri: " + uri, e);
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
    public InputStream m28440b(Uri uri) throws FileNotFoundException {
        String c = m28439c(uri);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        File a = this.f13210c.m28454a(c);
        if (!m28441a(a)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(a);
        try {
            return this.f13213f.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @androidx.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m28439c(@androidx.annotation.NonNull android.net.Uri r7) {
        /*
            r6 = this;
            r0 = 0
            com.bumptech.glide.load.a.a.d r1 = r6.f13211d     // Catch: all -> 0x0022, SecurityException -> 0x0025
            android.database.Cursor r1 = r1.mo28443a(r7)     // Catch: all -> 0x0022, SecurityException -> 0x0025
            if (r1 == 0) goto L_0x001c
            boolean r2 = r1.moveToFirst()     // Catch: SecurityException -> 0x001a, all -> 0x004c
            if (r2 == 0) goto L_0x001c
            r2 = 0
            java.lang.String r7 = r1.getString(r2)     // Catch: SecurityException -> 0x001a, all -> 0x004c
            if (r1 == 0) goto L_0x0019
            r1.close()
        L_0x0019:
            return r7
        L_0x001a:
            r2 = move-exception
            goto L_0x0027
        L_0x001c:
            if (r1 == 0) goto L_0x0021
            r1.close()
        L_0x0021:
            return r0
        L_0x0022:
            r7 = move-exception
            r1 = r0
            goto L_0x004d
        L_0x0025:
            r2 = move-exception
            r1 = r0
        L_0x0027:
            java.lang.String r3 = "ThumbStreamOpener"
            r4 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r4)     // Catch: all -> 0x004c
            if (r3 == 0) goto L_0x0046
            java.lang.String r3 = "ThumbStreamOpener"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x004c
            r4.<init>()     // Catch: all -> 0x004c
            java.lang.String r5 = "Failed to query for thumbnail for Uri: "
            r4.append(r5)     // Catch: all -> 0x004c
            r4.append(r7)     // Catch: all -> 0x004c
            java.lang.String r7 = r4.toString()     // Catch: all -> 0x004c
            android.util.Log.d(r3, r7, r2)     // Catch: all -> 0x004c
        L_0x0046:
            if (r1 == 0) goto L_0x004b
            r1.close()
        L_0x004b:
            return r0
        L_0x004c:
            r7 = move-exception
        L_0x004d:
            if (r1 == 0) goto L_0x0052
            r1.close()
        L_0x0052:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.p142a.p143a.ThumbnailStreamOpener.m28439c(android.net.Uri):java.lang.String");
    }

    /* renamed from: a */
    private boolean m28441a(File file) {
        return this.f13210c.m28455a(file) && 0 < this.f13210c.m28453b(file);
    }
}
