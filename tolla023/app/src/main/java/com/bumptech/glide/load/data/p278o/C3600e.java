package com.bumptech.glide.load.data.p278o;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C3602f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.data.o.e */
/* loaded from: classes.dex */
class C3600e {

    /* renamed from: a */
    private static final C3594a f14245a = new C3594a();

    /* renamed from: b */
    private final C3594a f14246b;

    /* renamed from: c */
    private final AbstractC3599d f14247c;

    /* renamed from: d */
    private final AbstractC3627b f14248d;

    /* renamed from: e */
    private final ContentResolver f14249e;

    /* renamed from: f */
    private final List<ImageHeaderParser> f14250f;

    C3600e(List<ImageHeaderParser> list, C3594a c3594a, AbstractC3599d abstractC3599d, AbstractC3627b abstractC3627b, ContentResolver contentResolver) {
        this.f14246b = c3594a;
        this.f14247c = abstractC3599d;
        this.f14248d = abstractC3627b;
        this.f14249e = contentResolver;
        this.f14250f = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3600e(List<ImageHeaderParser> list, AbstractC3599d abstractC3599d, AbstractC3627b abstractC3627b, ContentResolver contentResolver) {
        this(list, f14245a, abstractC3599d, abstractC3627b, contentResolver);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m14856b(Uri uri) {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3 = null;
        try {
            try {
                cursor = this.f14247c.mo14858a(uri);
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
    private boolean m14855c(File file) {
        return this.f14246b.m14870a(file) && 0 < this.f14246b.m14868c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m14857a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f14249e.openInputStream(uri);
                int m14852b = C3602f.m14852b(this.f14250f, inputStream, this.f14248d);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return m14852b;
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
    public InputStream m14854d(Uri uri) {
        String m14856b = m14856b(uri);
        if (TextUtils.isEmpty(m14856b)) {
            return null;
        }
        File m14869b = this.f14246b.m14869b(m14856b);
        if (!m14855c(m14869b)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(m14869b);
        try {
            return this.f14249e.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }
}
