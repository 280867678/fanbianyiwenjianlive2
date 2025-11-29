package com.kwai.filedownloader.download;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class ConnectTask {

    /* renamed from: a */
    final int f3856a;

    /* renamed from: b */
    final String f3857b;
    final com.kwai.filedownloader.c.b c;
    private com.kwai.filedownloader.download.a d;
    private String e;
    private Map<String, List<String>> f;
    private List<String> g;

    /* loaded from: classes6.dex */
    class Reconnect extends Throwable {
        private static final long serialVersionUID = 2940866805654257562L;

        Reconnect() {
            ConnectTask.this = r1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private Integer f3858a;

        /* renamed from: b */
        private String f3859b;
        private String c;
        private com.kwai.filedownloader.c.b d;
        private com.kwai.filedownloader.download.a e;

        public final a a(int i) {
            this.f3858a = Integer.valueOf(i);
            return this;
        }

        public final a a(com.kwai.filedownloader.c.b bVar) {
            this.d = bVar;
            return this;
        }

        public final a a(com.kwai.filedownloader.download.a aVar) {
            this.e = aVar;
            return this;
        }

        public final a a(String str) {
            this.f3859b = str;
            return this;
        }

        public final ConnectTask a() {
            com.kwai.filedownloader.download.a aVar;
            Integer num = this.f3858a;
            if (num == null || (aVar = this.e) == null || this.f3859b == null) {
                throw new IllegalArgumentException();
            }
            return new ConnectTask(aVar, num.intValue(), this.f3859b, this.c, this.d, (byte) 0);
        }

        public final a b(String str) {
            this.c = str;
            return this;
        }
    }

    private ConnectTask(com.kwai.filedownloader.download.a aVar, int i, String str, String str2, com.kwai.filedownloader.c.b bVar) {
        this.f3856a = i;
        this.f3857b = str;
        this.e = str2;
        this.c = bVar;
        this.d = aVar;
    }

    /* synthetic */ ConnectTask(com.kwai.filedownloader.download.a aVar, int i, String str, String str2, com.kwai.filedownloader.c.b bVar, byte b2) {
        this(aVar, i, str, str2, bVar);
    }

    private void a(com.kwai.filedownloader.kwai.b bVar) {
        HashMap<String, List<String>> a2;
        com.kwai.filedownloader.c.b bVar2 = this.c;
        if (bVar2 == null || (a2 = bVar2.a()) == null) {
            return;
        }
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.e(this, "%d add outside header: %s", Integer.valueOf(this.f3856a), a2);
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

    private void b(com.kwai.filedownloader.kwai.b bVar) {
        if (!TextUtils.isEmpty(this.e)) {
            bVar.a("If-Match", this.e);
        }
        bVar.a("Range", this.d.c == 0 ? com.kwai.filedownloader.e.f.a("bytes=%d-", Long.valueOf(this.d.f3865b)) : com.kwai.filedownloader.e.f.a("bytes=%d-%d", Long.valueOf(this.d.f3865b), Long.valueOf(this.d.c)));
    }

    private void c(com.kwai.filedownloader.kwai.b bVar) {
        com.kwai.filedownloader.c.b bVar2 = this.c;
        if (bVar2 == null || bVar2.a().get("User-Agent") == null) {
            bVar.a("User-Agent", com.kwai.filedownloader.e.f.b());
        }
    }

    public final com.kwai.filedownloader.kwai.b a() {
        com.kwai.filedownloader.kwai.b a2 = b.a().a(this.f3857b);
        a(a2);
        b(a2);
        c(a2);
        this.f = a2.b();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "%s request header %s", Integer.valueOf(this.f3856a), this.f);
        }
        a2.d();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        return com.kwai.filedownloader.kwai.d.a(this.f, a2, arrayList);
    }

    public final boolean b() {
        return this.d.f3865b > 0;
    }

    public final String c() {
        List<String> list = this.g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.g;
        return list2.get(list2.size() - 1);
    }

    public final Map<String, List<String>> d() {
        return this.f;
    }

    public final com.kwai.filedownloader.download.a e() {
        return this.d;
    }
}
