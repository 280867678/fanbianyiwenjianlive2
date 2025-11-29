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
import androidx.appcompat.C0072R;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.customview.view.AbsSavedState;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: p */
    public static final PreQAutoCompleteTextViewReflector f1204p;

    /* renamed from: A */
    public Rect f1205A;

    /* renamed from: B */
    public Rect f1206B;

    /* renamed from: C */
    public int[] f1207C;

    /* renamed from: D */
    public int[] f1208D;

    /* renamed from: E */
    public final ImageView f1209E;

    /* renamed from: F */
    public final Drawable f1210F;

    /* renamed from: G */
    public final int f1211G;

    /* renamed from: H */
    public final int f1212H;

    /* renamed from: I */
    public final Intent f1213I;

    /* renamed from: J */
    public final Intent f1214J;

    /* renamed from: K */
    public final CharSequence f1215K;

    /* renamed from: L */
    public OnQueryTextListener f1216L;

    /* renamed from: M */
    public OnCloseListener f1217M;

    /* renamed from: N */
    public View.OnFocusChangeListener f1218N;

    /* renamed from: O */
    public OnSuggestionListener f1219O;

    /* renamed from: P */
    public View.OnClickListener f1220P;

    /* renamed from: Q */
    public boolean f1221Q;

    /* renamed from: R */
    public boolean f1222R;

    /* renamed from: S */
    public CursorAdapter f1223S;

    /* renamed from: T */
    public boolean f1224T;

    /* renamed from: U */
    public CharSequence f1225U;

    /* renamed from: V */
    public boolean f1226V;

    /* renamed from: W */
    public boolean f1227W;

    /* renamed from: aa */
    public int f1228aa;

    /* renamed from: ba */
    public boolean f1229ba;

    /* renamed from: ca */
    public CharSequence f1230ca;

    /* renamed from: da */
    public CharSequence f1231da;

    /* renamed from: ea */
    public boolean f1232ea;

    /* renamed from: fa */
    public int f1233fa;

    /* renamed from: ga */
    public SearchableInfo f1234ga;

    /* renamed from: ha */
    public Bundle f1235ha;

    /* renamed from: ia */
    public final Runnable f1236ia;

    /* renamed from: ja */
    public Runnable f1237ja;

    /* renamed from: ka */
    public final WeakHashMap<String, Drawable.ConstantState> f1238ka;

    /* renamed from: la */
    public final View.OnClickListener f1239la;

    /* renamed from: ma */
    public View.OnKeyListener f1240ma;

    /* renamed from: na */
    public final TextView.OnEditorActionListener f1241na;

    /* renamed from: oa */
    public final AdapterView.OnItemClickListener f1242oa;

    /* renamed from: pa */
    public final AdapterView.OnItemSelectedListener f1243pa;

    /* renamed from: q */
    public final SearchAutoComplete f1244q;

    /* renamed from: qa */
    public TextWatcher f1245qa;

    /* renamed from: r */
    public final View f1246r;

    /* renamed from: s */
    public final View f1247s;

    /* renamed from: t */
    public final View f1248t;

    /* renamed from: u */
    public final ImageView f1249u;

    /* renamed from: v */
    public final ImageView f1250v;

    /* renamed from: w */
    public final ImageView f1251w;

    /* renamed from: x */
    public final ImageView f1252x;

    /* renamed from: y */
    public final View f1253y;

    /* renamed from: z */
    public UpdatableTouchDelegate f1254z;

    /* loaded from: classes.dex */
    public interface OnCloseListener {
        boolean onClose();
    }

    /* loaded from: classes.dex */
    public interface OnQueryTextListener {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* loaded from: classes.dex */
    public interface OnSuggestionListener {
        boolean onSuggestionClick(int i);

        boolean onSuggestionSelect(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.SearchView.SavedState.1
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
        };

        /* renamed from: c */
        public boolean f1258c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1258c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f1258c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1258c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: d */
        public int f1259d;

        /* renamed from: e */
        public SearchView f1260e;

        /* renamed from: f */
        public boolean f1261f;

        /* renamed from: g */
        public final Runnable f1262g;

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
                return 192;
            }
            if (i < 640 || i2 < 480) {
                return TbsListener.ErrorCode.STARTDOWNLOAD_1;
            }
            return 192;
        }

        /* renamed from: a */
        public void m41737a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.f1204p.m41738c(this);
        }

        /* renamed from: b */
        public boolean m41736b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* renamed from: c */
        public void m41735c() {
            if (this.f1261f) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1261f = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1259d <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1261f) {
                removeCallbacks(this.f1262g);
                post(this.f1262g);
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
            this.f1260e.m41749k();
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
                        this.f1260e.clearFocus();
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
            if (z && this.f1260e.hasFocus() && getVisibility() == 0) {
                this.f1261f = true;
                if (SearchView.m41776a(getContext())) {
                    m41737a();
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
                this.f1261f = false;
                removeCallbacks(this.f1262g);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f1261f = false;
                removeCallbacks(this.f1262g);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f1261f = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f1260e = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f1259d = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C0072R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f1262g = new Runnable() { // from class: androidx.appcompat.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.m41735c();
                }
            };
            this.f1259d = getThreshold();
        }
    }

    /* loaded from: classes.dex */
    private static class UpdatableTouchDelegate extends TouchDelegate {

        /* renamed from: a */
        public final View f1263a;

        /* renamed from: e */
        public final int f1267e;

        /* renamed from: f */
        public boolean f1268f;

        /* renamed from: b */
        public final Rect f1264b = new Rect();

        /* renamed from: d */
        public final Rect f1266d = new Rect();

        /* renamed from: c */
        public final Rect f1265c = new Rect();

        public UpdatableTouchDelegate(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1267e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m41734a(rect, rect2);
            this.f1263a = view;
        }

        /* renamed from: a */
        public void m41734a(Rect rect, Rect rect2) {
            this.f1264b.set(rect);
            this.f1266d.set(rect);
            Rect rect3 = this.f1266d;
            int i = this.f1267e;
            rect3.inset(-i, -i);
            this.f1265c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z2 = true;
            if (action == 0) {
                if (this.f1264b.contains(x, y)) {
                    this.f1268f = true;
                    z = true;
                }
                z = false;
            } else if (action == 1 || action == 2) {
                z = this.f1268f;
                if (z && !this.f1266d.contains(x, y)) {
                    z2 = false;
                }
            } else {
                if (action == 3) {
                    z = this.f1268f;
                    this.f1268f = false;
                }
                z = false;
            }
            if (!z) {
                return false;
            }
            if (!z2 || this.f1265c.contains(x, y)) {
                Rect rect = this.f1265c;
                motionEvent.setLocation(x - rect.left, y - rect.top);
            } else {
                motionEvent.setLocation(this.f1263a.getWidth() / 2, this.f1263a.getHeight() / 2);
            }
            return this.f1263a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f1204p = Build.VERSION.SDK_INT < 29 ? new PreQAutoCompleteTextViewReflector() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C0072R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C0072R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f1244q.setText(charSequence);
        this.f1244q.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: a */
    public void m41769a(CharSequence charSequence, boolean z) {
        this.f1244q.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1244q;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1231da = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m41750j();
        }
    }

    /* renamed from: b */
    public final void m41762b(boolean z) {
        this.f1222R = z;
        int i = 8;
        boolean z2 = false;
        int i2 = z ? 0 : 8;
        boolean z3 = !TextUtils.isEmpty(this.f1244q.getText());
        this.f1249u.setVisibility(i2);
        m41767a(z3);
        this.f1246r.setVisibility(z ? 8 : 0);
        if (this.f1209E.getDrawable() != null && !this.f1221Q) {
            i = 0;
        }
        this.f1209E.setVisibility(i);
        m41746n();
        if (!z3) {
            z2 = true;
        }
        m41759c(z2);
        m41742r();
    }

    /* renamed from: c */
    public final void m41759c(boolean z) {
        int i;
        if (!this.f1229ba || m41754f() || !z) {
            i = 8;
        } else {
            i = 0;
            this.f1250v.setVisibility(8);
        }
        this.f1252x.setVisibility(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1227W = true;
        super.clearFocus();
        this.f1244q.clearFocus();
        this.f1244q.setImeVisibility(false);
        this.f1227W = false;
    }

    /* renamed from: d */
    public boolean m41757d(int i) {
        OnSuggestionListener onSuggestionListener = this.f1219O;
        if (onSuggestionListener != null && onSuggestionListener.onSuggestionSelect(i)) {
            return false;
        }
        m41755e(i);
        return true;
    }

    /* renamed from: e */
    public final boolean m41756e() {
        SearchableInfo searchableInfo = this.f1234ga;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.f1234ga.getVoiceSearchLaunchWebSearch()) {
            intent = this.f1213I;
        } else if (this.f1234ga.getVoiceSearchLaunchRecognizer()) {
            intent = this.f1214J;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    /* renamed from: f */
    public boolean m41754f() {
        return this.f1222R;
    }

    /* renamed from: g */
    public final boolean m41753g() {
        return (this.f1224T || this.f1229ba) && !m41754f();
    }

    public int getImeOptions() {
        return this.f1244q.getImeOptions();
    }

    public int getInputType() {
        return this.f1244q.getInputType();
    }

    public int getMaxWidth() {
        return this.f1228aa;
    }

    public CharSequence getQuery() {
        return this.f1244q.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1225U;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1234ga;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f1215K;
        }
        return getContext().getText(this.f1234ga.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f1212H;
    }

    public int getSuggestionRowLayout() {
        return this.f1211G;
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f1223S;
    }

    /* renamed from: h */
    public void m41752h() {
        if (!TextUtils.isEmpty(this.f1244q.getText())) {
            this.f1244q.setText("");
            this.f1244q.requestFocus();
            this.f1244q.setImeVisibility(true);
        } else if (this.f1221Q) {
            OnCloseListener onCloseListener = this.f1217M;
            if (onCloseListener == null || !onCloseListener.onClose()) {
                clearFocus();
                m41762b(true);
            }
        }
    }

    /* renamed from: i */
    public void m41751i() {
        m41762b(false);
        this.f1244q.requestFocus();
        this.f1244q.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1220P;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: j */
    public void m41750j() {
        Editable text = this.f1244q.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            OnQueryTextListener onQueryTextListener = this.f1216L;
            if (onQueryTextListener == null || !onQueryTextListener.onQueryTextSubmit(text.toString())) {
                if (this.f1234ga != null) {
                    m41777a(0, (String) null, text.toString());
                }
                this.f1244q.setImeVisibility(false);
                m41761c();
            }
        }
    }

    /* renamed from: k */
    public void m41749k() {
        m41762b(m41754f());
        m41747m();
        if (this.f1244q.hasFocus()) {
            m41758d();
        }
    }

    /* renamed from: l */
    public void m41748l() {
        SearchableInfo searchableInfo = this.f1234ga;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(m41764b(this.f1213I, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(m41774a(this.f1214J, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    /* renamed from: m */
    public final void m41747m() {
        post(this.f1236ia);
    }

    /* renamed from: n */
    public final void m41746n() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f1244q.getText());
        int i = 0;
        if (!z2 && (!this.f1221Q || this.f1232ea)) {
            z = false;
        }
        ImageView imageView = this.f1251w;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f1251w.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* renamed from: o */
    public void m41745o() {
        int[] iArr = this.f1244q.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1247s.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1248t.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        m41769a("", false);
        clearFocus();
        m41762b(true);
        this.f1244q.setImeOptions(this.f1233fa);
        this.f1232ea = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
        if (!this.f1232ea) {
            this.f1232ea = true;
            this.f1233fa = this.f1244q.getImeOptions();
            this.f1244q.setImeOptions(this.f1233fa | 33554432);
            this.f1244q.setText("");
            setIconified(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f1236ia);
        post(this.f1237ja);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m41771a(this.f1244q, this.f1205A);
            Rect rect = this.f1206B;
            Rect rect2 = this.f1205A;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            UpdatableTouchDelegate updatableTouchDelegate = this.f1254z;
            if (updatableTouchDelegate == null) {
                this.f1254z = new UpdatableTouchDelegate(this.f1206B, this.f1205A, this.f1244q);
                setTouchDelegate(this.f1254z);
                return;
            }
            updatableTouchDelegate.m41734a(this.f1206B, this.f1205A);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (m41754f()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f1228aa;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1228aa;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f1228aa) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(size2, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        m41762b(savedState.f1258c);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1258c = m41754f();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m41747m();
    }

    /* renamed from: p */
    public final void m41744p() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1244q;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m41770a(queryHint));
    }

    /* renamed from: q */
    public final void m41743q() {
        this.f1244q.setThreshold(this.f1234ga.getSuggestThreshold());
        this.f1244q.setImeOptions(this.f1234ga.getImeOptions());
        int inputType = this.f1234ga.getInputType();
        int i = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1234ga.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | SKWinNTUtils.MEM_RESET;
            }
        }
        this.f1244q.setInputType(inputType);
        CursorAdapter cursorAdapter = this.f1223S;
        if (cursorAdapter != null) {
            cursorAdapter.mo39159a((Cursor) null);
        }
        if (this.f1234ga.getSuggestAuthority() != null) {
            this.f1223S = new SuggestionsAdapter(getContext(), this, this.f1234ga, this.f1238ka);
            this.f1244q.setAdapter(this.f1223S);
            SuggestionsAdapter suggestionsAdapter = (SuggestionsAdapter) this.f1223S;
            if (this.f1226V) {
                i = 2;
            }
            suggestionsAdapter.m41730a(i);
        }
    }

    /* renamed from: r */
    public final void m41742r() {
        this.f1248t.setVisibility((!m41753g() || !(this.f1250v.getVisibility() == 0 || this.f1252x.getVisibility() == 0)) ? 8 : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f1227W || !isFocusable()) {
            return false;
        }
        if (m41754f()) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f1244q.requestFocus(i, rect);
        if (requestFocus) {
            m41762b(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f1235ha = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m41752h();
        } else {
            m41751i();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f1221Q != z) {
            this.f1221Q = z;
            m41762b(z);
            m41744p();
        }
    }

    public void setImeOptions(int i) {
        this.f1244q.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f1244q.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f1228aa = i;
        requestLayout();
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.f1217M = onCloseListener;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1218N = onFocusChangeListener;
    }

    public void setOnQueryTextListener(OnQueryTextListener onQueryTextListener) {
        this.f1216L = onQueryTextListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1220P = onClickListener;
    }

    public void setOnSuggestionListener(OnSuggestionListener onSuggestionListener) {
        this.f1219O = onSuggestionListener;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f1225U = charSequence;
        m41744p();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f1226V = z;
        CursorAdapter cursorAdapter = this.f1223S;
        if (cursorAdapter instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) cursorAdapter).m41730a(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1234ga = searchableInfo;
        if (this.f1234ga != null) {
            m41743q();
            m41744p();
        }
        this.f1229ba = m41756e();
        if (this.f1229ba) {
            this.f1244q.setPrivateImeOptions("nm");
        }
        m41762b(m41754f());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f1224T = z;
        m41762b(m41754f());
    }

    public void setSuggestionsAdapter(CursorAdapter cursorAdapter) {
        this.f1223S = cursorAdapter;
        this.f1244q.setAdapter(this.f1223S);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.searchViewStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PreQAutoCompleteTextViewReflector {

        /* renamed from: a */
        public Method f1255a;

        /* renamed from: b */
        public Method f1256b;

        /* renamed from: c */
        public Method f1257c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public PreQAutoCompleteTextViewReflector() {
            this.f1255a = null;
            this.f1256b = null;
            this.f1257c = null;
            m41741a();
            try {
                this.f1255a = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1255a.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.f1256b = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1256b.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.f1257c = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1257c.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: a */
        public void m41740a(AutoCompleteTextView autoCompleteTextView) {
            m41741a();
            Method method = this.f1256b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        public void m41739b(AutoCompleteTextView autoCompleteTextView) {
            m41741a();
            Method method = this.f1255a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: c */
        public void m41738c(AutoCompleteTextView autoCompleteTextView) {
            m41741a();
            Method method = this.f1257c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, true);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public static void m41741a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1205A = new Rect();
        this.f1206B = new Rect();
        this.f1207C = new int[2];
        this.f1208D = new int[2];
        this.f1236ia = new Runnable() { // from class: androidx.appcompat.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.m41745o();
            }
        };
        this.f1237ja = new Runnable() { // from class: androidx.appcompat.widget.SearchView.2
            @Override // java.lang.Runnable
            public void run() {
                CursorAdapter cursorAdapter = SearchView.this.f1223S;
                if (cursorAdapter instanceof SuggestionsAdapter) {
                    cursorAdapter.mo39159a((Cursor) null);
                }
            }
        };
        this.f1238ka = new WeakHashMap<>();
        this.f1239la = new View.OnClickListener() { // from class: androidx.appcompat.widget.SearchView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchView searchView = SearchView.this;
                if (view == searchView.f1249u) {
                    searchView.m41751i();
                } else if (view == searchView.f1251w) {
                    searchView.m41752h();
                } else if (view == searchView.f1250v) {
                    searchView.m41750j();
                } else if (view == searchView.f1252x) {
                    searchView.m41748l();
                } else if (view == searchView.f1244q) {
                    searchView.m41758d();
                }
            }
        };
        this.f1240ma = new View.OnKeyListener() { // from class: androidx.appcompat.widget.SearchView.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                SearchView searchView = SearchView.this;
                if (searchView.f1234ga == null) {
                    return false;
                }
                if (searchView.f1244q.isPopupShowing() && SearchView.this.f1244q.getListSelection() != -1) {
                    return SearchView.this.m41772a(view, i2, keyEvent);
                }
                if (SearchView.this.f1244q.m41736b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView2 = SearchView.this;
                searchView2.m41777a(0, (String) null, searchView2.f1244q.getText().toString());
                return true;
            }
        };
        this.f1241na = new TextView.OnEditorActionListener() { // from class: androidx.appcompat.widget.SearchView.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                SearchView.this.m41750j();
                return true;
            }
        };
        this.f1242oa = new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.SearchView.8
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m41765b(i2, 0, null);
            }
        };
        this.f1243pa = new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.SearchView.9
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m41757d(i2);
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        };
        this.f1245qa = new TextWatcher() { // from class: androidx.appcompat.widget.SearchView.10
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView.this.m41760c(charSequence);
            }
        };
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, C0072R.styleable.SearchView, i, 0);
        LayoutInflater.from(context).inflate(a.m41665g(C0072R.styleable.SearchView_layout, C0072R.C0078layout.abc_search_view), (ViewGroup) this, true);
        this.f1244q = (SearchAutoComplete) findViewById(C0072R.C0076id.search_src_text);
        this.f1244q.setSearchView(this);
        this.f1246r = findViewById(C0072R.C0076id.search_edit_frame);
        this.f1247s = findViewById(C0072R.C0076id.search_plate);
        this.f1248t = findViewById(C0072R.C0076id.submit_area);
        this.f1249u = (ImageView) findViewById(C0072R.C0076id.search_button);
        this.f1250v = (ImageView) findViewById(C0072R.C0076id.search_go_btn);
        this.f1251w = (ImageView) findViewById(C0072R.C0076id.search_close_btn);
        this.f1252x = (ImageView) findViewById(C0072R.C0076id.search_voice_btn);
        this.f1209E = (ImageView) findViewById(C0072R.C0076id.search_mag_icon);
        ViewCompat.m39644a(this.f1247s, a.m41677b(C0072R.styleable.SearchView_queryBackground));
        ViewCompat.m39644a(this.f1248t, a.m41677b(C0072R.styleable.SearchView_submitBackground));
        this.f1249u.setImageDrawable(a.m41677b(C0072R.styleable.SearchView_searchIcon));
        this.f1250v.setImageDrawable(a.m41677b(C0072R.styleable.SearchView_goIcon));
        this.f1251w.setImageDrawable(a.m41677b(C0072R.styleable.SearchView_closeIcon));
        this.f1252x.setImageDrawable(a.m41677b(C0072R.styleable.SearchView_voiceIcon));
        this.f1209E.setImageDrawable(a.m41677b(C0072R.styleable.SearchView_searchIcon));
        this.f1210F = a.m41677b(C0072R.styleable.SearchView_searchHintIcon);
        TooltipCompat.m41589a(this.f1249u, getResources().getString(C0072R.string.abc_searchview_description_search));
        this.f1211G = a.m41665g(C0072R.styleable.SearchView_suggestionRowLayout, C0072R.C0078layout.abc_search_dropdown_item_icons_2line);
        this.f1212H = a.m41665g(C0072R.styleable.SearchView_commitIcon, 0);
        this.f1249u.setOnClickListener(this.f1239la);
        this.f1251w.setOnClickListener(this.f1239la);
        this.f1250v.setOnClickListener(this.f1239la);
        this.f1252x.setOnClickListener(this.f1239la);
        this.f1244q.setOnClickListener(this.f1239la);
        this.f1244q.addTextChangedListener(this.f1245qa);
        this.f1244q.setOnEditorActionListener(this.f1241na);
        this.f1244q.setOnItemClickListener(this.f1242oa);
        this.f1244q.setOnItemSelectedListener(this.f1243pa);
        this.f1244q.setOnKeyListener(this.f1240ma);
        this.f1244q.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: androidx.appcompat.widget.SearchView.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                SearchView searchView = SearchView.this;
                View.OnFocusChangeListener onFocusChangeListener = searchView.f1218N;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                }
            }
        });
        setIconifiedByDefault(a.m41682a(C0072R.styleable.SearchView_iconifiedByDefault, true));
        int c = a.m41673c(C0072R.styleable.SearchView_android_maxWidth, -1);
        if (c != -1) {
            setMaxWidth(c);
        }
        this.f1215K = a.m41670e(C0072R.styleable.SearchView_defaultQueryHint);
        this.f1225U = a.m41670e(C0072R.styleable.SearchView_queryHint);
        int d = a.m41671d(C0072R.styleable.SearchView_android_imeOptions, -1);
        if (d != -1) {
            setImeOptions(d);
        }
        int d2 = a.m41671d(C0072R.styleable.SearchView_android_inputType, -1);
        if (d2 != -1) {
            setInputType(d2);
        }
        setFocusable(a.m41682a(C0072R.styleable.SearchView_android_focusable, true));
        a.m41678b();
        this.f1213I = new Intent("android.speech.action.WEB_SEARCH");
        this.f1213I.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        this.f1213I.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.f1214J = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1214J.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        this.f1253y = findViewById(this.f1244q.getDropDownAnchor());
        View view = this.f1253y;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.appcompat.widget.SearchView.4
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    SearchView.this.m41766b();
                }
            });
        }
        m41762b(this.f1221Q);
        m41744p();
    }

    /* renamed from: c */
    public void m41760c(CharSequence charSequence) {
        Editable text = this.f1244q.getText();
        this.f1231da = text;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(text);
        m41767a(z2);
        if (z2) {
            z = false;
        }
        m41759c(z);
        m41746n();
        m41742r();
        if (this.f1216L != null && !TextUtils.equals(charSequence, this.f1230ca)) {
            this.f1216L.onQueryTextChange(charSequence.toString());
        }
        this.f1230ca = charSequence.toString();
    }

    /* renamed from: d */
    public void m41758d() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1244q.refreshAutoCompleteResults();
            return;
        }
        f1204p.m41739b(this.f1244q);
        f1204p.m41740a(this.f1244q);
    }

    /* renamed from: a */
    public final void m41771a(View view, Rect rect) {
        view.getLocationInWindow(this.f1207C);
        getLocationInWindow(this.f1208D);
        int[] iArr = this.f1207C;
        int i = iArr[1];
        int[] iArr2 = this.f1208D;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    /* renamed from: e */
    public final void m41755e(int i) {
        Editable text = this.f1244q.getText();
        Cursor a = this.f1223S.mo39160a();
        if (a != null) {
            if (a.moveToPosition(i)) {
                CharSequence convertToString = this.f1223S.convertToString(a);
                if (convertToString != null) {
                    setQuery(convertToString);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    /* renamed from: a */
    public final void m41767a(boolean z) {
        this.f1250v.setVisibility((!this.f1224T || !m41753g() || !hasFocus() || (!z && this.f1229ba)) ? 8 : 0);
    }

    /* renamed from: b */
    public void m41763b(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: b */
    public void m41766b() {
        int i;
        if (this.f1253y.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1247s.getPaddingLeft();
            Rect rect = new Rect();
            boolean a = ViewUtils.m41570a(this);
            int dimensionPixelSize = this.f1221Q ? resources.getDimensionPixelSize(C0072R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C0072R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f1244q.getDropDownBackground().getPadding(rect);
            if (a) {
                i = -rect.left;
            } else {
                i = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.f1244q.setDropDownHorizontalOffset(i);
            this.f1244q.setDropDownWidth((((this.f1253y.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: a */
    public boolean m41772a(View view, int i, KeyEvent keyEvent) {
        if (this.f1234ga != null && this.f1223S != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m41765b(this.f1244q.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.f1244q.setSelection(i == 21 ? 0 : this.f1244q.length());
                this.f1244q.setListSelection(0);
                this.f1244q.clearListSelection();
                this.f1244q.m41737a();
                return true;
            } else if (i != 19 || this.f1244q.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m41761c() {
        this.f1244q.dismissDropDown();
    }

    /* renamed from: a */
    public final CharSequence m41770a(CharSequence charSequence) {
        if (!this.f1221Q || this.f1210F == null) {
            return charSequence;
        }
        int textSize = (int) (this.f1244q.getTextSize() * 1.25d);
        this.f1210F.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1210F), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: b */
    public boolean m41765b(int i, int i2, String str) {
        OnSuggestionListener onSuggestionListener = this.f1219O;
        if (onSuggestionListener != null && onSuggestionListener.onSuggestionClick(i)) {
            return false;
        }
        m41778a(i, 0, (String) null);
        this.f1244q.setImeVisibility(false);
        m41761c();
        return true;
    }

    /* renamed from: a */
    public final boolean m41778a(int i, int i2, String str) {
        Cursor a = this.f1223S.mo39160a();
        if (a == null || !a.moveToPosition(i)) {
            return false;
        }
        m41775a(m41773a(a, i2, str));
        return true;
    }

    /* renamed from: b */
    public final Intent m41764b(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: a */
    public final void m41775a(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e) {
                Log.e("SearchView", "Failed launch activity: " + intent, e);
            }
        }
    }

    /* renamed from: a */
    public void m41777a(int i, String str, String str2) {
        getContext().startActivity(m41768a("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i, str));
    }

    /* renamed from: a */
    public final Intent m41768a(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1231da);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1235ha;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1234ga.getSearchActivity());
        return intent;
    }

    /* renamed from: a */
    public final Intent m41774a(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1235ha;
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

    /* renamed from: a */
    public final Intent m41773a(Cursor cursor, int i, String str) {
        int i2;
        Uri uri;
        String a;
        try {
            String a2 = SuggestionsAdapter.m41726a(cursor, "suggest_intent_action");
            if (a2 == null) {
                a2 = this.f1234ga.getSuggestIntentAction();
            }
            if (a2 == null) {
                a2 = "android.intent.action.SEARCH";
            }
            String str2 = a2;
            String a3 = SuggestionsAdapter.m41726a(cursor, "suggest_intent_data");
            if (a3 == null) {
                a3 = this.f1234ga.getSuggestIntentData();
            }
            if (!(a3 == null || (a = SuggestionsAdapter.m41726a(cursor, "suggest_intent_data_id")) == null)) {
                a3 = a3 + "/" + Uri.encode(a);
            }
            if (a3 == null) {
                uri = null;
            } else {
                uri = Uri.parse(a3);
            }
            return m41768a(str2, uri, SuggestionsAdapter.m41726a(cursor, "suggest_intent_extra_data"), SuggestionsAdapter.m41726a(cursor, "suggest_intent_query"), i, str);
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

    /* renamed from: a */
    public static boolean m41776a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }
}
