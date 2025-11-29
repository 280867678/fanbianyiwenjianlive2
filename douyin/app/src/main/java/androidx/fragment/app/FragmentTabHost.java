package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.g;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    private final ArrayList<b> o0 = new ArrayList<>();
    private FrameLayout p0;
    private Context q0;
    private g r0;
    private int s0;
    private TabHost.OnTabChangeListener t0;
    private b u0;
    private boolean v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String o0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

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
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.o0 + g.f3195d;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.o0);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.o0 = parcel.readString();
        }
    }

    /* loaded from: classes.dex */
    static class a implements TabHost.TabContentFactory {

        /* renamed from: a  reason: collision with root package name */
        private final Context f1270a;

        public a(Context context) {
            this.f1270a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f1270a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final String f1271a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final Class<?> f1272b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final Bundle f1273c;

        /* renamed from: d  reason: collision with root package name */
        Fragment f1274d;

        b(@NonNull String str, @NonNull Class<?> cls, @Nullable Bundle bundle) {
            this.f1271a = str;
            this.f1272b = cls;
            this.f1273c = bundle;
        }
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, null);
        a(context, (AttributeSet) null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.s0 = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.o0.size();
        m mVar = null;
        for (int i = 0; i < size; i++) {
            b bVar = this.o0.get(i);
            bVar.f1274d = this.r0.a(bVar.f1271a);
            Fragment fragment = bVar.f1274d;
            if (fragment != null && !fragment.isDetached()) {
                if (bVar.f1271a.equals(currentTabTag)) {
                    this.u0 = bVar;
                } else {
                    if (mVar == null) {
                        mVar = this.r0.a();
                    }
                    mVar.b(bVar.f1274d);
                }
            }
        }
        this.v0 = true;
        m a2 = a(currentTabTag, mVar);
        if (a2 != null) {
            a2.f();
            this.r0.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0 = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.o0);
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String str) {
        m a2;
        if (this.v0 && (a2 = a(str, (m) null)) != null) {
            a2.f();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.t0;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.t0 = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private void a(Context context) {
        if (findViewById(16908307) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(16908307);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(16908305);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p0 = frameLayout2;
            this.p0.setId(this.s0);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Deprecated
    public void a(@NonNull Context context, @NonNull g gVar) {
        a(context);
        super.setup();
        this.q0 = context;
        this.r0 = gVar;
        a();
    }

    @Deprecated
    public void a(@NonNull Context context, @NonNull g gVar, int i) {
        a(context);
        super.setup();
        this.q0 = context;
        this.r0 = gVar;
        this.s0 = i;
        a();
        this.p0.setId(i);
        if (getId() == -1) {
            setId(16908306);
        }
    }

    private void a() {
        if (this.p0 == null) {
            this.p0 = (FrameLayout) findViewById(this.s0);
            if (this.p0 == null) {
                throw new IllegalStateException("No tab content FrameLayout found for id " + this.s0);
            }
        }
    }

    @Deprecated
    public void a(@NonNull TabHost.TabSpec tabSpec, @NonNull Class<?> cls, @Nullable Bundle bundle) {
        tabSpec.setContent(new a(this.q0));
        String tag = tabSpec.getTag();
        b bVar = new b(tag, cls, bundle);
        if (this.v0) {
            bVar.f1274d = this.r0.a(tag);
            Fragment fragment = bVar.f1274d;
            if (fragment != null && !fragment.isDetached()) {
                m a2 = this.r0.a();
                a2.b(bVar.f1274d);
                a2.f();
            }
        }
        this.o0.add(bVar);
        addTab(tabSpec);
    }

    @Nullable
    private m a(@Nullable String str, @Nullable m mVar) {
        Fragment fragment;
        b a2 = a(str);
        if (this.u0 != a2) {
            if (mVar == null) {
                mVar = this.r0.a();
            }
            b bVar = this.u0;
            if (!(bVar == null || (fragment = bVar.f1274d) == null)) {
                mVar.b(fragment);
            }
            if (a2 != null) {
                Fragment fragment2 = a2.f1274d;
                if (fragment2 == null) {
                    a2.f1274d = this.r0.d().a(this.q0.getClassLoader(), a2.f1272b.getName());
                    a2.f1274d.setArguments(a2.f1273c);
                    mVar.a(this.s0, a2.f1274d, a2.f1271a);
                } else {
                    mVar.a(fragment2);
                }
            }
            this.u0 = a2;
        }
        return mVar;
    }

    @Nullable
    private b a(String str) {
        int size = this.o0.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.o0.get(i);
            if (bVar.f1271a.equals(str)) {
                return bVar;
            }
        }
        return null;
    }
}
