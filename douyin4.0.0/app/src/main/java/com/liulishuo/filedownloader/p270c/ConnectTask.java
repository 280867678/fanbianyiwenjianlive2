package com.liulishuo.filedownloader.p270c;

import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p268a.RedirectHandler;
import com.liulishuo.filedownloader.p270c.ConnectionProfile;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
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
    final int f27204a;

    /* renamed from: b */
    final String f27205b;

    /* renamed from: c */
    final FileDownloadHeader f27206c;

    /* renamed from: d */
    private ConnectionProfile f27207d;

    /* renamed from: e */
    private String f27208e;

    /* renamed from: f */
    private Map<String, List<String>> f27209f;

    /* renamed from: g */
    private List<String> f27210g;

    private ConnectTask(ConnectionProfile bVar, int i, String str, String str2, FileDownloadHeader fileDownloadHeader) {
        this.f27204a = i;
        this.f27205b = str;
        this.f27208e = str2;
        this.f27206c = fileDownloadHeader;
        this.f27207d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14070a(long j) {
        if (j == this.f27207d.f27218c) {
            FileDownloadLog.m13736d(this, "no data download, no need to update", new Object[0]);
            return;
        }
        this.f27207d = ConnectionProfile.C4791a.m14051a(this.f27207d.f27217b, j, this.f27207d.f27219d, this.f27207d.f27220e - (j - this.f27207d.f27218c));
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13738b(this, "after update profile:%s", this.f27207d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public FileDownloadConnection m14071a() throws IOException, IllegalAccessException {
        FileDownloadConnection a = CustomComponentHolder.m14049a().m14044a(this.f27205b);
        m14069a(a);
        m14066b(a);
        m14064c(a);
        this.f27209f = a.mo6419b();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "<---- %s request header %s", Integer.valueOf(this.f27204a), this.f27209f);
        }
        a.mo6416d();
        this.f27210g = new ArrayList();
        FileDownloadConnection a2 = RedirectHandler.m14142a(this.f27209f, a, this.f27210g);
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "----> %s response header %s", Integer.valueOf(this.f27204a), a2.mo6417c());
        }
        return a2;
    }

    /* renamed from: a */
    private void m14069a(FileDownloadConnection bVar) {
        HashMap<String, List<String>> a;
        FileDownloadHeader fileDownloadHeader = this.f27206c;
        if (!(fileDownloadHeader == null || (a = fileDownloadHeader.m13595a()) == null)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13735e(this, "%d add outside header: %s", Integer.valueOf(this.f27204a), a);
            }
            for (Map.Entry<String, List<String>> entry : a.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null) {
                    for (String str : value) {
                        bVar.mo6420a(key, str);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m14066b(FileDownloadConnection bVar) throws ProtocolException {
        if (!bVar.mo6421a(this.f27208e, this.f27207d.f27217b)) {
            if (!TextUtils.isEmpty(this.f27208e)) {
                bVar.mo6420a("If-Match", this.f27208e);
            }
            this.f27207d.m14055a(bVar);
        }
    }

    /* renamed from: c */
    private void m14064c(FileDownloadConnection bVar) {
        FileDownloadHeader fileDownloadHeader = this.f27206c;
        if (fileDownloadHeader == null || fileDownloadHeader.m13595a().get(HttpHeaders.HEAD_KEY_USER_AGENT) == null) {
            bVar.mo6420a(HttpHeaders.HEAD_KEY_USER_AGENT, FileDownloadUtils.m13684f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m14067b() {
        return this.f27207d.f27218c > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m14065c() {
        List<String> list = this.f27210g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.f27210g;
        return list2.get(list2.size() - 1);
    }

    /* renamed from: d */
    public Map<String, List<String>> m14063d() {
        return this.f27209f;
    }

    /* renamed from: e */
    public ConnectionProfile m14062e() {
        return this.f27207d;
    }

    /* renamed from: a */
    public void m14068a(ConnectionProfile bVar, String str) throws C4789b {
        if (bVar == null) {
            throw new IllegalArgumentException();
        }
        this.f27207d = bVar;
        this.f27208e = str;
        throw new C4789b();
    }

    /* compiled from: ConnectTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.a$b */
    /* loaded from: classes2.dex */
    class C4789b extends Throwable {
        C4789b() {
        }
    }

    /* compiled from: ConnectTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.a$a */
    /* loaded from: classes2.dex */
    static class C4788a {

        /* renamed from: a */
        private Integer f27211a;

        /* renamed from: b */
        private String f27212b;

        /* renamed from: c */
        private String f27213c;

        /* renamed from: d */
        private FileDownloadHeader f27214d;

        /* renamed from: e */
        private ConnectionProfile f27215e;

        /* renamed from: a */
        public C4788a m14060a(int i) {
            this.f27211a = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public C4788a m14057a(String str) {
            this.f27212b = str;
            return this;
        }

        /* renamed from: b */
        public C4788a m14056b(String str) {
            this.f27213c = str;
            return this;
        }

        /* renamed from: a */
        public C4788a m14058a(FileDownloadHeader fileDownloadHeader) {
            this.f27214d = fileDownloadHeader;
            return this;
        }

        /* renamed from: a */
        public C4788a m14059a(ConnectionProfile bVar) {
            this.f27215e = bVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public ConnectTask m14061a() {
            ConnectionProfile bVar;
            Integer num = this.f27211a;
            if (num != null && (bVar = this.f27215e) != null && this.f27212b != null) {
                return new ConnectTask(bVar, num.intValue(), this.f27212b, this.f27213c, this.f27214d);
            }
            throw new IllegalArgumentException();
        }
    }
}
