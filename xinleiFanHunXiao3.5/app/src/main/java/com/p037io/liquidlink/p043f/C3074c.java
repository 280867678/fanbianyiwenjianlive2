package com.p037io.liquidlink.p043f;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import com.p037io.liquidlink.p046i.C3088a;
import com.p054pm.liquidlink.p057c.C3579d;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.f.c */
/* loaded from: classes7.dex */
public class C3074c extends AbstractC3072a {

    /* renamed from: b */
    private C3579d f1335b = C3579d.m1260a(C3074c.class);

    public C3074c(Context context) {
        super(context);
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3072a
    /* renamed from: b */
    public boolean mo1391b(String str, String str2) {
        String a = mo1384a(str);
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
        if (r10.isClosed() == false) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
        if (r10.isClosed() == false) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
        r10.close();
     */
    @Override // com.p037io.liquidlink.p043f.AbstractC3072a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo1390c(String str) {
        Cursor cursor;
        Throwable th;
        try {
            cursor = this.f1332a.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_display_name", "title"}, "_display_name=?", new String[]{str}, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        String a = C3088a.m1330a(cursor.getString(cursor.getColumnIndex("title")), 0);
                        cursor.close();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return a;
                    }
                } catch (Exception unused) {
                    if (cursor != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
            }
        } catch (Exception unused2) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return null;
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3072a
    /* renamed from: d */
    public boolean mo1389d(String str) {
        try {
            return this.f1332a.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_display_name=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
