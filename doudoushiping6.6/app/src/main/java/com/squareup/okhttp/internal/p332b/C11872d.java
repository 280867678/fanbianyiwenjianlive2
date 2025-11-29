package com.squareup.okhttp.internal.p332b;

import com.squareup.okhttp.C11941m;
import com.squareup.okhttp.C11948q;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.squareup.okhttp.internal.b.d */
/* loaded from: classes5.dex */
public final class C11872d extends AbstractC11870b {

    /* renamed from: a */
    private final C11871c f40356a;

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void addRequestProperty(String str, String str2) {
        super.addRequestProperty(str, str2);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void connect() throws IOException {
        super.connect();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ void disconnect() {
        super.disconnect();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ boolean getAllowUserInteraction() {
        return super.getAllowUserInteraction();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public /* bridge */ /* synthetic */ String getCipherSuite() {
        return super.getCipherSuite();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ int getConnectTimeout() {
        return super.getConnectTimeout();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ Object getContent() throws IOException {
        return super.getContent();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ Object getContent(Class[] clsArr) throws IOException {
        return super.getContent(clsArr);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getContentEncoding() {
        return super.getContentEncoding();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ int getContentLength() {
        return super.getContentLength();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getContentType() {
        return super.getContentType();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ long getDate() {
        return super.getDate();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ boolean getDefaultUseCaches() {
        return super.getDefaultUseCaches();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ boolean getDoInput() {
        return super.getDoInput();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ boolean getDoOutput() {
        return super.getDoOutput();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ InputStream getErrorStream() {
        return super.getErrorStream();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ long getExpiration() {
        return super.getExpiration();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getHeaderField(int i) {
        return super.getHeaderField(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getHeaderField(String str) {
        return super.getHeaderField(str);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection, java.net.URLConnection
    public /* bridge */ /* synthetic */ long getHeaderFieldDate(String str, long j) {
        return super.getHeaderFieldDate(str, j);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ int getHeaderFieldInt(String str, int i) {
        return super.getHeaderFieldInt(str, i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getHeaderFieldKey(int i) {
        return super.getHeaderFieldKey(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ Map getHeaderFields() {
        return super.getHeaderFields();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ long getIfModifiedSince() {
        return super.getIfModifiedSince();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ InputStream getInputStream() throws IOException {
        return super.getInputStream();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ boolean getInstanceFollowRedirects() {
        return super.getInstanceFollowRedirects();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ long getLastModified() {
        return super.getLastModified();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public /* bridge */ /* synthetic */ Certificate[] getLocalCertificates() {
        return super.getLocalCertificates();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public /* bridge */ /* synthetic */ Principal getLocalPrincipal() {
        return super.getLocalPrincipal();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ OutputStream getOutputStream() throws IOException {
        return super.getOutputStream();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public /* bridge */ /* synthetic */ Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return super.getPeerPrincipal();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection, java.net.URLConnection
    public /* bridge */ /* synthetic */ Permission getPermission() throws IOException {
        return super.getPermission();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ int getReadTimeout() {
        return super.getReadTimeout();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ String getRequestMethod() {
        return super.getRequestMethod();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ Map getRequestProperties() {
        return super.getRequestProperties();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ String getRequestProperty(String str) {
        return super.getRequestProperty(str);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ int getResponseCode() throws IOException {
        return super.getResponseCode();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ String getResponseMessage() throws IOException {
        return super.getResponseMessage();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public /* bridge */ /* synthetic */ Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        return super.getServerCertificates();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ URL getURL() {
        return super.getURL();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ boolean getUseCaches() {
        return super.getUseCaches();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setAllowUserInteraction(boolean z) {
        super.setAllowUserInteraction(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ void setChunkedStreamingMode(int i) {
        super.setChunkedStreamingMode(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setConnectTimeout(int i) {
        super.setConnectTimeout(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setDefaultUseCaches(boolean z) {
        super.setDefaultUseCaches(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setDoInput(boolean z) {
        super.setDoInput(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setDoOutput(boolean z) {
        super.setDoOutput(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ void setFixedLengthStreamingMode(int i) {
        super.setFixedLengthStreamingMode(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setIfModifiedSince(long j) {
        super.setIfModifiedSince(j);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ void setInstanceFollowRedirects(boolean z) {
        super.setInstanceFollowRedirects(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setReadTimeout(int i) {
        super.setReadTimeout(i);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ void setRequestMethod(String str) throws ProtocolException {
        super.setRequestMethod(str);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setRequestProperty(String str, String str2) {
        super.setRequestProperty(str, str2);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ void setUseCaches(boolean z) {
        super.setUseCaches(z);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.URLConnection
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, java.net.HttpURLConnection
    public /* bridge */ /* synthetic */ boolean usingProxy() {
        return super.usingProxy();
    }

    public C11872d(URL url, C11948q qVar) {
        this(new C11871c(url, qVar));
    }

    public C11872d(C11871c cVar) {
        super(cVar);
        this.f40356a = cVar;
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b
    /* renamed from: a */
    protected C11941m mo32408a() {
        if (this.f40356a.f40349c != null) {
            return this.f40356a.f40349c.m32571f() ? this.f40356a.f40349c.m32569h().m31930f() : this.f40356a.f40350d;
        }
        throw new IllegalStateException("Connection has not yet been established");
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f40356a.f40347a.m32036a(hostnameVerifier);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.f40356a.f40347a.m32022k();
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f40356a.f40347a.m32035a(sSLSocketFactory);
    }

    @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.f40356a.f40347a.m32023j();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f40356a.getContentLengthLong();
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        this.f40356a.setFixedLengthStreamingMode(j);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j) {
        return this.f40356a.getHeaderFieldLong(str, j);
    }
}
