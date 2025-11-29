package b.c.a;

import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class V implements r {
    public X c;
    public final /* synthetic */ W e;

    /* renamed from: b  reason: collision with root package name */
    public int f155b = 0;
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
        this.f155b += i;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("HLS List recv len = ");
            sb.append(this.f155b);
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
        X x;
        int i2 = 4;
        if (i != 200 && i != 206) {
            this.c.a(4);
        } else if (X.c(this.c).get()) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "Hls List download done, return directly!!!!!!!");
        } else {
            synchronized (this.c) {
                if (X.b(this.c) == null) {
                    this.c.a(this.d.toString());
                    if (X.b(this.c) == null) {
                        x = this.c;
                    } else {
                        if (X.a(this.c).h.length() != 0) {
                            X.a().add(new C0103l(X.a(this.c).h, X.b(this.c)));
                        }
                        if (X.a().size() > 50) {
                            X.a().remove(0);
                        }
                        x = this.c;
                        i2 = 2;
                    }
                    x.a(i2);
                }
            }
        }
    }
}
