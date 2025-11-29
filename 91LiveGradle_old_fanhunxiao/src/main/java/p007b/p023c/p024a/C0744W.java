package p007b.p023c.p024a;

import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.W */
public class C0744W implements AbstractC0803r {

    /* renamed from: a */
    public C0745X f449a = this.f451d;

    /* renamed from: c */
    public StringBuffer f450c = new StringBuffer();

    /* renamed from: d */
    public final /* synthetic */ C0745X f451d;

    public C0744W(C0745X x) {
        this.f451d = x;
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11545a(int i, Map<String, List<String>> map) {
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11546a(Exception exc) {
        this.f449a.mo11549a(3);
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11547a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        try {
            this.f450c.append(new String(bArr2, EncryptUtil.CHARSET));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            this.f449a.mo11549a(4);
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    public void end(int i) {
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (i == 200 || i == 206) {
            this.f449a.mo11552b(this.f450c.toString());
            if (this.f449a.f458g != null) {
                boolean z = true;
                if (this.f451d.f458g.f619c == 0 || this.f451d.f458g.f627k.size() == 0) {
                    this.f449a.mo11549a(1);
                    return;
                }
                this.f449a.f461j = currentTimeMillis;
                C0794l lVar = null;
                Iterator it = C0745X.f452a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    lVar = (C0794l) it.next();
                    if (lVar.f706a.equals(this.f451d.f458g.f624h)) {
                        break;
                    }
                }
                if (z) {
                    C0745X.f452a.remove(lVar);
                    C0745X.f452a.add(lVar);
                    this.f449a.f459h = lVar.f707b;
                    this.f449a.mo11549a(2);
                    return;
                } else if (this.f451d.f458g.f634r.length() != 0) {
                    this.f449a.mo11550a(this.f451d.f458g.f634r);
                    if (this.f449a.f459h == null) {
                        this.f449a.mo11549a(4);
                        return;
                    }
                    if (this.f449a.f458g.f624h.length() != 0) {
                        C0745X.f452a.add(new C0794l(this.f449a.f458g.f624h, this.f449a.f459h));
                    }
                    if (C0745X.f452a.size() > 50) {
                        C0745X.f452a.remove(0);
                    }
                    this.f449a.mo11549a(2);
                    return;
                } else {
                    try {
                        this.f449a.f456e = new AtomicInteger(this.f449a.f458g.f627k.size());
                        for (i2 = 0; i2 < this.f449a.f458g.f627k.size(); i2++) {
                            String str = this.f449a.f458g.f627k.get(i2);
                            URL url = new URL(str);
                            HashMap hashMap = new HashMap();
                            hashMap.put("accept", "*/*");
                            hashMap.put("Host", url.getHost());
                            hashMap.put("Cache-Control", "no-cache");
                            C0801p.m798a().mo11824a(str, "GET", hashMap, null, new C0743V(this));
                            try {
                                Thread.sleep(20);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        return;
                    } catch (MalformedURLException e2) {
                        e2.printStackTrace();
                        this.f449a.mo11549a(4);
                        return;
                    }
                }
            }
        }
        this.f449a.mo11549a(3);
    }
}
