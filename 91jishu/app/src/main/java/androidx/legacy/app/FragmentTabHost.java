package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TabHost;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    private final ArrayList<C0604b> f3277a = new ArrayList<>();

    /* renamed from: b */
    private Context f3278b;

    /* renamed from: c */
    private FragmentManager f3279c;

    /* renamed from: d */
    private int f3280d;

    /* renamed from: e */
    private TabHost.OnTabChangeListener f3281e;

    /* renamed from: f */
    private C0604b f3282f;

    /* renamed from: g */
    private boolean f3283g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.legacy.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    public static class C0602a extends View.BaseSavedState {
        public static final Parcelable.Creator<C0602a> CREATOR = new C0603a();

        /* renamed from: a */
        String f3284a;

        /* renamed from: androidx.legacy.app.FragmentTabHost$a$a */
        /* loaded from: classes.dex */
        static class C0603a implements Parcelable.Creator<C0602a> {
            C0603a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0602a createFromParcel(Parcel parcel) {
                return new C0602a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0602a[] newArray(int i) {
                return new C0602a[i];
            }
        }

        C0602a(Parcel parcel) {
            super(parcel);
            this.f3284a = parcel.readString();
        }

        C0602a(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f3284a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f3284a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.legacy.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0604b {

        /* renamed from: a */
        final String f3285a;

        /* renamed from: b */
        final Class<?> f3286b;

        /* renamed from: c */
        final Bundle f3287c;

        /* renamed from: d */
        Fragment f3288d;
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        m23997b(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m23997b(context, attributeSet);
    }

    /* renamed from: a */
    private FragmentTransaction m23998a(String str, FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        C0604b c0604b = null;
        for (int i = 0; i < this.f3277a.size(); i++) {
            C0604b c0604b2 = this.f3277a.get(i);
            if (c0604b2.f3285a.equals(str)) {
                c0604b = c0604b2;
            }
        }
        if (c0604b == null) {
            throw new IllegalStateException("No tab known for tag " + str);
        }
        if (this.f3282f != c0604b) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f3279c.beginTransaction();
            }
            C0604b c0604b3 = this.f3282f;
            if (c0604b3 != null && (fragment = c0604b3.f3288d) != null) {
                fragmentTransaction.detach(fragment);
            }
            Fragment fragment2 = c0604b.f3288d;
            if (fragment2 == null) {
                Fragment instantiate = Fragment.instantiate(this.f3278b, c0604b.f3286b.getName(), c0604b.f3287c);
                c0604b.f3288d = instantiate;
                fragmentTransaction.add(this.f3280d, instantiate, c0604b.f3285a);
            } else {
                fragmentTransaction.attach(fragment2);
            }
            this.f3282f = c0604b;
        }
        return fragmentTransaction;
    }

    /* renamed from: b */
    private void m23997b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f3280d = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        FragmentTransaction fragmentTransaction = null;
        for (int i = 0; i < this.f3277a.size(); i++) {
            C0604b c0604b = this.f3277a.get(i);
            Fragment findFragmentByTag = this.f3279c.findFragmentByTag(c0604b.f3285a);
            c0604b.f3288d = findFragmentByTag;
            if (findFragmentByTag != null && !findFragmentByTag.isDetached()) {
                if (c0604b.f3285a.equals(currentTabTag)) {
                    this.f3282f = c0604b;
                } else {
                    if (fragmentTransaction == null) {
                        fragmentTransaction = this.f3279c.beginTransaction();
                    }
                    fragmentTransaction.detach(c0604b.f3288d);
                }
            }
        }
        this.f3283g = true;
        FragmentTransaction m23998a = m23998a(currentTabTag, fragmentTransaction);
        if (m23998a != null) {
            m23998a.commit();
            this.f3279c.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3283g = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0602a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0602a c0602a = (C0602a) parcelable;
        super.onRestoreInstanceState(c0602a.getSuperState());
        setCurrentTabByTag(c0602a.f3284a);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        C0602a c0602a = new C0602a(super.onSaveInstanceState());
        c0602a.f3284a = getCurrentTabTag();
        return c0602a;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        FragmentTransaction m23998a;
        if (this.f3283g && (m23998a = m23998a(str, null)) != null) {
            m23998a.commit();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f3281e;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f3281e = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
