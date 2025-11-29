package android.arch.lifecycle;

/* renamed from: android.arch.lifecycle.n */
/* loaded from: classes.dex */
public class ViewModelProvider {

    /* renamed from: a */
    private final AbstractC0019a f77a;

    /* renamed from: b */
    private final ViewModelStore f78b;

    /* compiled from: ViewModelProvider.java */
    /* renamed from: android.arch.lifecycle.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC0019a {
        /* renamed from: a */
        <T extends ViewModel> T mo24877a(Class<T> cls);
    }

    public ViewModelProvider(ViewModelStore oVar, AbstractC0019a aVar) {
        this.f77a = aVar;
        this.f78b = oVar;
    }

    /* renamed from: a */
    public <T extends ViewModel> T m26191a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m26190a("android.arch.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* renamed from: a */
    public <T extends ViewModel> T m26190a(String str, Class<T> cls) {
        T t = (T) this.f78b.m26188a(str);
        if (cls.isInstance(t)) {
            return t;
        }
        T t2 = (T) this.f77a.mo24877a(cls);
        this.f78b.m26187a(str, t2);
        return t2;
    }
}
