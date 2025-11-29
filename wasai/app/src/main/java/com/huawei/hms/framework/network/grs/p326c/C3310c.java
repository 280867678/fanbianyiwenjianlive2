package com.huawei.hms.framework.network.grs.p326c;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.huawei.hms.framework.network.grs.c.c */
/* loaded from: classes.dex */
public class C3310c {

    /* renamed from: a */
    private static final String f15767a = "c";

    /* renamed from: a */
    public static String m8806a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        InputStream inputStream = null;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            inputStream = context.getAssets().open(str);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                }
            }
        } catch (IOException unused) {
            Logger.m8950w(f15767a, "local config file is not exist.filename is {%s}", str);
            return "";
        } finally {
            m8807a((OutputStream) byteArrayOutputStream);
            m8808a(inputStream);
        }
    }

    /* renamed from: a */
    public static void m8809a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Logger.m8958e(f15767a, "closeQuietly IOException", e);
            }
        }
    }

    /* renamed from: a */
    public static void m8808a(InputStream inputStream) {
        m8809a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m8807a(OutputStream outputStream) {
        m8809a((Closeable) outputStream);
    }
}
