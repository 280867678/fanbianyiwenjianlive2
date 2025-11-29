package e.a.a.c;

/* compiled from: UpdateThread.java */
/* loaded from: classes.dex */
public class i extends Thread {

    /* renamed from: a  reason: collision with root package name */
    volatile boolean f11203a;

    public i(String str) {
        super(str);
    }

    public boolean a() {
        return this.f11203a;
    }

    public void b() {
        this.f11203a = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.f11203a) {
        }
    }
}
