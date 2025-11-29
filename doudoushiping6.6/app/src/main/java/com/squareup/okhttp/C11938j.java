package com.squareup.okhttp;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.UnsupportedEncodingException;
import okio.ByteString;
import org.eclipse.jetty.util.C20975u;

/* renamed from: com.squareup.okhttp.j */
/* loaded from: classes5.dex */
public final class C11938j {
    private C11938j() {
    }

    /* renamed from: a */
    public static String m32100a(String str, String str2) {
        try {
            String base64 = ByteString.m7513of((str + C16737c.f52579I + str2).getBytes(C20975u.f65395d)).base64();
            return "Basic " + base64;
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
