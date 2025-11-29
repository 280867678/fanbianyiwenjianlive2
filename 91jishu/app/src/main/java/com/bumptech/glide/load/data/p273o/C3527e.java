package com.bumptech.glide.load.data.p273o;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C3529f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.data.o.e */
/* loaded from: classes.dex */
class C3527e {

    /* renamed from: a */
    private static final C3521a f14072a = new C3521a();

    /* renamed from: b */
    private final C3521a f14073b;

    /* renamed from: c */
    private final AbstractC3526d f14074c;

    /* renamed from: d */
    private final AbstractC3554b f14075d;

    /* renamed from: e */
    private final ContentResolver f14076e;

    /* renamed from: f */
    private final List<ImageHeaderParser> f14077f;

    C3527e(List<ImageHeaderParser> list, C3521a c3521a, AbstractC3526d abstractC3526d, AbstractC3554b abstractC3554b, ContentResolver contentResolver) {
        this.f14073b = c3521a;
        this.f14074c = abstractC3526d;
        this.f14075d = abstractC3554b;
        this.f14076e = contentResolver;
        this.f14077f = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3527e(List<ImageHeaderParser> list, AbstractC3526d abstractC3526d, AbstractC3554b abstractC3554b, ContentResolver contentResolver) {
        this(list, f14072a, abstractC3526d, abstractC3554b, contentResolver);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m13945b(Uri uri) {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3 = null;
        try {
            try {
                cursor = this.f14074c.mo13947a(uri);
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            String string = cursor.getString(0);
                            cursor.close();
                            return string;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SecurityException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    /* renamed from: c */
    private boolean m13944c(File file) {
        return this.f14073b.m13959a(file) && 0 < this.f14073b.m13957c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m13946a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f14076e.openInputStream(uri);
                int m13941b = C3529f.m13941b(this.f14077f, inputStream, this.f14075d);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return m13941b;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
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
            } catch (IOException unused3) {
                return -1;
            }
        }
    }

    /* renamed from: d */
    public InputStream m13943d(Uri uri) {
        String m13945b = m13945b(uri);
        if (TextUtils.isEmpty(m13945b)) {
            return null;
        }
        File m13958b = this.f14073b.m13958b(m13945b);
        if (!m13944c(m13958b)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(m13958b);
        try {
            return this.f14076e.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }
}
