package com.io.liquidlink.p071f;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import com.io.liquidlink.p074i.C2106a;
import com.pm.liquidlink.p089c.C2719d;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.f.c */
public class C2092c extends AbstractC2090a {
    public C2092c(Context context) {
        super(context);
        C2719d.m2095a(C2092c.class);
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: b */
    public boolean mo33451b(String str, String str2) {
        String a = mo33448a(str);
        String encodeToString = Base64.encodeToString(str2.getBytes(Charset.forName(EncryptUtil.CHARSET)), 0);
        if (TextUtils.isEmpty(a)) {
            ContentResolver contentResolver = this.f1495a.getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            ContentValues contentValues = new ContentValues();
            if (Build.VERSION.SDK_INT <= 28) {
                contentValues.put("_data", str);
            }
            contentValues.put(ConstantUtils.WEB_VIEW_TITLE, encodeToString);
            contentValues.put("_display_name", str);
            try {
                if (contentResolver.insert(contentUri, contentValues) == null) {
                    return false;
                }
            } catch (Exception unused) {
            }
        } else if (!a.equalsIgnoreCase(str2)) {
            ContentResolver contentResolver2 = this.f1495a.getContentResolver();
            Uri contentUri2 = MediaStore.Files.getContentUri("external");
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(ConstantUtils.WEB_VIEW_TITLE, encodeToString);
            try {
                if (contentResolver2.update(contentUri2, contentValues2, "_display_name=?", new String[]{str}) < 1) {
                    return false;
                }
            } catch (Exception unused2) {
            }
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0056, code lost:
        if (r10.isClosed() == false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006e, code lost:
        if (r10.isClosed() == false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        r10.close();
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006a  */
    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: c */
    public String mo33452c(String str) {
        Cursor cursor;
        Throwable th;
        try {
            cursor = this.f1495a.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_display_name", ConstantUtils.WEB_VIEW_TITLE}, "_display_name=?", new String[]{str}, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        String a = C2106a.m1922a(cursor.getString(cursor.getColumnIndex(ConstantUtils.WEB_VIEW_TITLE)), 0);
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
            if (cursor != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            cursor.close();
            throw th;
        }
        return null;
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: d */
    public boolean mo33453d(String str) {
        try {
            return this.f1495a.getContentResolver().delete(MediaStore.Files.getContentUri("external"), "_display_name=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
