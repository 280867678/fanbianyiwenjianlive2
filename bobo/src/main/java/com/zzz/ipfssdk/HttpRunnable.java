package com.zzz.ipfssdk;

import com.microsoft.appcenter.http.DefaultHttpClient;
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

/* access modifiers changed from: package-private */
/* compiled from: HttpUtil */
public class HttpRunnable implements Runnable {
    private String body;
    private HttpURLConnection connection = null;
    private String httpUrl;
    private InputStream inputStream = null;
    private OutputStream outputStream = null;
    private Map<String, String> propertyMap;
    private String requestMethod;
    private IHttpUtilRespHandler respListener;
    private AtomicBoolean running;

    public HttpRunnable(String str, String str2, Map<String, String> map, String str3, IHttpUtilRespHandler iHttpUtilRespHandler) {
        this.httpUrl = str;
        this.requestMethod = str2;
        this.propertyMap = map;
        this.body = str3;
        this.respListener = iHttpUtilRespHandler;
        this.connection = null;
        this.inputStream = null;
        this.outputStream = null;
        this.running = new AtomicBoolean(true);
    }

    private int connAndSendRequest() throws IOException {
        this.connection = (HttpURLConnection) new URL(this.httpUrl).openConnection();
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return -1;
        }
        httpURLConnection.setRequestMethod(this.requestMethod);
        this.connection.setConnectTimeout(5000);
        this.connection.setReadTimeout(5000);
        Map<String, String> map = this.propertyMap;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.connection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        this.connection.setDoInput(true);
        if (this.requestMethod.equals(DefaultHttpClient.METHOD_POST)) {
            this.connection.setDoOutput(true);
            this.outputStream = this.connection.getOutputStream();
            String str = this.body;
            if (str != null) {
                this.outputStream.write(str.getBytes());
            }
        }
        return this.connection.getResponseCode();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007b A[SYNTHETIC, Splitter:B:32:0x007b] */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    private void handleRespCode200(HttpURLConnection httpURLConnection) {
        Throwable th;
        IOException e;
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            if (this.respListener != null && this.running.get()) {
                this.respListener.handleHttpRespHeader(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
            }
            this.inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.inputStream, "UTF-8"));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuffer.append(readLine);
                    stringBuffer.append("/r/n");
                } catch (IOException e2) {
                    bufferedReader = bufferedReader2;
                    e = e2;
                    try {
                        e.printStackTrace();
                        if (bufferedReader == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    bufferedReader = bufferedReader2;
                    th = th3;
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            }
            byte[] bytes = stringBuffer.toString().getBytes();
            if (this.respListener != null && this.running.get()) {
                this.respListener.handleHttpRespBody(bytes, bytes.length);
            }
            try {
                bufferedReader2.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (IOException e5) {
            e = e5;
            e.printStackTrace();
            if (bufferedReader == null) {
                bufferedReader.close();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x005a A[SYNTHETIC, Splitter:B:32:0x005a] */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    private void handleRespCode206(HttpURLConnection httpURLConnection) {
        Throwable th;
        IOException e;
        int read;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.respListener != null) {
                if (this.running.get()) {
                    this.respListener.handleHttpRespHeader(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] bArr = new byte[65536];
                    while (this.running.get() && (read = bufferedInputStream2.read(bArr)) != -1) {
                        this.respListener.handleHttpRespBody(bArr, read);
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

    private void closeConnection() {
        OutputStream outputStream2 = this.outputStream;
        if (outputStream2 != null) {
            try {
                outputStream2.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream2 = this.inputStream;
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public void run() {
        IHttpUtilRespHandler iHttpUtilRespHandler;
        IHttpUtilRespHandler iHttpUtilRespHandler2;
        try {
            int connAndSendRequest = connAndSendRequest();
            HttpURLConnection httpURLConnection = this.connection;
            if (httpURLConnection != null) {
                if (connAndSendRequest == 200) {
                    handleRespCode200(httpURLConnection);
                } else if (connAndSendRequest == 206) {
                    handleRespCode206(httpURLConnection);
                }
                closeConnection();
                if (this.running.get() && (iHttpUtilRespHandler2 = this.respListener) != null) {
                    iHttpUtilRespHandler2.end(connAndSendRequest);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.running.get() && (iHttpUtilRespHandler = this.respListener) != null) {
                iHttpUtilRespHandler.onException(e);
            }
        }
    }

    public void end() {
        this.running.set(false);
    }

    public boolean checkRunning() {
        return this.running.get();
    }
}
