package b.c.a;

import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class K implements AbstractC0147t {

    /* renamed from: a  reason: collision with root package name */
    public L f152a;

    /* renamed from: b  reason: collision with root package name */
    public long f153b;
    public final /* synthetic */ long c;
    public final /* synthetic */ L d;

    public K(L l, long j) {
        this.d = l;
        this.c = j;
        this.f152a = this.d;
        this.f153b = this.c;
    }

    @Override // b.c.a.AbstractC0147t
    public void a(long j) {
    }

    @Override // b.c.a.AbstractC0147t
    public void a(long j, String str, int i, byte[] bArr, int i2) {
        long j2;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "Recv kcp msg from node!--->" + j + ConstantUtils.PLACEHOLDER_STR_ONE + new String(bArr));
        j2 = this.f152a.c;
        if (j == j2) {
            this.f152a.a(this.f153b, str, i, bArr, i2);
        }
    }

    @Override // b.c.a.AbstractC0147t
    public void a(long j, String str, String str2, byte[] bArr, int i) {
        long j2;
        j2 = this.f152a.c;
        if (j == j2) {
            this.f152a.b(this.f153b);
        }
    }

    @Override // b.c.a.AbstractC0147t
    public void a(long j, byte[] bArr, int i) {
        Object obj;
        long j2;
        long j3;
        int i2;
        int i3;
        int i4;
        AtomicInteger atomicInteger;
        obj = this.f152a.d;
        synchronized (obj) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get data from node!!!!!!!!!--->");
            sb.append(j);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(i);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
            j2 = this.f152a.c;
            if (j == j2) {
                this.f152a.a(this.f153b, bArr, i);
                L l = this.f152a;
                i2 = l.f;
                l.f = i2 + i;
                i3 = this.f152a.f;
                i4 = this.f152a.e;
                if (i3 == i4) {
                    this.f152a.a(this.f153b);
                }
                atomicInteger = this.f152a.m;
                atomicInteger.set(0);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error taskId!--->");
                sb2.append(j);
                sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                j3 = this.f152a.c;
                sb2.append(j3);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
            }
        }
    }
}
