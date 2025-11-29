package master.flame.danmaku.p514a;

/* renamed from: master.flame.danmaku.a.i */
/* loaded from: classes.dex */
public class C19838i extends Thread {

    /* renamed from: b */
    volatile boolean f60616b;

    public C19838i(String str) {
        super(str);
    }

    /* renamed from: a */
    public void m9161a() {
        this.f60616b = true;
    }

    /* renamed from: b */
    public boolean m9160b() {
        return this.f60616b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.f60616b) {
        }
    }
}
