package b.c.a;

import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class K implements AbstractC0110t {

    /* renamed from: a  reason: collision with root package name */
    public L f140a;

    /* renamed from: b  reason: collision with root package name */
    public long f141b;
    public final /* synthetic */ long c;
    public final /* synthetic */ L d;

    public K(L l, long j) {
        this.d = l;
        this.c = j;
        this.f140a = this.d;
        this.f141b = this.c;
    }

    @Override // b.c.a.AbstractC0110t
    public void a(long j) {
    }

    @Override // b.c.a.AbstractC0110t
    public void a(long j, String str, String str2, byte[] bArr, int i) {
        long j2;
        j2 = this.f140a.c;
        if (j == j2) {
            this.f140a.b(this.f141b);
        }
    }

    @Override // b.c.a.AbstractC0110t
    public void a(long j, byte[] bArr, int i) {
        Object obj;
        long j2;
        long j3;
        int i2;
        int i3;
        int i4;
        AtomicInteger atomicInteger;
        obj = this.f140a.d;
        synchronized (obj) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get data from node!!!!!!!!!--->");
            sb.append(j);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(i);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
            this.f140a.a(i);
            j2 = this.f140a.c;
            if (j == j2) {
                this.f140a.a(this.f141b, bArr, i);
                L l = this.f140a;
                i2 = l.f;
                l.f = i2 + i;
                i3 = this.f140a.f;
                i4 = this.f140a.e;
                if (i3 == i4) {
                    this.f140a.a(this.f141b);
                }
                atomicInteger = this.f140a.m;
                atomicInteger.set(0);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error taskId!--->");
                sb2.append(j);
                sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                j3 = this.f140a.c;
                sb2.append(j3);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
            }
        }
    }
}
