package com.huawei.updatesdk.fileprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public class UpdateSdkFileProvider extends ContentProvider {

    /* renamed from: a */
    private static final String[] f16486a = {"_display_name", "_size"};

    /* renamed from: b */
    private static AbstractC3521a f16487b;

    /* renamed from: c */
    private String f16488c;

    /* renamed from: a */
    public static Uri m7610a(Context context, String str, File file) {
        m7611a(context, str);
        return f16487b.mo7605a(file);
    }

    /* renamed from: a */
    private static synchronized AbstractC3521a m7611a(Context context, String str) {
        AbstractC3521a aVar;
        synchronized (UpdateSdkFileProvider.class) {
            if (f16487b == null) {
                f16487b = new C3522b(str);
                if (context.getFilesDir() != null) {
                    f16487b.mo7604a("updatesdkapk", m7609a(context.getFilesDir(), "/"));
                }
            }
            aVar = f16487b;
        }
        return aVar;
    }

    /* renamed from: a */
    private static File m7609a(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* renamed from: a */
    private static Object[] m7608a(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    /* renamed from: a */
    private static String[] m7607a(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("WiseDist Provider must not be exported");
        } else if (providerInfo.grantUriPermissions) {
            this.f16488c = providerInfo.authority;
            m7611a(context, providerInfo.authority);
        } else {
            throw new SecurityException("WiseDist Provider must grant uri permissions");
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        String mimeTypeFromExtension;
        return (uri == null || TextUtils.isEmpty(uri.toString()) || !uri.toString().endsWith("apk") || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension("apk")) == null) ? COSRequestHeaderKey.APPLICATION_OCTET_STREAM : mimeTypeFromExtension;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        if (uri == null || uri.getAuthority() == null || !uri.getAuthority().equals(this.f16488c)) {
            return null;
        }
        File a = f16487b.mo7606a(uri);
        if (a.getName().endsWith("apk")) {
            return ParcelFileDescriptor.open(a, 268435456);
        }
        C3484a.m7777d("UpdateSdkFileProvider", "can not open this file.");
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File a = f16487b.mo7606a(uri);
        if (strArr == null) {
            strArr = f16486a;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i] = "_display_name";
                i++;
                objArr[i] = a.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i] = "_size";
                i++;
                objArr[i] = Long.valueOf(a.length());
            }
        }
        String[] a2 = m7607a(strArr3, i);
        Object[] a3 = m7608a(objArr, i);
        MatrixCursor matrixCursor = new MatrixCursor(a2, 1);
        matrixCursor.addRow(a3);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
