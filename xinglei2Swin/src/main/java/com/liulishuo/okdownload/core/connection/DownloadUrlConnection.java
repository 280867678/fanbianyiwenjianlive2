package com.liulishuo.okdownload.core.connection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.IRedirectHandler;
import com.liulishuo.okdownload.RedirectUtil;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.connection.DownloadConnection.Connected;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class DownloadUrlConnection implements DownloadConnection, Connected {
    private static final String TAG = "DownloadUrlConnection";
    private DownloadUrlConnection$Configuration configuration;
    protected URLConnection connection;
    private IRedirectHandler redirectHandler;
    private URL url;

    public static class Factory implements com.liulishuo.okdownload.core.connection.DownloadConnection.Factory {
        private final DownloadUrlConnection$Configuration configuration;

        public Factory() {
            this(null);
        }

        public Factory(DownloadUrlConnection$Configuration downloadUrlConnection$Configuration) {
            this.configuration = downloadUrlConnection$Configuration;
        }

        DownloadConnection create(URL url) throws IOException {
            return new DownloadUrlConnection(url, this.configuration);
        }

        public DownloadConnection create(String str) throws IOException {
            return new DownloadUrlConnection(str, this.configuration);
        }
    }

    static final class RedirectHandler implements IRedirectHandler {
        String redirectLocation;

        RedirectHandler() {
        }

        public void handleRedirect(DownloadConnection downloadConnection, Connected connected, Map<String, List<String>> map) throws IOException {
            int responseCode = connected.getResponseCode();
            DownloadUrlConnection downloadUrlConnection = (DownloadUrlConnection) downloadConnection;
            int i = 0;
            while (RedirectUtil.isRedirect(responseCode)) {
                downloadUrlConnection.release();
                i++;
                if (i <= 10) {
                    this.redirectLocation = RedirectUtil.getRedirectedUrl(connected, responseCode);
                    downloadUrlConnection.url = new URL(this.redirectLocation);
                    downloadUrlConnection.configUrlConnection();
                    Util.addRequestHeaderFields(map, downloadUrlConnection);
                    downloadUrlConnection.connection.connect();
                    responseCode = downloadUrlConnection.getResponseCode();
                } else {
                    connected = new StringBuilder();
                    connected.append("Too many redirect requests: ");
                    connected.append(i);
                    throw new ProtocolException(connected.toString());
                }
            }
        }

        @Nullable
        public String getRedirectLocation() {
            return this.redirectLocation;
        }
    }

    DownloadUrlConnection(URLConnection uRLConnection) {
        this(uRLConnection, new RedirectHandler());
    }

    DownloadUrlConnection(URLConnection uRLConnection, IRedirectHandler iRedirectHandler) {
        this.connection = uRLConnection;
        this.url = uRLConnection.getURL();
        this.redirectHandler = iRedirectHandler;
    }

    public DownloadUrlConnection(String str, DownloadUrlConnection$Configuration downloadUrlConnection$Configuration) throws IOException {
        this(new URL(str), downloadUrlConnection$Configuration);
    }

    public DownloadUrlConnection(URL url, DownloadUrlConnection$Configuration downloadUrlConnection$Configuration) throws IOException {
        this(url, downloadUrlConnection$Configuration, new RedirectHandler());
    }

    public DownloadUrlConnection(URL url, DownloadUrlConnection$Configuration downloadUrlConnection$Configuration, IRedirectHandler iRedirectHandler) throws IOException {
        this.configuration = downloadUrlConnection$Configuration;
        this.url = url;
        this.redirectHandler = iRedirectHandler;
        configUrlConnection();
    }

    public DownloadUrlConnection(String str) throws IOException {
        this(str, null);
    }

    void configUrlConnection() throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("config connection for ");
        stringBuilder.append(this.url);
        Util.d(TAG, stringBuilder.toString());
        DownloadUrlConnection$Configuration downloadUrlConnection$Configuration = this.configuration;
        if (downloadUrlConnection$Configuration == null || DownloadUrlConnection$Configuration.access$000(downloadUrlConnection$Configuration) == null) {
            this.connection = this.url.openConnection();
        } else {
            this.connection = this.url.openConnection(DownloadUrlConnection$Configuration.access$000(this.configuration));
        }
        downloadUrlConnection$Configuration = this.configuration;
        if (downloadUrlConnection$Configuration != null) {
            if (DownloadUrlConnection$Configuration.access$100(downloadUrlConnection$Configuration) != null) {
                this.connection.setReadTimeout(DownloadUrlConnection$Configuration.access$100(this.configuration).intValue());
            }
            if (DownloadUrlConnection$Configuration.access$200(this.configuration) != null) {
                this.connection.setConnectTimeout(DownloadUrlConnection$Configuration.access$200(this.configuration).intValue());
            }
        }
    }

    public void addHeader(String str, String str2) {
        this.connection.addRequestProperty(str, str2);
    }

    public Connected execute() throws IOException {
        Map requestProperties = getRequestProperties();
        this.connection.connect();
        this.redirectHandler.handleRedirect(this, this, requestProperties);
        return this;
    }

    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.connection;
        return uRLConnection instanceof HttpURLConnection ? ((HttpURLConnection) uRLConnection).getResponseCode() : 0;
    }

    public InputStream getInputStream() throws IOException {
        return this.connection.getInputStream();
    }

    public boolean setRequestMethod(@NonNull String str) throws ProtocolException {
        URLConnection uRLConnection = this.connection;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return null;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    public Map<String, List<String>> getResponseHeaderFields() {
        return this.connection.getHeaderFields();
    }

    public String getResponseHeaderField(String str) {
        return this.connection.getHeaderField(str);
    }

    public String getRedirectLocation() {
        return this.redirectHandler.getRedirectLocation();
    }

    public void release() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.connection;	 Catch:{ IOException -> 0x000b }
        r0 = r0.getInputStream();	 Catch:{ IOException -> 0x000b }
        if (r0 == 0) goto L_0x000b;	 Catch:{ IOException -> 0x000b }
    L_0x0008:
        r0.close();	 Catch:{ IOException -> 0x000b }
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.connection.DownloadUrlConnection.release():void");
    }

    public Map<String, List<String>> getRequestProperties() {
        return this.connection.getRequestProperties();
    }

    public String getRequestProperty(String str) {
        return this.connection.getRequestProperty(str);
    }
}
