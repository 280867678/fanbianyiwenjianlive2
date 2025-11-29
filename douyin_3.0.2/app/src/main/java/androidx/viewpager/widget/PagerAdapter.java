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
    public static final int f7920c = -1;

    /* renamed from: d */
    public static final int f7921d = -2;

    /* renamed from: a */
    private final DataSetObservable f7922a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f7923b;

    /* renamed from: a */
    public int mo23847a(@NonNull Object obj) {
        return -1;
    }

    @Nullable
    /* renamed from: a */
    public Parcelable mo31105a() {
        return null;
    }

    /* renamed from: a */
    public void mo31103a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Deprecated
    /* renamed from: a */
    public void m31102a(@NonNull View view) {
    }

    /* renamed from: a */
    public abstract boolean mo4054a(@NonNull View view, @NonNull Object obj);

    /* renamed from: b */
    public abstract int mo4051b();

    @Deprecated
    /* renamed from: b */
    public void m31097b(@NonNull View view) {
    }

    @Deprecated
    /* renamed from: b */
    public void m31096b(@NonNull View view, int i, @NonNull Object obj) {
    }

    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return null;
    }

    /* renamed from: d */
    public float m31092d(int i) {
        return 1.0f;
    }

    /* renamed from: a */
    public void mo31099a(@NonNull ViewGroup viewGroup) {
        m31102a((View) viewGroup);
    }

    @NonNull
    /* renamed from: a */
    public Object mo4053a(@NonNull ViewGroup viewGroup, int i) {
        return m31101a((View) viewGroup, i);
    }

    /* renamed from: a */
    public void mo4052a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m31100a((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void mo8465b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        m31096b((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void mo31095b(@NonNull ViewGroup viewGroup) {
        m31097b((View) viewGroup);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Object m31101a(@NonNull View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    /* renamed from: a */
    public void m31100a(@NonNull View view, int i, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: c */
    public void m31094c() {
        synchronized (this) {
            if (this.f7923b != null) {
                this.f7923b.onChanged();
            }
        }
        this.f7922a.notifyChanged();
    }

    /* renamed from: a */
    public void m31104a(@NonNull DataSetObserver dataSetObserver) {
        this.f7922a.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public void m31098b(@NonNull DataSetObserver dataSetObserver) {
        this.f7922a.unregisterObserver(dataSetObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m31093c(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f7923b = dataSetObserver;
        }
    }
}
