package p063c.p120j.p121a.p122a;

/* renamed from: c.j.a.a.u0 */
/* loaded from: classes.dex */
public final class C2542u0 extends Exception {

    /* renamed from: a */
    public final int f10676a;

    public C2542u0(int i) {
        super(m18059a(i));
        this.f10676a = i;
    }

    /* renamed from: a */
    private static String m18059a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
