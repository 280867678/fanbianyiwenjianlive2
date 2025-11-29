package p063c.p118i.p119a.p120a;

/* renamed from: c.i.a.a.u0 */
/* loaded from: classes.dex */
public final class C2500u0 extends Exception {

    /* renamed from: a */
    public final int f10642a;

    public C2500u0(int i) {
        super(m12344a(i));
        this.f10642a = i;
    }

    /* renamed from: a */
    private static String m12344a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
