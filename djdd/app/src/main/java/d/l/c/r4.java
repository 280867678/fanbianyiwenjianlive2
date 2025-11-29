package d.l.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class r4 extends Thread {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ q4 f10789a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(q4 q4Var, String str) {
        super(str);
        this.f10789a = q4Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        m4 m4Var;
        try {
            m4Var = this.f10789a.D;
            m4Var.m5838a();
        } catch (Exception e2) {
            this.f10789a.c(9, e2);
        }
    }
}
