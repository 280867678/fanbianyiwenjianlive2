package d.c.b.a.e;

import d.c.b.a.f.g;
import d.c.b.a.g.a;
import d.c.b.a.g.b;
import d.c.b.a.g.c;
import d.c.b.a.g.e;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: BasicNetwork.java */
/* loaded from: classes.dex */
public class d implements c {

    /* renamed from: c  reason: collision with root package name */
    protected static final boolean f7392c = r.f7469a;

    /* renamed from: a  reason: collision with root package name */
    protected final a f7393a;

    /* renamed from: b  reason: collision with root package name */
    protected final e f7394b;

    public d(a aVar) {
        this(aVar, new e(com.heytap.mcssdk.n.d.MESSAGE_BASE));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
        throw new java.io.IOException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0116, code lost:
        throw new d.c.b.a.f.g(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f A[SYNTHETIC] */
    @Override // d.c.b.a.g.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d.c.b.a.e.m a(d.c.b.a.e.c<?> r28) throws d.c.b.a.f.a {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.b.a.e.d.a(d.c.b.a.e.c):d.c.b.a.e.m");
    }

    public d(a aVar, e eVar) {
        this.f7393a = aVar;
        this.f7394b = eVar;
    }

    private void a(long j2, c<?> cVar, byte[] bArr, int i2) {
        if (f7392c || j2 > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = cVar;
            objArr[1] = Long.valueOf(j2);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(i2);
            objArr[4] = Integer.valueOf(cVar.getRetryPolicy().b());
            r.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    private static void a(String str, c<?> cVar, d.c.b.a.f.a aVar) throws d.c.b.a.f.a {
        e retryPolicy = cVar.getRetryPolicy();
        int timeoutMs = cVar.getTimeoutMs();
        try {
            retryPolicy.a(aVar);
            cVar.addMarker(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(timeoutMs)));
        } catch (d.c.b.a.f.a e2) {
            cVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(timeoutMs)));
            throw e2;
        }
    }

    private Map<String, String> a(b.a aVar) {
        if (aVar == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        String str = aVar.f7482c;
        if (str != null) {
            hashMap.put("If-None-Match", str);
        }
        long j2 = aVar.f7484e;
        if (j2 > 0) {
            hashMap.put("If-Modified-Since", d.c.b.a.d.b.a(j2));
        }
        return hashMap;
    }

    protected byte[] a(c<?> cVar, b bVar) throws IOException, g {
        if (cVar instanceof d.c.b.a.b.c) {
            return ((d.c.b.a.b.c) cVar).a(bVar);
        }
        InputStream a2 = bVar.a();
        return a2 != null ? a(a2, bVar.b()) : new byte[0];
    }

    private byte[] a(InputStream inputStream, int i2) throws IOException, g {
        f fVar = new f(this.f7394b, i2);
        try {
            if (inputStream != null) {
                byte[] a2 = this.f7394b.a(1024);
                while (true) {
                    int read = inputStream.read(a2);
                    if (read == -1) {
                        break;
                    }
                    fVar.write(a2, 0, read);
                }
                byte[] byteArray = fVar.toByteArray();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        r.a("Error occurred when closing InputStream", new Object[0]);
                    }
                }
                this.f7394b.a(a2);
                fVar.close();
                return byteArray;
            }
            throw new g();
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    r.a("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.f7394b.a((byte[]) null);
            fVar.close();
            throw th;
        }
    }

    private static List<a> a(List<a> list, b.a aVar) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (list != null && !list.isEmpty()) {
            for (a aVar2 : list) {
                treeSet.add(aVar2.a());
                arrayList.add(aVar2);
            }
        }
        if (aVar != null) {
            List<a> list2 = aVar.f7488i;
            if (list2 != null) {
                if (!list2.isEmpty()) {
                    for (a aVar3 : aVar.f7488i) {
                        if (!treeSet.contains(aVar3.a())) {
                            arrayList.add(aVar3);
                        }
                    }
                }
            } else if (!aVar.f7487h.isEmpty()) {
                for (Map.Entry<String, String> entry : aVar.f7487h.entrySet()) {
                    if (!treeSet.contains(entry.getKey())) {
                        arrayList.add(new a(entry.getKey(), entry.getValue()));
                    }
                }
            }
        }
        return arrayList;
    }
}
