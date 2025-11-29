package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class PagerAdapter {

    /* renamed from: a */
    public final DataSetObservable f6326a = new DataSetObservable();

    /* renamed from: b */
    public DataSetObserver f6327b;

    /* renamed from: a */
    public abstract int mo8677a();

    /* renamed from: a */
    public int mo8665a(@NonNull Object obj) {
        return -1;
    }

    @NonNull
    /* renamed from: a */
    public Object mo8667a(@NonNull ViewGroup viewGroup, int i) {
        return m36281a((View) viewGroup, i);
    }

    /* renamed from: a */
    public void mo36283a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Deprecated
    /* renamed from: a */
    public void m36282a(@NonNull View view) {
    }

    /* renamed from: a */
    public abstract boolean mo8668a(@NonNull View view, @NonNull Object obj);

    @Nullable
    /* renamed from: b */
    public Parcelable mo36278b() {
        return null;
    }

    @Deprecated
    /* renamed from: b */
    public void m36276b(@NonNull View view) {
    }

    @Deprecated
    /* renamed from: b */
    public void m36275b(@NonNull View view, int i, @NonNull Object obj) {
    }

    /* renamed from: b */
    public void mo36274b(@NonNull ViewGroup viewGroup) {
        m36276b((View) viewGroup);
    }

    @Nullable
    /* renamed from: c */
    public CharSequence mo31592c(int i) {
        return null;
    }

    /* renamed from: c */
    public void m36272c(@NonNull DataSetObserver dataSetObserver) {
        this.f6326a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: d */
    public float m36271d(int i) {
        return 1.0f;
    }

    /* renamed from: a */
    public void mo8666a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m36280a((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void mo36273b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m36275b((View) viewGroup, i, obj);
    }

    /* renamed from: a */
    public void mo36279a(@NonNull ViewGroup viewGroup) {
        m36282a((View) viewGroup);
    }

    /* renamed from: b */
    public void m36277b(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f6327b = dataSetObserver;
        }
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Object m36281a(@NonNull View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    /* renamed from: a */
    public void m36280a(@NonNull View view, int i, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: a */
    public void mo8676a(@NonNull DataSetObserver dataSetObserver) {
        this.f6326a.registerObserver(dataSetObserver);
    }
}
