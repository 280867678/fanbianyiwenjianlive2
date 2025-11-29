package d.d.a;

/* compiled from: ProxyCacheException.java */
/* loaded from: classes.dex */
public class q extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7733a = ". Version: 2.7.1";

    public q(String str) {
        super(str + f7733a);
    }

    public q(String str, Throwable th) {
        super(str + f7733a, th);
    }

    public q(Throwable th) {
        super("No explanation error. Version: 2.7.1", th);
    }
}
