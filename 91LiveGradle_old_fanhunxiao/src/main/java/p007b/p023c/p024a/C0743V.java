package p007b.p023c.p024a;

import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/* renamed from: b.c.a.V */
class C0743V implements AbstractC0803r {

    /* renamed from: b */
    public int f445b = 0;

    /* renamed from: c */
    public C0745X f446c = this.f448e.f451d;

    /* renamed from: d */
    public StringBuffer f447d = new StringBuffer();

    /* renamed from: e */
    public final /* synthetic */ C0744W f448e;

    public C0743V(C0744W w) {
        this.f448e = w;
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11545a(int i, Map<String, List<String>> map) {
        Integer.parseInt(map.get("Content-Length").get(0));
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11546a(Exception exc) {
        exc.printStackTrace();
        this.f446c.mo11549a(4);
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11547a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.f445b += i;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("HLS List recv len = ");
            sb.append(this.f445b);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(Thread.currentThread());
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, sb.toString());
            this.f447d.append(new String(bArr2, EncryptUtil.CHARSET));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            this.f446c.mo11549a(4);
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    public void end(int i) {
        C0745X x;
        int i2 = 4;
        if (i != 200 && i != 206) {
            this.f446c.mo11549a(4);
        } else if (this.f446c.f455d.get()) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Hls List download done, return directly!!!!!!!");
        } else {
            synchronized (this.f446c) {
                if (this.f446c.f459h == null) {
                    this.f446c.mo11550a(this.f447d.toString());
                    if (this.f446c.f459h == null) {
                        x = this.f446c;
                    } else {
                        if (this.f446c.f458g.f624h.length() != 0) {
                            C0745X.f452a.add(new C0794l(this.f446c.f458g.f624h, this.f446c.f459h));
                        }
                        if (C0745X.f452a.size() > 50) {
                            C0745X.f452a.remove(0);
                        }
                        x = this.f446c;
                        i2 = 2;
                    }
                    x.mo11549a(i2);
                }
            }
        }
    }
}
