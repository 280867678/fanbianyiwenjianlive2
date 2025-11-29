package b.c.a;

import com.tomatolive.library.http.utils.EncryptUtil;
import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class V implements r {
    public X c;
    public final /* synthetic */ W e;

    /* renamed from: b  reason: collision with root package name */
    public int f167b = 0;
    public StringBuffer d = new StringBuffer();

    public V(W w) {
        this.e = w;
        this.c = this.e.d;
    }

    @Override // b.c.a.r
    public void a(int i, Map<String, List<String>> map) {
        Integer.parseInt(map.get("Content-Length").get(0));
    }

    @Override // b.c.a.r
    public void a(Exception exc) {
        exc.printStackTrace();
        this.c.a(4);
    }

    @Override // b.c.a.r
    public void a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.f167b += i;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("HLS List recv len = ");
            sb.append(this.f167b);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(Thread.currentThread());
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
            this.d.append(new String(bArr2, EncryptUtil.CHARSET));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            this.c.a(4);
        }
    }

    @Override // b.c.a.r
    public void end(int i) {
        AtomicBoolean atomicBoolean;
        I i2;
        I i3;
        X x;
        ea eaVar;
        List list;
        List list2;
        List list3;
        ea eaVar2;
        I i4;
        int i5 = 4;
        if (i == 200 || i == 206) {
            atomicBoolean = this.c.d;
            if (atomicBoolean.get()) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "Hls List download done, return directly!!!!!!!");
                return;
            }
            synchronized (this.c) {
                i2 = this.c.h;
                if (i2 == null) {
                    this.c.a(this.d.toString());
                    i3 = this.c.h;
                    if (i3 == null) {
                        x = this.c;
                    } else {
                        eaVar = this.c.g;
                        if (eaVar.h.length() != 0) {
                            list3 = X.f169a;
                            eaVar2 = this.c.g;
                            String str = eaVar2.h;
                            i4 = this.c.h;
                            list3.add(new C0140l(str, i4));
                        }
                        list = X.f169a;
                        if (list.size() > 50) {
                            list2 = X.f169a;
                            list2.remove(0);
                        }
                        x = this.c;
                        i5 = 2;
                    }
                    x.a(i5);
                    return;
                }
                return;
            }
        }
        this.c.a(4);
    }
}
