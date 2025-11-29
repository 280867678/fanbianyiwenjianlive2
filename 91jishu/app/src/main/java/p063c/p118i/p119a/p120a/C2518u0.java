package p063c.p118i.p119a.p120a;

/* renamed from: c.i.a.a.u0 */
/* loaded from: classes.dex */
public final class C2518u0 extends Exception {

    /* renamed from: a */
    public final int f10648a;

    public C2518u0(int i) {
        super(m17052a(i));
        this.f10648a = i;
    }

    /* renamed from: a */
    private static String m17052a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
