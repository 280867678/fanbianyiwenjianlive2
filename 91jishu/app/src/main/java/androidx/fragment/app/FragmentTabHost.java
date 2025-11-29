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
    private final ArrayList<C0537b> f3021a = new ArrayList<>();

    /* renamed from: b */
    private Context f3022b;

    /* renamed from: c */
    private AbstractC0557j f3023c;

    /* renamed from: d */
    private int f3024d;

    /* renamed from: e */
    private TabHost.OnTabChangeListener f3025e;

    /* renamed from: f */
    private C0537b f3026f;

    /* renamed from: g */
    private boolean f3027g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    public static class C0535a extends View.BaseSavedState {
        public static final Parcelable.Creator<C0535a> CREATOR = new C0536a();

        /* renamed from: a */
        String f3028a;

        /* renamed from: androidx.fragment.app.FragmentTabHost$a$a */
        /* loaded from: classes.dex */
        static class C0536a implements Parcelable.Creator<C0535a> {
            C0536a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0535a createFromParcel(Parcel parcel) {
                return new C0535a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0535a[] newArray(int i) {
                return new C0535a[i];
            }
        }

        C0535a(Parcel parcel) {
            super(parcel);
            this.f3028a = parcel.readString();
        }

        C0535a(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f3028a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f3028a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0537b {

        /* renamed from: a */
        final String f3029a;

        /* renamed from: b */
        final Class<?> f3030b;

        /* renamed from: c */
        final Bundle f3031c;

        /* renamed from: d */
        Fragment f3032d;
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        m24320c(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m24320c(context, attributeSet);
    }

    /* renamed from: a */
    private AbstractC0579r m24322a(String str, AbstractC0579r abstractC0579r) {
        Fragment fragment;
        C0537b m24321b = m24321b(str);
        if (this.f3026f != m24321b) {
            if (abstractC0579r == null) {
                abstractC0579r = this.f3023c.m24163i();
            }
            C0537b c0537b = this.f3026f;
            if (c0537b != null && (fragment = c0537b.f3032d) != null) {
                abstractC0579r.mo24054l(fragment);
            }
            if (m24321b != null) {
                Fragment fragment2 = m24321b.f3032d;
                if (fragment2 == null) {
                    Fragment mo24126a = this.f3023c.m24166g0().mo24126a(this.f3022b.getClassLoader(), m24321b.f3030b.getName());
                    m24321b.f3032d = mo24126a;
                    mo24126a.setArguments(m24321b.f3031c);
                    abstractC0579r.m24063c(this.f3024d, m24321b.f3032d, m24321b.f3029a);
                } else {
                    abstractC0579r.m24059g(fragment2);
                }
            }
            this.f3026f = m24321b;
        }
        return abstractC0579r;
    }

    /* renamed from: b */
    private C0537b m24321b(String str) {
        int size = this.f3021a.size();
        for (int i = 0; i < size; i++) {
            C0537b c0537b = this.f3021a.get(i);
            if (c0537b.f3029a.equals(str)) {
                return c0537b;
            }
        }
        return null;
    }

    /* renamed from: c */
    private void m24320c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f3024d = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f3021a.size();
        AbstractC0579r abstractC0579r = null;
        for (int i = 0; i < size; i++) {
            C0537b c0537b = this.f3021a.get(i);
            Fragment m24186Y = this.f3023c.m24186Y(c0537b.f3029a);
            c0537b.f3032d = m24186Y;
            if (m24186Y != null && !m24186Y.isDetached()) {
                if (c0537b.f3029a.equals(currentTabTag)) {
                    this.f3026f = c0537b;
                } else {
                    if (abstractC0579r == null) {
                        abstractC0579r = this.f3023c.m24163i();
                    }
                    abstractC0579r.mo24054l(c0537b.f3032d);
                }
            }
        }
        this.f3027g = true;
        AbstractC0579r m24322a = m24322a(currentTabTag, abstractC0579r);
        if (m24322a != null) {
            m24322a.mo24058h();
            this.f3023c.m24194U();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3027g = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof C0535a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0535a c0535a = (C0535a) parcelable;
        super.onRestoreInstanceState(c0535a.getSuperState());
        setCurrentTabByTag(c0535a.f3028a);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        C0535a c0535a = new C0535a(super.onSaveInstanceState());
        c0535a.f3028a = getCurrentTabTag();
        return c0535a;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        AbstractC0579r m24322a;
        if (this.f3027g && (m24322a = m24322a(str, null)) != null) {
            m24322a.mo24058h();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f3025e;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f3025e = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
