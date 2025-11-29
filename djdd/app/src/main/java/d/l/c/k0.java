package d.l.c;

import d.l.a.a.a.c;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class k0 implements e5 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f10510a;

    /* renamed from: c  reason: collision with root package name */
    private s4 f10512c;

    /* renamed from: b  reason: collision with root package name */
    private SimpleDateFormat f10511b = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: d  reason: collision with root package name */
    private a f10513d = null;

    /* renamed from: e  reason: collision with root package name */
    private a f10514e = null;

    /* renamed from: f  reason: collision with root package name */
    private v4 f10515f = null;

    /* renamed from: g  reason: collision with root package name */
    private final String f10516g = "[Slim] ";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements x4, f5 {

        /* renamed from: a  reason: collision with root package name */
        String f10517a;

        a(boolean z) {
            this.f10517a = z ? " RCV " : " Sent ";
        }

        @Override // d.l.c.x4, d.l.c.f5
        /* renamed from: a */
        public void mo5810a(k5 k5Var) {
            String str;
            StringBuilder sb;
            if (k0.f10510a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(k0.this.f10511b.format(new Date()));
                sb.append(this.f10517a);
                sb.append(" PKT ");
                str = k5Var.m5812a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(k0.this.f10511b.format(new Date()));
                sb.append(this.f10517a);
                sb.append(" PKT [");
                sb.append(k5Var.d());
                sb.append(",");
                sb.append(k5Var.c());
                str = "]";
            }
            sb.append(str);
            c.c(sb.toString());
        }

        @Override // d.l.c.x4
        public void a(l4 l4Var) {
            String str;
            StringBuilder sb;
            if (k0.f10510a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(k0.this.f10511b.format(new Date()));
                sb.append(this.f10517a);
                str = l4Var.toString();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(k0.this.f10511b.format(new Date()));
                sb.append(this.f10517a);
                sb.append(" Blob [");
                sb.append(l4Var.m5819a());
                sb.append(",");
                sb.append(l4Var.a());
                sb.append(",");
                sb.append(l4Var.d());
                str = "]";
            }
            sb.append(str);
            c.c(sb.toString());
        }

        @Override // d.l.c.x4, d.l.c.f5
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5810a(k5 k5Var) {
            return true;
        }
    }

    static {
        boolean z = true;
        if (h9.a() != 1) {
            z = false;
        }
        f10510a = z;
    }

    public k0(s4 s4Var) {
        this.f10512c = null;
        this.f10512c = s4Var;
        a();
    }

    private void a() {
        this.f10513d = new a(true);
        this.f10514e = new a(false);
        s4 s4Var = this.f10512c;
        a aVar = this.f10513d;
        s4Var.a(aVar, aVar);
        s4 s4Var2 = this.f10512c;
        a aVar2 = this.f10514e;
        s4Var2.b(aVar2, aVar2);
        this.f10515f = new l0(this);
    }
}
