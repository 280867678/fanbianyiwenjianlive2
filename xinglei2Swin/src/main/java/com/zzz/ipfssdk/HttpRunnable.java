package com.zzz.ipfssdk;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.jetty.http.HttpMethods;

class HttpRunnable implements Runnable {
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
        Map map = this.propertyMap;
        if (map != null) {
            for (Entry entry : map.entrySet()) {
                this.connection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.connection.setDoInput(true);
        if (this.requestMethod.equals(HttpMethods.POST)) {
            this.connection.setDoOutput(true);
            this.outputStream = this.connection.getOutputStream();
            String str = this.body;
            if (str != null) {
                this.outputStream.write(str.getBytes());
            }
        }
        return this.connection.getResponseCode();
    }

    private void handleRespCode200(HttpURLConnection httpURLConnection) {
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            if (this.respListener != null && this.running.get()) {
                this.respListener.handleHttpRespHeader(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
            }
            this.inputStream = httpURLConnection.getInputStream();
            httpURLConnection = new BufferedReader(new InputStreamReader(this.inputStream, "UTF-8"));
            while (true) {
                try {
                    String readLine = httpURLConnection.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuffer.append(readLine);
                    stringBuffer.append("/r/n");
                } catch (IOException e) {
                    bufferedReader = httpURLConnection;
                    httpURLConnection = e;
                } catch (Throwable th) {
                    bufferedReader = httpURLConnection;
                    httpURLConnection = th;
                }
            }
            byte[] bytes = stringBuffer.toString().getBytes();
            if (this.respListener != null && this.running.get()) {
                this.respListener.handleHttpRespBody(bytes, bytes.length);
            }
            try {
                httpURLConnection.close();
            } catch (HttpURLConnection httpURLConnection2) {
                httpURLConnection2.printStackTrace();
            }
        } catch (IOException e2) {
            httpURLConnection2 = e2;
            try {
                httpURLConnection2.printStackTrace();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (Throwable th2) {
                httpURLConnection2 = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw httpURLConnection2;
            }
        }
    }

    private void handleRespCode206(HttpURLConnection httpURLConnection) {
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.respListener != null) {
                if (this.running.get()) {
                    this.respListener.handleHttpRespHeader(httpURLConnection.getResponseCode(), httpURLConnection.getHeaderFields());
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    httpURLConnection = new byte[65536];
                    while (this.running.get()) {
                        int read = bufferedInputStream2.read(httpURLConnection);
                        if (read != -1) {
                            this.respListener.handleHttpRespBody(httpURLConnection, read);
                        }
                    }
                } catch (IOException e) {
                    httpURLConnection = e;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        httpURLConnection.printStackTrace();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                    } catch (Throwable th) {
                        httpURLConnection = th;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw httpURLConnection;
                    }
                } catch (Throwable th2) {
                    httpURLConnection = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    throw httpURLConnection;
                }
                try {
                    bufferedInputStream2.close();
                } catch (HttpURLConnection httpURLConnection2) {
                    httpURLConnection2.printStackTrace();
                }
            }
        } catch (IOException e3) {
            httpURLConnection2 = e3;
            httpURLConnection2.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
        }
    }

    private void closeConnection() {
        OutputStream outputStream = this.outputStream;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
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
                if (this.running.get()) {
                    iHttpUtilRespHandler = this.respListener;
                    if (iHttpUtilRespHandler != null) {
                        iHttpUtilRespHandler.end(connAndSendRequest);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.running.get()) {
                iHttpUtilRespHandler = this.respListener;
                if (iHttpUtilRespHandler != null) {
                    iHttpUtilRespHandler.onException(e);
                }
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
