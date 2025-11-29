package com.io.liquidlink.f;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import com.pm.liquidlink.c.d;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.nio.charset.Charset;

/* loaded from: classes7.dex */
public class c extends a {
    private d b = d.a(c.class);

    public c(Context context) {
        super(context);
    }

    @Override // com.io.liquidlink.f.a
    public boolean b(String str, String str2) {
        String a = a(str);
        String encodeToString = Base64.encodeToString(str2.getBytes(Charset.forName(EncryptUtil.CHARSET)), 0);
        if (TextUtils.isEmpty(a)) {
            ContentResolver contentResolver = this.a.getContentResolver();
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
            ContentResolver contentResolver2 = this.a.getContentResolver();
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
        if (r10.isClosed() == false) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
        if (r10.isClosed() == false) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
        r10.close();
     */
    @Override // com.io.liquidlink.f.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "title"
            android.content.Context r1 = r9.a
            android.content.ContentResolver r2 = r1.getContentResolver()
            java.lang.String r1 = "external"
            android.net.Uri r3 = android.provider.MediaStore.Files.getContentUri(r1)
            r1 = 0
            java.lang.String r4 = "_display_name"
            java.lang.String[] r4 = new java.lang.String[]{r4, r0}     // Catch: all -> 0x0055, Exception -> 0x0063
            java.lang.String r5 = "_display_name=?"
            r6 = 1
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: all -> 0x0055, Exception -> 0x0063
            r8 = 0
            r6[r8] = r10     // Catch: all -> 0x0055, Exception -> 0x0063
            r7 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x0055, Exception -> 0x0063
            if (r10 == 0) goto L_0x004c
            int r2 = r10.getCount()     // Catch: all -> 0x0048, Exception -> 0x004a
            if (r2 <= 0) goto L_0x004c
            r10.moveToFirst()     // Catch: all -> 0x0048, Exception -> 0x004a
            int r0 = r10.getColumnIndex(r0)     // Catch: all -> 0x0048, Exception -> 0x004a
            java.lang.String r0 = r10.getString(r0)     // Catch: all -> 0x0048, Exception -> 0x004a
            java.lang.String r0 = com.io.liquidlink.i.a.a(r0, r8)     // Catch: all -> 0x0048, Exception -> 0x004a
            r10.close()     // Catch: all -> 0x0048, Exception -> 0x004a
            if (r10 == 0) goto L_0x0047
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L_0x0047
            r10.close()
        L_0x0047:
            return r0
        L_0x0048:
            r0 = move-exception
            goto L_0x0057
        L_0x004a:
            goto L_0x0064
        L_0x004c:
            if (r10 == 0) goto L_0x006f
            boolean r0 = r10.isClosed()
            if (r0 != 0) goto L_0x006f
            goto L_0x006c
        L_0x0055:
            r0 = move-exception
            r10 = r1
        L_0x0057:
            if (r10 == 0) goto L_0x0062
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L_0x0062
            r10.close()
        L_0x0062:
            throw r0
        L_0x0063:
            r10 = r1
        L_0x0064:
            if (r10 == 0) goto L_0x006f
            boolean r0 = r10.isClosed()
            if (r0 != 0) goto L_0x006f
        L_0x006c:
            r10.close()
        L_0x006f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.c.c(java.lang.String):java.lang.String");
    }

    @Override // com.io.liquidlink.f.a
    public boolean d(String str) {
        try {
            return this.a.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_display_name=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
