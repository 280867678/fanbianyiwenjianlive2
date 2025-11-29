package b.c.a;

import com.zzz.ipfssdk.LogUtil;
import java.util.List;
import java.util.Map;

/* renamed from: b.c.a.b  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0093b implements r {

    /* renamed from: a  reason: collision with root package name */
    public long f166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f167b;
    public final /* synthetic */ C0094c c;

    public C0093b(C0094c cVar, long j) {
        this.c = cVar;
        this.f167b = j;
        this.f166a = this.f167b;
    }

    @Override // b.c.a.r
    public void a(int i, Map<String, List<String>> map) {
        synchronized (this.c) {
            this.c.h = map;
            this.c.notify();
        }
    }

    @Override // b.c.a.r
    public void a(Exception exc) {
    }

    @Override // b.c.a.r
    public void a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.c.a(this.f166a, bArr2, i);
    }

    @Override // b.c.a.r
    public void end(int i) {
        if (i == 200 || i == 206) {
            synchronized (this.c) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "HTTP Runable end!");
                this.c.a(this.f166a);
                this.c.notify();
            }
        }
    }
}
