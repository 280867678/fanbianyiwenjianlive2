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
    private final ArrayList<C0593b> f3276a = new ArrayList<>();

    /* renamed from: b */
    private Context f3277b;

    /* renamed from: c */
    private FragmentManager f3278c;

    /* renamed from: d */
    private int f3279d;

    /* renamed from: e */
    private TabHost.OnTabChangeListener f3280e;

    /* renamed from: f */
    private C0593b f3281f;

    /* renamed from: g */
    private boolean f3282g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.legacy.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    public static class C0591a extends View.BaseSavedState {
        public static final Parcelable.Creator<C0591a> CREATOR = new C0592a();

        /* renamed from: a */
        String f3283a;

        /* renamed from: androidx.legacy.app.FragmentTabHost$a$a */
        /* loaded from: classes.dex */
        static class C0592a implements Parcelable.Creator<C0591a> {
            C0592a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0591a createFromParcel(Parcel parcel) {
                return new C0591a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0591a[] newArray(int i) {
                return new C0591a[i];
            }
        }

        C0591a(Parcel parcel) {
            super(parcel);
            this.f3283a = parcel.readString();
        }

        C0591a(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f3283a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f3283a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.legacy.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0593b {

        /* renamed from: a */
        final String f3284a;

        /* renamed from: b */
        final Class<?> f3285b;

        /* renamed from: c */
        final Bundle f3286c;

        /* renamed from: d */
        Fragment f3287d;
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        m3218b(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3218b(context, attributeSet);
    }

    /* renamed from: a */
    private FragmentTransaction m3217a(String str, FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        C0593b c0593b = null;
        for (int i = 0; i < this.f3276a.size(); i++) {
            C0593b c0593b2 = this.f3276a.get(i);
            if (c0593b2.f3284a.equals(str)) {
                c0593b = c0593b2;
            }
        }
        if (c0593b == null) {
            throw new IllegalStateException("No tab known for tag " + str);
        }
        if (this.f3281f != c0593b) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f3278c.beginTransaction();
            }
            C0593b c0593b3 = this.f3281f;
            if (c0593b3 != null && (fragment = c0593b3.f3287d) != null) {
                fragmentTransaction.detach(fragment);
            }
            Fragment fragment2 = c0593b.f3287d;
            if (fragment2 == null) {
                Fragment instantiate = Fragment.instantiate(this.f3277b, c0593b.f3285b.getName(), c0593b.f3286c);
                c0593b.f3287d = instantiate;
                fragmentTransaction.add(this.f3279d, instantiate, c0593b.f3284a);
            } else {
                fragmentTransaction.attach(fragment2);
            }
            this.f3281f = c0593b;
        }
        return fragmentTransaction;
    }

    /* renamed from: b */
    private void m3218b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f3279d = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        FragmentTransaction fragmentTransaction = null;
        for (int i = 0; i < this.f3276a.size(); i++) {
            C0593b c0593b = this.f3276a.get(i);
            Fragment findFragmentByTag = this.f3278c.findFragmentByTag(c0593b.f3284a);
            c0593b.f3287d = findFragmentByTag;
            if (findFragmentByTag != null && !findFragmentByTag.isDetached()) {
                if (c0593b.f3284a.equals(currentTabTag)) {
                    this.f3281f = c0593b;
                } else {
                    if (fragmentTransaction == null) {
                        fragmentTransaction = this.f3278c.beginTransaction();
                    }
                    fragmentTransaction.detach(c0593b.f3287d);
                }
            }
        }
        this.f3282g = true;
        FragmentTransaction m3217a = m3217a(currentTabTag, fragmentTransaction);
        if (m3217a != null) {
            m3217a.commit();
            this.f3278c.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3282g = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0591a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0591a c0591a = (C0591a) parcelable;
        super.onRestoreInstanceState(c0591a.getSuperState());
        setCurrentTabByTag(c0591a.f3283a);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        C0591a c0591a = new C0591a(super.onSaveInstanceState());
        c0591a.f3283a = getCurrentTabTag();
        return c0591a;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        FragmentTransaction m3217a;
        if (this.f3282g && (m3217a = m3217a(str, null)) != null) {
            m3217a.commit();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f3280e;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f3280e = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
