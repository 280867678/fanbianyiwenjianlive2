package tencent.p052b1;

import androidx.lifecycle.LiveData;

/* renamed from: tencent.b1.l */
/* loaded from: classes.dex */
public class MutableLiveData<T> extends LiveData<T> {
    /* renamed from: g */
    public void mo9555g(T t) {
        LiveData.m12273a("setValue");
        this.f953g++;
        this.f951e = t;
        m12271c(null);
    }
}
