package a.n;

import androidx.lifecycle.LiveData;

/* loaded from: classes.dex */
public class l<T> extends LiveData<T> {
    public void g(T t) {
        LiveData.a("setValue");
        this.f1775f++;
        this.f1773d = t;
        c(null);
    }
}
