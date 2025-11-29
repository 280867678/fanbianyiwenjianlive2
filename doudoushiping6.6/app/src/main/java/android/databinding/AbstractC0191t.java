package android.databinding;

import java.util.List;

/* renamed from: android.databinding.t */
/* loaded from: classes3.dex */
public interface AbstractC0191t<T> extends List<T> {

    /* renamed from: android.databinding.t$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0192a<T extends AbstractC0191t> {
        /* renamed from: a */
        public abstract void mo72258a(T t);

        /* renamed from: a */
        public abstract void mo72257a(T t, int i, int i2);

        /* renamed from: a */
        public abstract void mo72256a(T t, int i, int i2, int i3);

        /* renamed from: b */
        public abstract void mo72255b(T t, int i, int i2);

        /* renamed from: c */
        public abstract void mo72254c(T t, int i, int i2);
    }

    void addOnListChangedCallback(AbstractC0192a<? extends AbstractC0191t<T>> aVar);

    void removeOnListChangedCallback(AbstractC0192a<? extends AbstractC0191t<T>> aVar);
}
