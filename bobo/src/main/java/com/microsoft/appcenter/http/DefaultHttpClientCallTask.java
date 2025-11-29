package com.microsoft.appcenter.http;

import android.net.TrafficStats;
import android.os.AsyncTask;
import android.os.Build;
import com.amazonaws.services.s3.Headers;
import com.microsoft.appcenter.http.HttpClient;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

class DefaultHttpClientCallTask extends AsyncTask<Void, Void, Object> {
    private static final int CONNECT_TIMEOUT = 60000;
    private static final int DEFAULT_STRING_BUILDER_CAPACITY = 16;
    private static final int MAX_PRETTIFY_LOG_LENGTH = 4096;
    private static final int MIN_GZIP_LENGTH = 1400;
    private static final int READ_BUFFER_SIZE = 1024;
    private static final int READ_TIMEOUT = 20000;
    private static final int THREAD_STATS_TAG = -667034599;
    private static final Pattern TOKEN_REGEX_JSON = Pattern.compile("token\":\"[^\"]+\"");
    private static final Pattern TOKEN_REGEX_URL_ENCODED = Pattern.compile("token=[^&]+");
    private static final int WRITE_BUFFER_SIZE = 1024;
    private final HttpClient.CallTemplate mCallTemplate;
    private final Map<String, String> mHeaders;
    private final String mMethod;
    private final ServiceCallback mServiceCallback;
    private final Tracker mTracker;
    private final String mUrl;

    /* access modifiers changed from: package-private */
    public interface Tracker {
        void onFinish(DefaultHttpClientCallTask defaultHttpClientCallTask);

        void onStart(DefaultHttpClientCallTask defaultHttpClientCallTask);
    }

    DefaultHttpClientCallTask(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback, Tracker tracker) {
        this.mUrl = str;
        this.mMethod = str2;
        this.mHeaders = map;
        this.mCallTemplate = callTemplate;
        this.mServiceCallback = serviceCallback;
        this.mTracker = tracker;
    }

    private void writePayload(OutputStream outputStream, byte[] bArr) throws IOException {
        for (int i = 0; i < bArr.length; i += 1024) {
            outputStream.write(bArr, i, Math.min(bArr.length - i, 1024));
            if (isCancelled()) {
                return;
            }
        }
    }

    private String readResponse(HttpURLConnection httpURLConnection) throws IOException {
        StringBuilder sb = new StringBuilder(Math.max(httpURLConnection.getContentLength(), 16));
        InputStream inputStream = getInputStream(httpURLConnection);
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[1024];
            do {
                int read = inputStreamReader.read(cArr);
                if (read <= 0) {
                    break;
                }
                sb.append(cArr, 0, read);
            } while (!isCancelled());
            return sb.toString();
        } finally {
            inputStream.close();
        }
    }

    private static InputStream getInputStream(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode < 200 || responseCode >= 400) {
            return httpURLConnection.getErrorStream();
        }
        return httpURLConnection.getInputStream();
    }

    private String doHttpCall() throws Exception {
        byte[] bArr;
        String str;
        String str2;
        URL url = new URL(this.mUrl);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        try {
            if (Build.VERSION.SDK_INT <= 21) {
                httpsURLConnection.setSSLSocketFactory(new TLS1_2SocketFactory());
            }
            httpsURLConnection.setConnectTimeout(60000);
            httpsURLConnection.setReadTimeout(READ_TIMEOUT);
            httpsURLConnection.setRequestMethod(this.mMethod);
            boolean z = false;
            if (!this.mMethod.equals(DefaultHttpClient.METHOD_POST) || this.mCallTemplate == null) {
                str = null;
                bArr = null;
            } else {
                str = this.mCallTemplate.buildRequestBody();
                bArr = str.getBytes("UTF-8");
                if (bArr.length >= MIN_GZIP_LENGTH) {
                    z = true;
                }
                if (!this.mHeaders.containsKey("Content-Type")) {
                    this.mHeaders.put("Content-Type", "application/json");
                }
            }
            if (z) {
                this.mHeaders.put(Headers.CONTENT_ENCODING, "gzip");
            }
            for (Map.Entry<String, String> entry : this.mHeaders.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (isCancelled()) {
                return null;
            }
            if (this.mCallTemplate != null) {
                this.mCallTemplate.onBeforeCalling(url, this.mHeaders);
            }
            if (bArr != null) {
                if (AppCenterLog.getLogLevel() <= 2) {
                    if (str.length() < 4096) {
                        str = TOKEN_REGEX_URL_ENCODED.matcher(str).replaceAll("token=***");
                        if ("application/json".equals(this.mHeaders.get("Content-Type"))) {
                            str = new JSONObject(str).toString(2);
                        }
                    }
                    AppCenterLog.verbose("AppCenter", str);
                }
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.close();
                    bArr = byteArrayOutputStream.toByteArray();
                }
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                try {
                    writePayload(outputStream, bArr);
                } finally {
                    outputStream.close();
                }
            }
            if (isCancelled()) {
                httpsURLConnection.disconnect();
                return null;
            }
            int responseCode = httpsURLConnection.getResponseCode();
            String readResponse = readResponse(httpsURLConnection);
            if (AppCenterLog.getLogLevel() <= 2) {
                String headerField = httpsURLConnection.getHeaderField("Content-Type");
                if (headerField == null || headerField.startsWith("text/") || headerField.startsWith("application/")) {
                    str2 = TOKEN_REGEX_JSON.matcher(readResponse).replaceAll("token\":\"***\"");
                } else {
                    str2 = "<binary>";
                }
                AppCenterLog.verbose("AppCenter", "HTTP response status=" + responseCode + " payload=" + str2);
            }
            if (responseCode < 200 || responseCode >= 300) {
                throw new HttpException(responseCode, readResponse);
            }
            httpsURLConnection.disconnect();
            return readResponse;
        } finally {
            httpsURLConnection.disconnect();
        }
    }

    /* access modifiers changed from: protected */
    public Object doInBackground(Void... voidArr) {
        TrafficStats.setThreadStatsTag(THREAD_STATS_TAG);
        try {
            return doHttpCall();
        } catch (Exception e) {
            return e;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* access modifiers changed from: protected */
    public void onPreExecute() {
        this.mTracker.onStart(this);
    }

    /* access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        this.mTracker.onFinish(this);
        if (obj instanceof Exception) {
            this.mServiceCallback.onCallFailed((Exception) obj);
        } else {
            this.mServiceCallback.onCallSucceeded(obj.toString());
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        if ((obj instanceof String) || (obj instanceof HttpException)) {
            onPostExecute(obj);
        } else {
            this.mTracker.onFinish(this);
        }
    }
}
