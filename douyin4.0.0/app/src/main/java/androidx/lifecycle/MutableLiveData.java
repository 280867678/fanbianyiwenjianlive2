package androidx.lifecycle;

/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public class MutableLiveData<T> extends LiveData<T> {
    public MutableLiveData(T t) {
        super(t);
    }

    public MutableLiveData() {
    }

    @Override // androidx.lifecycle.LiveData
    /* renamed from: a */
    public void mo37125a(T t) {
        super.mo37125a((MutableLiveData<T>) t);
    }

    @Override // androidx.lifecycle.LiveData
    /* renamed from: b */
    public void mo37086b(T t) {
        super.mo37086b((MutableLiveData<T>) t);
    }
}
