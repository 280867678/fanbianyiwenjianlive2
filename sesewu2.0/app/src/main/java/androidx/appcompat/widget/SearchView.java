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
import com.qq.ssw6.R;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p426n.CollapsibleActionView;
import tencent.p458o0.ViewCompat;
import tencent.p488p.C4242o0;
import tencent.p488p.SuggestionsAdapter;
import tencent.p488p.TintTypedArray;
import tencent.p582s0.CursorAdapter;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: A0 */
    public static final C0073n f345A0;

    /* renamed from: A */
    public Rect f346A;

    /* renamed from: B */
    public int[] f347B;

    /* renamed from: C */
    public int[] f348C;

    /* renamed from: D */
    public final ImageView f349D;

    /* renamed from: O */
    public final Drawable f350O;

    /* renamed from: P */
    public final int f351P;

    /* renamed from: Q */
    public final int f352Q;

    /* renamed from: R */
    public final Intent f353R;

    /* renamed from: S */
    public final Intent f354S;

    /* renamed from: T */
    public final CharSequence f355T;

    /* renamed from: U */
    public AbstractC0071l f356U;

    /* renamed from: V */
    public AbstractC0070k f357V;

    /* renamed from: W */
    public View.OnFocusChangeListener f358W;

    /* renamed from: a0 */
    public AbstractC0072m f359a0;

    /* renamed from: b0 */
    public View.OnClickListener f360b0;

    /* renamed from: c0 */
    public boolean f361c0;

    /* renamed from: d0 */
    public boolean f362d0;

    /* renamed from: e0 */
    public CursorAdapter f363e0;

    /* renamed from: f0 */
    public boolean f364f0;

    /* renamed from: g0 */
    public CharSequence f365g0;

    /* renamed from: h0 */
    public boolean f366h0;

    /* renamed from: i0 */
    public boolean f367i0;

    /* renamed from: j0 */
    public int f368j0;

    /* renamed from: k0 */
    public boolean f369k0;

    /* renamed from: l0 */
    public CharSequence f370l0;

    /* renamed from: m0 */
    public CharSequence f371m0;

    /* renamed from: n0 */
    public boolean f372n0;

    /* renamed from: o0 */
    public int f373o0;

    /* renamed from: p */
    public final SearchAutoComplete f374p;

    /* renamed from: p0 */
    public SearchableInfo f375p0;

    /* renamed from: q */
    public final View f376q;

    /* renamed from: q0 */
    public Bundle f377q0;

    /* renamed from: r */
    public final View f378r;

    /* renamed from: r0 */
    public final Runnable f379r0;

    /* renamed from: s */
    public final View f380s;

    /* renamed from: s0 */
    public Runnable f381s0;

    /* renamed from: t */
    public final ImageView f382t;

    /* renamed from: t0 */
    public final WeakHashMap<String, Drawable.ConstantState> f383t0;

    /* renamed from: u */
    public final ImageView f384u;

    /* renamed from: u0 */
    public final View.OnClickListener f385u0;

    /* renamed from: v */
    public final ImageView f386v;

    /* renamed from: v0 */
    public View.OnKeyListener f387v0;

    /* renamed from: w */
    public final ImageView f388w;

    /* renamed from: w0 */
    public final TextView.OnEditorActionListener f389w0;

    /* renamed from: x */
    public final View f390x;

    /* renamed from: x0 */
    public final AdapterView.OnItemClickListener f391x0;

    /* renamed from: y */
    public C0076p f392y;

    /* renamed from: y0 */
    public final AdapterView.OnItemSelectedListener f393y0;

    /* renamed from: z */
    public Rect f394z;

    /* renamed from: z0 */
    public TextWatcher f395z0;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: d */
        public int f396d;

        /* renamed from: e */
        public SearchView f397e;

        /* renamed from: f */
        public boolean f398f;

        /* renamed from: g */
        public final Runnable f399g;

        /* renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        /* loaded from: classes.dex */
        public class RunnableC0059a implements Runnable {
            public RunnableC0059a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f398f) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f398f = false;
                }
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* renamed from: a */
        public void m12471a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            C0073n nVar = SearchView.f345A0;
            Objects.requireNonNull(nVar);
            C0073n.m12465a();
            Method method = nVar.f402c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f396d <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f398f) {
                removeCallbacks(this.f399g);
                post(this.f399g);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.f397e;
            searchView.m12483G(searchView.f362d0);
            searchView.post(searchView.f379r0);
            if (searchView.f374p.hasFocus()) {
                searchView.m12479s();
            }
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
                        this.f397e.clearFocus();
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
            if (z && this.f397e.hasFocus() && getVisibility() == 0) {
                boolean z2 = true;
                this.f398f = true;
                Context context = getContext();
                C0073n nVar = SearchView.f345A0;
                if (context.getResources().getConfiguration().orientation != 2) {
                    z2 = false;
                }
                if (z2) {
                    m12471a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f398f = false;
                removeCallbacks(this.f399g);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f398f = false;
                removeCallbacks(this.f399g);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f398f = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f397e = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f396d = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f399g = new RunnableC0059a();
            this.f396d = getThreshold();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$a */
    /* loaded from: classes.dex */
    public class C0060a implements TextWatcher {
        public C0060a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f374p.getText();
            searchView.f371m0 = text;
            boolean z = !TextUtils.isEmpty(text);
            searchView.m12484F(z);
            searchView.m12482H(!z);
            searchView.m12488B();
            searchView.m12485E();
            if (searchView.f356U != null && !TextUtils.equals(charSequence, searchView.f370l0)) {
                searchView.f356U.m12469a(charSequence.toString());
            }
            searchView.f370l0 = charSequence.toString();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    /* loaded from: classes.dex */
    public class RunnableC0061b implements Runnable {
        public RunnableC0061b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m12487C();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    /* loaded from: classes.dex */
    public class RunnableC0062c implements Runnable {
        public RunnableC0062c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CursorAdapter aVar = SearchView.this.f363e0;
            if (aVar instanceof SuggestionsAdapter) {
                aVar.mo3668b(null);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$d */
    /* loaded from: classes.dex */
    public class View$OnFocusChangeListenerC0063d implements View.OnFocusChangeListener {
        public View$OnFocusChangeListenerC0063d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f358W;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC0064e implements View.OnLayoutChangeListener {
        public View$OnLayoutChangeListenerC0064e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9;
            int i10;
            SearchView searchView = SearchView.this;
            if (searchView.f390x.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f378r.getPaddingLeft();
                Rect rect = new Rect();
                boolean b = C4242o0.m5130b(searchView);
                if (searchView.f361c0) {
                    i9 = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
                } else {
                    i9 = 0;
                }
                searchView.f374p.getDropDownBackground().getPadding(rect);
                if (b) {
                    i10 = -rect.left;
                } else {
                    i10 = paddingLeft - (rect.left + i9);
                }
                searchView.f374p.setDropDownHorizontalOffset(i10);
                searchView.f374p.setDropDownWidth((((searchView.f390x.getWidth() + rect.left) + rect.right) + i9) - paddingLeft);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$f */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0065f implements View.OnClickListener {
        public View$OnClickListenerC0065f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f382t) {
                searchView.m12473y();
            } else if (view == searchView.f386v) {
                searchView.m12477u();
            } else if (view == searchView.f384u) {
                searchView.m12472z();
            } else if (view == searchView.f388w) {
                SearchableInfo searchableInfo = searchView.f375p0;
                if (searchableInfo != null) {
                    try {
                        if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                            Intent intent = new Intent(searchView.f353R);
                            ComponentName searchActivity = searchableInfo.getSearchActivity();
                            intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                            searchView.getContext().startActivity(intent);
                        } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                            searchView.getContext().startActivity(searchView.m12480r(searchView.f354S, searchableInfo));
                        }
                    } catch (ActivityNotFoundException unused) {
                        Log.w("SearchView", "Could not find voice search activity");
                    }
                }
            } else if (view == searchView.f374p) {
                searchView.m12479s();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$g */
    /* loaded from: classes.dex */
    public class View$OnKeyListenerC0066g implements View.OnKeyListener {
        public View$OnKeyListenerC0066g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f375p0 == null) {
                return false;
            }
            if (searchView.f374p.isPopupShowing() && SearchView.this.f374p.getListSelection() != -1) {
                return SearchView.this.m12489A(i, keyEvent);
            }
            if ((TextUtils.getTrimmedLength(SearchView.this.f374p.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m12478t(0, null, searchView2.f374p.getText().toString());
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$h */
    /* loaded from: classes.dex */
    public class C0067h implements TextView.OnEditorActionListener {
        public C0067h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.m12472z();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$i */
    /* loaded from: classes.dex */
    public class C0068i implements AdapterView.OnItemClickListener {
        public C0068i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m12476v(i);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$j */
    /* loaded from: classes.dex */
    public class C0069j implements AdapterView.OnItemSelectedListener {
        public C0069j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m12475w(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$k */
    /* loaded from: classes.dex */
    public interface AbstractC0070k {
        /* renamed from: a */
        boolean m12470a();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$l */
    /* loaded from: classes.dex */
    public interface AbstractC0071l {
        /* renamed from: a */
        boolean m12469a(String str);

        /* renamed from: b */
        boolean m12468b(String str);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$m */
    /* loaded from: classes.dex */
    public interface AbstractC0072m {
        /* renamed from: a */
        boolean m12467a(int i);

        /* renamed from: b */
        boolean m12466b(int i);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$n */
    /* loaded from: classes.dex */
    public static class C0073n {

        /* renamed from: a */
        public Method f400a;

        /* renamed from: b */
        public Method f401b;

        /* renamed from: c */
        public Method f402c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public C0073n() {
            this.f400a = null;
            this.f401b = null;
            this.f402c = null;
            m12465a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f400a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f401b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f402c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: a */
        public static void m12465a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$o */
    /* loaded from: classes.dex */
    public static class C0074o extends AbsSavedState {
        public static final Parcelable.Creator<C0074o> CREATOR = new C0075a();

        /* renamed from: c */
        public boolean f403c;

        /* renamed from: androidx.appcompat.widget.SearchView$o$a */
        /* loaded from: classes.dex */
        public class C0075a implements Parcelable.ClassLoaderCreator<C0074o> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0074o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0074o(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0074o[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0074o(parcel, null);
            }
        }

        public C0074o(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("SearchView.SavedState{");
            T.append(Integer.toHexString(System.identityHashCode(this)));
            T.append(" isIconified=");
            T.append(this.f403c);
            T.append("}");
            return T.toString();
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeValue(Boolean.valueOf(this.f403c));
        }

        public C0074o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f403c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$p */
    /* loaded from: classes.dex */
    public static class C0076p extends TouchDelegate {

        /* renamed from: a */
        public final View f404a;

        /* renamed from: e */
        public final int f408e;

        /* renamed from: f */
        public boolean f409f;

        /* renamed from: b */
        public final Rect f405b = new Rect();

        /* renamed from: d */
        public final Rect f407d = new Rect();

        /* renamed from: c */
        public final Rect f406c = new Rect();

        public C0076p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f408e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m12464a(rect, rect2);
            this.f404a = view;
        }

        /* renamed from: a */
        public void m12464a(Rect rect, Rect rect2) {
            this.f405b.set(rect);
            this.f407d.set(rect);
            Rect rect3 = this.f407d;
            int i = this.f408e;
            rect3.inset(-i, -i);
            this.f406c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.f409f;
                    if (z2 && !this.f407d.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else {
                    if (action == 3) {
                        z2 = this.f409f;
                        this.f409f = false;
                    }
                    z = true;
                    z3 = false;
                }
                z3 = z2;
                z = true;
            } else {
                if (this.f405b.contains(x, y)) {
                    this.f409f = true;
                    z = true;
                }
                z = true;
                z3 = false;
            }
            if (!z3) {
                return false;
            }
            if (!z || this.f406c.contains(x, y)) {
                Rect rect = this.f406c;
                motionEvent.setLocation(x - rect.left, y - rect.top);
            } else {
                motionEvent.setLocation(this.f404a.getWidth() / 2, this.f404a.getHeight() / 2);
            }
            return this.f404a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f345A0 = Build.VERSION.SDK_INT < 29 ? new C0073n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f374p.setText(charSequence);
        this.f374p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: A */
    public boolean m12489A(int i, KeyEvent keyEvent) {
        if (this.f375p0 != null && this.f363e0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m12476v(this.f374p.getListSelection());
            }
            if (i == 21 || i == 22) {
                this.f374p.setSelection(i == 21 ? 0 : this.f374p.length());
                this.f374p.setListSelection(0);
                this.f374p.clearListSelection();
                this.f374p.m12471a();
                return true;
            } else if (i != 19 || this.f374p.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: B */
    public final void m12488B() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f374p.getText());
        int i = 0;
        if (!z2 && (!this.f361c0 || this.f372n0)) {
            z = false;
        }
        ImageView imageView = this.f386v;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f386v.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* renamed from: C */
    public void m12487C() {
        int[] iArr = this.f374p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f378r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f380s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* renamed from: D */
    public final void m12486D() {
        SpannableStringBuilder queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f374p;
        if (queryHint == null) {
            queryHint = "";
        }
        if (this.f361c0 && this.f350O != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            this.f350O.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(this.f350O), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    /* renamed from: E */
    public final void m12485E() {
        int i = 0;
        if (!((this.f364f0 || this.f369k0) && !this.f362d0) || !(this.f384u.getVisibility() == 0 || this.f388w.getVisibility() == 0)) {
            i = 8;
        }
        this.f380s.setVisibility(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001e, code lost:
        if (r2.f369k0 == false) goto L18;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12484F(boolean r3) {
        /*
            r2 = this;
            boolean r0 = r2.f364f0
            r1 = 0
            if (r0 == 0) goto L21
            if (r0 != 0) goto Lb
            boolean r0 = r2.f369k0
            if (r0 == 0) goto L11
        Lb:
            boolean r0 = r2.f362d0
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L21
            boolean r0 = r2.hasFocus()
            if (r0 == 0) goto L21
            if (r3 != 0) goto L23
            boolean r3 = r2.f369k0
            if (r3 != 0) goto L21
            goto L23
        L21:
            r1 = 8
        L23:
            android.widget.ImageView r3 = r2.f384u
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.m12484F(boolean):void");
    }

    /* renamed from: G */
    public final void m12483G(boolean z) {
        this.f362d0 = z;
        int i = 0;
        int i2 = z ? 0 : 8;
        boolean z2 = !TextUtils.isEmpty(this.f374p.getText());
        this.f382t.setVisibility(i2);
        m12484F(z2);
        this.f376q.setVisibility(z ? 8 : 0);
        if (this.f349D.getDrawable() == null || this.f361c0) {
            i = 8;
        }
        this.f349D.setVisibility(i);
        m12488B();
        m12482H(!z2);
        m12485E();
    }

    /* renamed from: H */
    public final void m12482H(boolean z) {
        int i = 8;
        if (this.f369k0 && !this.f362d0 && z) {
            i = 0;
            this.f384u.setVisibility(8);
        }
        this.f388w.setVisibility(i);
    }

    @Override // tencent.p426n.CollapsibleActionView
    /* renamed from: c */
    public void mo6637c() {
        if (!this.f372n0) {
            this.f372n0 = true;
            int imeOptions = this.f374p.getImeOptions();
            this.f373o0 = imeOptions;
            this.f374p.setImeOptions(imeOptions | 33554432);
            this.f374p.setText("");
            setIconified(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f367i0 = true;
        super.clearFocus();
        this.f374p.clearFocus();
        this.f374p.setImeVisibility(false);
        this.f367i0 = false;
    }

    @Override // tencent.p426n.CollapsibleActionView
    /* renamed from: e */
    public void mo6636e() {
        this.f374p.setText("");
        SearchAutoComplete searchAutoComplete = this.f374p;
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f371m0 = "";
        clearFocus();
        m12483G(true);
        this.f374p.setImeOptions(this.f373o0);
        this.f372n0 = false;
    }

    public int getImeOptions() {
        return this.f374p.getImeOptions();
    }

    public int getInputType() {
        return this.f374p.getInputType();
    }

    public int getMaxWidth() {
        return this.f368j0;
    }

    public CharSequence getQuery() {
        return this.f374p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f365g0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f375p0;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f355T;
        }
        return getContext().getText(this.f375p0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f352Q;
    }

    public int getSuggestionRowLayout() {
        return this.f351P;
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f363e0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f379r0);
        post(this.f381s0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.f374p;
            Rect rect = this.f394z;
            searchAutoComplete.getLocationInWindow(this.f347B);
            getLocationInWindow(this.f348C);
            int[] iArr = this.f347B;
            int i5 = iArr[1];
            int[] iArr2 = this.f348C;
            int i6 = i5 - iArr2[1];
            int i7 = iArr[0] - iArr2[0];
            rect.set(i7, i6, searchAutoComplete.getWidth() + i7, searchAutoComplete.getHeight() + i6);
            Rect rect2 = this.f346A;
            Rect rect3 = this.f394z;
            rect2.set(rect3.left, 0, rect3.right, i4 - i2);
            C0076p pVar = this.f392y;
            if (pVar == null) {
                C0076p pVar2 = new C0076p(this.f346A, this.f394z, this.f374p);
                this.f392y = pVar2;
                setTouchDelegate(pVar2);
                return;
            }
            pVar.m12464a(this.f346A, this.f394z);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (this.f362d0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f368j0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f368j0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f368j0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0074o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0074o oVar = (C0074o) parcelable;
        super.onRestoreInstanceState(oVar.f20428a);
        m12483G(oVar.f403c);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0074o oVar = new C0074o(super.onSaveInstanceState());
        oVar.f403c = this.f362d0;
        return oVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.f379r0);
    }

    /* renamed from: q */
    public final Intent m12481q(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f371m0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f377q0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f375p0.getSearchActivity());
        return intent;
    }

    /* renamed from: r */
    public final Intent m12480r(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f377q0;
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

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f367i0 || !isFocusable()) {
            return false;
        }
        if (this.f362d0) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f374p.requestFocus(i, rect);
        if (requestFocus) {
            m12483G(false);
        }
        return requestFocus;
    }

    /* renamed from: s */
    public void m12479s() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f374p.refreshAutoCompleteResults();
            return;
        }
        C0073n nVar = f345A0;
        SearchAutoComplete searchAutoComplete = this.f374p;
        Objects.requireNonNull(nVar);
        C0073n.m12465a();
        Method method = nVar.f400a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        C0073n nVar2 = f345A0;
        SearchAutoComplete searchAutoComplete2 = this.f374p;
        Objects.requireNonNull(nVar2);
        C0073n.m12465a();
        Method method2 = nVar2.f401b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete2, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f377q0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m12477u();
        } else {
            m12473y();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f361c0 != z) {
            this.f361c0 = z;
            m12483G(z);
            m12486D();
        }
    }

    public void setImeOptions(int i) {
        this.f374p.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f374p.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f368j0 = i;
        requestLayout();
    }

    public void setOnCloseListener(AbstractC0070k kVar) {
        this.f357V = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f358W = onFocusChangeListener;
    }

    public void setOnQueryTextListener(AbstractC0071l lVar) {
        this.f356U = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f360b0 = onClickListener;
    }

    public void setOnSuggestionListener(AbstractC0072m mVar) {
        this.f359a0 = mVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f365g0 = charSequence;
        m12486D();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f366h0 = z;
        CursorAdapter aVar = this.f363e0;
        if (aVar instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) aVar).f16683q = z ? 2 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
        if (getContext().getPackageManager().resolveActivity(r2, 65536) != null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f375p0 = r7
            r0 = 1
            r1 = 65536(0x10000, float:9.18355E-41)
            r2 = 0
            if (r7 == 0) goto L6e
            androidx.appcompat.widget.SearchView$SearchAutoComplete r3 = r6.f374p
            int r7 = r7.getSuggestThreshold()
            r3.setThreshold(r7)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r7 = r6.f374p
            android.app.SearchableInfo r3 = r6.f375p0
            int r3 = r3.getImeOptions()
            r7.setImeOptions(r3)
            android.app.SearchableInfo r7 = r6.f375p0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r0) goto L36
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f375p0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L36
            r7 = r7 | r1
            r3 = 524288(0x80000, float:7.34684E-40)
            r7 = r7 | r3
        L36:
            androidx.appcompat.widget.SearchView$SearchAutoComplete r3 = r6.f374p
            r3.setInputType(r7)
            tencent.s0.a r7 = r6.f363e0
            if (r7 == 0) goto L42
            r7.mo3668b(r2)
        L42:
            android.app.SearchableInfo r7 = r6.f375p0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L6b
            tencent.p.e0 r7 = new tencent.p.e0
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f375p0
            java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable$ConstantState> r5 = r6.f383t0
            r7.<init>(r3, r6, r4, r5)
            r6.f363e0 = r7
            androidx.appcompat.widget.SearchView$SearchAutoComplete r3 = r6.f374p
            r3.setAdapter(r7)
            tencent.s0.a r7 = r6.f363e0
            tencent.p.e0 r7 = (tencent.p488p.SuggestionsAdapter) r7
            boolean r3 = r6.f366h0
            if (r3 == 0) goto L68
            r3 = 2
            goto L69
        L68:
            r3 = r0
        L69:
            r7.f16683q = r3
        L6b:
            r6.m12486D()
        L6e:
            android.app.SearchableInfo r7 = r6.f375p0
            r3 = 0
            if (r7 == 0) goto L9f
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L9f
            android.app.SearchableInfo r7 = r6.f375p0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L84
            android.content.Intent r2 = r6.f353R
            goto L8e
        L84:
            android.app.SearchableInfo r7 = r6.f375p0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L8e
            android.content.Intent r2 = r6.f354S
        L8e:
            if (r2 == 0) goto L9f
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r2, r1)
            if (r7 == 0) goto L9f
            goto La0
        L9f:
            r0 = r3
        La0:
            r6.f369k0 = r0
            if (r0 == 0) goto Lab
            androidx.appcompat.widget.SearchView$SearchAutoComplete r7 = r6.f374p
            java.lang.String r0 = "nm"
            r7.setPrivateImeOptions(r0)
        Lab:
            boolean r7 = r6.f362d0
            r6.m12483G(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f364f0 = z;
        m12483G(this.f362d0);
    }

    public void setSuggestionsAdapter(CursorAdapter aVar) {
        this.f363e0 = aVar;
        this.f374p.setAdapter(aVar);
    }

    /* renamed from: t */
    public void m12478t(int i, String str, String str2) {
        getContext().startActivity(m12481q("android.intent.action.SEARCH", null, null, str2, i, null));
    }

    /* renamed from: u */
    public void m12477u() {
        if (!TextUtils.isEmpty(this.f374p.getText())) {
            this.f374p.setText("");
            this.f374p.requestFocus();
            this.f374p.setImeVisibility(true);
        } else if (this.f361c0) {
            AbstractC0070k kVar = this.f357V;
            if (kVar == null || !kVar.m12470a()) {
                clearFocus();
                m12483G(true);
            }
        }
    }

    /* renamed from: v */
    public boolean m12476v(int i) {
        int i2;
        String h;
        AbstractC0072m mVar = this.f359a0;
        if (mVar != null && mVar.m12466b(i)) {
            return false;
        }
        Cursor cursor = this.f363e0.f20095c;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i3 = SuggestionsAdapter.f16677y;
                String h2 = SuggestionsAdapter.m5201h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (h2 == null) {
                    h2 = this.f375p0.getSuggestIntentAction();
                }
                if (h2 == null) {
                    h2 = "android.intent.action.SEARCH";
                }
                String str = h2;
                String h3 = SuggestionsAdapter.m5201h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (h3 == null) {
                    h3 = this.f375p0.getSuggestIntentData();
                }
                if (!(h3 == null || (h = SuggestionsAdapter.m5201h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) == null)) {
                    h3 = h3 + "/" + Uri.encode(h);
                }
                intent = m12481q(str, h3 == null ? null : Uri.parse(h3), SuggestionsAdapter.m5201h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), SuggestionsAdapter.m5201h(cursor, cursor.getColumnIndex("suggest_intent_query")), 0, null);
            } catch (RuntimeException e) {
                try {
                    i2 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i2 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        this.f374p.setImeVisibility(false);
        this.f374p.dismissDropDown();
        return true;
    }

    /* renamed from: w */
    public boolean m12475w(int i) {
        AbstractC0072m mVar = this.f359a0;
        if (mVar != null && mVar.m12467a(i)) {
            return false;
        }
        Editable text = this.f374p.getText();
        Cursor cursor = this.f363e0.f20095c;
        if (cursor == null) {
            return true;
        }
        if (cursor.moveToPosition(i)) {
            CharSequence c = this.f363e0.mo3667c(cursor);
            if (c != null) {
                setQuery(c);
                return true;
            }
            setQuery(text);
            return true;
        }
        setQuery(text);
        return true;
    }

    /* renamed from: x */
    public void m12474x(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: y */
    public void m12473y() {
        m12483G(false);
        this.f374p.requestFocus();
        this.f374p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f360b0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: z */
    public void m12472z() {
        Editable text = this.f374p.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            AbstractC0071l lVar = this.f356U;
            if (lVar == null || !lVar.m12468b(text.toString())) {
                if (this.f375p0 != null) {
                    m12478t(0, null, text.toString());
                }
                this.f374p.setImeVisibility(false);
                this.f374p.dismissDropDown();
            }
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f394z = new Rect();
        this.f346A = new Rect();
        this.f347B = new int[2];
        this.f348C = new int[2];
        this.f379r0 = new RunnableC0061b();
        this.f381s0 = new RunnableC0062c();
        this.f383t0 = new WeakHashMap<>();
        View$OnClickListenerC0065f fVar = new View$OnClickListenerC0065f();
        this.f385u0 = fVar;
        this.f387v0 = new View$OnKeyListenerC0066g();
        C0067h hVar = new C0067h();
        this.f389w0 = hVar;
        C0068i iVar = new C0068i();
        this.f391x0 = iVar;
        C0069j jVar = new C0069j();
        this.f393y0 = jVar;
        this.f395z0 = new C0060a();
        TintTypedArray k0Var = new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, C2348b.f10460u, i, 0));
        LayoutInflater.from(context).inflate(k0Var.m5162m(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f374p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f376q = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.f378r = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.f380s = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f382t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f384u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f386v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f388w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f349D = imageView5;
        Drawable g = k0Var.m5168g(10);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        findViewById.setBackground(g);
        findViewById2.setBackground(k0Var.m5168g(14));
        imageView.setImageDrawable(k0Var.m5168g(13));
        imageView2.setImageDrawable(k0Var.m5168g(7));
        imageView3.setImageDrawable(k0Var.m5168g(4));
        imageView4.setImageDrawable(k0Var.m5168g(16));
        imageView5.setImageDrawable(k0Var.m5168g(13));
        this.f350O = k0Var.m5168g(12);
        imageView.setTooltipText(getResources().getString(R.string.abc_searchview_description_search));
        this.f351P = k0Var.m5162m(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f352Q = k0Var.m5162m(5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f395z0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f387v0);
        searchAutoComplete.setOnFocusChangeListener(new View$OnFocusChangeListenerC0063d());
        setIconifiedByDefault(k0Var.m5174a(8, true));
        int f = k0Var.m5169f(1, -1);
        if (f != -1) {
            setMaxWidth(f);
        }
        this.f355T = k0Var.m5160o(6);
        this.f365g0 = k0Var.m5160o(11);
        int j = k0Var.m5165j(3, -1);
        if (j != -1) {
            setImeOptions(j);
        }
        int j2 = k0Var.m5165j(2, -1);
        if (j2 != -1) {
            setInputType(j2);
        }
        setFocusable(k0Var.m5174a(0, true));
        k0Var.f16731b.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f353R = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f354S = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f390x = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC0064e());
        }
        m12483G(this.f361c0);
        m12486D();
    }
}
