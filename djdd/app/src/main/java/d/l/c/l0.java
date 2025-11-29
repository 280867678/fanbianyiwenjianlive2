package d.l.c;

import d.l.a.a.a.c;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class l0 implements v4 {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ k0 f10553a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(k0 k0Var) {
        this.f10553a = k0Var;
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var) {
        s4 s4Var2;
        StringBuilder sb = new StringBuilder();
        sb.append("[Slim] ");
        sb.append(this.f10553a.f10511b.format(new Date()));
        sb.append(" Connection reconnected (");
        s4Var2 = this.f10553a.f10512c;
        sb.append(s4Var2.hashCode());
        sb.append(")");
        c.c(sb.toString());
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var, int i2, Exception exc) {
        s4 s4Var2;
        StringBuilder sb = new StringBuilder();
        sb.append("[Slim] ");
        sb.append(this.f10553a.f10511b.format(new Date()));
        sb.append(" Connection closed (");
        s4Var2 = this.f10553a.f10512c;
        sb.append(s4Var2.hashCode());
        sb.append(")");
        c.c(sb.toString());
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var, Exception exc) {
        s4 s4Var2;
        StringBuilder sb = new StringBuilder();
        sb.append("[Slim] ");
        sb.append(this.f10553a.f10511b.format(new Date()));
        sb.append(" Reconnection failed due to an exception (");
        s4Var2 = this.f10553a.f10512c;
        sb.append(s4Var2.hashCode());
        sb.append(")");
        c.c(sb.toString());
        exc.printStackTrace();
    }

    @Override // d.l.c.v4
    public void b(s4 s4Var) {
        s4 s4Var2;
        StringBuilder sb = new StringBuilder();
        sb.append("[Slim] ");
        sb.append(this.f10553a.f10511b.format(new Date()));
        sb.append(" Connection started (");
        s4Var2 = this.f10553a.f10512c;
        sb.append(s4Var2.hashCode());
        sb.append(")");
        c.c(sb.toString());
    }
}
