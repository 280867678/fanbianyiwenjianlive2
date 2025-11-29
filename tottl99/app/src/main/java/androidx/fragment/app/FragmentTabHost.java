package androidx.fragment.app;

import android.annotation.SuppressLint;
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
    private final ArrayList<C0526b> f3020a = new ArrayList<>();

    /* renamed from: b */
    private Context f3021b;

    /* renamed from: c */
    private AbstractC0546j f3022c;

    /* renamed from: d */
    private int f3023d;

    /* renamed from: e */
    private TabHost.OnTabChangeListener f3024e;

    /* renamed from: f */
    private C0526b f3025f;

    /* renamed from: g */
    private boolean f3026g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    public static class C0524a extends View.BaseSavedState {
        public static final Parcelable.Creator<C0524a> CREATOR = new C0525a();

        /* renamed from: a */
        String f3027a;

        /* renamed from: androidx.fragment.app.FragmentTabHost$a$a */
        /* loaded from: classes.dex */
        static class C0525a implements Parcelable.Creator<C0524a> {
            C0525a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0524a createFromParcel(Parcel parcel) {
                return new C0524a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0524a[] newArray(int i) {
                return new C0524a[i];
            }
        }

        C0524a(Parcel parcel) {
            super(parcel);
            this.f3027a = parcel.readString();
        }

        C0524a(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f3027a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f3027a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0526b {

        /* renamed from: a */
        final String f3028a;

        /* renamed from: b */
        final Class<?> f3029b;

        /* renamed from: c */
        final Bundle f3030c;

        /* renamed from: d */
        Fragment f3031d;
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        m2834c(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2834c(context, attributeSet);
    }

    /* renamed from: a */
    private AbstractC0568r m2832a(String str, AbstractC0568r abstractC0568r) {
        Fragment fragment;
        C0526b m2833b = m2833b(str);
        if (this.f3025f != m2833b) {
            if (abstractC0568r == null) {
                abstractC0568r = this.f3022c.mo3359i();
            }
            C0526b c0526b = this.f3025f;
            if (c0526b != null && (fragment = c0526b.f3031d) != null) {
                abstractC0568r.mo3237l(fragment);
            }
            if (m2833b != null) {
                Fragment fragment2 = m2833b.f3031d;
                if (fragment2 == null) {
                    Fragment mo3290a = this.f3022c.mo3356g0().mo3290a(this.f3021b.getClassLoader(), m2833b.f3029b.getName());
                    m2833b.f3031d = mo3290a;
                    mo3290a.setArguments(m2833b.f3030c);
                    abstractC0568r.mo3470c(this.f3023d, m2833b.f3031d, m2833b.f3028a);
                } else {
                    abstractC0568r.mo3474g(fragment2);
                }
            }
            this.f3025f = m2833b;
        }
        return abstractC0568r;
    }

    /* renamed from: b */
    private C0526b m2833b(String str) {
        int size = this.f3020a.size();
        for (int i = 0; i < size; i++) {
            C0526b c0526b = this.f3020a.get(i);
            if (c0526b.f3028a.equals(str)) {
                return c0526b;
            }
        }
        return null;
    }

    /* renamed from: c */
    private void m2834c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f3023d = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f3020a.size();
        AbstractC0568r abstractC0568r = null;
        for (int i = 0; i < size; i++) {
            C0526b c0526b = this.f3020a.get(i);
            Fragment mo3345Y = this.f3022c.mo3345Y(c0526b.f3028a);
            c0526b.f3031d = mo3345Y;
            if (mo3345Y != null && !mo3345Y.isDetached()) {
                if (c0526b.f3028a.equals(currentTabTag)) {
                    this.f3025f = c0526b;
                } else {
                    if (abstractC0568r == null) {
                        abstractC0568r = this.f3022c.mo3359i();
                    }
                    abstractC0568r.mo3237l(c0526b.f3031d);
                }
            }
        }
        this.f3026g = true;
        AbstractC0568r m2832a = m2832a(currentTabTag, abstractC0568r);
        if (m2832a != null) {
            m2832a.mo3233h();
            this.f3022c.mo3338U();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3026g = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof C0524a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0524a c0524a = (C0524a) parcelable;
        super.onRestoreInstanceState(c0524a.getSuperState());
        setCurrentTabByTag(c0524a.f3027a);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        C0524a c0524a = new C0524a(super.onSaveInstanceState());
        c0524a.f3027a = getCurrentTabTag();
        return c0524a;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        AbstractC0568r m2832a;
        if (this.f3026g && (m2832a = m2832a(str, null)) != null) {
            m2832a.mo3233h();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f3024e;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f3024e = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
