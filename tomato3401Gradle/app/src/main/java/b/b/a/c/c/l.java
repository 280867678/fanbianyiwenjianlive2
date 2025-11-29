package b.b.a.c.c;

import b.b.a.a.a;
import b.b.a.a.c;
import b.b.a.c.b;
import b.b.a.c.d;
import b.b.a.p;
import b.b.a.w;
import com.koushikdutta.async.http.Protocol;
import java.io.IOException;

/* loaded from: classes2.dex */
public class l implements w.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f103a;

    public l(m mVar) {
        this.f103a = mVar;
    }

    @Override // b.b.a.w.a
    public void a(String str) {
        String str2;
        b bVar;
        b bVar2;
        a aVar;
        a aVar2;
        b bVar3;
        b bVar4;
        b bVar5;
        b bVar6;
        String str3;
        str2 = this.f103a.h;
        if (str2 == null) {
            this.f103a.h = str;
            str3 = this.f103a.h;
            if (!str3.contains("HTTP/")) {
                this.f103a.n();
                this.f103a.j.a(new c.a());
                this.f103a.b(new IOException("data/header received was not not http"));
            }
        } else if (!"\r".equals(str)) {
            bVar6 = this.f103a.i;
            bVar6.a(str);
        } else {
            m mVar = this.f103a;
            b.b.a.l lVar = mVar.j;
            Protocol protocol = Protocol.HTTP_1_1;
            bVar = mVar.i;
            p a2 = d.a(lVar, protocol, bVar, true);
            m mVar2 = this.f103a;
            bVar2 = mVar2.i;
            mVar2.o = mVar2.a(bVar2);
            m mVar3 = this.f103a;
            if (mVar3.o == null) {
                aVar2 = mVar3.l;
                bVar3 = this.f103a.i;
                mVar3.o = d.a(a2, aVar2, bVar3);
                m mVar4 = this.f103a;
                if (mVar4.o == null) {
                    bVar4 = mVar4.i;
                    mVar4.o = mVar4.b(bVar4);
                    m mVar5 = this.f103a;
                    if (mVar5.o == null) {
                        bVar5 = mVar5.i;
                        mVar5.o = new u(bVar5.b("Content-Type"));
                    }
                }
            }
            m mVar6 = this.f103a;
            b.b.a.c.a.a aVar3 = mVar6.o;
            aVar = mVar6.l;
            aVar3.a(a2, aVar);
            this.f103a.m();
        }
    }
}
