package com.zzz.ipfssdk;

import com.microsoft.appcenter.http.DefaultHttpClient;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.LinkedBlockingDeque;

public class HttpUtil {
    private static HttpUtil instance;
    private BlockingQueue<HttpRunnable> msgQueue1 = new LinkedBlockingDeque();
    private BlockingQueue<HttpRunnable> msgQueue2 = new LinkedBlockingDeque();
    private ConcurrentSkipListSet<HttpRunnable> runnableSet = new ConcurrentSkipListSet<>();
    private Thread thr1 = new Thread(new Runnable() {
        /* class com.zzz.ipfssdk.HttpUtil.AnonymousClass1 */

        public void run() {
            while (true) {
                try {
                    HttpRunnable httpRunnable = (HttpRunnable) HttpUtil.this.msgQueue1.take();
                    if (httpRunnable.checkRunning()) {
                        httpRunnable.run();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });
    private Thread thr2;

    public boolean checkRunnable(HttpRunnable httpRunnable) {
        return true;
    }

    public static HttpUtil getInstance() {
        if (instance == null) {
            instance = new HttpUtil();
        }
        return instance;
    }

    public HttpUtil() {
        this.thr1.start();
        this.thr2 = new Thread(new Runnable() {
            /* class com.zzz.ipfssdk.HttpUtil.AnonymousClass2 */

            public void run() {
                while (true) {
                    try {
                        HttpRunnable httpRunnable = (HttpRunnable) HttpUtil.this.msgQueue2.take();
                        if (httpRunnable.checkRunning()) {
                            httpRunnable.run();
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        this.thr2.start();
    }

    public HttpRunnable postHttpRequestAsync(int i, String str, String str2, Map<String, String> map, String str3, IHttpUtilRespHandler iHttpUtilRespHandler) {
        HttpRunnable httpRunnable = new HttpRunnable(str, str2, map, str3, iHttpUtilRespHandler);
        if (i == 0) {
            this.msgQueue1.add(httpRunnable);
        } else {
            this.msgQueue2.add(httpRunnable);
        }
        return httpRunnable;
    }

    public void removeRequest(int i, HttpRunnable httpRunnable) {
        if (i == 0) {
            this.msgQueue1.remove(httpRunnable);
        } else {
            this.msgQueue2.remove(httpRunnable);
        }
    }

    public void postHttpRequestInSingleThread(String str, String str2, Map<String, String> map, String str3, IHttpUtilRespHandler iHttpUtilRespHandler) {
        new Thread(new HttpRunnable(str, str2, map, str3, iHttpUtilRespHandler)).start();
    }

    public String postHttpRequest(String str, String str2, Map<String, String> map, String str3) throws IOException {
        return postHttpRequest(str, str2, map, str3, 3000, 5000);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0093 A[SYNTHETIC, Splitter:B:33:0x0093] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009d A[SYNTHETIC, Splitter:B:38:0x009d] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a7 A[SYNTHETIC, Splitter:B:43:0x00a7] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d2 A[SYNTHETIC, Splitter:B:61:0x00d2] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00dc A[SYNTHETIC, Splitter:B:66:0x00dc] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e6 A[SYNTHETIC, Splitter:B:71:0x00e6] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00f0  */
    public String postHttpRequest(String str, String str2, Map<String, String> map, String str3, int i, int i2) throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th;
        OutputStream outputStream;
        OutputStream outputStream2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        bufferedReader2 = null;
        String str4 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setRequestMethod(str2);
                httpURLConnection2.setConnectTimeout(i);
                httpURLConnection2.setReadTimeout(i2);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection2.setDoInput(true);
                if (str2.equals(DefaultHttpClient.METHOD_POST)) {
                    httpURLConnection2.setDoOutput(true);
                    outputStream2 = httpURLConnection2.getOutputStream();
                    if (str3 != null) {
                        try {
                            outputStream2.write(str3.getBytes());
                        } catch (Throwable th2) {
                            httpURLConnection = httpURLConnection2;
                            outputStream = outputStream2;
                            th = th2;
                            inputStream = null;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            if (outputStream != null) {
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
                    }
                } else {
                    outputStream2 = null;
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode != 200) {
                    if (responseCode != 206) {
                        inputStream = null;
                        bufferedReader = null;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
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
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return str4;
                    }
                }
                inputStream = httpURLConnection2.getInputStream();
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                } catch (Throwable th3) {
                    httpURLConnection = httpURLConnection2;
                    outputStream = outputStream2;
                    th = th3;
                    if (bufferedReader2 != null) {
                    }
                    if (outputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                outputStream = null;
                inputStream = null;
                if (bufferedReader2 != null) {
                }
                if (outputStream != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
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
                str4 = stringBuffer.toString();
                if (bufferedReader != null) {
                }
                if (outputStream2 != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection2 != null) {
                }
                return str4;
            } catch (Throwable th5) {
                bufferedReader2 = bufferedReader;
                httpURLConnection = httpURLConnection2;
                outputStream = outputStream2;
                th = th5;
                if (bufferedReader2 != null) {
                }
                if (outputStream != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
            inputStream = null;
            httpURLConnection = null;
            if (bufferedReader2 != null) {
            }
            if (outputStream != null) {
            }
            if (inputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }

    public String byteBufferToString(ByteBuffer byteBuffer) {
        CharBuffer charBuffer;
        try {
            charBuffer = Charset.forName("UTF-8").newDecoder().decode(byteBuffer);
        } catch (CharacterCodingException e) {
            e.printStackTrace();
            charBuffer = null;
        }
        byteBuffer.flip();
        return charBuffer.toString();
    }
}
