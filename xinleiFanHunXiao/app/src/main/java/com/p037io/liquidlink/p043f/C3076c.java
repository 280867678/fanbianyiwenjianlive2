package com.p037io.liquidlink.p043f;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import com.p054pm.liquidlink.p057c.C3591d;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.f.c */
/* loaded from: classes7.dex */
public class C3076c extends AbstractC3074a {

    /* renamed from: b */
    private C3591d f1335b = C3591d.m1387a(C3076c.class);

    public C3076c(Context context) {
        super(context);
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: b */
    public boolean mo1518b(String str, String str2) {
        String a = mo1511a(str);
        String encodeToString = Base64.encodeToString(str2.getBytes(Charset.forName(EncryptUtil.CHARSET)), 0);
        if (TextUtils.isEmpty(a)) {
            ContentResolver contentResolver = this.f1332a.getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            ContentValues contentValues = new ContentValues();
            if (Build.VERSION.SDK_INT <= 28) {
                contentValues.put("_data", str);
            }
            contentValues.put("title", encodeToString);
            contentValues.put("_display_name", str);
            if (contentResolver.insert(contentUri, contentValues) == null) {
                return false;
            }
        } else if (!a.equalsIgnoreCase(str2)) {
            ContentResolver contentResolver2 = this.f1332a.getContentResolver();
            Uri contentUri2 = MediaStore.Files.getContentUri("external");
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("title", encodeToString);
            if (contentResolver2.update(contentUri2, contentValues2, "_display_name=?", new String[]{str}) < 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (r10.isClosed() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
        if (r10.isClosed() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
        r10.close();
     */
    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo1517c(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "title"
            android.content.Context r1 = r9.f1332a
            android.content.ContentResolver r2 = r1.getContentResolver()
            java.lang.String r1 = "external"
            android.net.Uri r3 = android.provider.MediaStore.Files.getContentUri(r1)
            r1 = 0
            java.lang.String r4 = "_display_name"
            java.lang.String[] r4 = new java.lang.String[]{r4, r0}     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L63
            java.lang.String r5 = "_display_name=?"
            r6 = 1
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L63
            r8 = 0
            r6[r8] = r10     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L63
            r7 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L63
            if (r10 == 0) goto L4c
            int r2 = r10.getCount()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            if (r2 <= 0) goto L4c
            r10.moveToFirst()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            int r0 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.lang.String r0 = r10.getString(r0)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.lang.String r0 = com.p037io.liquidlink.p046i.C3090a.m1457a(r0, r8)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r10.close()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            if (r10 == 0) goto L47
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L47
            r10.close()
        L47:
            return r0
        L48:
            r0 = move-exception
            goto L57
        L4a:
            goto L64
        L4c:
            if (r10 == 0) goto L6f
            boolean r0 = r10.isClosed()
            if (r0 != 0) goto L6f
            goto L6c
        L55:
            r0 = move-exception
            r10 = r1
        L57:
            if (r10 == 0) goto L62
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L62
            r10.close()
        L62:
            throw r0
        L63:
            r10 = r1
        L64:
            if (r10 == 0) goto L6f
            boolean r0 = r10.isClosed()
            if (r0 != 0) goto L6f
        L6c:
            r10.close()
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p043f.C3076c.mo1517c(java.lang.String):java.lang.String");
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: d */
    public boolean mo1516d(String str) {
        try {
            return this.f1332a.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_display_name=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
