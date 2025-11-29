package com.liulishuo.filedownloader.p246c;

import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p244a.RedirectHandler;
import com.liulishuo.filedownloader.p246c.ConnectionProfile;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.c.a */
/* loaded from: classes2.dex */
public class ConnectTask {

    /* renamed from: a */
    final int f25020a;

    /* renamed from: b */
    final String f25021b;

    /* renamed from: c */
    final FileDownloadHeader f25022c;

    /* renamed from: d */
    private ConnectionProfile f25023d;

    /* renamed from: e */
    private String f25024e;

    /* renamed from: f */
    private Map<String, List<String>> f25025f;

    /* renamed from: g */
    private List<String> f25026g;

    private ConnectTask(ConnectionProfile bVar, int i, String str, String str2, FileDownloadHeader fileDownloadHeader) {
        this.f25020a = i;
        this.f25021b = str;
        this.f25024e = str2;
        this.f25022c = fileDownloadHeader;
        this.f25023d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11668a(long j) {
        if (j == this.f25023d.f25034c) {
            FileDownloadLog.m11334d(this, "no data download, no need to update", new Object[0]);
            return;
        }
        this.f25023d = ConnectionProfile.C4402a.m11649a(this.f25023d.f25033b, j, this.f25023d.f25035d, this.f25023d.f25036e - (j - this.f25023d.f25034c));
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11336b(this, "after update profile:%s", this.f25023d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public FileDownloadConnection m11669a() throws IOException, IllegalAccessException {
        FileDownloadConnection a = CustomComponentHolder.m11647a().m11642a(this.f25021b);
        m11667a(a);
        m11664b(a);
        m11662c(a);
        this.f25025f = a.mo6382b();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "<---- %s request header %s", Integer.valueOf(this.f25020a), this.f25025f);
        }
        a.mo6379d();
        this.f25026g = new ArrayList();
        FileDownloadConnection a2 = RedirectHandler.m11740a(this.f25025f, a, this.f25026g);
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "----> %s response header %s", Integer.valueOf(this.f25020a), a2.mo6380c());
        }
        return a2;
    }

    /* renamed from: a */
    private void m11667a(FileDownloadConnection bVar) {
        HashMap<String, List<String>> a;
        FileDownloadHeader fileDownloadHeader = this.f25022c;
        if (!(fileDownloadHeader == null || (a = fileDownloadHeader.m11193a()) == null)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11333e(this, "%d add outside header: %s", Integer.valueOf(this.f25020a), a);
            }
            for (Map.Entry<String, List<String>> entry : a.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null) {
                    for (String str : value) {
                        bVar.mo6383a(key, str);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m11664b(FileDownloadConnection bVar) throws ProtocolException {
        if (!bVar.mo6384a(this.f25024e, this.f25023d.f25033b)) {
            if (!TextUtils.isEmpty(this.f25024e)) {
                bVar.mo6383a("If-Match", this.f25024e);
            }
            this.f25023d.m11653a(bVar);
        }
    }

    /* renamed from: c */
    private void m11662c(FileDownloadConnection bVar) {
        FileDownloadHeader fileDownloadHeader = this.f25022c;
        if (fileDownloadHeader == null || fileDownloadHeader.m11193a().get(HttpHeaders.HEAD_KEY_USER_AGENT) == null) {
            bVar.mo6383a(HttpHeaders.HEAD_KEY_USER_AGENT, FileDownloadUtils.m11282f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m11665b() {
        return this.f25023d.f25034c > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m11663c() {
        List<String> list = this.f25026g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.f25026g;
        return list2.get(list2.size() - 1);
    }

    /* renamed from: d */
    public Map<String, List<String>> m11661d() {
        return this.f25025f;
    }

    /* renamed from: e */
    public ConnectionProfile m11660e() {
        return this.f25023d;
    }

    /* renamed from: a */
    public void m11666a(ConnectionProfile bVar, String str) throws C4400b {
        if (bVar == null) {
            throw new IllegalArgumentException();
        }
        this.f25023d = bVar;
        this.f25024e = str;
        throw new C4400b();
    }

    /* compiled from: ConnectTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.a$b */
    /* loaded from: classes2.dex */
    class C4400b extends Throwable {
        C4400b() {
        }
    }

    /* compiled from: ConnectTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.a$a */
    /* loaded from: classes2.dex */
    static class C4399a {

        /* renamed from: a */
        private Integer f25027a;

        /* renamed from: b */
        private String f25028b;

        /* renamed from: c */
        private String f25029c;

        /* renamed from: d */
        private FileDownloadHeader f25030d;

        /* renamed from: e */
        private ConnectionProfile f25031e;

        /* renamed from: a */
        public C4399a m11658a(int i) {
            this.f25027a = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public C4399a m11655a(String str) {
            this.f25028b = str;
            return this;
        }

        /* renamed from: b */
        public C4399a m11654b(String str) {
            this.f25029c = str;
            return this;
        }

        /* renamed from: a */
        public C4399a m11656a(FileDownloadHeader fileDownloadHeader) {
            this.f25030d = fileDownloadHeader;
            return this;
        }

        /* renamed from: a */
        public C4399a m11657a(ConnectionProfile bVar) {
            this.f25031e = bVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public ConnectTask m11659a() {
            ConnectionProfile bVar;
            Integer num = this.f25027a;
            if (num != null && (bVar = this.f25031e) != null && this.f25028b != null) {
                return new ConnectTask(bVar, num.intValue(), this.f25028b, this.f25029c, this.f25030d);
            }
            throw new IllegalArgumentException();
        }
    }
}
