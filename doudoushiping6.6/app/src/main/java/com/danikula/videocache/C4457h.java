package com.danikula.videocache;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.danikula.videocache.p149b.C4402b;
import com.danikula.videocache.p149b.C4403c;
import com.danikula.videocache.p150c.C4426b;
import com.danikula.videocache.p150c.C4428d;
import com.danikula.videocache.p150c.p151a.C4415h;
import com.danikula.videocache.p153e.C4443a;
import com.danikula.videocache.p155g.C4454d;
import com.google.android.exoplayer2.source.hls.playlist.AbstractC6512d;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.C6513e;
import com.zzbwuhan.beard.BCrypto;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p026c.p027a.C1002b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.h */
/* loaded from: classes2.dex */
public class C4457h extends C4476p {

    /* renamed from: b */
    private static final float f12997b = 0.2f;

    /* renamed from: a */
    public final C4454d f12998a;

    /* renamed from: c */
    private final C4426b f12999c;

    /* renamed from: d */
    private AbstractC4442e f13000d;

    /* renamed from: e */
    private Map<String, Object> f13001e;

    /* renamed from: f */
    private C4445f f13002f;

    public C4457h(C4454d dVar, C4426b bVar) {
        super(dVar, bVar);
        this.f12999c = bVar;
        this.f12998a = dVar;
    }

    public C4457h(C4454d dVar, C4426b bVar, Map<String, Object> map) {
        super(dVar, bVar);
        this.f12999c = bVar;
        this.f12998a = dVar;
        this.f13001e = map;
    }

    public C4457h(C4454d dVar, C4426b bVar, Map<String, Object> map, C4445f fVar) {
        super(dVar, bVar);
        this.f12999c = bVar;
        this.f12998a = dVar;
        this.f13001e = map;
        this.f13002f = fVar;
    }

    /* renamed from: a */
    public void m55713a(AbstractC4442e eVar) {
        this.f13000d = eVar;
    }

