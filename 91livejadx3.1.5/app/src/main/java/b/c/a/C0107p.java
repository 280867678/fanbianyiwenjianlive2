package b.c.a;

import com.bumptech.glide.load.Key;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.callback.exception.ServerInnerException;
import com.zzz.ipfssdk.callback.exception.UrlNotExsitsException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: b.c.a.p  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0107p {

    /* renamed from: a  reason: collision with root package name */
    public static C0107p f240a;
    public BlockingQueue<RunnableC0104m> e = new LinkedBlockingDeque();
    public BlockingQueue<RunnableC0104m> f = new LinkedBlockingDeque();

    /* renamed from: b  reason: collision with root package name */
    public Thread f241b = new Thread(new RunnableC0105n(this));
    public Thread c = new Thread(new RunnableC0106o(this));

    public C0107p() {
        new ConcurrentSkipListSet();
        this.f241b.start();
        this.c.start();
    }

    public static C0107p a() {
        if (f240a == null) {
            f240a = new C0107p();
        }
        return f240a;
    }

    public RunnableC0104m a(int i, String str, String str2, Map<String, String> map, String str3, r rVar) {
        RunnableC0104m mVar = new RunnableC0104m(str, str2, map, str3, rVar);
        (i == 0 ? this.e : this.f).add(mVar);
        return mVar;
    }

    public String a(String str, String str2, Map<String, String> map, String str3) {
        return a(str, str2, map, str3, 3000, 5000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(String str, String str2, Map<String, String> map, String str3, int i, int i2) {
        Throwable th;
        InputStream inputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod(str2);
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i2);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setDoInput(true);
                if (str2 == "POST") {
                    httpURLConnection.setDoOutput(true);
                    outputStream = httpURLConnection.getOutputStream();
                    if (str3 != null) {
                        try {
                            outputStream.write(str3.getBytes());
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = outputStream;
                            inputStream = null;
                            if (bufferedReader2 != null) {
                            }
                            if (outputStream != 0) {
                            }
                            if (inputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            throw th;
                        }
                    }
                } else {
                    outputStream = null;
                }
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    StringBuilder sb = new StringBuilder();
                    sb.append("http response:");
                    sb.append(responseCode);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                    if (responseCode == 200 || responseCode == 206) {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Key.STRING_CHARSET_NAME));
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                stringBuffer.append(readLine);
                                stringBuffer.append("\r\n");
                            }
                            String stringBuffer2 = stringBuffer.toString();
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            if (outputStream != 0) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return stringBuffer2;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                            }
                            if (outputStream != 0) {
                            }
                            if (inputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            throw th;
                        }
                    } else if (responseCode == 500) {
                        throw new ServerInnerException();
                    } else {
                        throw new UrlNotExsitsException();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = outputStream;
                    inputStream = null;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                outputStream = 0;
                inputStream = outputStream;
                if (bufferedReader2 != null) {
                }
                if (outputStream != 0) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            outputStream = null;
        }
    }

    public void a(int i, RunnableC0104m mVar) {
        (i == 0 ? this.e : this.f).remove(mVar);
    }

    public void a(String str, String str2, Map<String, String> map, String str3, r rVar) {
        new Thread(new RunnableC0104m(str, str2, map, str3, rVar)).start();
    }
}
