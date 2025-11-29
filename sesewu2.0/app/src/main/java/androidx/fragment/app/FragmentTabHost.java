package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TabHost;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p768y0.FragmentTransaction;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    public final ArrayList<C0135b> f938a = new ArrayList<>();

    /* renamed from: b */
    public int f939b;

    /* renamed from: c */
    public TabHost.OnTabChangeListener f940c;

    /* renamed from: d */
    public boolean f941d;

    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    public static class C0133a extends View.BaseSavedState {
        public static final Parcelable.Creator<C0133a> CREATOR = new C0134a();

        /* renamed from: a */
        public String f942a;

        /* renamed from: androidx.fragment.app.FragmentTabHost$a$a */
        /* loaded from: classes.dex */
        public class C0134a implements Parcelable.Creator<C0133a> {
            @Override // android.os.Parcelable.Creator
            public C0133a createFromParcel(Parcel parcel) {
                return new C0133a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0133a[] newArray(int i) {
                return new C0133a[i];
            }
        }

        public C0133a(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("FragmentTabHost.SavedState{");
            T.append(Integer.toHexString(System.identityHashCode(this)));
            T.append(" curTab=");
            return outline.m3653M(T, this.f942a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f942a);
        }

        public C0133a(Parcel parcel) {
            super(parcel);
            this.f942a = parcel.readString();
        }
    }

    /* renamed from: androidx.fragment.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0135b {
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        m12275b(context, null);
    }

    /* renamed from: a */
    public final FragmentTransaction m12276a(String str, FragmentTransaction j0Var) {
        if (this.f938a.size() <= 0) {
            return null;
        }
        Objects.requireNonNull(this.f938a.get(0));
        throw null;
    }

    /* renamed from: b */
    public final void m12275b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f939b = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        if (this.f938a.size() <= 0) {
            this.f941d = true;
            FragmentTransaction a = m12276a(currentTabTag, null);
            if (a != null) {
                a.mo977c();
                throw null;
            }
            return;
        }
        Objects.requireNonNull(this.f938a.get(0));
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f941d = false;
    }

    @Override // android.view.View
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof C0133a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0133a aVar = (C0133a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setCurrentTabByTag(aVar.f942a);
    }

    @Override // android.view.View
    @Deprecated
    public Parcelable onSaveInstanceState() {
        C0133a aVar = new C0133a(super.onSaveInstanceState());
        aVar.f942a = getCurrentTabTag();
        return aVar;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        FragmentTransaction a;
        if (this.f941d && (a = m12276a(str, null)) != null) {
            a.mo977c();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f940c;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f940c = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12275b(context, attributeSet);
    }
}
