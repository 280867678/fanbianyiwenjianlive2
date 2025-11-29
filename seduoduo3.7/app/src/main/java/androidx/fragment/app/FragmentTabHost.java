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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    public final ArrayList<TabInfo> f4420a = new ArrayList<>();

    /* renamed from: b */
    public Context f4421b;

    /* renamed from: c */
    public FragmentManager f4422c;

    /* renamed from: d */
    public int f4423d;

    /* renamed from: e */
    public TabHost.OnTabChangeListener f4424e;

    /* renamed from: f */
    public TabInfo f4425f;

    /* renamed from: g */
    public boolean f4426g;

    /* loaded from: classes.dex */
    static class DummyTabFactory implements TabHost.TabContentFactory {

        /* renamed from: a */
        public final Context f4427a;

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f4427a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.fragment.app.FragmentTabHost.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public String f4428a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f4428a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f4428a);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f4428a = parcel.readString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TabInfo {
        @NonNull

        /* renamed from: a */
        public final String f4429a;
        @NonNull

        /* renamed from: b */
        public final Class<?> f4430b;
        @Nullable

        /* renamed from: c */
        public final Bundle f4431c;

        /* renamed from: d */
        public Fragment f4432d;
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, null);
        m38388a(context, (AttributeSet) null);
    }

    /* renamed from: a */
    public final void m38388a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f4423d = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f4420a.size();
        FragmentTransaction fragmentTransaction = null;
        for (int i = 0; i < size; i++) {
            TabInfo tabInfo = this.f4420a.get(i);
            tabInfo.f4432d = this.f4422c.m38532c(tabInfo.f4429a);
            Fragment fragment = tabInfo.f4432d;
            if (fragment != null && !fragment.m38789W()) {
                if (tabInfo.f4429a.equals(currentTabTag)) {
                    this.f4425f = tabInfo;
                } else {
                    if (fragmentTransaction == null) {
                        fragmentTransaction = this.f4422c.m38549b();
                    }
                    fragmentTransaction.mo38371b(tabInfo.f4432d);
                }
            }
        }
        this.f4426g = true;
        FragmentTransaction a = m38386a(currentTabTag, fragmentTransaction);
        if (a != null) {
            a.mo38385a();
            this.f4422c.m38491u();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4426g = false;
    }

    @Override // android.view.View
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f4428a);
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4428a = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String str) {
        FragmentTransaction a;
        if (this.f4426g && (a = m38386a(str, (FragmentTransaction) null)) != null) {
            a.mo38385a();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f4424e;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f4424e = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m38388a(context, attributeSet);
    }

    @Nullable
    /* renamed from: a */
    public final FragmentTransaction m38386a(@Nullable String str, @Nullable FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        TabInfo a = m38387a(str);
        if (this.f4425f != a) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f4422c.m38549b();
            }
            TabInfo tabInfo = this.f4425f;
            if (!(tabInfo == null || (fragment = tabInfo.f4432d) == null)) {
                fragmentTransaction.mo38371b(fragment);
            }
            if (a != null) {
                Fragment fragment2 = a.f4432d;
                if (fragment2 == null) {
                    a.f4432d = this.f4422c.m38483y().mo38476a(this.f4421b.getClassLoader(), a.f4430b.getName());
                    a.f4432d.m38703m(a.f4431c);
                    fragmentTransaction.m38383a(this.f4423d, a.f4432d, a.f4429a);
                } else {
                    fragmentTransaction.m38380a(fragment2);
                }
            }
            this.f4425f = a;
        }
        return fragmentTransaction;
    }

    @Nullable
    /* renamed from: a */
    public final TabInfo m38387a(String str) {
        int size = this.f4420a.size();
        for (int i = 0; i < size; i++) {
            TabInfo tabInfo = this.f4420a.get(i);
            if (tabInfo.f4429a.equals(str)) {
                return tabInfo;
            }
        }
        return null;
    }
}
