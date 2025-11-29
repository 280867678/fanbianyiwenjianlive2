package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ProcessingSurface$fleJ7Fv2BvhRan9diypF10B_VWk implements Runnable {
    private final /* synthetic */ ProcessingSurface f$0;

    public /* synthetic */ -$$Lambda$ProcessingSurface$fleJ7Fv2BvhRan9diypF10B_VWk(ProcessingSurface processingSurface) {
        this.f$0 = processingSurface;
    }

    public final void run() {
        this.f$0.release();
    }
}
