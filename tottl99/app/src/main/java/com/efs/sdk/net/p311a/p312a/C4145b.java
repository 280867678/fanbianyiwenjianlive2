package com.efs.sdk.net.p311a.p312a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p311a.C4143a;
import com.efs.sdk.net.p311a.C4158b;
import com.efs.sdk.net.p311a.p312a.AbstractC4150f;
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
public final class C4145b {

    /* renamed from: a */
    Map<String, Long> f15401a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m17971a(AbstractC4150f.AbstractC4151a abstractC4151a) {
        try {
            byte[] mo14629d = abstractC4151a.mo14629d();
            if (mo14629d == null) {
                return 0L;
            }
            return mo14629d.length;
        } catch (IOException | OutOfMemoryError e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    private static ByteArrayOutputStream m17972a(InputStream inputStream, C4158b c4158b, String str) {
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
                Log.m17860e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(e)));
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
        c4158b.f15425i = sb.toString().getBytes().length;
        return byteArrayOutputStream;
    }

    /* renamed from: a */
    public static InputStream m17973a(String str, String str2, String str3, InputStream inputStream) {
        Log.m17864i("NetTrace-Interceptor", "save interpret response stream");
        C4158b mo14651a = C4143a.m17965a().mo14651a(str);
        mo14651a.f15424h = str2;
        if (str2 != null) {
            if (str2.contains("text") || str2.contains("json")) {
                ByteArrayOutputStream m17972a = m17972a(inputStream, mo14651a, str3);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m17972a.toByteArray());
                try {
                    m17972a.close();
                } catch (IOException e) {
                    Log.m17860e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e)));
                }
                return byteArrayInputStream;
            }
        }
        mo14651a.f15425i = 0L;
        return inputStream;
    }
}
