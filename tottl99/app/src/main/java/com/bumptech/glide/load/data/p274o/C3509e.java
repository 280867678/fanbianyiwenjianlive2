package com.bumptech.glide.load.data.p274o;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C3511f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.data.o.e */
/* loaded from: classes.dex */
class C3509e {

    /* renamed from: a */
    private static final C3503a f14066a = new C3503a();

    /* renamed from: b */
    private final C3503a f14067b;

    /* renamed from: c */
    private final AbstractC3508d f14068c;

    /* renamed from: d */
    private final AbstractC3536b f14069d;

    /* renamed from: e */
    private final ContentResolver f14070e;

    /* renamed from: f */
    private final List<ImageHeaderParser> f14071f;

    C3509e(List<ImageHeaderParser> list, C3503a c3503a, AbstractC3508d abstractC3508d, AbstractC3536b abstractC3536b, ContentResolver contentResolver) {
        this.f14067b = c3503a;
        this.f14068c = abstractC3508d;
        this.f14069d = abstractC3536b;
        this.f14070e = contentResolver;
        this.f14071f = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3509e(List<ImageHeaderParser> list, AbstractC3508d abstractC3508d, AbstractC3536b abstractC3536b, ContentResolver contentResolver) {
        this(list, f14066a, abstractC3508d, abstractC3536b, contentResolver);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m16003b(Uri uri) {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3 = null;
        try {
            try {
                cursor = this.f14068c.mo12990a(uri);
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
    private boolean m16004c(File file) {
        return this.f14067b.mo12987a(file) && 0 < this.f14067b.mo12989c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo12991a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f14070e.openInputStream(uri);
                int m16008b = C3511f.m16008b(this.f14071f, inputStream, this.f14069d);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return m16008b;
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
    public InputStream mo12992d(Uri uri) {
        String m16003b = m16003b(uri);
        if (TextUtils.isEmpty(m16003b)) {
            return null;
        }
        File mo12988b = this.f14067b.mo12988b(m16003b);
        if (!m16004c(mo12988b)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(mo12988b);
        try {
            return this.f14070e.openInputStream(fromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
        }
    }
}
