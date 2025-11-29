package b.c.a;

import b.b.a.C0121d;
import b.b.a.a.f;
import b.b.a.l;
import b.b.a.n;
import com.zzz.ipfssdk.LogUtil;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class Z implements f {

    /* renamed from: a  reason: collision with root package name */
    public aa f173a;

    /* renamed from: b  reason: collision with root package name */
    public C0121d f174b;
    public boolean c = true;
    public boolean d = true;
    public n e = new n();
    public byte[] f = new byte[10240];
    public final /* synthetic */ aa g;

    public Z(aa aaVar) {
        l lVar;
        this.g = aaVar;
        this.f173a = this.g;
        lVar = this.f173a.f177b;
        this.f174b = (C0121d) lVar;
    }

    @Override // b.b.a.a.f
    public void a() {
        Object obj;
        l lVar;
        l lVar2;
        RunnableC0135g gVar;
        int i;
        obj = this.f173a.c;
        synchronized (obj) {
            lVar = this.f173a.f177b;
            if (lVar != null) {
                C0121d dVar = this.f174b;
                lVar2 = this.f173a.f177b;
                if (dVar == lVar2) {
                    gVar = this.f173a.g;
                    int a2 = gVar.a(this.f, this.f.length);
                    StringBuilder sb = new StringBuilder();
                    sb.append("----------------------------------------------->ProxyHttpRequestHandler ReadLen = ");
                    sb.append(a2);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                    if (a2 > 0 && this.d) {
                        if (this.f[0] != 71) {
                            byte b2 = this.f[1];
                        }
                        this.d = false;
                    }
                    if (a2 == -1) {
                        this.c = false;
                    } else if (a2 == 0) {
                        try {
                            Thread.sleep(50L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        ByteBuffer allocate = ByteBuffer.allocate(a2);
                        allocate.put(this.f, 0, a2);
                        allocate.flip();
                        this.e.a(allocate);
                    }
                    aa aaVar = this.g;
                    i = this.g.l;
                    aaVar.l = i + this.e.m();
                    this.f174b.a(this.e);
                    if (this.c) {
                        this.f174b.b(4);
                    }
                }
            }
        }
    }
}
