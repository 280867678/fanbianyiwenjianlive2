package p007b.p023c.p024a;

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

/* renamed from: b.c.a.p */
public class C0801p {

    /* renamed from: a */
    public static C0801p f731a;

    /* renamed from: b */
    public Thread f732b = new Thread(new RunnableC0799n(this));

    /* renamed from: c */
    public Thread f733c;

    /* renamed from: e */
    public BlockingQueue<RunnableC0796m> f734e = new LinkedBlockingDeque();

    /* renamed from: f */
    public BlockingQueue<RunnableC0796m> f735f = new LinkedBlockingDeque();

    public C0801p() {
        new ConcurrentSkipListSet();
        this.f732b.start();
        this.f733c = new Thread(new RunnableC0800o(this));
        this.f733c.start();
    }

    /* renamed from: a */
    public static C0801p m798a() {
        if (f731a == null) {
            f731a = new C0801p();
        }
        return f731a;
    }

    /* renamed from: a */
    public RunnableC0796m mo11820a(int i, String str, String str2, Map<String, String> map, String str3, AbstractC0803r rVar) {
        RunnableC0796m mVar = new RunnableC0796m(str, str2, map, str3, rVar);
        (i == 0 ? this.f734e : this.f735f).add(mVar);
        return mVar;
    }

    /* renamed from: a */
    public String mo11821a(String str, String str2, Map<String, String> map, String str3) {
        return mo11822a(str, str2, map, str3, 3000, 5000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00f5 A[SYNTHETIC, Splitter:B:73:0x00f5] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00ff A[SYNTHETIC, Splitter:B:78:0x00ff] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0109 A[SYNTHETIC, Splitter:B:83:0x0109] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0113  */
    /* renamed from: a */
    public String mo11822a(String str, String str2, Map<String, String> map, String str3, int i, int i2) {
        Throwable th;
        InputStream inputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        OutputStream outputStream2;
        OutputStream outputStream3;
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
                    outputStream3 = httpURLConnection.getOutputStream();
                    if (str3 != null) {
                        try {
                            outputStream3.write(str3.getBytes());
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream2 = outputStream3;
                        }
                    }
                } else {
                    outputStream3 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = null;
                inputStream = inputStream2;
                outputStream = inputStream2;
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
            try {
                int responseCode = httpURLConnection.getResponseCode();
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "http response:" + responseCode);
                if (responseCode == 200 || responseCode == 206) {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Key.STRING_CHARSET_NAME));
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = outputStream3;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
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
                        throw th;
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
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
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
                        return stringBuffer2;
                    } catch (Throwable th5) {
                        bufferedReader2 = bufferedReader;
                        th = th5;
                        outputStream = outputStream3;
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
            } catch (Throwable th6) {
                th = th6;
                outputStream2 = outputStream3;
                inputStream = null;
                outputStream = outputStream2;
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
            inputStream2 = null;
            inputStream = inputStream2;
            outputStream = inputStream2;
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

    /* renamed from: a */
    public void mo11823a(int i, RunnableC0796m mVar) {
        (i == 0 ? this.f734e : this.f735f).remove(mVar);
    }

    /* renamed from: a */
    public void mo11824a(String str, String str2, Map<String, String> map, String str3, AbstractC0803r rVar) {
        new Thread(new RunnableC0796m(str, str2, map, str3, rVar)).start();
    }
}
