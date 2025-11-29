package com.io.liquidlink.f;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import com.io.liquidlink.i.a;
import com.pm.liquidlink.c.d;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class c extends a {
    public c(Context context) {
        super(context);
        d.a(c.class);
    }

    @Override // com.io.liquidlink.f.a
    public boolean b(String str, String str2) {
        String a2 = a(str);
        String encodeToString = Base64.encodeToString(str2.getBytes(Charset.forName(EncryptUtil.CHARSET)), 0);
        if (TextUtils.isEmpty(a2)) {
            ContentResolver contentResolver = this.f519a.getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            ContentValues contentValues = new ContentValues();
            if (Build.VERSION.SDK_INT <= 28) {
                contentValues.put("_data", str);
            }
            contentValues.put(ConstantUtils.WEB_VIEW_TITLE, encodeToString);
            contentValues.put("_display_name", str);
            if (contentResolver.insert(contentUri, contentValues) == null) {
                return false;
            }
        } else if (!a2.equalsIgnoreCase(str2)) {
            ContentResolver contentResolver2 = this.f519a.getContentResolver();
            Uri contentUri2 = MediaStore.Files.getContentUri("external");
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(ConstantUtils.WEB_VIEW_TITLE, encodeToString);
            if (contentResolver2.update(contentUri2, contentValues2, "_display_name=?", new String[]{str}) < 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
        if (r10.isClosed() == false) goto L_0x0070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        if (r10.isClosed() == false) goto L_0x0070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
        r10.close();
     */
    @Override // com.io.liquidlink.f.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String c(String str) {
        Cursor cursor;
        Throwable th;
        try {
            cursor = this.f519a.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_display_name", ConstantUtils.WEB_VIEW_TITLE}, "_display_name=?", new String[]{str}, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        String a2 = a.a(cursor.getString(cursor.getColumnIndex(ConstantUtils.WEB_VIEW_TITLE)), 0);
                        cursor.close();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return a2;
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

    @Override // com.io.liquidlink.f.a
    public boolean d(String str) {
        try {
            return this.f519a.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_display_name=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
