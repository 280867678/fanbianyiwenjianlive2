package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: PagerAdapter.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: c  reason: collision with root package name */
    public static final int f2135c = -1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f2136d = -2;

    /* renamed from: a  reason: collision with root package name */
    private final DataSetObservable f2137a = new DataSetObservable();

    /* renamed from: b  reason: collision with root package name */
    private DataSetObserver f2138b;

    public abstract int a();

    public int a(@NonNull Object obj) {
        return -1;
    }

    @Nullable
    public CharSequence a(int i) {
        return null;
    }

    @NonNull
    public Object a(@NonNull ViewGroup viewGroup, int i) {
        return a((View) viewGroup, i);
    }

    public void a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Deprecated
    public void a(@NonNull View view) {
    }

    public abstract boolean a(@NonNull View view, @NonNull Object obj);

    public float b(int i) {
        return 1.0f;
    }

    @Deprecated
    public void b(@NonNull View view) {
    }

    @Deprecated
    public void b(@NonNull View view, int i, @NonNull Object obj) {
    }

    public void b(@NonNull ViewGroup viewGroup) {
        b((View) viewGroup);
    }

    @Nullable
    public Parcelable c() {
        return null;
    }

    public void c(@NonNull DataSetObserver dataSetObserver) {
        this.f2137a.unregisterObserver(dataSetObserver);
    }

    public void a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        a((View) viewGroup, i, obj);
    }

    public void b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        b((View) viewGroup, i, obj);
    }

    public void a(@NonNull ViewGroup viewGroup) {
        a((View) viewGroup);
    }

    public void b() {
        synchronized (this) {
            if (this.f2138b != null) {
                this.f2138b.onChanged();
            }
        }
        this.f2137a.notifyChanged();
    }

    @NonNull
    @Deprecated
    public Object a(@NonNull View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void a(@NonNull View view, int i, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void a(@NonNull DataSetObserver dataSetObserver) {
        this.f2137a.registerObserver(dataSetObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f2138b = dataSetObserver;
        }
    }
}
