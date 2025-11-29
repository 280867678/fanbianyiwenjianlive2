package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.xiaomi.push.fj */
/* loaded from: classes2.dex */
public class C6482fj implements AbstractC6498fx {

    /* renamed from: a */
    public static boolean f24609a = false;

    /* renamed from: a */
    private AbstractC6485fl f24611a;

    /* renamed from: a */
    private SimpleDateFormat f24614a = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: a */
    private C6483a f24610a = null;

    /* renamed from: b */
    private C6483a f24615b = null;

    /* renamed from: a */
    private AbstractC6489fo f24612a = null;

    /* renamed from: a */
    private final String f24613a = "[Slim] ";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.fj$a */
    /* loaded from: classes2.dex */
    public class C6483a implements AbstractC6491fq, AbstractC6499fy {

        /* renamed from: a */
        String f24617a;

        /* renamed from: a */
        private boolean f24618a;

        C6483a(boolean z) {
            this.f24618a = true;
            this.f24618a = z;
            this.f24617a = z ? " RCV " : " Sent ";
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
        @Override // com.xiaomi.push.AbstractC6491fq
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo556a(com.xiaomi.push.C6469fa r6) {
            /*
                Method dump skipped, instructions count: 363
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6482fj.C6483a.mo556a(com.xiaomi.push.fa):void");
        }

        @Override // com.xiaomi.push.AbstractC6491fq, com.xiaomi.push.AbstractC6499fy
        /* renamed from: a */
        public void mo26337a(AbstractC6506gc gcVar) {
            String str;
            StringBuilder sb;
            if (C6482fj.f24609a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C6482fj.this.f24614a.format(new Date()));
                sb.append(this.f24617a);
                sb.append(" PKT ");
                str = gcVar.m1775a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C6482fj.this.f24614a.format(new Date()));
                sb.append(this.f24617a);
                sb.append(" PKT [");
                sb.append(gcVar.m1767k());
                sb.append(",");
                sb.append(gcVar.m1768j());
                str = "]";
            }
            sb.append(str);
            AbstractC6188c.m3165c(sb.toString());
        }

        @Override // com.xiaomi.push.AbstractC6491fq, com.xiaomi.push.AbstractC6499fy
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26337a(AbstractC6506gc gcVar) {
            return true;
        }
    }

    public C6482fj(AbstractC6485fl flVar) {
        this.f24611a = null;
        this.f24611a = flVar;
        m1886a();
    }

    /* renamed from: a */
    private void m1886a() {
        this.f24610a = new C6483a(true);
        this.f24615b = new C6483a(false);
        AbstractC6485fl flVar = this.f24611a;
        C6483a aVar = this.f24610a;
        flVar.m1872a(aVar, aVar);
        AbstractC6485fl flVar2 = this.f24611a;
        C6483a aVar2 = this.f24615b;
        flVar2.m1862b(aVar2, aVar2);
        this.f24612a = new C6484fk(this);
    }
}
