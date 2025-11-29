package com.youdao.sdk.p449a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: com.youdao.sdk.a.f */
/* loaded from: classes5.dex */
public final class C17314f {
    private C17314f() {
    }

    /* renamed from: a */
    public static Bitmap m18797a(C17310c cVar) {
        if (cVar == null) {
            return null;
        }
        byte[] a = cVar.m18815a();
        return BitmapFactory.decodeByteArray(a, 0, a.length);
    }

    /* renamed from: b */
    public static JSONObject m18796b(C17310c cVar) {
        if (cVar == null) {
            return null;
        }
        try {
            return new JSONObject(new JSONTokener(m18795c(cVar)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m18795c(C17310c cVar) {
        if (cVar == null) {
            return null;
        }
        try {
            return new String(cVar.m18815a(), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }
}
