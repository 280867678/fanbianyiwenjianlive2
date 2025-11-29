package com.danikula.videocache.p155g;

import com.danikula.videocache.p154f.C4446a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;

/* renamed from: com.danikula.videocache.g.e */
/* loaded from: classes2.dex */
public class C4455e implements AbstractC20158w {

    /* renamed from: a */
    private static final String f12994a = "RepR";

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        C19977ad a2 = aVar.mo7634a(a);
        String vVar = a.m8572a().toString();
        int c = a2.m8536c();
        boolean d = a2.m8535d();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(vVar);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(d);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(c);
        C4446a.m55753d(f12994a, stringBuffer.toString());
        return a2;
    }
}
