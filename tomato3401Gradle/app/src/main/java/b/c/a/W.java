package b.c.a;

import com.tomatolive.library.http.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class W implements r {

    /* renamed from: a  reason: collision with root package name */
    public X f168a;
    public StringBuffer c = new StringBuffer();
    public final /* synthetic */ X d;

    public W(X x) {
        this.d = x;
        this.f168a = this.d;
    }

    @Override // b.c.a.r
    public void a(int i, Map<String, List<String>> map) {
    }

    @Override // b.c.a.r
    public void a(Exception exc) {
        this.f168a.a(3);
    }

    @Override // b.c.a.r
    public void a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        try {
            this.c.append(new String(bArr2, EncryptUtil.CHARSET));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            this.f168a.a(4);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:37:0x0112 */
    @Override // b.c.a.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void end(int i) {
        ea eaVar;
        ea eaVar2;
        ea eaVar3;
        List list;
        int i2;
        ea eaVar4;
        ea eaVar5;
        ea eaVar6;
        ea eaVar7;
        ea eaVar8;
        I i3;
        ea eaVar9;
        List list2;
        List list3;
        List list4;
        ea eaVar10;
        I i4;
        List list5;
        List list6;
        ea eaVar11;
        long currentTimeMillis = System.currentTimeMillis();
        if (i == 200 || i == 206) {
            this.f168a.b(this.c.toString());
            eaVar = this.f168a.g;
            if (eaVar != null) {
                eaVar2 = this.d.g;
                boolean z = true;
                if (eaVar2.c != 0) {
                    eaVar3 = this.d.g;
                    if (eaVar3.k.size() != 0) {
                        this.f168a.j = currentTimeMillis;
                        C0140l lVar = null;
                        list = X.f169a;
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            lVar = (C0140l) it2.next();
                            String str = lVar.f240a;
                            eaVar11 = this.d.g;
                            if (str.equals(eaVar11.h)) {
                                break;
                            }
                        }
                        if (z) {
                            list5 = X.f169a;
                            list5.remove(lVar);
                            list6 = X.f169a;
                            list6.add(lVar);
                            this.f168a.h = lVar.f241b;
                            this.f168a.a(2);
                            return;
                        }
                        eaVar4 = this.d.g;
                        if (eaVar4.r.length() != 0) {
                            X x = this.f168a;
                            eaVar8 = this.d.g;
                            x.a(eaVar8.r);
                            i3 = this.f168a.h;
                            if (i3 == null) {
                                this.f168a.a(4);
                                return;
                            }
                            eaVar9 = this.f168a.g;
                            if (eaVar9.h.length() != 0) {
                                list4 = X.f169a;
                                eaVar10 = this.f168a.g;
                                String str2 = eaVar10.h;
                                i4 = this.f168a.h;
                                list4.add(new C0140l(str2, i4));
                            }
                            list2 = X.f169a;
                            if (list2.size() > 50) {
                                list3 = X.f169a;
                                list3.remove(0);
                            }
                            this.f168a.a(2);
                            return;
                        }
                        try {
                            X x2 = this.f168a;
                            eaVar5 = this.f168a.g;
                            x2.e = new AtomicInteger(eaVar5.k.size());
                            for (i2 = 0; i2 < eaVar6.k.size(); i2++) {
                                eaVar7 = this.f168a.g;
                                String str3 = eaVar7.k.get(i2);
                                URL url = new URL(str3);
                                HashMap hashMap = new HashMap();
                                hashMap.put("accept", "*/*");
                                hashMap.put("Host", url.getHost());
                                hashMap.put("Cache-Control", "no-cache");
                                C0144p.a().a(str3, "GET", hashMap, null, new V(this));
                                try {
                                    Thread.sleep(20L);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                            return;
                        } catch (MalformedURLException e2) {
                            e2.printStackTrace();
                            this.f168a.a(4);
                            return;
                        }
                    }
                }
                this.f168a.a(1);
                return;
            }
        }
        this.f168a.a(3);
    }
}
