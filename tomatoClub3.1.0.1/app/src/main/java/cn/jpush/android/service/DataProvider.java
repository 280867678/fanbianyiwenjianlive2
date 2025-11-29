package cn.jpush.android.service;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.g.b.d;
import java.io.Serializable;

/* loaded from: classes.dex */
public class DataProvider extends ContentProvider {
    private static final String TAG = "DataProvider";

    private String getName(Uri uri) {
        String path;
        if (uri != null) {
            try {
                path = uri.getPath();
            } catch (Throwable unused) {
            }
        } else {
            path = null;
        }
        if (path == null) {
            path = null;
        } else if (path.charAt(0) == '/') {
            path = path.substring(1);
        }
        if (!TextUtils.isEmpty(path)) {
            return path;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        d a;
        String name = getName(uri);
        return (name == null || (a = d.a(getContext(), name)) == null || !a.a()) ? 0 : 1;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        String str;
        String name = getName(uri);
        if (name == null) {
            return null;
        }
        int i = -1;
        try {
            str = uri.getQueryParameter("key");
            try {
                i = Integer.valueOf(uri.getQueryParameter("type")).intValue();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = null;
        }
        if (i >= 0 && i <= 6) {
            d a = d.a(getContext(), name);
            Serializable a2 = a != null ? a.a(str, i) : null;
            if (a2 != null) {
                return a2.toString();
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String name;
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length || (name = getName(uri)) == null) {
            return null;
        }
        try {
            d a = d.a(getContext(), name);
            if (a == null) {
                return null;
            }
            int length = strArr.length;
            MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
            Object[] objArr = new Object[length];
            for (int i = 0; i < length; i++) {
                try {
                    objArr[i] = a.a(strArr[i], Integer.valueOf(strArr2[i]).intValue());
                    if (objArr[i] != null) {
                        if (objArr[i].equals(false)) {
                            objArr[i] = 0;
                        } else if (objArr[i].equals(true)) {
                            objArr[i] = 1;
                        }
                    }
                } catch (NumberFormatException unused) {
                    Log.e(TAG, "selectionArgs should be int");
                }
            }
            matrixCursor.addRow(objArr);
            return matrixCursor;
        } catch (Throwable th) {
            Log.e(TAG, th.getMessage());
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String name;
        d a;
        if (contentValues == null || contentValues.size() == 0 || (name = getName(uri)) == null || (a = d.a(getContext(), name)) == null || !a.a(contentValues)) {
            return 0;
        }
        return contentValues.size();
    }
}
