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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.exoplayer2.extractor.ts.p;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.c.c {
    static final boolean N1 = false;
    static final String O1 = "SearchView";
    private static final String P1 = "nm";
    static final n Q1;
    private boolean A1;
    private int B1;
    SearchableInfo C1;
    private Bundle D1;
    private final Runnable E1;
    private Runnable F1;
    private final WeakHashMap<String, Drawable.ConstantState> G1;
    private final View.OnClickListener H1;
    View.OnKeyListener I1;
    private final TextView.OnEditorActionListener J1;
    private final AdapterView.OnItemClickListener K1;
    private final AdapterView.OnItemSelectedListener L1;
    private TextWatcher M1;
    final SearchAutoComplete P0;
    private final View Q0;
    private final View R0;
    private final View S0;
    final ImageView T0;
    final ImageView U0;
    final ImageView V0;
    final ImageView W0;
    private final View X0;
    private o Y0;
    private Rect Z0;
    private Rect a1;
    private int[] b1;
    private int[] c1;
    private final ImageView d1;
    private final Drawable e1;
    private final int f1;
    private final int g1;
    private final Intent h1;
    private final Intent i1;
    private final CharSequence j1;
    private l k1;
    private k l1;
    View.OnFocusChangeListener m1;
    private m n1;
    private View.OnClickListener o1;
    private boolean p1;
    private boolean q1;
    b.d.b.a r1;
    private boolean s1;
    private CharSequence t1;
    private boolean u1;
    private boolean v1;
    private int w1;
    private boolean x1;
    private CharSequence y1;
    private CharSequence z1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean o0;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.o0 + com.alipay.sdk.util.g.f3195d;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.o0));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        private int r0;
        private SearchView s0;
        private boolean t0;
        final Runnable u0;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.c();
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
            if (i >= 600) {
                return p.u;
            }
            if (i < 640 || i2 < 480) {
                return 160;
            }
            return p.u;
        }

        void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.Q1.c(this);
        }

        boolean b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void c() {
            if (this.t0) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.t0 = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.r0 <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.t0) {
                removeCallbacks(this.u0);
                post(this.u0);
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
            this.s0.p();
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
                        this.s0.clearFocus();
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
            if (z && this.s0.hasFocus() && getVisibility() == 0) {
                this.t0 = true;
                if (SearchView.a(getContext())) {
                    a();
                }
            }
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
                this.t0 = false;
                removeCallbacks(this.u0);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.t0 = false;
                removeCallbacks(this.u0);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.t0 = true;
            }
        }

        void setSearchView(SearchView searchView) {
            this.s0 = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.r0 = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.u0 = new a();
            this.r0 = getThreshold();
        }
    }

    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.b(charSequence);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.r();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.d.b.a aVar = SearchView.this.r1;
            if (aVar instanceof z) {
                aVar.b(null);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.m1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            SearchView.this.g();
        }
    }

    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.T0) {
                searchView.n();
            } else if (view == searchView.V0) {
                searchView.m();
            } else if (view == searchView.U0) {
                searchView.o();
            } else if (view == searchView.W0) {
                searchView.q();
            } else if (view == searchView.P0) {
                searchView.h();
            }
        }
    }

    /* loaded from: classes.dex */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.C1 == null) {
                return false;
            }
            if (searchView.P0.isPopupShowing() && SearchView.this.P0.getListSelection() != -1) {
                return SearchView.this.a(view, i, keyEvent);
            }
            if (SearchView.this.P0.b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.a(0, (String) null, searchView2.P0.getText().toString());
            return true;
        }
    }

    /* loaded from: classes.dex */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.o();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.a(i, 0, (String) null);
        }
    }

    /* loaded from: classes.dex */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.d(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        boolean a();
    }

    /* loaded from: classes.dex */
    public interface l {
        boolean a(String str);

        boolean b(String str);
    }

    /* loaded from: classes.dex */
    public interface m {
        boolean a(int i);

        boolean b(int i);
    }

    /* loaded from: classes.dex */
    private static class o extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final View f192a;
        private final int e;
        private boolean f;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f193b = new Rect();

        /* renamed from: d  reason: collision with root package name */
        private final Rect f195d = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private final Rect f194c = new Rect();

        public o(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            a(rect, rect2);
            this.f192a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f193b.set(rect);
            this.f195d.set(rect);
            Rect rect3 = this.f195d;
            int i = this.e;
            rect3.inset(-i, -i);
            this.f194c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z2 = true;
            if (action == 0) {
                if (this.f193b.contains(x, y)) {
                    this.f = true;
                    z = true;
                }
                z = false;
            } else if (action == 1 || action == 2) {
                z = this.f;
                if (z && !this.f195d.contains(x, y)) {
                    z2 = false;
                }
            } else {
                if (action == 3) {
                    z = this.f;
                    this.f = false;
                }
                z = false;
            }
            if (!z) {
                return false;
            }
            if (!z2 || this.f194c.contains(x, y)) {
                Rect rect = this.f194c;
                motionEvent.setLocation(x - rect.left, y - rect.top);
            } else {
                motionEvent.setLocation(this.f192a.getWidth() / 2, this.f192a.getHeight() / 2);
            }
            return this.f192a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        Q1 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private void b(boolean z) {
        this.q1 = z;
        int i2 = 0;
        int i3 = z ? 0 : 8;
        boolean z2 = !TextUtils.isEmpty(this.P0.getText());
        this.T0.setVisibility(i3);
        a(z2);
        this.Q0.setVisibility(z ? 8 : 0);
        if (this.d1.getDrawable() == null || this.p1) {
            i2 = 8;
        }
        this.d1.setVisibility(i2);
        w();
        c(!z2);
        z();
    }

    private CharSequence c(CharSequence charSequence) {
        if (!this.p1 || this.e1 == null) {
            return charSequence;
        }
        int textSize = (int) (this.P0.getTextSize() * 1.25d);
        this.e1.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.e1), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private void e(int i2) {
        Editable text = this.P0.getText();
        Cursor a2 = this.r1.a();
        if (a2 != null) {
            if (a2.moveToPosition(i2)) {
                CharSequence a3 = this.r1.a(a2);
                if (a3 != null) {
                    setQuery(a3);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void s() {
        this.P0.dismissDropDown();
    }

    private void setQuery(CharSequence charSequence) {
        this.P0.setText(charSequence);
        this.P0.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    private boolean t() {
        SearchableInfo searchableInfo = this.C1;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.C1.getVoiceSearchLaunchWebSearch()) {
            intent = this.h1;
        } else if (this.C1.getVoiceSearchLaunchRecognizer()) {
            intent = this.i1;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    private boolean u() {
        return (this.s1 || this.x1) && !j();
    }

    private void v() {
        post(this.E1);
    }

    private void w() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.P0.getText());
        int i2 = 0;
        if (!z2 && (!this.p1 || this.A1)) {
            z = false;
        }
        ImageView imageView = this.V0;
        if (!z) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        Drawable drawable = this.V0.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void x() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.P0;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(c(queryHint));
    }

    private void y() {
        this.P0.setThreshold(this.C1.getSuggestThreshold());
        this.P0.setImeOptions(this.C1.getImeOptions());
        int inputType = this.C1.getInputType();
        int i2 = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.C1.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.P0.setInputType(inputType);
        b.d.b.a aVar = this.r1;
        if (aVar != null) {
            aVar.b(null);
        }
        if (this.C1.getSuggestAuthority() != null) {
            this.r1 = new z(getContext(), this, this.C1, this.G1);
            this.P0.setAdapter(this.r1);
            z zVar = (z) this.r1;
            if (this.u1) {
                i2 = 2;
            }
            zVar.c(i2);
        }
    }

    private void z() {
        this.S0.setVisibility((!u() || !(this.U0.getVisibility() == 0 || this.W0.getVisibility() == 0)) ? 8 : 0);
    }

    public void a(CharSequence charSequence, boolean z) {
        this.P0.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.P0;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.z1 = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            o();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.v1 = true;
        super.clearFocus();
        this.P0.clearFocus();
        this.P0.setImeVisibility(false);
        this.v1 = false;
    }

    @Override // androidx.appcompat.c.c
    public void d() {
        a("", false);
        clearFocus();
        b(true);
        this.P0.setImeOptions(this.B1);
        this.A1 = false;
    }

    void g() {
        int i2;
        if (this.X0.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.R0.getPaddingLeft();
            Rect rect = new Rect();
            boolean a2 = l0.a(this);
            int dimensionPixelSize = this.p1 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.P0.getDropDownBackground().getPadding(rect);
            if (a2) {
                i2 = -rect.left;
            } else {
                i2 = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.P0.setDropDownHorizontalOffset(i2);
            this.P0.setDropDownWidth((((this.X0.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public int getImeOptions() {
        return this.P0.getImeOptions();
    }

    public int getInputType() {
        return this.P0.getInputType();
    }

    public int getMaxWidth() {
        return this.w1;
    }

    public CharSequence getQuery() {
        return this.P0.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.t1;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.C1;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.j1;
        }
        return getContext().getText(this.C1.getHintId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.g1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f1;
    }

    public b.d.b.a getSuggestionsAdapter() {
        return this.r1;
    }

    void h() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.P0.refreshAutoCompleteResults();
            return;
        }
        Q1.b(this.P0);
        Q1.a(this.P0);
    }

    public boolean i() {
        return this.p1;
    }

    public boolean j() {
        return this.q1;
    }

    public boolean k() {
        return this.u1;
    }

    public boolean l() {
        return this.s1;
    }

    void m() {
        if (!TextUtils.isEmpty(this.P0.getText())) {
            this.P0.setText("");
            this.P0.requestFocus();
            this.P0.setImeVisibility(true);
        } else if (this.p1) {
            k kVar = this.l1;
            if (kVar == null || !kVar.a()) {
                clearFocus();
                b(true);
            }
        }
    }

    void n() {
        b(false);
        this.P0.requestFocus();
        this.P0.setImeVisibility(true);
        View.OnClickListener onClickListener = this.o1;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void o() {
        Editable text = this.P0.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            l lVar = this.k1;
            if (lVar == null || !lVar.b(text.toString())) {
                if (this.C1 != null) {
                    a(0, (String) null, text.toString());
                }
                this.P0.setImeVisibility(false);
                s();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.E1);
        post(this.F1);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            a(this.P0, this.Z0);
            Rect rect = this.a1;
            Rect rect2 = this.Z0;
            rect.set(rect2.left, 0, rect2.right, i5 - i3);
            o oVar = this.Y0;
            if (oVar == null) {
                this.Y0 = new o(this.a1, this.Z0, this.P0);
                setTouchDelegate(this.Y0);
                return;
            }
            oVar.a(this.a1, this.Z0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        if (j()) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            int i5 = this.w1;
            size = i5 > 0 ? Math.min(i5, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.w1;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i4 = this.w1) > 0) {
            size = Math.min(i4, size);
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        b(savedState.o0);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = j();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        v();
    }

    void p() {
        b(j());
        v();
        if (this.P0.hasFocus()) {
            h();
        }
    }

    void q() {
        SearchableInfo searchableInfo = this.C1;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(b(this.h1, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(a(this.i1, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w(O1, "Could not find voice search activity");
            }
        }
    }

    void r() {
        int[] iArr = this.P0.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.R0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.S0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i2, Rect rect) {
        if (this.v1 || !isFocusable()) {
            return false;
        }
        if (j()) {
            return super.requestFocus(i2, rect);
        }
        boolean requestFocus = this.P0.requestFocus(i2, rect);
        if (requestFocus) {
            b(false);
        }
        return requestFocus;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.D1 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m();
        } else {
            n();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.p1 != z) {
            this.p1 = z;
            b(z);
            x();
        }
    }

    public void setImeOptions(int i2) {
        this.P0.setImeOptions(i2);
    }

    public void setInputType(int i2) {
        this.P0.setInputType(i2);
    }

    public void setMaxWidth(int i2) {
        this.w1 = i2;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
        this.l1 = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.m1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
        this.k1 = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.o1 = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
        this.n1 = mVar;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.t1 = charSequence;
        x();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.u1 = z;
        b.d.b.a aVar = this.r1;
        if (aVar instanceof z) {
            ((z) aVar).c(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.C1 = searchableInfo;
        if (this.C1 != null) {
            y();
            x();
        }
        this.x1 = t();
        if (this.x1) {
            this.P0.setPrivateImeOptions(P1);
        }
        b(j());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.s1 = z;
        b(j());
    }

    public void setSuggestionsAdapter(b.d.b.a aVar) {
        this.r1 = aVar;
        this.P0.setAdapter(this.r1);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n {

        /* renamed from: a  reason: collision with root package name */
        private Method f189a;

        /* renamed from: b  reason: collision with root package name */
        private Method f190b;

        /* renamed from: c  reason: collision with root package name */
        private Method f191c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        n() {
            this.f189a = null;
            this.f190b = null;
            this.f191c = null;
            a();
            try {
                this.f189a = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f189a.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.f190b = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f190b.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.f191c = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f191c.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            a();
            Method method = this.f190b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            a();
            Method method = this.f189a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            a();
            Method method = this.f191c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, true);
                } catch (Exception unused) {
                }
            }
        }

        private static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.Z0 = new Rect();
        this.a1 = new Rect();
        this.b1 = new int[2];
        this.c1 = new int[2];
        this.E1 = new b();
        this.F1 = new c();
        this.G1 = new WeakHashMap<>();
        this.H1 = new f();
        this.I1 = new g();
        this.J1 = new h();
        this.K1 = new i();
        this.L1 = new j();
        this.M1 = new a();
        f0 a2 = f0.a(context, attributeSet, R.styleable.SearchView, i2, 0);
        LayoutInflater.from(context).inflate(a2.g(R.styleable.SearchView_layout, R.layout.abc_search_view), (ViewGroup) this, true);
        this.P0 = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.P0.setSearchView(this);
        this.Q0 = findViewById(R.id.search_edit_frame);
        this.R0 = findViewById(R.id.search_plate);
        this.S0 = findViewById(R.id.submit_area);
        this.T0 = (ImageView) findViewById(R.id.search_button);
        this.U0 = (ImageView) findViewById(R.id.search_go_btn);
        this.V0 = (ImageView) findViewById(R.id.search_close_btn);
        this.W0 = (ImageView) findViewById(R.id.search_voice_btn);
        this.d1 = (ImageView) findViewById(R.id.search_mag_icon);
        ViewCompat.a(this.R0, a2.b(R.styleable.SearchView_queryBackground));
        ViewCompat.a(this.S0, a2.b(R.styleable.SearchView_submitBackground));
        this.T0.setImageDrawable(a2.b(R.styleable.SearchView_searchIcon));
        this.U0.setImageDrawable(a2.b(R.styleable.SearchView_goIcon));
        this.V0.setImageDrawable(a2.b(R.styleable.SearchView_closeIcon));
        this.W0.setImageDrawable(a2.b(R.styleable.SearchView_voiceIcon));
        this.d1.setImageDrawable(a2.b(R.styleable.SearchView_searchIcon));
        this.e1 = a2.b(R.styleable.SearchView_searchHintIcon);
        h0.a(this.T0, getResources().getString(R.string.abc_searchview_description_search));
        this.f1 = a2.g(R.styleable.SearchView_suggestionRowLayout, R.layout.abc_search_dropdown_item_icons_2line);
        this.g1 = a2.g(R.styleable.SearchView_commitIcon, 0);
        this.T0.setOnClickListener(this.H1);
        this.V0.setOnClickListener(this.H1);
        this.U0.setOnClickListener(this.H1);
        this.W0.setOnClickListener(this.H1);
        this.P0.setOnClickListener(this.H1);
        this.P0.addTextChangedListener(this.M1);
        this.P0.setOnEditorActionListener(this.J1);
        this.P0.setOnItemClickListener(this.K1);
        this.P0.setOnItemSelectedListener(this.L1);
        this.P0.setOnKeyListener(this.I1);
        this.P0.setOnFocusChangeListener(new d());
        setIconifiedByDefault(a2.a(R.styleable.SearchView_iconifiedByDefault, true));
        int c2 = a2.c(R.styleable.SearchView_android_maxWidth, -1);
        if (c2 != -1) {
            setMaxWidth(c2);
        }
        this.j1 = a2.g(R.styleable.SearchView_defaultQueryHint);
        this.t1 = a2.g(R.styleable.SearchView_queryHint);
        int d2 = a2.d(R.styleable.SearchView_android_imeOptions, -1);
        if (d2 != -1) {
            setImeOptions(d2);
        }
        int d3 = a2.d(R.styleable.SearchView_android_inputType, -1);
        if (d3 != -1) {
            setInputType(d3);
        }
        setFocusable(a2.a(R.styleable.SearchView_android_focusable, true));
        a2.g();
        this.h1 = new Intent("android.speech.action.WEB_SEARCH");
        this.h1.addFlags(268435456);
        this.h1.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.i1 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.i1.addFlags(268435456);
        this.X0 = findViewById(this.P0.getDropDownAnchor());
        View view = this.X0;
        if (view != null) {
            view.addOnLayoutChangeListener(new e());
        }
        b(this.p1);
        x();
    }

    private void a(View view, Rect rect) {
        view.getLocationInWindow(this.b1);
        getLocationInWindow(this.c1);
        int[] iArr = this.b1;
        int i2 = iArr[1];
        int[] iArr2 = this.c1;
        int i3 = i2 - iArr2[1];
        int i4 = iArr[0] - iArr2[0];
        rect.set(i4, i3, view.getWidth() + i4, view.getHeight() + i3);
    }

    boolean d(int i2) {
        m mVar = this.n1;
        if (mVar != null && mVar.a(i2)) {
            return false;
        }
        e(i2);
        return true;
    }

    private void c(boolean z) {
        int i2;
        if (!this.x1 || j() || !z) {
            i2 = 8;
        } else {
            i2 = 0;
            this.U0.setVisibility(8);
        }
        this.W0.setVisibility(i2);
    }

    @Override // androidx.appcompat.c.c
    public void c() {
        if (!this.A1) {
            this.A1 = true;
            this.B1 = this.P0.getImeOptions();
            this.P0.setImeOptions(this.B1 | 33554432);
            this.P0.setText("");
            setIconified(false);
        }
    }

    private void a(boolean z) {
        this.U0.setVisibility((!this.s1 || !u() || !hasFocus() || (!z && this.x1)) ? 8 : 0);
    }

    void b(CharSequence charSequence) {
        Editable text = this.P0.getText();
        this.z1 = text;
        boolean z = !TextUtils.isEmpty(text);
        a(z);
        c(!z);
        w();
        z();
        if (this.k1 != null && !TextUtils.equals(charSequence, this.y1)) {
            this.k1.a(charSequence.toString());
        }
        this.y1 = charSequence.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(CharSequence charSequence) {
        setQuery(charSequence);
    }

    boolean a(View view, int i2, KeyEvent keyEvent) {
        if (this.C1 != null && this.r1 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i2 == 66 || i2 == 84 || i2 == 61) {
                return a(this.P0.getListSelection(), 0, (String) null);
            }
            if (i2 == 21 || i2 == 22) {
                this.P0.setSelection(i2 == 21 ? 0 : this.P0.length());
                this.P0.setListSelection(0);
                this.P0.clearListSelection();
                this.P0.a();
                return true;
            } else if (i2 != 19 || this.P0.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    private boolean b(int i2, int i3, String str) {
        Cursor a2 = this.r1.a();
        if (a2 == null || !a2.moveToPosition(i2)) {
            return false;
        }
        a(a(a2, i3, str));
        return true;
    }

    private Intent b(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    boolean a(int i2, int i3, String str) {
        m mVar = this.n1;
        if (mVar != null && mVar.b(i2)) {
            return false;
        }
        b(i2, 0, null);
        this.P0.setImeVisibility(false);
        s();
        return true;
    }

    private void a(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e2) {
                Log.e(O1, "Failed launch activity: " + intent, e2);
            }
        }
    }

    void a(int i2, String str, String str2) {
        getContext().startActivity(a("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i2, str));
    }

    private Intent a(String str, Uri uri, String str2, String str3, int i2, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.z1);
        if (str3 != null) {
            intent.putExtra(c.c.a.a.a.d.f2693b, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.D1;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i2 != 0) {
            intent.putExtra("action_key", i2);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.C1.getSearchActivity());
        return intent;
    }

    private Intent a(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.D1;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        int i2 = 1;
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String str = null;
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i2 = searchableInfo.getVoiceMaxResults();
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i2);
        if (searchActivity != null) {
            str = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent a(Cursor cursor, int i2, String str) {
        int i3;
        Uri uri;
        String a2;
        try {
            String a3 = z.a(cursor, "suggest_intent_action");
            if (a3 == null) {
                a3 = this.C1.getSuggestIntentAction();
            }
            if (a3 == null) {
                a3 = "android.intent.action.SEARCH";
            }
            String a4 = z.a(cursor, "suggest_intent_data");
            if (a4 == null) {
                a4 = this.C1.getSuggestIntentData();
            }
            if (!(a4 == null || (a2 = z.a(cursor, "suggest_intent_data_id")) == null)) {
                a4 = a4 + "/" + Uri.encode(a2);
            }
            if (a4 == null) {
                uri = null;
            } else {
                uri = Uri.parse(a4);
            }
            return a(a3, uri, z.a(cursor, "suggest_intent_extra_data"), z.a(cursor, "suggest_intent_query"), i2, str);
        } catch (RuntimeException e2) {
            try {
                i3 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i3 = -1;
            }
            Log.w(O1, "Search suggestions cursor at row " + i3 + " returned exception.", e2);
            return null;
        }
    }

    static boolean a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }
}
