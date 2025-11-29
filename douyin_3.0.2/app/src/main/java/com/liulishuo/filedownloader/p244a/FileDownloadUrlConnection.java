package com.liulishuo.filedownloader.p244a;

import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.a.c */
/* loaded from: classes2.dex */
public class FileDownloadUrlConnection implements FileDownloadConnection {

    /* renamed from: c */
    protected URLConnection f24953c;

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public boolean mo6384a(String str, long j) {
        return false;
    }

    public FileDownloadUrlConnection(String str, C4381a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public FileDownloadUrlConnection(URL url, C4381a aVar) throws IOException {
        if (aVar == null || aVar.f24954a == null) {
            this.f24953c = url.openConnection();
        } else {
            this.f24953c = url.openConnection(aVar.f24954a);
        }
        if (aVar != null) {
            if (aVar.f24955b != null) {
                this.f24953c.setReadTimeout(aVar.f24955b.intValue());
            }
            if (aVar.f24956c != null) {
                this.f24953c.setConnectTimeout(aVar.f24956c.intValue());
            }
        }
    }

    public FileDownloadUrlConnection(String str) throws IOException {
        this(str, (C4381a) null);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public void mo6383a(String str, String str2) {
        this.f24953c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public InputStream mo6386a() throws IOException {
        return this.f24953c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: b */
    public Map<String, List<String>> mo6382b() {
        return this.f24953c.getRequestProperties();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: c */
    public Map<String, List<String>> mo6380c() {
        return this.f24953c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public String mo6385a(String str) {
        return this.f24953c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: b */
    public boolean mo6381b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f24953c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: d */
    public void mo6379d() throws IOException {
        this.f24953c.connect();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: e */
    public int mo6378e() throws IOException {
        URLConnection uRLConnection = this.f24953c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: f */
    public void mo6377f() {
        try {
            this.f24953c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    /* compiled from: FileDownloadUrlConnection.java */
    /* renamed from: com.liulishuo.filedownloader.a.c$b */
    /* loaded from: classes2.dex */
    public static class C4382b implements FileDownloadHelper.AbstractC4427b {

        /* renamed from: a */
        private final C4381a f24957a;

        public C4382b() {
            this(null);
        }

        public C4382b(C4381a aVar) {
            this.f24957a = aVar;
        }

        /* renamed from: a */
        FileDownloadConnection m11742a(URL url) throws IOException {
            return new FileDownloadUrlConnection(url, this.f24957a);
        }

        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4427b
        /* renamed from: a */
        public FileDownloadConnection mo6369a(String str) throws IOException {
            return new FileDownloadUrlConnection(str, this.f24957a);
        }
    }

    /* compiled from: FileDownloadUrlConnection.java */
    /* renamed from: com.liulishuo.filedownloader.a.c$a */
    /* loaded from: classes2.dex */
    public static class C4381a {

        /* renamed from: a */
        private Proxy f24954a;

        /* renamed from: b */
        private Integer f24955b;

        /* renamed from: c */
        private Integer f24956c;

        /* renamed from: a */
        public C4381a m11746a(Proxy proxy) {
            this.f24954a = proxy;
            return this;
        }

        /* renamed from: a */
        public C4381a m11748a(int i) {
            this.f24955b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C4381a m11745b(int i) {
            this.f24956c = Integer.valueOf(i);
            return this;
        }
    }
}
