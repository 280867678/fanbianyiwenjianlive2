package com.squareup.okhttp.internal.p332b;

import com.squareup.okhttp.C11941m;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.squareup.okhttp.internal.b.b */
/* loaded from: classes5.dex */
abstract class AbstractC11870b extends HttpsURLConnection {

    /* renamed from: a */
    private final HttpURLConnection f40346a;

    /* renamed from: a */
    protected abstract C11941m mo32408a();

    @Override // javax.net.ssl.HttpsURLConnection
    public abstract HostnameVerifier getHostnameVerifier();

    @Override // javax.net.ssl.HttpsURLConnection
    public abstract SSLSocketFactory getSSLSocketFactory();

    @Override // javax.net.ssl.HttpsURLConnection
    public abstract void setHostnameVerifier(HostnameVerifier hostnameVerifier);

    @Override // javax.net.ssl.HttpsURLConnection
    public abstract void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory);

    public AbstractC11870b(HttpURLConnection httpURLConnection) {
        super(httpURLConnection.getURL());
        this.f40346a = httpURLConnection;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        C11941m a = mo32408a();
        if (a != null) {
            return a.m32087a();
        }
        return null;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        C11941m a = mo32408a();
        if (a == null) {
            return null;
        }
        List<Certificate> d = a.m32082d();
        if (!d.isEmpty()) {
            return (Certificate[]) d.toArray(new Certificate[d.size()]);
        }
        return null;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        C11941m a = mo32408a();
        if (a == null) {
            return null;
        }
        List<Certificate> b = a.m32084b();
        if (!b.isEmpty()) {
            return (Certificate[]) b.toArray(new Certificate[b.size()]);
        }
        return null;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        C11941m a = mo32408a();
        if (a != null) {
            return a.m32083c();
        }
        return null;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        C11941m a = mo32408a();
        if (a != null) {
            return a.m32081e();
        }
        return null;
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.connected = true;
        this.f40346a.connect();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f40346a.disconnect();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f40346a.getErrorStream();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f40346a.getRequestMethod();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f40346a.getResponseCode();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f40346a.getResponseMessage();
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f40346a.setRequestMethod(str);
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f40346a.usingProxy();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f40346a.getInstanceFollowRedirects();
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f40346a.setInstanceFollowRedirects(z);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f40346a.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f40346a.getContent();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f40346a.getContent(clsArr);
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f40346a.getContentEncoding();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f40346a.getContentLength();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f40346a.getContentType();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f40346a.getDate();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f40346a.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f40346a.getDoInput();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f40346a.getDoOutput();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f40346a.getExpiration();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return this.f40346a.getHeaderField(i);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f40346a.getHeaderFields();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f40346a.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f40346a.addRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f40346a.getHeaderField(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        return this.f40346a.getHeaderFieldDate(str, j);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        return this.f40346a.getHeaderFieldInt(str, i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return this.f40346a.getHeaderFieldKey(i);
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f40346a.getIfModifiedSince();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f40346a.getInputStream();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f40346a.getLastModified();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f40346a.getOutputStream();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f40346a.getPermission();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f40346a.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f40346a.getURL();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f40346a.getUseCaches();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f40346a.setAllowUserInteraction(z);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f40346a.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f40346a.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f40346a.setDoOutput(z);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f40346a.setIfModifiedSince(j);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f40346a.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f40346a.setUseCaches(z);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f40346a.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f40346a.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f40346a.setReadTimeout(i);
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f40346a.getReadTimeout();
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f40346a.toString();
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f40346a.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f40346a.setChunkedStreamingMode(i);
    }
}
