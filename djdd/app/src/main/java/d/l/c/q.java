package d.l.c;

/* loaded from: classes.dex */
public class q implements s {

    /* renamed from: a  reason: collision with root package name */
    private final String f10746a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10747b;

    public q(String str, String str2) {
        if (str != null) {
            this.f10746a = str;
            this.f10747b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // d.l.c.s
    public String a() {
        return this.f10746a;
    }

    @Override // d.l.c.s
    public String b() {
        return this.f10747b;
    }
}
