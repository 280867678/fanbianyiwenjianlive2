package com.liulishuo.filedownloader.j0;

import android.text.TextUtils;
import com.liulishuo.filedownloader.h0.d;
import com.liulishuo.filedownloader.j0.b;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ConnectTask.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final int f7888a;

    /* renamed from: b  reason: collision with root package name */
    final String f7889b;

    /* renamed from: c  reason: collision with root package name */
    final FileDownloadHeader f7890c;

    /* renamed from: d  reason: collision with root package name */
    private com.liulishuo.filedownloader.j0.b f7891d;
    private String e;
    private Map<String, List<String>> f;
    private List<String> g;

    /* compiled from: ConnectTask.java */
    /* loaded from: classes2.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private Integer f7892a;

        /* renamed from: b  reason: collision with root package name */
        private String f7893b;

        /* renamed from: c  reason: collision with root package name */
        private String f7894c;

        /* renamed from: d  reason: collision with root package name */
        private FileDownloadHeader f7895d;
        private com.liulishuo.filedownloader.j0.b e;

        public b a(int i) {
            this.f7892a = Integer.valueOf(i);
            return this;
        }

        public b b(String str) {
            this.f7893b = str;
            return this;
        }

        public b a(String str) {
            this.f7894c = str;
            return this;
        }

        public b a(FileDownloadHeader fileDownloadHeader) {
            this.f7895d = fileDownloadHeader;
            return this;
        }

        public b a(com.liulishuo.filedownloader.j0.b bVar) {
            this.e = bVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a() {
            com.liulishuo.filedownloader.j0.b bVar;
            Integer num = this.f7892a;
            if (num != null && (bVar = this.e) != null && this.f7893b != null) {
                return new a(bVar, num.intValue(), this.f7893b, this.f7894c, this.f7895d);
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: ConnectTask.java */
    /* loaded from: classes2.dex */
    class c extends Throwable {
        c() {
        }
    }

    private void b(com.liulishuo.filedownloader.h0.b bVar) {
        HashMap<String, List<String>> a2;
        FileDownloadHeader fileDownloadHeader = this.f7890c;
        if (!(fileDownloadHeader == null || (a2 = fileDownloadHeader.a()) == null)) {
            if (e.f7971a) {
                e.d(this, "%d add outside header: %s", Integer.valueOf(this.f7888a), a2);
            }
            for (Map.Entry<String, List<String>> entry : a2.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null) {
                    for (String str : value) {
                        bVar.a(key, str);
                    }
                }
            }
        }
    }

    private void c(com.liulishuo.filedownloader.h0.b bVar) {
        FileDownloadHeader fileDownloadHeader = this.f7890c;
        if (fileDownloadHeader == null || fileDownloadHeader.a().get(HttpHeaders.HEAD_KEY_USER_AGENT) == null) {
            bVar.a(HttpHeaders.HEAD_KEY_USER_AGENT, h.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        com.liulishuo.filedownloader.j0.b bVar = this.f7891d;
        long j2 = bVar.f7897b;
        if (j == j2) {
            e.e(this, "no data download, no need to update", new Object[0]);
            return;
        }
        this.f7891d = b.C0263b.a(bVar.f7896a, j, bVar.f7898c, bVar.f7899d - (j - j2));
        if (e.f7971a) {
            e.c(this, "after update profile:%s", this.f7891d);
        }
    }

    public Map<String, List<String>> d() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f7891d.f7897b > 0;
    }

    private a(com.liulishuo.filedownloader.j0.b bVar, int i, String str, String str2, FileDownloadHeader fileDownloadHeader) {
        this.f7888a = i;
        this.f7889b = str;
        this.e = str2;
        this.f7890c = fileDownloadHeader;
        this.f7891d = bVar;
    }

    public com.liulishuo.filedownloader.j0.b c() {
        return this.f7891d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.liulishuo.filedownloader.h0.b a() throws IOException, IllegalAccessException {
        com.liulishuo.filedownloader.h0.b a2 = com.liulishuo.filedownloader.j0.c.i().a(this.f7889b);
        b(a2);
        a(a2);
        c(a2);
        this.f = a2.f();
        if (e.f7971a) {
            e.a(this, "<---- %s request header %s", Integer.valueOf(this.f7888a), this.f);
        }
        a2.b();
        this.g = new ArrayList();
        com.liulishuo.filedownloader.h0.b a3 = d.a(this.f, a2, this.g);
        if (e.f7971a) {
            e.a(this, "----> %s response header %s", Integer.valueOf(this.f7888a), a3.c());
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        List<String> list = this.g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.g;
        return list2.get(list2.size() - 1);
    }

    private void a(com.liulishuo.filedownloader.h0.b bVar) throws ProtocolException {
        if (!bVar.a(this.e, this.f7891d.f7896a)) {
            if (!TextUtils.isEmpty(this.e)) {
                bVar.a("If-Match", this.e);
            }
            this.f7891d.a(bVar);
        }
    }

    public void a(com.liulishuo.filedownloader.j0.b bVar, String str) throws c {
        if (bVar == null) {
            throw new IllegalArgumentException();
        }
        this.f7891d = bVar;
        this.e = str;
        throw new c();
    }
}
