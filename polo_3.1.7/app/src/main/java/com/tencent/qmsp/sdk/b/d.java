package com.tencent.qmsp.sdk.b;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static byte[][] f6449a = {new byte[]{16, 99, -74, 82, 99, 26, 112, -8, 43, 100}, new byte[]{8, Byte.MAX_VALUE, -87, 73, 34, 55, 118, -78, 113, 62, -29, 0, 102, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 120, -16, 53, 113, -89, 73, 44, 55, 114, -90, 101, 93, Byte.MIN_VALUE, 105, JceStruct.STRUCT_END, 123, 34, -77, 117, 43, -13, 119, 39, 53, 115, -14, 50, 99, -13, 110, 26, 96, 55, -39, 44, 119, -106, 88, 58, 114}, new byte[]{20, 96, -3, 68, PublicSuffixDatabase.EXCEPTION_MARKER, 44, 121}};

    public static String a(int i2) {
        return k.a(f6449a[i2]);
    }

    public static void a(b bVar) {
        HttpURLConnection httpURLConnection;
        String str = bVar.f6442a;
        String str2 = bVar.f6445d;
        String str3 = bVar.f6444c;
        c cVar = new c(bVar);
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception unused) {
            cVar.f6447a = 1;
            String a2 = a(2);
            g.c(a2, 0, "dwl:" + str + "  fail");
        }
        if (httpURLConnection instanceof HttpURLConnection) {
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setRequestProperty(a(0), a(1));
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] a3 = a(inputStream);
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdir();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file + File.separator + str2));
            fileOutputStream.write(a3);
            fileOutputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
            cVar.f6447a = 0;
            String a4 = a(2);
            StringBuilder sb = new StringBuilder();
            sb.append("dwl:");
            sb.append(str);
            sb.append("  ok");
            g.c(a4, 0, sb.toString());
            f.i().d().a(cVar);
        }
    }

    public static byte[] a(InputStream inputStream) {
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
