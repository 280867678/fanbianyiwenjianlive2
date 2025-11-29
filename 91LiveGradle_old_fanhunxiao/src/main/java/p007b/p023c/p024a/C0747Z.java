package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import java.nio.ByteBuffer;
import p007b.p012b.p013a.C0684d;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p014a.AbstractC0610f;

/* renamed from: b.c.a.Z */
class C0747Z implements AbstractC0610f {

    /* renamed from: a */
    public C0750aa f471a = this.f477g;

    /* renamed from: b */
    public C0684d f472b = ((C0684d) this.f471a.f480b);

    /* renamed from: c */
    public boolean f473c = true;

    /* renamed from: d */
    public boolean f474d = true;

    /* renamed from: e */
    public C0707n f475e = new C0707n();

    /* renamed from: f */
    public byte[] f476f = new byte[10240];

    /* renamed from: g */
    public final /* synthetic */ C0750aa f477g;

    public C0747Z(C0750aa aaVar) {
        this.f477g = aaVar;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0610f
    /* renamed from: a */
    public void mo11243a() {
        synchronized (this.f471a.f481c) {
            if (this.f471a.f480b != null) {
                if (this.f472b == this.f471a.f480b) {
                    int a = this.f471a.f485g.mo11725a(this.f476f, this.f476f.length);
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "----------------------------------------------->ProxyHttpRequestHandler ReadLen = " + a);
                    if (a > 0 && this.f474d) {
                        if (this.f476f[0] != 71) {
                            byte b = this.f476f[1];
                        }
                        this.f474d = false;
                    }
                    if (a == -1) {
                        this.f473c = false;
                    } else if (a == 0) {
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        ByteBuffer allocate = ByteBuffer.allocate(a);
                        allocate.put(this.f476f, 0, a);
                        allocate.flip();
                        this.f475e.mo11441a(allocate);
                    }
                    this.f477g.f490l = this.f477g.f490l + this.f475e.mo11463m();
                    this.f472b.mo11388a(this.f475e);
                    if (this.f473c) {
                        this.f472b.mo11412b(4);
                    }
                }
            }
        }
    }
}
