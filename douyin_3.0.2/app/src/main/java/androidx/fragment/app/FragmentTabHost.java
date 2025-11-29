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
import com.alipay.sdk.util.C1493g;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    private final ArrayList<C0574b> f4995a = new ArrayList<>();

    /* renamed from: b */
    private FrameLayout f4996b;

    /* renamed from: c */
    private Context f4997c;

    /* renamed from: d */
    private FragmentManager f4998d;

    /* renamed from: e */
    private int f4999e;

    /* renamed from: f */
    private TabHost.OnTabChangeListener f5000f;

    /* renamed from: g */
    private C0574b f5001g;

    /* renamed from: h */
    private boolean f5002h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTabHost$b */
    /* loaded from: classes.dex */
    public static final class C0574b {
        @NonNull

        /* renamed from: a */
        final String f5005a;
        @NonNull

        /* renamed from: b */
        final Class<?> f5006b;
        @Nullable

        /* renamed from: c */
        final Bundle f5007c;

        /* renamed from: d */
        Fragment f5008d;

        C0574b(@NonNull String str, @NonNull Class<?> cls, @Nullable Bundle bundle) {
            this.f5005a = str;
            this.f5006b = cls;
            this.f5007c = bundle;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    /* loaded from: classes.dex */
    static class C0573a implements TabHost.TabContentFactory {

        /* renamed from: a */
        private final Context f5004a;

        public C0573a(Context context) {
            this.f5004a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f5004a);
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
        String f5003a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f5003a = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f5003a);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f5003a + C1493g.f10008d;
        }
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, null);
        m34109a(context, (AttributeSet) null);
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m34109a(context, attributeSet);
    }

    /* renamed from: a */
    private void m34109a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f4999e = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    /* renamed from: a */
    private void m34110a(Context context) {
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
            this.f4996b = frameLayout2;
            this.f4996b.setId(this.f4999e);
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
    public void m34108a(@NonNull Context context, @NonNull FragmentManager gVar) {
        m34110a(context);
        super.setup();
        this.f4997c = context;
        this.f4998d = gVar;
        m34111a();
    }

    @Deprecated
    /* renamed from: a */
    public void m34107a(@NonNull Context context, @NonNull FragmentManager gVar, int i) {
        m34110a(context);
        super.setup();
        this.f4997c = context;
        this.f4998d = gVar;
        this.f4999e = i;
        m34111a();
        this.f4996b.setId(i);
        if (getId() == -1) {
            setId(16908306);
        }
    }

    /* renamed from: a */
    private void m34111a() {
        if (this.f4996b == null) {
            this.f4996b = (FrameLayout) findViewById(this.f4999e);
            if (this.f4996b == null) {
                throw new IllegalStateException("No tab content FrameLayout found for id " + this.f4999e);
            }
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f5000f = onTabChangeListener;
    }

    @Deprecated
    /* renamed from: a */
    public void m34106a(@NonNull TabHost.TabSpec tabSpec, @NonNull Class<?> cls, @Nullable Bundle bundle) {
        tabSpec.setContent(new C0573a(this.f4997c));
        String tag = tabSpec.getTag();
        C0574b bVar = new C0574b(tag, cls, bundle);
        if (this.f5002h) {
            bVar.f5008d = this.f4998d.mo33966a(tag);
            if (bVar.f5008d != null && !bVar.f5008d.isDetached()) {
                FragmentTransaction a = this.f4998d.mo33999a();
                a.mo33832d(bVar.f5008d);
                a.mo33826g();
            }
        }
        this.f4995a.add(bVar);
        addTab(tabSpec);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f4995a.size();
        FragmentTransaction mVar = null;
        for (int i = 0; i < size; i++) {
            C0574b bVar = this.f4995a.get(i);
            bVar.f5008d = this.f4998d.mo33966a(bVar.f5005a);
            if (bVar.f5008d != null && !bVar.f5008d.isDetached()) {
                if (bVar.f5005a.equals(currentTabTag)) {
                    this.f5001g = bVar;
                } else {
                    if (mVar == null) {
                        mVar = this.f4998d.mo33999a();
                    }
                    mVar.mo33832d(bVar.f5008d);
                }
            }
        }
        this.f5002h = true;
        FragmentTransaction a = m34104a(currentTabTag, mVar);
        if (a != null) {
            a.mo33826g();
            this.f4998d.mo33940c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5002h = false;
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5003a = getCurrentTabTag();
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
        setCurrentTabByTag(savedState.f5003a);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String str) {
        FragmentTransaction a;
        if (this.f5002h && (a = m34104a(str, (FragmentTransaction) null)) != null) {
            a.mo33826g();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f5000f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Nullable
    /* renamed from: a */
    private FragmentTransaction m34104a(@Nullable String str, @Nullable FragmentTransaction mVar) {
        C0574b a = m34105a(str);
        if (this.f5001g != a) {
            if (mVar == null) {
                mVar = this.f4998d.mo33999a();
            }
            C0574b bVar = this.f5001g;
            if (!(bVar == null || bVar.f5008d == null)) {
                mVar.mo33832d(this.f5001g.f5008d);
            }
            if (a != null) {
                if (a.f5008d == null) {
                    a.f5008d = this.f4998d.mo33911j().mo33878c(this.f4997c.getClassLoader(), a.f5006b.getName());
                    a.f5008d.setArguments(a.f5007c);
                    mVar.m33850a(this.f4999e, a.f5008d, a.f5005a);
                } else {
                    mVar.m33827f(a.f5008d);
                }
            }
            this.f5001g = a;
        }
        return mVar;
    }

    @Nullable
    /* renamed from: a */
    private C0574b m34105a(String str) {
        int size = this.f4995a.size();
        for (int i = 0; i < size; i++) {
            C0574b bVar = this.f4995a.get(i);
            if (bVar.f5005a.equals(str)) {
                return bVar;
            }
        }
        return null;
    }
}
