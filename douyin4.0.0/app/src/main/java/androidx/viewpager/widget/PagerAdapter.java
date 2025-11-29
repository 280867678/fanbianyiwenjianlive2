package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.viewpager.widget.a */
/* loaded from: classes.dex */
public abstract class PagerAdapter {

    /* renamed from: c */
    public static final int f9306c = -1;

    /* renamed from: d */
    public static final int f9307d = -2;

    /* renamed from: a */
    private final DataSetObservable f9308a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f9309b;

    /* renamed from: a */
    public int mo26530a(@NonNull Object obj) {
        return -1;
    }

    @Nullable
    /* renamed from: a */
    public Parcelable mo35090a() {
        return null;
    }

    /* renamed from: a */
    public void mo35088a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Deprecated
    /* renamed from: a */
    public void m35087a(@NonNull View view) {
    }

    /* renamed from: a */
    public abstract boolean mo6278a(@NonNull View view, @NonNull Object obj);

    /* renamed from: b */
    public abstract int mo6275b();

    @Deprecated
    /* renamed from: b */
    public void m35082b(@NonNull View view) {
    }

    @Deprecated
    /* renamed from: b */
    public void m35081b(@NonNull View view, int i, @NonNull Object obj) {
    }

    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return null;
    }

    /* renamed from: d */
    public float m35077d(int i) {
        return 1.0f;
    }

    /* renamed from: a */
    public void mo35084a(@NonNull ViewGroup viewGroup) {
        m35087a((View) viewGroup);
    }

    @NonNull
    /* renamed from: a */
    public Object mo6277a(@NonNull ViewGroup viewGroup, int i) {
        return m35086a((View) viewGroup, i);
    }

    /* renamed from: a */
    public void mo6276a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m35085a((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void mo10087b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m35081b((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void mo35080b(@NonNull ViewGroup viewGroup) {
        m35082b((View) viewGroup);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Object m35086a(@NonNull View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    /* renamed from: a */
    public void m35085a(@NonNull View view, int i, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: c */
    public void m35079c() {
        synchronized (this) {
            if (this.f9309b != null) {
                this.f9309b.onChanged();
            }
        }
        this.f9308a.notifyChanged();
    }

    /* renamed from: a */
    public void m35089a(@NonNull DataSetObserver dataSetObserver) {
        this.f9308a.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public void m35083b(@NonNull DataSetObserver dataSetObserver) {
        this.f9308a.unregisterObserver(dataSetObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m35078c(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f9309b = dataSetObserver;
        }
    }
}
