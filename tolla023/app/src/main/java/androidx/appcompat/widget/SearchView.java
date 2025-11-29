package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.p385uc.crashsdk.export.LogType;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p006b.p007a.C0871a;
import p006b.p007a.C0874d;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0878h;
import p006b.p007a.C0880j;
import p006b.p007a.p014o.AbstractC0904c;
import p006b.p028g.p038l.C1158w;
import p006b.p040h.p041a.AbstractC1173a;
import p006b.p042i.p043a.AbstractC1179a;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements AbstractC0904c {

    /* renamed from: p */
    static final C0203n f880p;

    /* renamed from: A */
    private Rect f881A;

    /* renamed from: B */
    private Rect f882B;

    /* renamed from: C */
    private int[] f883C;

    /* renamed from: D */
    private int[] f884D;

    /* renamed from: G */
    private final ImageView f885G;

    /* renamed from: H */
    private final Drawable f886H;

    /* renamed from: I */
    private final int f887I;

    /* renamed from: J */
    private final int f888J;

    /* renamed from: K */
    private final Intent f889K;

    /* renamed from: L */
    private final Intent f890L;

    /* renamed from: M */
    private final CharSequence f891M;

    /* renamed from: N */
    private AbstractC0201l f892N;

    /* renamed from: O */
    private AbstractC0200k f893O;

    /* renamed from: P */
    View.OnFocusChangeListener f894P;

    /* renamed from: Q */
    private AbstractC0202m f895Q;

    /* renamed from: R */
    private View.OnClickListener f896R;

    /* renamed from: S */
    private boolean f897S;

    /* renamed from: T */
    private boolean f898T;

    /* renamed from: U */
    AbstractC1173a f899U;

    /* renamed from: V */
    private boolean f900V;

    /* renamed from: W */
    private CharSequence f901W;

    /* renamed from: a0 */
    private boolean f902a0;

    /* renamed from: b0 */
    private boolean f903b0;

    /* renamed from: c0 */
    private int f904c0;

    /* renamed from: d0 */
    private boolean f905d0;

    /* renamed from: e0 */
    private CharSequence f906e0;

    /* renamed from: f0 */
    private CharSequence f907f0;

    /* renamed from: g0 */
    private boolean f908g0;

    /* renamed from: h0 */
    private int f909h0;

    /* renamed from: i0 */
    SearchableInfo f910i0;

    /* renamed from: j0 */
    private Bundle f911j0;

    /* renamed from: k0 */
    private final Runnable f912k0;

    /* renamed from: l0 */
    private Runnable f913l0;

    /* renamed from: m0 */
    private final WeakHashMap<String, Drawable.ConstantState> f914m0;

    /* renamed from: n0 */
    private final View.OnClickListener f915n0;

    /* renamed from: o0 */
    View.OnKeyListener f916o0;

    /* renamed from: p0 */
    private final TextView.OnEditorActionListener f917p0;

    /* renamed from: q */
    final SearchAutoComplete f918q;

    /* renamed from: q0 */
    private final AdapterView.OnItemClickListener f919q0;

    /* renamed from: r */
    private final View f920r;

    /* renamed from: r0 */
    private final AdapterView.OnItemSelectedListener f921r0;

    /* renamed from: s */
    private final View f922s;

    /* renamed from: s0 */
    private TextWatcher f923s0;

    /* renamed from: t */
    private final View f924t;

    /* renamed from: u */
    final ImageView f925u;

    /* renamed from: v */
    final ImageView f926v;

    /* renamed from: w */
    final ImageView f927w;

    /* renamed from: x */
    final ImageView f928x;

    /* renamed from: y */
    private final View f929y;

    /* renamed from: z */
    private C0206p f930z;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: d */
        private int f931d;

        /* renamed from: e */
        private SearchView f932e;

        /* renamed from: f */
        private boolean f933f;

        /* renamed from: g */
        final Runnable f934g;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        /* loaded from: classes.dex */
        public class RunnableC0189a implements Runnable {
            RunnableC0189a() {
                SearchAutoComplete.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m26938c();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C0871a.f4232q);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f934g = new RunnableC0189a();
            this.f931d = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i < 960 || i2 < 720 || configuration.orientation != 2) {
                if (i >= 600) {
                    return 192;
                }
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return LogType.UNEXP;
        }

        /* renamed from: a */
        void m26940a() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f880p.m26930c(this);
                return;
            }
            setInputMethodMode(1);
            if (!enoughToFilter()) {
                return;
            }
            showDropDown();
        }

        /* renamed from: b */
        boolean m26939b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* renamed from: c */
        void m26938c() {
            if (this.f933f) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f933f = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f931d <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f933f) {
                removeCallbacks(this.f934g);
                post(this.f934g);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f932e.m26954Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f932e.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (!z || !this.f932e.hasFocus() || getVisibility() != 0) {
                return;
            }
            this.f933f = true;
            if (!SearchView.m26967M(getContext())) {
                return;
            }
            m26940a();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f933f = false;
                removeCallbacks(this.f934g);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (!inputMethodManager.isActive(this)) {
                this.f933f = true;
            } else {
                this.f933f = false;
                removeCallbacks(this.f934g);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f932e = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f931d = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$a */
    /* loaded from: classes.dex */
    public class C0190a implements TextWatcher {
        C0190a() {
            SearchView.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.m26955Y(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$b */
    /* loaded from: classes.dex */
    public class RunnableC0191b implements Runnable {
        RunnableC0191b() {
            SearchView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m26948f0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$c */
    /* loaded from: classes.dex */
    public class RunnableC0192c implements Runnable {
        RunnableC0192c() {
            SearchView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1173a abstractC1173a = SearchView.this.f899U;
            if (abstractC1173a instanceof View$OnClickListenerC0219a0) {
                abstractC1173a.mo22501a(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$d */
    /* loaded from: classes.dex */
    public class View$OnFocusChangeListenerC0193d implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC0193d() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f894P;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$e */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC0194e implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC0194e() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            SearchView.this.m26978B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$f */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0195f implements View.OnClickListener {
        View$OnClickListenerC0195f() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f925u) {
                searchView.m26958V();
            } else if (view == searchView.f927w) {
                searchView.m26962R();
            } else if (view == searchView.f926v) {
                searchView.m26957W();
            } else if (view == searchView.f928x) {
                searchView.m26953a0();
            } else if (view != searchView.f918q) {
            } else {
                searchView.m26972H();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$g */
    /* loaded from: classes.dex */
    public class View$OnKeyListenerC0196g implements View.OnKeyListener {
        View$OnKeyListenerC0196g() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f910i0 == null) {
                return false;
            }
            if (searchView.f918q.isPopupShowing() && SearchView.this.f918q.getListSelection() != -1) {
                return SearchView.this.m26956X(view, i, keyEvent);
            }
            if (SearchView.this.f918q.m26939b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m26964P(0, null, searchView2.f918q.getText().toString());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$h */
    /* loaded from: classes.dex */
    public class C0197h implements TextView.OnEditorActionListener {
        C0197h() {
            SearchView.this = r1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.m26957W();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$i */
    /* loaded from: classes.dex */
    public class C0198i implements AdapterView.OnItemClickListener {
        C0198i() {
            SearchView.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m26961S(i, 0, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.SearchView$j */
    /* loaded from: classes.dex */
    public class C0199j implements AdapterView.OnItemSelectedListener {
        C0199j() {
            SearchView.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m26960T(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$k */
    /* loaded from: classes.dex */
    public interface AbstractC0200k {
        /* renamed from: a */
        boolean m26937a();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$l */
    /* loaded from: classes.dex */
    public interface AbstractC0201l {
        /* renamed from: a */
        boolean m26936a(String str);

        /* renamed from: b */
        boolean m26935b(String str);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$m */
    /* loaded from: classes.dex */
    public interface AbstractC0202m {
        /* renamed from: a */
        boolean m26934a(int i);

        /* renamed from: b */
        boolean m26933b(int i);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$n */
    /* loaded from: classes.dex */
    public static class C0203n {

        /* renamed from: a */
        private Method f946a;

        /* renamed from: b */
        private Method f947b;

        /* renamed from: c */
        private Method f948c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        C0203n() {
            this.f946a = null;
            this.f947b = null;
            this.f948c = null;
            m26929d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f946a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f947b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f948c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: d */
        private static void m26929d() {
            if (Build.VERSION.SDK_INT < 29) {
                return;
            }
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }

        /* renamed from: a */
        void m26932a(AutoCompleteTextView autoCompleteTextView) {
            m26929d();
            Method method = this.f947b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        void m26931b(AutoCompleteTextView autoCompleteTextView) {
            m26929d();
            Method method = this.f946a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: c */
        void m26930c(AutoCompleteTextView autoCompleteTextView) {
            m26929d();
            Method method = this.f948c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$o */
    /* loaded from: classes.dex */
    public static class C0204o extends AbstractC1179a {
        public static final Parcelable.Creator<C0204o> CREATOR = new C0205a();

        /* renamed from: c */
        boolean f949c;

        /* renamed from: androidx.appcompat.widget.SearchView$o$a */
        /* loaded from: classes.dex */
        class C0205a implements Parcelable.ClassLoaderCreator<C0204o> {
            C0205a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0204o createFromParcel(Parcel parcel) {
                return new C0204o(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0204o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0204o(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0204o[] newArray(int i) {
                return new C0204o[i];
            }
        }

        public C0204o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f949c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        C0204o(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f949c + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f949c));
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$p */
    /* loaded from: classes.dex */
    private static class C0206p extends TouchDelegate {

        /* renamed from: a */
        private final View f950a;

        /* renamed from: e */
        private final int f954e;

        /* renamed from: f */
        private boolean f955f;

        /* renamed from: b */
        private final Rect f951b = new Rect();

        /* renamed from: d */
        private final Rect f953d = new Rect();

        /* renamed from: c */
        private final Rect f952c = new Rect();

        public C0206p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f954e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m26925a(rect, rect2);
            this.f950a = view;
        }

        /* renamed from: a */
        public void m26925a(Rect rect, Rect rect2) {
            this.f951b.set(rect);
            this.f953d.set(rect);
            Rect rect3 = this.f953d;
            int i = this.f954e;
            rect3.inset(-i, -i);
            this.f952c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            float f;
            int i;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.f955f;
                    if (z2 && !this.f953d.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else {
                    if (action == 3) {
                        z2 = this.f955f;
                        this.f955f = false;
                    }
                    z = true;
                    z3 = false;
                }
                z3 = z2;
                z = true;
            } else {
                if (this.f951b.contains(x, y)) {
                    this.f955f = true;
                    z = true;
                }
                z = true;
                z3 = false;
            }
            if (z3) {
                if (!z || this.f952c.contains(x, y)) {
                    Rect rect = this.f952c;
                    f = x - rect.left;
                    i = y - rect.top;
                } else {
                    f = this.f950a.getWidth() / 2;
                    i = this.f950a.getHeight() / 2;
                }
                motionEvent.setLocation(f, i);
                return this.f950a.dispatchTouchEvent(motionEvent);
            }
            return false;
        }
    }

    static {
        f880p = Build.VERSION.SDK_INT < 29 ? new C0203n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4209J);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f881A = new Rect();
        this.f882B = new Rect();
        this.f883C = new int[2];
        this.f884D = new int[2];
        this.f912k0 = new RunnableC0191b();
        this.f913l0 = new RunnableC0192c();
        this.f914m0 = new WeakHashMap<>();
        View$OnClickListenerC0195f view$OnClickListenerC0195f = new View$OnClickListenerC0195f();
        this.f915n0 = view$OnClickListenerC0195f;
        this.f916o0 = new View$OnKeyListenerC0196g();
        C0197h c0197h = new C0197h();
        this.f917p0 = c0197h;
        C0198i c0198i = new C0198i();
        this.f919q0 = c0198i;
        C0199j c0199j = new C0199j();
        this.f921r0 = c0199j;
        this.f923s0 = new C0190a();
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, C0880j.f4582k2, i, 0);
        LayoutInflater.from(context).inflate(m26735v.m26743n(C0880j.f4632u2, C0877g.f4376t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C0876f.f4318J);
        this.f918q = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f920r = findViewById(C0876f.f4314F);
        View findViewById = findViewById(C0876f.f4317I);
        this.f922s = findViewById;
        View findViewById2 = findViewById(C0876f.f4324P);
        this.f924t = findViewById2;
        ImageView imageView = (ImageView) findViewById(C0876f.f4312D);
        this.f925u = imageView;
        ImageView imageView2 = (ImageView) findViewById(C0876f.f4315G);
        this.f926v = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C0876f.f4313E);
        this.f927w = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C0876f.f4319K);
        this.f928x = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C0876f.f4316H);
        this.f885G = imageView5;
        C1158w.m22566r0(findViewById, m26735v.m26750g(C0880j.f4637v2));
        C1158w.m22566r0(findViewById2, m26735v.m26750g(C0880j.f4657z2));
        int i2 = C0880j.f4652y2;
        imageView.setImageDrawable(m26735v.m26750g(i2));
        imageView2.setImageDrawable(m26735v.m26750g(C0880j.f4622s2));
        imageView3.setImageDrawable(m26735v.m26750g(C0880j.f4607p2));
        imageView4.setImageDrawable(m26735v.m26750g(C0880j.f4406B2));
        imageView5.setImageDrawable(m26735v.m26750g(i2));
        this.f886H = m26735v.m26750g(C0880j.f4647x2);
        C0248i0.m26709a(imageView, getResources().getString(C0878h.f4392n));
        this.f887I = m26735v.m26743n(C0880j.f4401A2, C0877g.f4375s);
        this.f888J = m26735v.m26743n(C0880j.f4612q2, 0);
        imageView.setOnClickListener(view$OnClickListenerC0195f);
        imageView3.setOnClickListener(view$OnClickListenerC0195f);
        imageView2.setOnClickListener(view$OnClickListenerC0195f);
        imageView4.setOnClickListener(view$OnClickListenerC0195f);
        searchAutoComplete.setOnClickListener(view$OnClickListenerC0195f);
        searchAutoComplete.addTextChangedListener(this.f923s0);
        searchAutoComplete.setOnEditorActionListener(c0197h);
        searchAutoComplete.setOnItemClickListener(c0198i);
        searchAutoComplete.setOnItemSelectedListener(c0199j);
        searchAutoComplete.setOnKeyListener(this.f916o0);
        searchAutoComplete.setOnFocusChangeListener(new View$OnFocusChangeListenerC0193d());
        setIconifiedByDefault(m26735v.m26756a(C0880j.f4627t2, true));
        int m26751f = m26735v.m26751f(C0880j.f4592m2, -1);
        if (m26751f != -1) {
            setMaxWidth(m26751f);
        }
        this.f891M = m26735v.m26741p(C0880j.f4617r2);
        this.f901W = m26735v.m26741p(C0880j.f4642w2);
        int m26746k = m26735v.m26746k(C0880j.f4602o2, -1);
        if (m26746k != -1) {
            setImeOptions(m26746k);
        }
        int m26746k2 = m26735v.m26746k(C0880j.f4597n2, -1);
        if (m26746k2 != -1) {
            setInputType(m26746k2);
        }
        setFocusable(m26735v.m26756a(C0880j.f4587l2, true));
        m26735v.m26734w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f889K = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f890L = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f929y = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC0194e());
        }
        m26943k0(this.f897S);
        m26947g0();
    }

    /* renamed from: C */
    private Intent m26977C(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f907f0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f911j0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f910i0.getSearchActivity());
        return intent;
    }

    /* renamed from: D */
    private Intent m26976D(Cursor cursor, int i, String str) {
        int i2;
        String m26845o;
        try {
            String m26845o2 = View$OnClickListenerC0219a0.m26845o(cursor, "suggest_intent_action");
            if (m26845o2 == null) {
                m26845o2 = this.f910i0.getSuggestIntentAction();
            }
            if (m26845o2 == null) {
                m26845o2 = "android.intent.action.SEARCH";
            }
            String str2 = m26845o2;
            String m26845o3 = View$OnClickListenerC0219a0.m26845o(cursor, "suggest_intent_data");
            if (m26845o3 == null) {
                m26845o3 = this.f910i0.getSuggestIntentData();
            }
            if (m26845o3 != null && (m26845o = View$OnClickListenerC0219a0.m26845o(cursor, "suggest_intent_data_id")) != null) {
                m26845o3 = m26845o3 + "/" + Uri.encode(m26845o);
            }
            return m26977C(str2, m26845o3 == null ? null : Uri.parse(m26845o3), View$OnClickListenerC0219a0.m26845o(cursor, "suggest_intent_extra_data"), View$OnClickListenerC0219a0.m26845o(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e) {
            try {
                i2 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i2 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            return null;
        }
    }

    /* renamed from: E */
    private Intent m26975E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f911j0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        int i = 1;
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String str = null;
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i = searchableInfo.getVoiceMaxResults();
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i);
        if (searchActivity != null) {
            str = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: F */
    private Intent m26974F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: G */
    private void m26973G() {
        this.f918q.dismissDropDown();
    }

    /* renamed from: I */
    private void m26971I(View view, Rect rect) {
        view.getLocationInWindow(this.f883C);
        getLocationInWindow(this.f884D);
        int[] iArr = this.f883C;
        int i = iArr[1];
        int[] iArr2 = this.f884D;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    /* renamed from: J */
    private CharSequence m26970J(CharSequence charSequence) {
        if (!this.f897S || this.f886H == null) {
            return charSequence;
        }
        int textSize = (int) (this.f918q.getTextSize() * 1.25d);
        this.f886H.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f886H), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: K */
    private boolean m26969K() {
        SearchableInfo searchableInfo = this.f910i0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.f910i0.getVoiceSearchLaunchWebSearch()) {
            intent = this.f889K;
        } else if (this.f910i0.getVoiceSearchLaunchRecognizer()) {
            intent = this.f890L;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, BufferedRandomAccessFile.BuffSz_) == null) ? false : true;
    }

    /* renamed from: M */
    static boolean m26967M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* renamed from: N */
    private boolean m26966N() {
        return (this.f900V || this.f905d0) && !m26968L();
    }

    /* renamed from: O */
    private void m26965O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e) {
            Log.e("SearchView", "Failed launch activity: " + intent, e);
        }
    }

    /* renamed from: Q */
    private boolean m26963Q(int i, int i2, String str) {
        Cursor mo22500b = this.f899U.mo22500b();
        if (mo22500b == null || !mo22500b.moveToPosition(i)) {
            return false;
        }
        m26965O(m26976D(mo22500b, i2, str));
        return true;
    }

    /* renamed from: b0 */
    private void m26952b0() {
        post(this.f912k0);
    }

    /* renamed from: c0 */
    private void m26951c0(int i) {
        CharSequence mo22499c;
        Editable text = this.f918q.getText();
        Cursor mo22500b = this.f899U.mo22500b();
        if (mo22500b == null) {
            return;
        }
        if (!mo22500b.moveToPosition(i) || (mo22499c = this.f899U.mo22499c(mo22500b)) == null) {
            setQuery(text);
        } else {
            setQuery(mo22499c);
        }
    }

    /* renamed from: e0 */
    private void m26949e0() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f918q.getText());
        int i = 0;
        if (!z2 && (!this.f897S || this.f908g0)) {
            z = false;
        }
        ImageView imageView = this.f927w;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f927w.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* renamed from: g0 */
    private void m26947g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f918q;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m26970J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C0874d.f4257g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C0874d.f4258h);
    }

    /* renamed from: h0 */
    private void m26946h0() {
        this.f918q.setThreshold(this.f910i0.getSuggestThreshold());
        this.f918q.setImeOptions(this.f910i0.getImeOptions());
        int inputType = this.f910i0.getInputType();
        int i = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f910i0.getSuggestAuthority() != null) {
                inputType = inputType | BufferedRandomAccessFile.BuffSz_ | 524288;
            }
        }
        this.f918q.setInputType(inputType);
        AbstractC1173a abstractC1173a = this.f899U;
        if (abstractC1173a != null) {
            abstractC1173a.mo22501a(null);
        }
        if (this.f910i0.getSuggestAuthority() != null) {
            View$OnClickListenerC0219a0 view$OnClickListenerC0219a0 = new View$OnClickListenerC0219a0(getContext(), this, this.f910i0, this.f914m0);
            this.f899U = view$OnClickListenerC0219a0;
            this.f918q.setAdapter(view$OnClickListenerC0219a0);
            View$OnClickListenerC0219a0 view$OnClickListenerC0219a02 = (View$OnClickListenerC0219a0) this.f899U;
            if (this.f902a0) {
                i = 2;
            }
            view$OnClickListenerC0219a02.m26836x(i);
        }
    }

    /* renamed from: i0 */
    private void m26945i0() {
        this.f924t.setVisibility((!m26966N() || !(this.f926v.getVisibility() == 0 || this.f928x.getVisibility() == 0)) ? 8 : 0);
    }

    /* renamed from: j0 */
    private void m26944j0(boolean z) {
        this.f926v.setVisibility((!this.f900V || !m26966N() || !hasFocus() || (!z && this.f905d0)) ? 8 : 0);
    }

    /* renamed from: k0 */
    private void m26943k0(boolean z) {
        this.f898T = z;
        int i = 0;
        int i2 = z ? 0 : 8;
        boolean z2 = !TextUtils.isEmpty(this.f918q.getText());
        this.f925u.setVisibility(i2);
        m26944j0(z2);
        this.f920r.setVisibility(z ? 8 : 0);
        if (this.f885G.getDrawable() == null || this.f897S) {
            i = 8;
        }
        this.f885G.setVisibility(i);
        m26949e0();
        m26942l0(!z2);
        m26945i0();
    }

    /* renamed from: l0 */
    private void m26942l0(boolean z) {
        int i = 8;
        if (this.f905d0 && !m26968L() && z) {
            this.f926v.setVisibility(8);
            i = 0;
        }
        this.f928x.setVisibility(i);
    }

    private void setQuery(CharSequence charSequence) {
        this.f918q.setText(charSequence);
        this.f918q.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: B */
    void m26978B() {
        if (this.f929y.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f922s.getPaddingLeft();
            Rect rect = new Rect();
            boolean m26677b = C0258m0.m26677b(this);
            int dimensionPixelSize = this.f897S ? resources.getDimensionPixelSize(C0874d.f4255e) + resources.getDimensionPixelSize(C0874d.f4256f) : 0;
            this.f918q.getDropDownBackground().getPadding(rect);
            int i = rect.left;
            this.f918q.setDropDownHorizontalOffset(m26677b ? -i : paddingLeft - (i + dimensionPixelSize));
            this.f918q.setDropDownWidth((((this.f929y.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: H */
    void m26972H() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f918q.refreshAutoCompleteResults();
            return;
        }
        C0203n c0203n = f880p;
        c0203n.m26931b(this.f918q);
        c0203n.m26932a(this.f918q);
    }

    /* renamed from: L */
    public boolean m26968L() {
        return this.f898T;
    }

    /* renamed from: P */
    void m26964P(int i, String str, String str2) {
        getContext().startActivity(m26977C("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    /* renamed from: R */
    void m26962R() {
        if (!TextUtils.isEmpty(this.f918q.getText())) {
            this.f918q.setText("");
            this.f918q.requestFocus();
            this.f918q.setImeVisibility(true);
        } else if (!this.f897S) {
        } else {
            AbstractC0200k abstractC0200k = this.f893O;
            if (abstractC0200k != null && abstractC0200k.m26937a()) {
                return;
            }
            clearFocus();
            m26943k0(true);
        }
    }

    /* renamed from: S */
    boolean m26961S(int i, int i2, String str) {
        AbstractC0202m abstractC0202m = this.f895Q;
        if (abstractC0202m == null || !abstractC0202m.m26933b(i)) {
            m26963Q(i, 0, null);
            this.f918q.setImeVisibility(false);
            m26973G();
            return true;
        }
        return false;
    }

    /* renamed from: T */
    boolean m26960T(int i) {
        AbstractC0202m abstractC0202m = this.f895Q;
        if (abstractC0202m == null || !abstractC0202m.m26934a(i)) {
            m26951c0(i);
            return true;
        }
        return false;
    }

    /* renamed from: U */
    public void m26959U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: V */
    void m26958V() {
        m26943k0(false);
        this.f918q.requestFocus();
        this.f918q.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f896R;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: W */
    void m26957W() {
        Editable text = this.f918q.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        AbstractC0201l abstractC0201l = this.f892N;
        if (abstractC0201l != null && abstractC0201l.m26935b(text.toString())) {
            return;
        }
        if (this.f910i0 != null) {
            m26964P(0, null, text.toString());
        }
        this.f918q.setImeVisibility(false);
        m26973G();
    }

    /* renamed from: X */
    boolean m26956X(View view, int i, KeyEvent keyEvent) {
        if (this.f910i0 != null && this.f899U != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m26961S(this.f918q.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.f918q.setSelection(i == 21 ? 0 : this.f918q.length());
                this.f918q.setListSelection(0);
                this.f918q.clearListSelection();
                this.f918q.m26940a();
                return true;
            } else if (i != 19 || this.f918q.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: Y */
    void m26955Y(CharSequence charSequence) {
        Editable text = this.f918q.getText();
        this.f907f0 = text;
        boolean z = !TextUtils.isEmpty(text);
        m26944j0(z);
        m26942l0(!z);
        m26949e0();
        m26945i0();
        if (this.f892N != null && !TextUtils.equals(charSequence, this.f906e0)) {
            this.f892N.m26936a(charSequence.toString());
        }
        this.f906e0 = charSequence.toString();
    }

    /* renamed from: Z */
    void m26954Z() {
        m26943k0(m26968L());
        m26952b0();
        if (this.f918q.hasFocus()) {
            m26972H();
        }
    }

    /* renamed from: a0 */
    void m26953a0() {
        Intent m26975E;
        SearchableInfo searchableInfo = this.f910i0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                m26975E = m26974F(this.f889K, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                m26975E = m26975E(this.f890L, searchableInfo);
            }
            getContext().startActivity(m26975E);
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // p006b.p007a.p014o.AbstractC0904c
    /* renamed from: c */
    public void mo23705c() {
        if (this.f908g0) {
            return;
        }
        this.f908g0 = true;
        int imeOptions = this.f918q.getImeOptions();
        this.f909h0 = imeOptions;
        this.f918q.setImeOptions(imeOptions | 33554432);
        this.f918q.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f903b0 = true;
        super.clearFocus();
        this.f918q.clearFocus();
        this.f918q.setImeVisibility(false);
        this.f903b0 = false;
    }

    /* renamed from: d0 */
    public void m26950d0(CharSequence charSequence, boolean z) {
        this.f918q.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f918q;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f907f0 = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m26957W();
    }

    @Override // p006b.p007a.p014o.AbstractC0904c
    /* renamed from: f */
    public void mo23704f() {
        m26950d0("", false);
        clearFocus();
        m26943k0(true);
        this.f918q.setImeOptions(this.f909h0);
        this.f908g0 = false;
    }

    /* renamed from: f0 */
    void m26948f0() {
        int[] iArr = this.f918q.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f922s.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f924t.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f918q.getImeOptions();
    }

    public int getInputType() {
        return this.f918q.getInputType();
    }

    public int getMaxWidth() {
        return this.f904c0;
    }

    public CharSequence getQuery() {
        return this.f918q.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f901W;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f910i0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f891M : getContext().getText(this.f910i0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f888J;
    }

    public int getSuggestionRowLayout() {
        return this.f887I;
    }

    public AbstractC1173a getSuggestionsAdapter() {
        return this.f899U;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f912k0);
        post(this.f913l0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m26971I(this.f918q, this.f881A);
            Rect rect = this.f882B;
            Rect rect2 = this.f881A;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            C0206p c0206p = this.f930z;
            if (c0206p != null) {
                c0206p.m26925a(this.f882B, this.f881A);
                return;
            }
            C0206p c0206p2 = new C0206p(this.f882B, this.f881A, this.f918q);
            this.f930z = c0206p2;
            setTouchDelegate(c0206p2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (r0 <= 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int mode;
        if (m26968L()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.f904c0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824) {
                i3 = this.f904c0;
            }
            mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(getPreferredHeight(), size2);
            } else if (mode == 0) {
                size2 = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        i3 = this.f904c0;
        if (i3 <= 0) {
            i3 = getPreferredWidth();
        }
        size = Math.min(i3, size);
        mode = View.MeasureSpec.getMode(i2);
        int size22 = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size22, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0204o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0204o c0204o = (C0204o) parcelable;
        super.onRestoreInstanceState(c0204o.m22495n());
        m26943k0(c0204o.f949c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0204o c0204o = new C0204o(super.onSaveInstanceState());
        c0204o.f949c = m26968L();
        return c0204o;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m26952b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (!this.f903b0 && isFocusable()) {
            if (m26968L()) {
                return super.requestFocus(i, rect);
            }
            boolean requestFocus = this.f918q.requestFocus(i, rect);
            if (requestFocus) {
                m26943k0(false);
            }
            return requestFocus;
        }
        return false;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f911j0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m26962R();
        } else {
            m26958V();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f897S == z) {
            return;
        }
        this.f897S = z;
        m26943k0(z);
        m26947g0();
    }

    public void setImeOptions(int i) {
        this.f918q.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f918q.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f904c0 = i;
        requestLayout();
    }

    public void setOnCloseListener(AbstractC0200k abstractC0200k) {
        this.f893O = abstractC0200k;
    }

    /* renamed from: setOnQueryTextFocusChangeListener */
    public void m26941x358a61a8(View.OnFocusChangeListener onFocusChangeListener) {
        this.f894P = onFocusChangeListener;
    }

    public void setOnQueryTextListener(AbstractC0201l abstractC0201l) {
        this.f892N = abstractC0201l;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f896R = onClickListener;
    }

    public void setOnSuggestionListener(AbstractC0202m abstractC0202m) {
        this.f895Q = abstractC0202m;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f901W = charSequence;
        m26947g0();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f902a0 = z;
        AbstractC1173a abstractC1173a = this.f899U;
        if (abstractC1173a instanceof View$OnClickListenerC0219a0) {
            ((View$OnClickListenerC0219a0) abstractC1173a).m26836x(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f910i0 = searchableInfo;
        if (searchableInfo != null) {
            m26946h0();
            m26947g0();
        }
        boolean m26969K = m26969K();
        this.f905d0 = m26969K;
        if (m26969K) {
            this.f918q.setPrivateImeOptions("nm");
        }
        m26943k0(m26968L());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f900V = z;
        m26943k0(m26968L());
    }

    public void setSuggestionsAdapter(AbstractC1173a abstractC1173a) {
        this.f899U = abstractC1173a;
        this.f918q.setAdapter(abstractC1173a);
    }
}
