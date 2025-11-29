package com.bytedance.sdk.openadsdk.multipro;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTMultiProvider extends ContentProvider {
    /* renamed from: ًًًًًًٌٌٌٍٍَََُُُِّٟٕٕٜٕٖٟٖٖٖٖٝٗٝٙٓٙٓٚٙٞ  reason: not valid java name and contains not printable characters */
    private static String m2291(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16604));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10777));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40093));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََََّْٖٖٟٕٟٟٕٕٜٟٕٖٜٝ٘٘ٔ٘ٛ٘ٙٞٓٓٓٙ٘٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m2292(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 104447001;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.ContentProvider
    public int delete(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        if (!j.a()) {
            return 0;
        }
        return f.b(getContext()).a(uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    @h0
    public String getType(@g0 Uri uri) {
        if (!j.a()) {
            return null;
        }
        return f.b(getContext()).a(uri);
    }

    @Override // android.content.ContentProvider
    @h0
    public Uri insert(@g0 Uri uri, @h0 ContentValues contentValues) {
        if (!j.a()) {
            return null;
        }
        return f.b(getContext()).a(uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (!j.a()) {
            return false;
        }
        f.b(getContext()).a(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    @h0
    public Cursor query(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        if (!j.a()) {
            return null;
        }
        return f.b(getContext()).a(uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        if (!j.a()) {
            return 0;
        }
        return f.b(getContext()).a(uri, contentValues, str, strArr);
    }
}
