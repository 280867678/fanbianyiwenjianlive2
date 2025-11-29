package cn.jiguang.d.b.a.a;

import android.text.TextUtils;
import cn.jiguang.d.a;
import cn.jiguang.d.b.a.d;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b extends i {
    public b(d dVar) {
        super(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // cn.jiguang.d.b.a.a.i
    public final int a() {
        InetAddress b = cn.jiguang.d.d.d.b(a.f.d());
        if (b == null) {
            return -1;
        }
        String hostAddress = b.getHostAddress();
        if (TextUtils.isEmpty(hostAddress)) {
            return -1;
        }
        c cVar = new c(this);
        cVar.add(7000);
        cVar.add(7002);
        cVar.add(7003);
        cVar.add(7004);
        cVar.add(7005);
        cVar.add(7006);
        cVar.add(7007);
        cVar.add(7008);
        cVar.add(7009);
        try {
            Collections.shuffle(cVar);
        } catch (Throwable unused) {
        }
        cn.jiguang.d.b.a.a aVar = new cn.jiguang.d.b.a.a();
        Iterator<Integer> it2 = cVar.iterator();
        while (it2.hasNext()) {
            aVar.a(hostAddress, it2.next().intValue(), "DefaultConnPolicy");
        }
        return b(aVar);
    }
}
