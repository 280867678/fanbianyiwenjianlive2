package com.xiaomi.push;

import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.xiaomi.push.en */
/* loaded from: classes5.dex */
public class C16933en implements AbstractC16953fe {

    /* renamed from: a */
    public static boolean f53179a;

    /* renamed from: c */
    private AbstractC16936ep f53181c;

    /* renamed from: b */
    private SimpleDateFormat f53180b = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: d */
    private C16934a f53182d = null;

    /* renamed from: e */
    private C16934a f53183e = null;

    /* renamed from: f */
    private AbstractC16940es f53184f = null;

    /* renamed from: g */
    private final String f53185g = "[Slim] ";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.en$a */
    /* loaded from: classes5.dex */
    public class C16934a implements AbstractC16942eu, AbstractC16954ff {

        /* renamed from: a */
        String f53186a;

        /* renamed from: c */
        private boolean f53188c;

        C16934a(boolean z) {
            this.f53188c = true;
            this.f53188c = z;
            this.f53186a = z ? " RCV " : " Sent ";
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
        @Override // com.xiaomi.push.AbstractC16942eu
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo19411a(com.xiaomi.push.C16920ee r6) {
            /*
                Method dump skipped, instructions count: 353
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16933en.C16934a.mo19411a(com.xiaomi.push.ee):void");
        }

        @Override // com.xiaomi.push.AbstractC16954ff
        /* renamed from: a */
        public boolean mo19378a(AbstractC16959fj fjVar) {
            return true;
        }

        @Override // com.xiaomi.push.AbstractC16942eu
        /* renamed from: b */
        public void mo19410b(AbstractC16959fj fjVar) {
            String str;
            StringBuilder sb;
            if (C16933en.f53179a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C16933en.this.f53180b.format(new Date()));
                sb.append(this.f53186a);
                sb.append(" PKT ");
                str = fjVar.mo20429c();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C16933en.this.f53180b.format(new Date()));
                sb.append(this.f53186a);
                sb.append(" PKT [");
                sb.append(fjVar.m20526l());
                sb.append(C16737c.f52602r);
                sb.append(fjVar.m20528k());
                str = "]";
            }
            sb.append(str);
            AbstractC16662c.m22015c(sb.toString());
        }
    }

    public C16933en(AbstractC16936ep epVar) {
        this.f53181c = null;
        this.f53181c = epVar;
        m20673a();
    }

    /* renamed from: a */
    private void m20673a() {
        this.f53182d = new C16934a(true);
        this.f53183e = new C16934a(false);
        AbstractC16936ep epVar = this.f53181c;
        C16934a aVar = this.f53182d;
        epVar.m20665a(aVar, aVar);
        AbstractC16936ep epVar2 = this.f53181c;
        C16934a aVar2 = this.f53183e;
        epVar2.m20656b(aVar2, aVar2);
        this.f53184f = new C16935eo(this);
    }
}
