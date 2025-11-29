package com.liulishuo.filedownloader.p268a;

import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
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
    protected URLConnection f27137c;

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public boolean mo6421a(String str, long j) {
        return false;
    }

    public FileDownloadUrlConnection(String str, C4770a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public FileDownloadUrlConnection(URL url, C4770a aVar) throws IOException {
        if (aVar == null || aVar.f27138a == null) {
            this.f27137c = url.openConnection();
        } else {
            this.f27137c = url.openConnection(aVar.f27138a);
        }
        if (aVar != null) {
            if (aVar.f27139b != null) {
                this.f27137c.setReadTimeout(aVar.f27139b.intValue());
            }
            if (aVar.f27140c != null) {
                this.f27137c.setConnectTimeout(aVar.f27140c.intValue());
            }
        }
    }

    public FileDownloadUrlConnection(String str) throws IOException {
        this(str, (C4770a) null);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public void mo6420a(String str, String str2) {
        this.f27137c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public InputStream mo6423a() throws IOException {
        return this.f27137c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: b */
    public Map<String, List<String>> mo6419b() {
        return this.f27137c.getRequestProperties();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: c */
    public Map<String, List<String>> mo6417c() {
        return this.f27137c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public String mo6422a(String str) {
        return this.f27137c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: b */
    public boolean mo6418b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f27137c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: d */
    public void mo6416d() throws IOException {
        this.f27137c.connect();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: e */
    public int mo6415e() throws IOException {
        URLConnection uRLConnection = this.f27137c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: f */
    public void mo6414f() {
        try {
            this.f27137c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    /* compiled from: FileDownloadUrlConnection.java */
    /* renamed from: com.liulishuo.filedownloader.a.c$b */
    /* loaded from: classes2.dex */
    public static class C4771b implements FileDownloadHelper.AbstractC4816b {

        /* renamed from: a */
        private final C4770a f27141a;

        public C4771b() {
            this(null);
        }

        public C4771b(C4770a aVar) {
            this.f27141a = aVar;
        }

        /* renamed from: a */
        FileDownloadConnection m14144a(URL url) throws IOException {
            return new FileDownloadUrlConnection(url, this.f27141a);
        }

        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4816b
        /* renamed from: a */
        public FileDownloadConnection mo6406a(String str) throws IOException {
            return new FileDownloadUrlConnection(str, this.f27141a);
        }
    }

    /* compiled from: FileDownloadUrlConnection.java */
    /* renamed from: com.liulishuo.filedownloader.a.c$a */
    /* loaded from: classes2.dex */
    public static class C4770a {

        /* renamed from: a */
        private Proxy f27138a;

        /* renamed from: b */
        private Integer f27139b;

        /* renamed from: c */
        private Integer f27140c;

        /* renamed from: a */
        public C4770a m14148a(Proxy proxy) {
            this.f27138a = proxy;
            return this;
        }

        /* renamed from: a */
        public C4770a m14150a(int i) {
            this.f27139b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C4770a m14147b(int i) {
            this.f27140c = Integer.valueOf(i);
            return this;
        }
    }
}
