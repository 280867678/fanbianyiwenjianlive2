package b.c.a;

import com.bumptech.glide.load.Key;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: b.c.a.m  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0104m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public r f232a;

    /* renamed from: b  reason: collision with root package name */
    public String f233b;
    public String c;
    public Map<String, String> d;
    public String e;
    public HttpURLConnection f;
    public InputStream g;
    public OutputStream h;
    public AtomicBoolean i = new AtomicBoolean(true);

    public RunnableC0104m(String str, String str2, Map<String, String> map, String str3, r rVar) {
        this.f = null;
        this.g = null;
        this.h = null;
        this.f233b = str;
        this.c = str2;
        this.d = map;
        this.e = str3;
        this.f232a = rVar;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        StringBuffer stringBuffer = new StringBuffer();
        ?? r1 = 0;
        try {
            try {
                if (this.f232a != null && this.i.get()) {
                    this.f232a.a(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
                }
                this.g = httpURLConnection.getInputStream();
                bufferedReader = new BufferedReader(new InputStreamReader(this.g, Key.STRING_CHARSET_NAME));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                        stringBuffer.append("/r/n");
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (bufferedReader == null) {
                            return;
                        }
                        bufferedReader.close();
                    }
                }
                byte[] bytes = stringBuffer.toString().getBytes();
                if (this.f232a != null && this.i.get()) {
                    this.f232a.a(bytes, bytes.length);
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = httpURLConnection;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public boolean a() {
        return this.i.get();
    }

    public final void b() {
        OutputStream outputStream = this.h;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream = this.g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        HttpURLConnection httpURLConnection = this.f;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0075 -> B:43:0x0078). Please submit an issue!!! */
    public final void b(HttpURLConnection httpURLConnection) {
        Throwable th;
        IOException e;
        BufferedInputStream bufferedInputStream = null;
        try {
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            try {
            } catch (IOException e3) {
                e = e3;
            }
            if (this.f232a != null) {
                if (this.i.get()) {
                    this.f232a.a(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] bArr = new byte[65536];
                    while (this.i.get()) {
                        int read = bufferedInputStream2.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("get http data: ");
                        sb.append(read);
                        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        sb.append(this);
                        LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                        this.f232a.a(bArr, read);
                    }
                    bufferedInputStream2.close();
                } catch (IOException e4) {
                    e = e4;
                    bufferedInputStream = bufferedInputStream2;
                    e.printStackTrace();
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final int c() {
        this.f = (HttpURLConnection) new URL(this.f233b).openConnection();
        HttpURLConnection httpURLConnection = this.f;
        if (httpURLConnection == null) {
            return -1;
        }
        httpURLConnection.setRequestMethod(this.c);
        this.f.setConnectTimeout(5000);
        this.f.setReadTimeout(5000);
        Map<String, String> map = this.d;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        this.f.setDoInput(true);
        if (this.c == "POST") {
            this.f.setDoOutput(true);
            this.h = this.f.getOutputStream();
            String str = this.e;
            if (str != null) {
                this.h.write(str.getBytes());
            }
        }
        return this.f.getResponseCode();
    }

    public void d() {
        this.i.set(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar;
        r rVar2;
        try {
            int c = c();
            HttpURLConnection httpURLConnection = this.f;
            if (httpURLConnection != null) {
                if (c == 200) {
                    a(httpURLConnection);
                } else if (c == 206) {
                    b(httpURLConnection);
                }
                b();
                if (this.i.get() && (rVar2 = this.f232a) != null) {
                    rVar2.end(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.i.get() && (rVar = this.f232a) != null) {
                rVar.a(e);
            }
        }
    }
}
