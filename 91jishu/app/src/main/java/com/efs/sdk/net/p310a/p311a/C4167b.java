package com.efs.sdk.net.p310a.p311a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p310a.C4165a;
import com.efs.sdk.net.p310a.C4180b;
import com.efs.sdk.net.p310a.p311a.AbstractC4172f;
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
public final class C4167b {

    /* renamed from: a */
    Map<String, Long> f15413a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m12470a(AbstractC4172f.AbstractC4173a abstractC4173a) {
        try {
            byte[] mo12461d = abstractC4173a.mo12461d();
            if (mo12461d == null) {
                return 0L;
            }
            return mo12461d.length;
        } catch (IOException | OutOfMemoryError e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    private static ByteArrayOutputStream m12469a(InputStream inputStream, C4180b c4180b, String str) {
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
                Log.m12575e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(e)));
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
        c4180b.f15437i = sb.toString().getBytes().length;
        return byteArrayOutputStream;
    }

    /* renamed from: a */
    public static InputStream m12468a(String str, String str2, String str3, InputStream inputStream) {
        Log.m12571i("NetTrace-Interceptor", "save interpret response stream");
        C4180b m12475a = C4165a.m12476a().m12475a(str);
        m12475a.f15436h = str2;
        if (str2 != null) {
            if (str2.contains("text") || str2.contains("json")) {
                ByteArrayOutputStream m12469a = m12469a(inputStream, m12475a, str3);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m12469a.toByteArray());
                try {
                    m12469a.close();
                } catch (IOException e) {
                    Log.m12575e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e)));
                }
                return byteArrayInputStream;
            }
        }
        m12475a.f15437i = 0L;
        return inputStream;
    }
}
