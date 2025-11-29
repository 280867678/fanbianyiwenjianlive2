package com.efs.sdk.net.p315a.p316a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p315a.C4238a;
import com.efs.sdk.net.p315a.C4253b;
import com.efs.sdk.net.p315a.p316a.AbstractC4245f;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* renamed from: com.efs.sdk.net.a.a.b */
/* loaded from: classes.dex */
public final class C4240b {

    /* renamed from: a */
    Map<String, Long> f15586a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m13381a(AbstractC4245f.AbstractC4246a abstractC4246a) {
        try {
            byte[] mo13372d = abstractC4246a.mo13372d();
            if (mo13372d == null) {
                return 0L;
            }
            return mo13372d.length;
        } catch (IOException | OutOfMemoryError e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    private static ByteArrayOutputStream m13380a(InputStream inputStream, C4253b c4253b, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (IOException e) {
                Log.m13486e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(e)));
            }
        }
        byteArrayOutputStream.flush();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        BufferedReader bufferedReader = Constants.CP_GZIP.equals(str) ? new BufferedReader(new InputStreamReader(new GZIPInputStream(byteArrayInputStream))) : new BufferedReader(new InputStreamReader(byteArrayInputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            sb.append(readLine + '\n');
        }
        c4253b.f15610i = sb.toString().getBytes().length;
        return byteArrayOutputStream;
    }

    /* renamed from: a */
    public static InputStream m13379a(String str, String str2, String str3, InputStream inputStream) {
        Log.m13482i("NetTrace-Interceptor", "save interpret response stream");
        C4253b m13386a = C4238a.m13387a().m13386a(str);
        m13386a.f15609h = str2;
        if (str2 != null) {
            if (str2.contains("text") || str2.contains("json")) {
                ByteArrayOutputStream m13380a = m13380a(inputStream, m13386a, str3);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m13380a.toByteArray());
                try {
                    m13380a.close();
                } catch (IOException e) {
                    Log.m13486e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e)));
                }
                return byteArrayInputStream;
            }
        }
        m13386a.f15610i = 0L;
        return inputStream;
    }
}
