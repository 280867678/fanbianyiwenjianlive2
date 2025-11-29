package com.android.volley.toolbox;

import android.os.SystemClock;
import com.amazonaws.services.p092s3.internal.Constants;
import com.android.volley.AbstractC3098b;
import com.android.volley.AbstractC3106f;
import com.android.volley.AbstractC3116l;
import com.android.volley.C3117m;
import com.android.volley.Request;
import com.android.volley.ServerError;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.StatusLine;
import org.apache.http.impl.cookie.DateUtils;

/* renamed from: com.android.volley.toolbox.c */
/* loaded from: classes2.dex */
public class C3124c implements AbstractC3106f {

    /* renamed from: a */
    protected static final boolean f9365a = C3117m.f9344b;

    /* renamed from: d */
    private static int f9366d = 3000;

    /* renamed from: e */
    private static int f9367e = 4096;

    /* renamed from: b */
    protected final AbstractC3135i f9368b;

    /* renamed from: c */
    protected final C3125d f9369c;

    public C3124c(AbstractC3135i iVar) {
        this(iVar, new C3125d(f9367e));
    }

    public C3124c(AbstractC3135i iVar, C3125d dVar) {
        this.f9368b = iVar;
        this.f9369c = dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
        throw new java.io.IOException();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // com.android.volley.AbstractC3106f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.android.volley.C3108h mo61683a(com.android.volley.Request<?> r24) throws com.android.volley.VolleyError {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.volley.toolbox.C3124c.mo61683a(com.android.volley.Request):com.android.volley.h");
    }

    /* renamed from: a */
    private void m61684a(long j, Request<?> request, byte[] bArr, StatusLine statusLine) {
        if (f9365a || j > f9366d) {
            Object[] objArr = new Object[5];
            objArr[0] = request;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : Constants.f8361n;
            objArr[3] = Integer.valueOf(statusLine.getStatusCode());
            objArr[4] = Integer.valueOf(request.m61732w().mo61703b());
            C3117m.m61699b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    /* renamed from: a */
    private static void m61682a(String str, Request<?> request, VolleyError volleyError) throws VolleyError {
        AbstractC3116l w = request.m61732w();
        int v = request.m61733v();
        try {
            w.mo61704a(volleyError);
            request.m61754a(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(v)));
        } catch (VolleyError e) {
            request.m61754a(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(v)));
            throw e;
        }
    }

    /* renamed from: a */
    private void m61680a(Map<String, String> map, AbstractC3098b.C3099a aVar) {
        if (aVar != null) {
            if (aVar.f9289b != null) {
                map.put("If-None-Match", aVar.f9289b);
            }
            if (aVar.f9290c > 0) {
                map.put("If-Modified-Since", DateUtils.formatDate(new Date(aVar.f9290c)));
            }
        }
    }

    /* renamed from: a */
    protected void m61681a(String str, String str2, long j) {
        C3117m.m61701a("HTTP ERROR(%s) %d ms to fetch %s", str, Long.valueOf(SystemClock.elapsedRealtime() - j), str2);
    }

    /* renamed from: a */
    private byte[] m61679a(HttpEntity httpEntity) throws IOException, ServerError {
        C3152q qVar = new C3152q(this.f9369c, (int) httpEntity.getContentLength());
        try {
            InputStream content = httpEntity.getContent();
            if (content != null) {
                byte[] a = this.f9369c.m61676a(1024);
                while (true) {
                    int read = content.read(a);
                    if (read == -1) {
                        break;
                    }
                    qVar.write(a, 0, read);
                }
                byte[] byteArray = qVar.toByteArray();
                try {
                    httpEntity.consumeContent();
                } catch (IOException unused) {
                    C3117m.m61701a("Error occured when calling consumingContent", new Object[0]);
                }
                this.f9369c.m61675a(a);
                qVar.close();
                return byteArray;
            }
            throw new ServerError();
        } catch (Throwable th) {
            try {
                httpEntity.consumeContent();
            } catch (IOException unused2) {
                C3117m.m61701a("Error occured when calling consumingContent", new Object[0]);
            }
            this.f9369c.m61675a((byte[]) null);
            qVar.close();
            throw th;
        }
    }

    /* renamed from: a */
    protected static Map<String, String> m61678a(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < headerArr.length; i++) {
            treeMap.put(headerArr[i].getName(), headerArr[i].getValue());
        }
        return treeMap;
    }
}
