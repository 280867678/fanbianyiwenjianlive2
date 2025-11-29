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
import com.alipay.sdk.util.C1705g;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    private final ArrayList<C0709b> f6442a = new ArrayList<>();

    /* renamed from: b */
    private FrameLayout f6443b;

    /* renamed from: c */
    private Context f6444c;

    /* renamed from: d */
    private FragmentManager f6445d;

    /* renamed from: e */
    private int f6446e;

    /* renamed from: f */
    private TabHost.OnTabChangeListener f6447f;

    /* renamed from: g */
    private C0709b f6448g;

    /* renamed from: h */
    private boolean f6449h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0709b {
        @NonNull

        /* renamed from: a */
        final String f6452a;
        @NonNull

        /* renamed from: b */
        final Class<?> f6453b;
        @Nullable

        /* renamed from: c */
        final Bundle f6454c;

        /* renamed from: d */
        Fragment f6455d;

        C0709b(@NonNull String str, @NonNull Class<?> cls, @Nullable Bundle bundle) {
            this.f6452a = str;
            this.f6453b = cls;
            this.f6454c = bundle;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    static class C0708a implements TabHost.TabContentFactory {

        /* renamed from: a */
        private final Context f6451a;

        public C0708a(Context context) {
            this.f6451a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f6451a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.fragment.app.FragmentTabHost.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        String f6450a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f6450a = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f6450a);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f6450a + C1705g.f11538d;
        }
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, null);
        m37787a(context, (AttributeSet) null);
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m37787a(context, attributeSet);
    }

    /* renamed from: a */
    private void m37787a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f6446e = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    /* renamed from: a */
    private void m37788a(Context context) {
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
            this.f6443b = frameLayout2;
            this.f6443b.setId(this.f6446e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    /* renamed from: a */
    public void m37786a(@NonNull Context context, @NonNull FragmentManager gVar) {
        m37788a(context);
        super.setup();
        this.f6444c = context;
        this.f6445d = gVar;
        m37789a();
    }

    @Deprecated
    /* renamed from: a */
    public void m37785a(@NonNull Context context, @NonNull FragmentManager gVar, int i) {
        m37788a(context);
        super.setup();
        this.f6444c = context;
        this.f6445d = gVar;
        this.f6446e = i;
        m37789a();
        this.f6443b.setId(i);
        if (getId() == -1) {
            setId(16908306);
        }
    }

    /* renamed from: a */
    private void m37789a() {
        if (this.f6443b == null) {
            this.f6443b = (FrameLayout) findViewById(this.f6446e);
            if (this.f6443b == null) {
                throw new IllegalStateException("No tab content FrameLayout found for id " + this.f6446e);
            }
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f6447f = onTabChangeListener;
    }

    @Deprecated
    /* renamed from: a */
    public void m37784a(@NonNull TabHost.TabSpec tabSpec, @NonNull Class<?> cls, @Nullable Bundle bundle) {
        tabSpec.setContent(new C0708a(this.f6444c));
        String tag = tabSpec.getTag();
        C0709b bVar = new C0709b(tag, cls, bundle);
        if (this.f6449h) {
            bVar.f6455d = this.f6445d.mo37644a(tag);
            if (bVar.f6455d != null && !bVar.f6455d.isDetached()) {
                FragmentTransaction a = this.f6445d.mo37677a();
                a.mo37510d(bVar.f6455d);
                a.mo37504g();
            }
        }
        this.f6442a.add(bVar);
        addTab(tabSpec);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f6442a.size();
        FragmentTransaction mVar = null;
        for (int i = 0; i < size; i++) {
            C0709b bVar = this.f6442a.get(i);
            bVar.f6455d = this.f6445d.mo37644a(bVar.f6452a);
            if (bVar.f6455d != null && !bVar.f6455d.isDetached()) {
                if (bVar.f6452a.equals(currentTabTag)) {
                    this.f6448g = bVar;
                } else {
                    if (mVar == null) {
                        mVar = this.f6445d.mo37677a();
                    }
                    mVar.mo37510d(bVar.f6455d);
                }
            }
        }
        this.f6449h = true;
        FragmentTransaction a = m37782a(currentTabTag, mVar);
        if (a != null) {
            a.mo37504g();
            this.f6445d.mo37618c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6449h = false;
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6450a = getCurrentTabTag();
        return savedState;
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
        setCurrentTabByTag(savedState.f6450a);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String str) {
        FragmentTransaction a;
        if (this.f6449h && (a = m37782a(str, (FragmentTransaction) null)) != null) {
            a.mo37504g();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f6447f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Nullable
    /* renamed from: a */
    private FragmentTransaction m37782a(@Nullable String str, @Nullable FragmentTransaction mVar) {
        C0709b a = m37783a(str);
        if (this.f6448g != a) {
            if (mVar == null) {
                mVar = this.f6445d.mo37677a();
            }
            C0709b bVar = this.f6448g;
            if (!(bVar == null || bVar.f6455d == null)) {
                mVar.mo37510d(this.f6448g.f6455d);
            }
            if (a != null) {
                if (a.f6455d == null) {
                    a.f6455d = this.f6445d.mo37589j().mo37556c(this.f6444c.getClassLoader(), a.f6453b.getName());
                    a.f6455d.setArguments(a.f6454c);
                    mVar.m37528a(this.f6446e, a.f6455d, a.f6452a);
                } else {
                    mVar.m37505f(a.f6455d);
                }
            }
            this.f6448g = a;
        }
        return mVar;
    }

    @Nullable
    /* renamed from: a */
    private C0709b m37783a(String str) {
        int size = this.f6442a.size();
        for (int i = 0; i < size; i++) {
            C0709b bVar = this.f6442a.get(i);
            if (bVar.f6452a.equals(str)) {
                return bVar;
            }
        }
        return null;
    }
}