    /* renamed from: a */
    public void m55711a(C4448g gVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m55700b(gVar).getBytes("UTF-8"));
        long j = gVar.f12971b;
        if (!C4415h.m55881a().m55879a(this.f12998a.f12988a.mo55692a())) {
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            a.mo70352c("processRequest: has no permission," + this.f12998a.m55718d(), new Object[0]);
            m55698b(bufferedOutputStream, j);
        } else if (C4403c.m55925b(this.f13001e)) {
            C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
            a2.mo70352c("processRequest: reload m3u8 from net," + this.f12998a.m55718d(), new Object[0]);
            m55698b(bufferedOutputStream, j);
        } else if (C4415h.m55881a().m55873c()) {
            C1002b.AbstractC1005b a3 = C1002b.m70391a("TTT");
            a3.mo70352c("processRequest: use storage less," + this.f12998a.m55718d(), new Object[0]);
            m55698b(bufferedOutputStream, j);
        } else if (m55696g()) {
            C1002b.AbstractC1005b a4 = C1002b.m70391a("TTT");
            a4.mo70352c("processRequest: has cache," + this.f12998a.m55718d(), new Object[0]);
            m55697c(bufferedOutputStream);
            C4403c.m55930a(this.f13001e, this.f12998a.m55718d());
        } else {
            C1002b.AbstractC1005b a5 = C1002b.m70391a("TTT");
            a5.mo70352c("processRequest: has not cache," + this.f12998a.m55718d(), new Object[0]);
            m55708a(bufferedOutputStream, j);
        }
    }

    /* renamed from: a */
    private boolean m55712a(C4448g gVar) throws ProxyCacheException {
        long a = this.f12998a.mo55588a();
        return !((a > 0L ? 1 : (a == 0L ? 0 : -1)) > 0) || !gVar.f12972c || ((float) gVar.f12971b) <= ((float) this.f12999c.mo55786a()) + (((float) a) * 0.2f);
    }

    /* renamed from: g */
    private boolean m55696g() throws ProxyCacheException {
        long a = this.f12999c.mo55786a();
        if (a != 0 && a >= 10) {
            long a2 = this.f12999c.mo55781d() ? this.f12999c.mo55786a() : this.f12998a.mo55588a();
            C1002b.AbstractC1005b a3 = C1002b.m70391a("TTT");
            a3.mo70352c("isUseCache cacheAvailable:" + a + " sourceLength:" + a2 + " completed: " + this.f12999c.mo55781d(), new Object[0]);
            if (a2 == 0 || a2 < 10 || a != a2) {
                return false;
            }
            return this.f12999c.mo55781d();
        }
        return false;
    }

    /* renamed from: b */
    private String m55700b(C4448g gVar) throws IOException, ProxyCacheException {
        String c = this.f12999c.mo55781d() ? "video/mp2t" : this.f12998a.m55719c();
        boolean z = !TextUtils.isEmpty(c);
        long a = this.f12999c.mo55781d() ? this.f12999c.mo55786a() : this.f12998a.mo55588a();
        boolean z2 = a >= 0;
        long j = gVar.f12972c ? a - gVar.f12971b : a;
        boolean z3 = z2 && gVar.f12972c;
        StringBuilder sb = new StringBuilder();
        sb.append(gVar.f12972c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m55703a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? m55703a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(gVar.f12971b), Long.valueOf(a - 1), Long.valueOf(a)) : str);
        if (z) {
            str = m55703a("Content-Type: %s\n", c);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    private void m55709a(OutputStream outputStream) throws IOException {
        m55706a(outputStream, true, (byte[]) null);
    }

    /* renamed from: b */
    private void m55699b(OutputStream outputStream) throws IOException {
        m55706a(outputStream, false, (byte[]) null);
    }

    /* renamed from: a */
    private void m55705a(OutputStream outputStream, byte[] bArr) throws IOException {
        m55706a(outputStream, false, bArr);
    }

    /* renamed from: a */
    private void m55706a(OutputStream outputStream, boolean z, byte[] bArr) throws IOException {
        if (C4428d.m55821g(this.f12998a.m55718d())) {
            StringBuffer stringBuffer = new StringBuffer();
            if (bArr == null) {
                C4443a.m55767c(stringBuffer, this.f12999c.m55831e().getAbsolutePath());
            } else {
                C4443a.m55773a(stringBuffer, bArr, m55710a(this.f12999c.m55831e()));
            }
            m55702a(stringBuffer.toString().getBytes());
            if (C4403c.m55921c(this.f13001e) > 1 || !C4403c.m55937a()) {
                C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
                a.mo70352c("m3u8:" + stringBuffer.toString(), new Object[0]);
                outputStream.write(stringBuffer.toString().getBytes("UTF-8"));
            } else {
                this.f13000d.mo33128a();
                C1002b.m70391a("TTT").mo70346e("segment is one ", new Object[0]);
                outputStream.flush();
                return;
            }
        }
        if (z) {
            C4415h.m55881a().m55875a(this.f12999c.f12940a.getAbsolutePath());
        }
    }

    /* renamed from: a */
    private void m55704a(OutputStream outputStream, byte[] bArr, int i, long j, long j2) throws IOException {
        if (j2 == 0) {
            outputStream.write(bArr, 0, i);
        } else {
            outputStream.write(bArr, 0, BCrypto.decodeVideoBuf2(bArr, i, j2, (int) j));
        }
    }

    /* renamed from: a */
    private void m55707a(OutputStream outputStream, FileOutputStream fileOutputStream, byte[] bArr, int i, long j, long j2) throws IOException {
        if (j2 == 0) {
            outputStream.write(bArr, 0, i);
            return;
        }
        int decodeVideoBuf2 = BCrypto.decodeVideoBuf2(bArr, i, j2, (int) j);
        outputStream.write(bArr, 0, decodeVideoBuf2);
        fileOutputStream.write(bArr, 0, decodeVideoBuf2);
    }

    /* renamed from: a */
    private void m55708a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
        a.mo70352c("responseWithCache key:" + C4403c.m55927b(m55710a(this.f12999c.m55831e())), new Object[0]);
        C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
        a2.mo70352c("responseWithCache key id:" + C4403c.m55919d(m55710a(this.f12999c.m55831e())), new Object[0]);
        while (true) {
            int a3 = m55608a(bArr, j, bArr.length);
            if (a3 != -1) {
                if (!C4428d.m55821g(this.f12998a.m55718d())) {
                    m55704a(outputStream, bArr, a3, j, C4403c.m55919d(m55710a(this.f12999c.m55831e())).longValue());
                }
                j += a3;
            } else {
                C1002b.AbstractC1005b a4 = C1002b.m70391a("TTT");
                a4.mo70352c("offset:" + j, new Object[0]);
                m55709a(outputStream);
                outputStream.flush();
                return;
            }
        }
    }

    /* renamed from: c */
    private void m55697c(OutputStream outputStream) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
        a.mo70352c("responseWithCache key:" + C4403c.m55927b(m55710a(this.f12999c.m55831e())), new Object[0]);
        C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
        a2.mo70352c("responseWithCache key id:" + C4403c.m55919d(m55710a(this.f12999c.m55831e())), new Object[0]);
        if (C4428d.m55821g(this.f12998a.m55718d())) {
            m55699b(outputStream);
        } else {
            long j = 0;
            while (true) {
                int a3 = this.f12999c.mo55784a(bArr, j, bArr.length);
                if (a3 == -1) {
                    break;
                }
                m55704a(outputStream, bArr, a3, j, C4403c.m55919d(m55710a(this.f12999c.m55831e())).longValue());
                j += a3;
            }
            Log.i("test", "responseWithCache write offset:" + j + "   hlsPlayMap:" + this.f13001e);
        }
        outputStream.flush();
    }

    /* renamed from: a */
    public String m55710a(File file) {
        String absolutePath = file.getAbsolutePath();
        return absolutePath.substring(0, absolutePath.lastIndexOf("/"));
    }

    /* renamed from: a */
    public String m55714a() {
        Object obj = this.f13001e.get(C4403c.f12877e);
        return obj == null ? "" : obj.toString();
    }

    /* renamed from: b */
    private void m55698b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        C4454d dVar = new C4454d(this.f12998a);
        try {
            dVar.mo55587a((int) j);
            byte[] bArr = new byte[8192];
            long j2 = j;
            byte[] bArr2 = new byte[0];
            while (true) {
                int a = dVar.mo55586a(bArr);
                if (a != -1) {
                    if (C4428d.m55821g(this.f12998a.m55718d())) {
                        bArr2 = m55701a(bArr2, bArr, a);
                    } else {
                        m55704a(outputStream, bArr, a, j2, C4403c.m55919d(m55710a(this.f12999c.m55831e())).longValue());
                    }
                    j2 += a;
                } else {
                    m55705a(outputStream, bArr2);
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            dVar.mo55585b();
        }
    }

    /* renamed from: a */
    public byte[] m55701a(byte[] bArr, byte[] bArr2, int i) {
        byte[] bArr3 = new byte[bArr.length + i];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, i);
        return bArr3;
    }

    /* renamed from: a */
    private String m55703a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.C4476p
    /* renamed from: a */
    protected void mo55611a(int i) {
        AbstractC4442e eVar = this.f13000d;
        if (eVar != null && i == 100) {
            eVar.mo33121a(this.f12999c.f12940a, this.f12998a.m55718d(), i);
            C4403c.m55930a(this.f13001e, this.f12998a.m55718d());
        }
    }

    /* renamed from: a */
    public void m55702a(byte[] bArr) {
        if (bArr != null) {
            try {
                AbstractC6512d a = new C6513e().mo47853b(Uri.parse(this.f12998a.m55718d()), new ByteArrayInputStream(bArr));
                C6509c cVar = null;
                if (a instanceof C6509c) {
                    cVar = (C6509c) a;
                }
                List<C6509c.C6511b> list = cVar.f20634p;
                if (!(list == null || list.size() == 0)) {
                    int i = 1;
                    if (list.size() == 1 && list.get(0).f20636a.startsWith("http")) {
                        C4403c.m55929a(true);
                    }
                    C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
                    a2.mo70352c("segment: " + cVar.f20646r, new Object[0]);
                    String c = C4428d.m55825c(cVar.f20646r);
                    C4403c.m55931a(this.f13001e, list.size());
                    for (C6509c.C6511b bVar : list) {
                        String b = C4428d.m55826b(bVar.f20636a);
                        C4402b bVar2 = new C4402b();
                        bVar2.f12871b = c;
                        bVar2.f12872c = cVar.f20646r;
                        String str = bVar.f20641f;
                        if (!TextUtils.isEmpty(str)) {
                            String b2 = C4428d.m55826b(str);
                            if (!this.f13001e.containsKey(b2)) {
                                this.f13001e.put(b2, bVar2);
                            }
                        }
                        bVar2.f12870a = i;
                        this.f13001e.put(b, bVar2);
                        i++;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
