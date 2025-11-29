package com.bumptech.glide.load.j.p;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.z.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: ThumbnailStreamOpener.java */
/* loaded from: classes.dex */
class e {
    private static final String f = "ThumbStreamOpener";
    private static final a g = new a();

    /* renamed from: a  reason: collision with root package name */
    private final a f3923a;

    /* renamed from: b  reason: collision with root package name */
    private final d f3924b;

    /* renamed from: c  reason: collision with root package name */
    private final b f3925c;

    /* renamed from: d  reason: collision with root package name */
    private final ContentResolver f3926d;
    private final List<ImageHeaderParser> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(List<ImageHeaderParser> list, d dVar, b bVar, ContentResolver contentResolver) {
        this(list, g, dVar, bVar, contentResolver);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String c(@androidx.annotation.NonNull android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            r1 = 0
            com.bumptech.glide.load.j.p.d r2 = r6.f3924b     // Catch: all -> 0x0024, SecurityException -> 0x0027
            android.database.Cursor r2 = r2.a(r7)     // Catch: all -> 0x0024, SecurityException -> 0x0027
            if (r2 == 0) goto L_0x001e
            boolean r3 = r2.moveToFirst()     // Catch: SecurityException -> 0x001c, all -> 0x004a
            if (r3 == 0) goto L_0x001e
            r3 = 0
            java.lang.String r7 = r2.getString(r3)     // Catch: SecurityException -> 0x001c, all -> 0x004a
            if (r2 == 0) goto L_0x001b
            r2.close()
        L_0x001b:
            return r7
        L_0x001c:
            r3 = move-exception
            goto L_0x0029
        L_0x001e:
            if (r2 == 0) goto L_0x0023
            r2.close()
        L_0x0023:
            return r1
        L_0x0024:
            r7 = move-exception
            r2 = r1
            goto L_0x004b
        L_0x0027:
            r3 = move-exception
            r2 = r1
        L_0x0029:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: all -> 0x004a
            if (r4 == 0) goto L_0x0044
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x004a
            r4.<init>()     // Catch: all -> 0x004a
            java.lang.String r5 = "Failed to query for thumbnail for Uri: "
            r4.append(r5)     // Catch: all -> 0x004a
            r4.append(r7)     // Catch: all -> 0x004a
            java.lang.String r7 = r4.toString()     // Catch: all -> 0x004a
            android.util.Log.d(r0, r7, r3)     // Catch: all -> 0x004a
        L_0x0044:
            if (r2 == 0) goto L_0x0049
            r2.close()
        L_0x0049:
            return r1
        L_0x004a:
            r7 = move-exception
        L_0x004b:
            if (r2 == 0) goto L_0x0050
            r2.close()
        L_0x0050:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.j.p.e.c(android.net.Uri):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f3926d.openInputStream(uri);
                return com.bumptech.glide.load.b.a(this.e, inputStream, this.f3925c);
            } finally {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e) {
            if (Log.isLoggable(f, 3)) {
                Log.d(f, "Failed to open uri: " + uri, e);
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

    public InputStream b(Uri uri) throws FileNotFoundException {
        String c2 = c(uri);
        if (TextUtils.isEmpty(c2)) {
            return null;
        }
        File a2 = this.f3923a.a(c2);
        if (!a(a2)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(a2);
        try {
            return this.f3926d.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }

    e(List<ImageHeaderParser> list, a aVar, d dVar, b bVar, ContentResolver contentResolver) {
        this.f3923a = aVar;
        this.f3924b = dVar;
        this.f3925c = bVar;
        this.f3926d = contentResolver;
        this.e = list;
    }

    private boolean a(File file) {
        return this.f3923a.a(file) && 0 < this.f3923a.b(file);
    }
}
