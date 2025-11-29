package com.xiaomi.push;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.service.C17145av;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.eg */
/* loaded from: classes5.dex */
public class C16922eg {

    /* renamed from: a */
    private ByteBuffer f53150a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f53151b = ByteBuffer.allocate(4);

    /* renamed from: c */
    private Adler32 f53152c = new Adler32();

    /* renamed from: d */
    private C16929ej f53153d = new C16929ej();

    /* renamed from: e */
    private InputStream f53154e;

    /* renamed from: f */
    private C16931el f53155f;

    /* renamed from: g */
    private volatile boolean f53156g;

    /* renamed from: h */
    private byte[] f53157h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16922eg(InputStream inputStream, C16931el elVar) {
        this.f53154e = new BufferedInputStream(inputStream);
        this.f53155f = elVar;
    }

    /* renamed from: a */
    private void m20702a(ByteBuffer byteBuffer, int i) {
        int position = byteBuffer.position();
        do {
            int read = this.f53154e.read(byteBuffer.array(), position, i);
            if (read != -1) {
                i -= read;
                position += read;
            } else {
                throw new EOFException();
            }
        } while (i > 0);
        byteBuffer.position(position);
    }

    /* renamed from: d */
    private void m20699d() {
        String str;
        StringBuilder sb;
        boolean z = false;
        this.f53156g = false;
        C16920ee c = m20700c();
        if ("CONN".equals(c.m20727a())) {
            C16876da.C16882f a = C16876da.C16882f.m20931a(c.m20706k());
            if (a.m20930b()) {
                this.f53155f.m20662a(a.m20935a());
                z = true;
            }
            if (a.m20926e()) {
                C16876da.C16878b f = a.m20925f();
                C16920ee eeVar = new C16920ee();
                eeVar.m20722a("SYNC", "CONF");
                eeVar.m20720a(f.m20841z(), (String) null);
                this.f53155f.m20678a(eeVar);
            }
            AbstractC16662c.m22023a("[Slim] CONN: host = " + a.m20928c());
        }
        if (z) {
            this.f53157h = this.f53155f.m20679a();
            while (!this.f53156g) {
                C16920ee c2 = m20700c();
                this.f53155f.m20646n();
                short m = c2.m20705m();
                if (m != 1) {
                    if (m != 2) {
                        if (m != 3) {
                            str = "[Slim] unknow blob type " + ((int) c2.m20705m());
                            AbstractC16662c.m22023a(str);
                        } else {
                            try {
                                this.f53155f.m20676b(this.f53153d.m20682a(c2.m20706k(), this.f53155f));
                            } catch (Exception e) {
                                e = e;
                                sb = new StringBuilder();
                                sb.append("[Slim] Parse packet from Blob chid=");
                                sb.append(c2.m20716c());
                                sb.append("; Id=");
                                sb.append(c2.m20709h());
                                sb.append(" failure:");
                                sb.append(e.getMessage());
                                str = sb.toString();
                                AbstractC16662c.m22023a(str);
                            }
                        }
                    } else if ("SECMSG".equals(c2.m20727a()) && ((c2.m20716c() == 2 || c2.m20716c() == 3) && TextUtils.isEmpty(c2.m20719b()))) {
                        try {
                            this.f53155f.m20676b(this.f53153d.m20682a(c2.m20713d(C17145av.m19409a().m19400b(Integer.valueOf(c2.m20716c()).toString(), c2.m20707j()).f54624i), this.f53155f));
                        } catch (Exception e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(c2.m20716c());
                            sb.append("; Id=");
                            sb.append(c2.m20709h());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            str = sb.toString();
                            AbstractC16662c.m22023a(str);
                        }
                    }
                }
                this.f53155f.m20678a(c2);
            }
            return;
        }
        AbstractC16662c.m22023a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.nio.ByteBuffer m20698e() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16922eg.m20698e():java.nio.ByteBuffer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20703a() {
        try {
            m20699d();
        } catch (IOException e) {
            if (!this.f53156g) {
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m20701b() {
        this.f53156g = true;
    }

    /* renamed from: c */
    C16920ee m20700c() {
        int i;
        IOException e;
        ByteBuffer e2;
        try {
            e2 = m20698e();
            i = e2.position();
        } catch (IOException e3) {
            e = e3;
            i = 0;
        }
        try {
            e2.flip();
            e2.position(8);
            C16920ee ekVar = i == 8 ? new C16930ek() : C16920ee.m20717b(e2.slice());
            AbstractC16662c.m22015c("[Slim] Read {cmd=" + ekVar.m20727a() + ";chid=" + ekVar.m20716c() + ";len=" + i + C2794j.f5766d);
            return ekVar;
        } catch (IOException e4) {
            e = e4;
            if (i == 0) {
                i = this.f53150a.position();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[Slim] read Blob [");
            byte[] array = this.f53150a.array();
            if (i > 128) {
                i = 128;
            }
            sb.append(C17071j.m19652a(array, 0, i));
            sb.append("] Err:");
            sb.append(e.getMessage());
            AbstractC16662c.m22023a(sb.toString());
            throw e;
        }
    }
}
