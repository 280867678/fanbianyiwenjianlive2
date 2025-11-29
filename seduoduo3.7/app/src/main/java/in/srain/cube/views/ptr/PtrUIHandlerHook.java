package in.srain.cube.views.ptr;

/* loaded from: classes2.dex */
public abstract class PtrUIHandlerHook implements Runnable {

    /* renamed from: a */
    public Runnable f35392a;

    /* renamed from: b */
    public byte f35393b = 0;

    /* renamed from: a */
    public void m5880a() {
        Runnable runnable = this.f35392a;
        if (runnable != null) {
            runnable.run();
        }
        this.f35393b = (byte) 2;
    }

    /* renamed from: b */
    public void m5878b() {
        m5877b(null);
    }

    /* renamed from: b */
    public void m5877b(Runnable runnable) {
        if (runnable != null) {
            this.f35392a = runnable;
        }
        byte b = this.f35393b;
        if (b == 0) {
            this.f35393b = (byte) 1;
            run();
        } else if (b != 1 && b == 2) {
            m5880a();
        }
    }

    /* renamed from: a */
    public void m5879a(Runnable runnable) {
        this.f35392a = runnable;
    }
}
