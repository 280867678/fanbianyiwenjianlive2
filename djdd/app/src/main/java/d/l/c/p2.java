package d.l.c;

/* loaded from: classes.dex */
public class p2 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile p2 f10721b;

    /* renamed from: a  reason: collision with root package name */
    private o2 f10722a;

    public static p2 a() {
        if (f10721b == null) {
            synchronized (p2.class) {
                if (f10721b == null) {
                    f10721b = new p2();
                }
            }
        }
        return f10721b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public o2 m5873a() {
        return this.f10722a;
    }

    public void a(o2 o2Var) {
        this.f10722a = o2Var;
    }
}
