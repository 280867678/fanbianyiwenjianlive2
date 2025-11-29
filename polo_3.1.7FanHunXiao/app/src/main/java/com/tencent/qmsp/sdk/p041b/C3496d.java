package com.tencent.qmsp.sdk.p041b;

import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: com.tencent.qmsp.sdk.b.d */
/* loaded from: classes2.dex */
public class C3496d {

    /* renamed from: a */
    public static byte[][] f10431a = {new byte[]{16, 99, -74, 82, 99, 26, 112, -8, 43, 100}, new byte[]{8, Byte.MAX_VALUE, -87, 73, 34, 55, 118, -78, 113, 62, -29, 0, 102, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 120, -16, 53, 113, -89, 73, 44, 55, 114, -90, 101, 93, Byte.MIN_VALUE, 105, JceStruct.STRUCT_END, 123, 34, -77, 117, 43, -13, 119, 39, 53, 115, -14, 50, 99, -13, 110, 26, 96, 55, -39, 44, 119, -106, 88, 58, 114}, new byte[]{20, 96, -3, 68, PublicSuffixDatabase.EXCEPTION_MARKER, 44, 121}};

    /* renamed from: a */
    public static String m12350a(int i) {
        return C3573k.m12111a(f10431a[i]);
    }

    /* renamed from: a */
    public static void m12349a(C3494b bVar) {
        HttpURLConnection httpURLConnection;
        String str = bVar.f10424a;
        String str2 = bVar.f10427d;
        String str3 = bVar.f10426c;
        C3495c cVar = new C3495c(bVar);
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception unused) {
            cVar.f10429a = 1;
            String a = m12350a(2);
            C3569g.m12120c(a, 0, "dwl:" + str + "  fail");
        }
        if (httpURLConnection instanceof HttpURLConnection) {
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setRequestProperty(m12350a(0), m12350a(1));
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] a2 = m12348a(inputStream);
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdir();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file + File.separator + str2));
            fileOutputStream.write(a2);
            fileOutputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
            cVar.f10429a = 0;
            String a3 = m12350a(2);
            StringBuilder sb = new StringBuilder();
            sb.append("dwl:");
            sb.append(str);
            sb.append("  ok");
            C3569g.m12120c(a3, 0, sb.toString());
            C3517f.m12275i().m12282d().m12178a(cVar);
        }
    }

    /* renamed from: a */
    public static byte[] m12348a(InputStream inputStream) {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
