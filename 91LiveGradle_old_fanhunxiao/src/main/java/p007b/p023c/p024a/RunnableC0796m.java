package p007b.p023c.p024a;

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

/* renamed from: b.c.a.m */
public class RunnableC0796m implements Runnable {

    /* renamed from: a */
    public AbstractC0803r f711a;

    /* renamed from: b */
    public String f712b;

    /* renamed from: c */
    public String f713c;

    /* renamed from: d */
    public Map<String, String> f714d;

    /* renamed from: e */
    public String f715e;

    /* renamed from: f */
    public HttpURLConnection f716f = null;

    /* renamed from: g */
    public InputStream f717g = null;

    /* renamed from: h */
    public OutputStream f718h = null;

    /* renamed from: i */
    public AtomicBoolean f719i;

    public RunnableC0796m(String str, String str2, Map<String, String> map, String str3, AbstractC0803r rVar) {
        this.f712b = str;
        this.f713c = str2;
        this.f714d = map;
        this.f715e = str3;
        this.f711a = rVar;
        this.f716f = null;
        this.f717g = null;
        this.f718h = null;
        this.f719i = new AtomicBoolean(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0079 A[SYNTHETIC, Splitter:B:33:0x0079] */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    public final void mo11796a(HttpURLConnection httpURLConnection) {
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader2 = null;
        try {
            if (this.f711a != null && this.f719i.get()) {
                this.f711a.mo11545a(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
            }
            this.f717g = httpURLConnection.getInputStream();
            bufferedReader = new BufferedReader(new InputStreamReader(this.f717g, Key.STRING_CHARSET_NAME));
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
                    try {
                        e.printStackTrace();
                        if (bufferedReader == null) {
                        }
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        bufferedReader2 = bufferedReader;
                        th = th2;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            }
            byte[] bytes = stringBuffer.toString().getBytes();
            if (this.f711a != null && this.f719i.get()) {
                this.f711a.mo11547a(bytes, bytes.length);
            }
        } catch (IOException e4) {
            e = e4;
            bufferedReader = null;
            e.printStackTrace();
            if (bufferedReader == null) {
                return;
            }
            bufferedReader.close();
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    /* renamed from: a */
    public boolean mo11797a() {
        return this.f719i.get();
    }

    /* renamed from: b */
    public final void mo11798b() {
        OutputStream outputStream = this.f718h;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream = this.f717g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        HttpURLConnection httpURLConnection = this.f716f;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007b A[SYNTHETIC, Splitter:B:33:0x007b] */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    public final void mo11799b(HttpURLConnection httpURLConnection) {
        Throwable th;
        IOException e;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f711a != null) {
                if (this.f719i.get()) {
                    this.f711a.mo11545a(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] bArr = new byte[65536];
                    while (this.f719i.get()) {
                        int read = bufferedInputStream2.read(bArr);
                        if (read != -1) {
                            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "get http data: " + read + ConstantUtils.PLACEHOLDER_STR_ONE + this);
                            this.f711a.mo11547a(bArr, read);
                        }
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (IOException e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        e.printStackTrace();
                        if (bufferedInputStream == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                    }
                    throw th;
                }
            }
        } catch (IOException e5) {
            e = e5;
            e.printStackTrace();
            if (bufferedInputStream == null) {
                bufferedInputStream.close();
            }
        }
    }

    /* renamed from: c */
    public final int mo11800c() {
        this.f716f = (HttpURLConnection) new URL(this.f712b).openConnection();
        HttpURLConnection httpURLConnection = this.f716f;
        if (httpURLConnection == null) {
            return -1;
        }
        httpURLConnection.setRequestMethod(this.f713c);
        this.f716f.setConnectTimeout(5000);
        this.f716f.setReadTimeout(5000);
        Map<String, String> map = this.f714d;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f716f.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        this.f716f.setDoInput(true);
        if (this.f713c == "POST") {
            this.f716f.setDoOutput(true);
            this.f718h = this.f716f.getOutputStream();
            String str = this.f715e;
            if (str != null) {
                this.f718h.write(str.getBytes());
            }
        }
        return this.f716f.getResponseCode();
    }

    /* renamed from: d */
    public void mo11801d() {
        this.f719i.set(false);
    }

    public void run() {
        AbstractC0803r rVar;
        AbstractC0803r rVar2;
        try {
            int c = mo11800c();
            HttpURLConnection httpURLConnection = this.f716f;
            if (httpURLConnection != null) {
                if (c == 200) {
                    mo11796a(httpURLConnection);
                } else if (c == 206) {
                    mo11799b(httpURLConnection);
                }
                mo11798b();
                if (this.f719i.get() && (rVar2 = this.f711a) != null) {
                    rVar2.end(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.f719i.get() && (rVar = this.f711a) != null) {
                rVar.mo11546a(e);
            }
        }
    }
}
