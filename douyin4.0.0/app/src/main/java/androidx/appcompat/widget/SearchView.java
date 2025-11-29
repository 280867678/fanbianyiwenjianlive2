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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.p014c.p015a.CursorAdapter;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.gms.p202a.C2887d;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: a */
    static final boolean f1245a = false;

    /* renamed from: b */
    static final String f1246b = "SearchView";

    /* renamed from: q */
    static final C0230d f1247q;

    /* renamed from: s */
    private static final String f1248s = "nm";

    /* renamed from: A */
    private int[] f1249A;

    /* renamed from: B */
    private int[] f1250B;

    /* renamed from: C */
    private final ImageView f1251C;

    /* renamed from: D */
    private final Drawable f1252D;

    /* renamed from: E */
    private final int f1253E;

    /* renamed from: F */
    private final int f1254F;

    /* renamed from: G */
    private final Intent f1255G;

    /* renamed from: H */
    private final Intent f1256H;

    /* renamed from: I */
    private final CharSequence f1257I;

    /* renamed from: J */
    private AbstractC0228b f1258J;

    /* renamed from: K */
    private AbstractC0227a f1259K;

    /* renamed from: L */
    private AbstractC0229c f1260L;

    /* renamed from: M */
    private View.OnClickListener f1261M;

    /* renamed from: N */
    private boolean f1262N;

    /* renamed from: O */
    private boolean f1263O;

    /* renamed from: P */
    private boolean f1264P;

    /* renamed from: Q */
    private CharSequence f1265Q;

    /* renamed from: R */
    private boolean f1266R;

    /* renamed from: S */
    private boolean f1267S;

    /* renamed from: T */
    private int f1268T;

    /* renamed from: U */
    private boolean f1269U;

    /* renamed from: V */
    private CharSequence f1270V;

    /* renamed from: W */
    private CharSequence f1271W;

    /* renamed from: aa */
    private boolean f1272aa;

    /* renamed from: ab */
    private int f1273ab;

    /* renamed from: ac */
    private Bundle f1274ac;

    /* renamed from: ad */
    private final Runnable f1275ad;

    /* renamed from: ae */
    private Runnable f1276ae;

    /* renamed from: af */
    private final WeakHashMap<String, Drawable.ConstantState> f1277af;

    /* renamed from: ag */
    private final View.OnClickListener f1278ag;

    /* renamed from: ah */
    private final TextView.OnEditorActionListener f1279ah;

    /* renamed from: ai */
    private final AdapterView.OnItemClickListener f1280ai;

    /* renamed from: aj */
    private final AdapterView.OnItemSelectedListener f1281aj;

    /* renamed from: ak */
    private TextWatcher f1282ak;

    /* renamed from: c */
    final SearchAutoComplete f1283c;

    /* renamed from: d */
    final ImageView f1284d;

    /* renamed from: k */
    final ImageView f1285k;

    /* renamed from: l */
    final ImageView f1286l;

    /* renamed from: m */
    final ImageView f1287m;

    /* renamed from: n */
    View.OnFocusChangeListener f1288n;

    /* renamed from: o */
    CursorAdapter f1289o;

    /* renamed from: p */
    SearchableInfo f1290p;

    /* renamed from: r */
    View.OnKeyListener f1291r;

    /* renamed from: t */
    private final View f1292t;

    /* renamed from: u */
    private final View f1293u;

    /* renamed from: v */
    private final View f1294v;

    /* renamed from: w */
    private final View f1295w;

    /* renamed from: x */
    private C0231e f1296x;

    /* renamed from: y */
    private Rect f1297y;

    /* renamed from: z */
    private Rect f1298z;

    /* renamed from: androidx.appcompat.widget.SearchView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0227a {
        /* renamed from: a */
        boolean m42826a();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0228b {
        /* renamed from: a */
        boolean m42825a(String str);

        /* renamed from: b */
        boolean m42824b(String str);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0229c {
        /* renamed from: a */
        boolean m42823a(int i);

        /* renamed from: b */
        boolean m42822b(int i);
    }

    static {
        f1247q = Build.VERSION.SDK_INT < 29 ? new C0230d() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.searchViewStyle);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1297y = new Rect();
        this.f1298z = new Rect();
        this.f1249A = new int[2];
        this.f1250B = new int[2];
        this.f1275ad = new Runnable() { // from class: androidx.appcompat.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.m42848g();
            }
        };
        this.f1276ae = new Runnable() { // from class: androidx.appcompat.widget.SearchView.3
            @Override // java.lang.Runnable
            public void run() {
                if (SearchView.this.f1289o instanceof SuggestionsAdapter) {
                    SearchView.this.f1289o.mo42167a((Cursor) null);
                }
            }
        };
        this.f1277af = new WeakHashMap<>();
        this.f1278ag = new View.OnClickListener() { // from class: androidx.appcompat.widget.SearchView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == SearchView.this.f1284d) {
                    SearchView.this.m42845m();
                } else if (view == SearchView.this.f1286l) {
                    SearchView.this.m42846i();
                } else if (view == SearchView.this.f1285k) {
                    SearchView.this.m42847h();
                } else if (view == SearchView.this.f1287m) {
                    SearchView.this.m42844n();
                } else if (view == SearchView.this.f1283c) {
                    SearchView.this.m42841q();
                }
            }
        };
        this.f1291r = new View.OnKeyListener() { // from class: androidx.appcompat.widget.SearchView.7
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (SearchView.this.f1290p == null) {
                    return false;
                }
                if (SearchView.this.f1283c.isPopupShowing() && SearchView.this.f1283c.getListSelection() != -1) {
                    return SearchView.this.m42866a(view, i2, keyEvent);
                }
                if (SearchView.this.f1283c.m42829a() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView = SearchView.this;
                searchView.m42871a(0, (String) null, searchView.f1283c.getText().toString());
                return true;
            }
        };
        this.f1279ah = new TextView.OnEditorActionListener() { // from class: androidx.appcompat.widget.SearchView.8
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                SearchView.this.m42847h();
                return true;
            }
        };
        this.f1280ai = new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.SearchView.9
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m42872a(i2, 0, (String) null);
            }
        };
        this.f1281aj = new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.SearchView.10
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m42873a(i2);
            }
        };
        this.f1282ak = new TextWatcher() { // from class: androidx.appcompat.widget.SearchView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView.this.m42857b(charSequence);
            }
        };
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.SearchView, i, 0);
        LayoutInflater.from(context).inflate(a.m42689g(C0060R.styleable.SearchView_layout, C0060R.C0063layout.abc_search_view), (ViewGroup) this, true);
        this.f1283c = (SearchAutoComplete) findViewById(C0060R.C0062id.search_src_text);
        this.f1283c.setSearchView(this);
        this.f1292t = findViewById(C0060R.C0062id.search_edit_frame);
        this.f1293u = findViewById(C0060R.C0062id.search_plate);
        this.f1294v = findViewById(C0060R.C0062id.submit_area);
        this.f1284d = (ImageView) findViewById(C0060R.C0062id.search_button);
        this.f1285k = (ImageView) findViewById(C0060R.C0062id.search_go_btn);
        this.f1286l = (ImageView) findViewById(C0060R.C0062id.search_close_btn);
        this.f1287m = (ImageView) findViewById(C0060R.C0062id.search_voice_btn);
        this.f1251C = (ImageView) findViewById(C0060R.C0062id.search_mag_icon);
        ViewCompat.m39067a(this.f1293u, a.m42718a(C0060R.styleable.SearchView_queryBackground));
        ViewCompat.m39067a(this.f1294v, a.m42718a(C0060R.styleable.SearchView_submitBackground));
        this.f1284d.setImageDrawable(a.m42718a(C0060R.styleable.SearchView_searchIcon));
        this.f1285k.setImageDrawable(a.m42718a(C0060R.styleable.SearchView_goIcon));
        this.f1286l.setImageDrawable(a.m42718a(C0060R.styleable.SearchView_closeIcon));
        this.f1287m.setImageDrawable(a.m42718a(C0060R.styleable.SearchView_voiceIcon));
        this.f1251C.setImageDrawable(a.m42718a(C0060R.styleable.SearchView_searchIcon));
        this.f1252D = a.m42718a(C0060R.styleable.SearchView_searchHintIcon);
        TooltipCompat.m42678a(this.f1284d, getResources().getString(C0060R.string.abc_searchview_description_search));
        this.f1253E = a.m42689g(C0060R.styleable.SearchView_suggestionRowLayout, C0060R.C0063layout.abc_search_dropdown_item_icons_2line);
        this.f1254F = a.m42689g(C0060R.styleable.SearchView_commitIcon, 0);
        this.f1284d.setOnClickListener(this.f1278ag);
        this.f1286l.setOnClickListener(this.f1278ag);
        this.f1285k.setOnClickListener(this.f1278ag);
        this.f1287m.setOnClickListener(this.f1278ag);
        this.f1283c.setOnClickListener(this.f1278ag);
        this.f1283c.addTextChangedListener(this.f1282ak);
        this.f1283c.setOnEditorActionListener(this.f1279ah);
        this.f1283c.setOnItemClickListener(this.f1280ai);
        this.f1283c.setOnItemSelectedListener(this.f1281aj);
        this.f1283c.setOnKeyListener(this.f1291r);
        this.f1283c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: androidx.appcompat.widget.SearchView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (SearchView.this.f1288n != null) {
                    SearchView.this.f1288n.onFocusChange(SearchView.this, z);
                }
            }
        });
        setIconifiedByDefault(a.m42711a(C0060R.styleable.SearchView_iconifiedByDefault, true));
        int e = a.m42695e(C0060R.styleable.SearchView_android_maxWidth, -1);
        if (e != -1) {
            setMaxWidth(e);
        }
        this.f1257I = a.m42699d(C0060R.styleable.SearchView_defaultQueryHint);
        this.f1265Q = a.m42699d(C0060R.styleable.SearchView_queryHint);
        int a2 = a.m42716a(C0060R.styleable.SearchView_android_imeOptions, -1);
        if (a2 != -1) {
            setImeOptions(a2);
        }
        int a3 = a.m42716a(C0060R.styleable.SearchView_android_inputType, -1);
        if (a3 != -1) {
            setInputType(a3);
        }
        setFocusable(a.m42711a(C0060R.styleable.SearchView_android_focusable, true));
        a.m42694f();
        this.f1255G = new Intent("android.speech.action.WEB_SEARCH");
        this.f1255G.addFlags(268435456);
        this.f1255G.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.f1256H = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1256H.addFlags(268435456);
        this.f1295w = findViewById(this.f1283c.getDropDownAnchor());
        View view = this.f1295w;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.appcompat.widget.SearchView.5
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    SearchView.this.m42842p();
                }
            });
        }
        m42861a(this.f1262N);
        m42835w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f1253E;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.f1254F;
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1290p = searchableInfo;
        if (this.f1290p != null) {
            m42834x();
            m42835w();
        }
        this.f1269U = m42840r();
        if (this.f1269U) {
            this.f1283c.setPrivateImeOptions(f1248s);
        }
        m42861a(m42852d());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.f1274ac = bundle;
    }

    public void setImeOptions(int i) {
        this.f1283c.setImeOptions(i);
    }

    public int getImeOptions() {
        return this.f1283c.getImeOptions();
    }

    public void setInputType(int i) {
        this.f1283c.setInputType(i);
    }

    public int getInputType() {
        return this.f1283c.getInputType();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f1267S || !isFocusable()) {
            return false;
        }
        if (m42852d()) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f1283c.requestFocus(i, rect);
        if (requestFocus) {
            m42861a(false);
        }
        return requestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1267S = true;
        super.clearFocus();
        this.f1283c.clearFocus();
        this.f1283c.setImeVisibility(false);
        this.f1267S = false;
    }

    public void setOnQueryTextListener(AbstractC0228b bVar) {
        this.f1258J = bVar;
    }

    public void setOnCloseListener(AbstractC0227a aVar) {
        this.f1259K = aVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1288n = onFocusChangeListener;
    }

    public void setOnSuggestionListener(AbstractC0229c cVar) {
        this.f1260L = cVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1261M = onClickListener;
    }

    public CharSequence getQuery() {
        return this.f1283c.getText();
    }

    /* renamed from: a */
    public void m42863a(CharSequence charSequence, boolean z) {
        this.f1283c.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1283c;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1271W = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m42847h();
        }
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f1265Q = charSequence;
        m42835w();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1265Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1290p;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f1257I;
        }
        return getContext().getText(this.f1290p.getHintId());
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f1262N != z) {
            this.f1262N = z;
            m42861a(z);
            m42835w();
        }
    }

    /* renamed from: c */
    public boolean m42855c() {
        return this.f1262N;
    }

    public void setIconified(boolean z) {
        if (z) {
            m42846i();
        } else {
            m42845m();
        }
    }

    /* renamed from: d */
    public boolean m42852d() {
        return this.f1263O;
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f1264P = z;
        m42861a(m42852d());
    }

    /* renamed from: e */
    public boolean m42851e() {
        return this.f1264P;
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f1266R = z;
        CursorAdapter aVar = this.f1289o;
        if (aVar instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) aVar).m42340a(z ? 2 : 1);
        }
    }

    /* renamed from: f */
    public boolean m42849f() {
        return this.f1266R;
    }

    public void setSuggestionsAdapter(CursorAdapter aVar) {
        this.f1289o = aVar;
        this.f1283c.setAdapter(this.f1289o);
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f1289o;
    }

    public void setMaxWidth(int i) {
        this.f1268T = i;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.f1268T;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (m42852d()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f1268T;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1268T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f1268T) > 0) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m42865a(this.f1283c, this.f1297y);
            this.f1298z.set(this.f1297y.left, 0, this.f1297y.right, i4 - i2);
            C0231e eVar = this.f1296x;
            if (eVar == null) {
                this.f1296x = new C0231e(this.f1298z, this.f1297y, this.f1283c);
                setTouchDelegate(this.f1296x);
                return;
            }
            eVar.m42817a(this.f1298z, this.f1297y);
        }
    }

    /* renamed from: a */
    private void m42865a(View view, Rect rect) {
        view.getLocationInWindow(this.f1249A);
        getLocationInWindow(this.f1250B);
        int[] iArr = this.f1249A;
        int i = iArr[1];
        int[] iArr2 = this.f1250B;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C0060R.dimen.abc_search_view_preferred_width);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C0060R.dimen.abc_search_view_preferred_height);
    }

    /* renamed from: a */
    private void m42861a(boolean z) {
        this.f1263O = z;
        int i = 8;
        boolean z2 = false;
        int i2 = z ? 0 : 8;
        boolean z3 = !TextUtils.isEmpty(this.f1283c.getText());
        this.f1284d.setVisibility(i2);
        m42856b(z3);
        this.f1292t.setVisibility(z ? 8 : 0);
        if (this.f1251C.getDrawable() != null && !this.f1262N) {
            i = 0;
        }
        this.f1251C.setVisibility(i);
        m42837u();
        if (!z3) {
            z2 = true;
        }
        m42853c(z2);
        m42838t();
    }

    /* renamed from: r */
    private boolean m42840r() {
        SearchableInfo searchableInfo = this.f1290p;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = null;
            if (this.f1290p.getVoiceSearchLaunchWebSearch()) {
                intent = this.f1255G;
            } else if (this.f1290p.getVoiceSearchLaunchRecognizer()) {
                intent = this.f1256H;
            }
            return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        return false;
    }

    /* renamed from: s */
    private boolean m42839s() {
        return (this.f1264P || this.f1269U) && !m42852d();
    }

    /* renamed from: b */
    private void m42856b(boolean z) {
        this.f1285k.setVisibility((!this.f1264P || !m42839s() || !hasFocus() || (!z && this.f1269U)) ? 8 : 0);
    }

    /* renamed from: t */
    private void m42838t() {
        this.f1294v.setVisibility((!m42839s() || !(this.f1285k.getVisibility() == 0 || this.f1287m.getVisibility() == 0)) ? 8 : 0);
    }

    /* renamed from: u */
    private void m42837u() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f1283c.getText());
        int i = 0;
        if (!z2 && (!this.f1262N || this.f1272aa)) {
            z = false;
        }
        ImageView imageView = this.f1286l;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f1286l.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ENABLED_STATE_SET : EMPTY_STATE_SET);
        }
    }

    /* renamed from: v */
    private void m42836v() {
        post(this.f1275ad);
    }

    /* renamed from: g */
    void m42848g() {
        int[] iArr = this.f1283c.hasFocus() ? FOCUSED_STATE_SET : EMPTY_STATE_SET;
        Drawable background = this.f1293u.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1294v.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1275ad);
        post(this.f1276ae);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42864a(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: a */
    boolean m42866a(View view, int i, KeyEvent keyEvent) {
        if (this.f1290p != null && this.f1289o != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m42872a(this.f1283c.getListSelection(), 0, (String) null);
            }
            if (i == 21 || i == 22) {
                this.f1283c.setSelection(i == 21 ? 0 : this.f1283c.length());
                this.f1283c.setListSelection(0);
                this.f1283c.clearListSelection();
                this.f1283c.m42827c();
                return true;
            } else if (i != 19 || this.f1283c.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: c */
    private CharSequence m42854c(CharSequence charSequence) {
        if (!this.f1262N || this.f1252D == null) {
            return charSequence;
        }
        int textSize = (int) (this.f1283c.getTextSize() * 1.25d);
        this.f1252D.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1252D), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: w */
    private void m42835w() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1283c;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m42854c(queryHint));
    }

    /* renamed from: x */
    private void m42834x() {
        this.f1283c.setThreshold(this.f1290p.getSuggestThreshold());
        this.f1283c.setImeOptions(this.f1290p.getImeOptions());
        int inputType = this.f1290p.getInputType();
        int i = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1290p.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f1283c.setInputType(inputType);
        CursorAdapter aVar = this.f1289o;
        if (aVar != null) {
            aVar.mo42167a((Cursor) null);
        }
        if (this.f1290p.getSuggestAuthority() != null) {
            this.f1289o = new SuggestionsAdapter(getContext(), this, this.f1290p, this.f1277af);
            this.f1283c.setAdapter(this.f1289o);
            SuggestionsAdapter zVar = (SuggestionsAdapter) this.f1289o;
            if (this.f1266R) {
                i = 2;
            }
            zVar.m42340a(i);
        }
    }

    /* renamed from: c */
    private void m42853c(boolean z) {
        int i;
        if (!this.f1269U || m42852d() || !z) {
            i = 8;
        } else {
            i = 0;
            this.f1285k.setVisibility(8);
        }
        this.f1287m.setVisibility(i);
    }

    /* renamed from: b */
    void m42857b(CharSequence charSequence) {
        Editable text = this.f1283c.getText();
        this.f1271W = text;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(text);
        m42856b(z2);
        if (z2) {
            z = false;
        }
        m42853c(z);
        m42837u();
        m42838t();
        if (this.f1258J != null && !TextUtils.equals(charSequence, this.f1270V)) {
            this.f1258J.m42824b(charSequence.toString());
        }
        this.f1270V = charSequence.toString();
    }

    /* renamed from: h */
    void m42847h() {
        Editable text = this.f1283c.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            AbstractC0228b bVar = this.f1258J;
            if (bVar == null || !bVar.m42825a(text.toString())) {
                if (this.f1290p != null) {
                    m42871a(0, (String) null, text.toString());
                }
                this.f1283c.setImeVisibility(false);
                m42833y();
            }
        }
    }

    /* renamed from: y */
    private void m42833y() {
        this.f1283c.dismissDropDown();
    }

    /* renamed from: i */
    void m42846i() {
        if (!TextUtils.isEmpty(this.f1283c.getText())) {
            this.f1283c.setText("");
            this.f1283c.requestFocus();
            this.f1283c.setImeVisibility(true);
        } else if (this.f1262N) {
            AbstractC0227a aVar = this.f1259K;
            if (aVar == null || !aVar.m42826a()) {
                clearFocus();
                m42861a(true);
            }
        }
    }

    /* renamed from: m */
    void m42845m() {
        m42861a(false);
        this.f1283c.requestFocus();
        this.f1283c.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1261M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: n */
    void m42844n() {
        SearchableInfo searchableInfo = this.f1290p;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(m42868a(this.f1255G, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(m42858b(this.f1256H, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w(f1246b, "Could not find voice search activity");
            }
        }
    }

    /* renamed from: o */
    void m42843o() {
        m42861a(m42852d());
        m42836v();
        if (this.f1283c.hasFocus()) {
            m42841q();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m42836v();
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* renamed from: b */
    public void mo42860b() {
        m42863a("", false);
        clearFocus();
        m42861a(true);
        this.f1283c.setImeOptions(this.f1273ab);
        this.f1272aa = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* renamed from: a */
    public void mo42874a() {
        if (!this.f1272aa) {
            this.f1272aa = true;
            this.f1273ab = this.f1283c.getImeOptions();
            this.f1283c.setImeOptions(this.f1273ab | 33554432);
            this.f1283c.setText("");
            setIconified(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.SearchView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        boolean f1309a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1309a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f1309a));
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1309a + C1705g.f11538d;
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1309a = m42852d();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m42861a(savedState.f1309a);
        requestLayout();
    }

    /* renamed from: p */
    void m42842p() {
        int i;
        if (this.f1295w.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1293u.getPaddingLeft();
            Rect rect = new Rect();
            boolean a = ViewUtils.m42660a(this);
            int dimensionPixelSize = this.f1262N ? resources.getDimensionPixelSize(C0060R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C0060R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f1283c.getDropDownBackground().getPadding(rect);
            if (a) {
                i = -rect.left;
            } else {
                i = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.f1283c.setDropDownHorizontalOffset(i);
            this.f1283c.setDropDownWidth((((this.f1295w.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: a */
    boolean m42872a(int i, int i2, String str) {
        AbstractC0229c cVar = this.f1260L;
        if (cVar != null && cVar.m42822b(i)) {
            return false;
        }
        m42859b(i, 0, null);
        this.f1283c.setImeVisibility(false);
        m42833y();
        return true;
    }

    /* renamed from: a */
    boolean m42873a(int i) {
        AbstractC0229c cVar = this.f1260L;
        if (cVar != null && cVar.m42823a(i)) {
            return false;
        }
        m42850e(i);
        return true;
    }

    /* renamed from: e */
    private void m42850e(int i) {
        Editable text = this.f1283c.getText();
        Cursor c = this.f1289o.mo42165c();
        if (c != null) {
            if (c.moveToPosition(i)) {
                CharSequence b = this.f1289o.mo42150b(c);
                if (b != null) {
                    setQuery(b);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    /* renamed from: b */
    private boolean m42859b(int i, int i2, String str) {
        Cursor c = this.f1289o.mo42165c();
        if (c == null || !c.moveToPosition(i)) {
            return false;
        }
        m42869a(m42867a(c, i2, str));
        return true;
    }

    /* renamed from: a */
    private void m42869a(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e) {
                Log.e(f1246b, "Failed launch activity: " + intent, e);
            }
        }
    }

    private void setQuery(CharSequence charSequence) {
        this.f1283c.setText(charSequence);
        this.f1283c.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: a */
    void m42871a(int i, String str, String str2) {
        getContext().startActivity(m42862a("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i, str));
    }

    /* renamed from: a */
    private Intent m42862a(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1271W);
        if (str3 != null) {
            intent.putExtra(C2887d.f20716b, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1274ac;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1290p.getSearchActivity());
        return intent;
    }

    /* renamed from: a */
    private Intent m42868a(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: b */
    private Intent m42858b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1274ac;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        String str = "free_form";
        int i = 1;
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        }
        String str2 = null;
        String string = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string2 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i = searchableInfo.getVoiceMaxResults();
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", string);
        intent3.putExtra("android.speech.extra.LANGUAGE", string2);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i);
        if (searchActivity != null) {
            str2 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str2);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: a */
    private Intent m42867a(Cursor cursor, int i, String str) {
        int i2;
        Uri uri;
        String a;
        try {
            String a2 = SuggestionsAdapter.m42336a(cursor, "suggest_intent_action");
            if (a2 == null) {
                a2 = this.f1290p.getSuggestIntentAction();
            }
            String str2 = a2 == null ? "android.intent.action.SEARCH" : a2;
            String a3 = SuggestionsAdapter.m42336a(cursor, "suggest_intent_data");
            if (a3 == null) {
                a3 = this.f1290p.getSuggestIntentData();
            }
            if (!(a3 == null || (a = SuggestionsAdapter.m42336a(cursor, "suggest_intent_data_id")) == null)) {
                a3 = a3 + "/" + Uri.encode(a);
            }
            if (a3 == null) {
                uri = null;
            } else {
                uri = Uri.parse(a3);
            }
            return m42862a(str2, uri, SuggestionsAdapter.m42336a(cursor, "suggest_intent_extra_data"), SuggestionsAdapter.m42336a(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e) {
            try {
                i2 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i2 = -1;
            }
            Log.w(f1246b, "Search suggestions cursor at row " + i2 + " returned exception.", e);
            return null;
        }
    }

    /* renamed from: q */
    void m42841q() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1283c.refreshAutoCompleteResults();
            return;
        }
        f1247q.m42820a(this.f1283c);
        f1247q.m42819b(this.f1283c);
    }

    /* renamed from: a */
    static boolean m42870a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    /* loaded from: classes.dex */
    private static class C0231e extends TouchDelegate {

        /* renamed from: a */
        private final View f1318a;

        /* renamed from: e */
        private final int f1322e;

        /* renamed from: f */
        private boolean f1323f;

        /* renamed from: b */
        private final Rect f1319b = new Rect();

        /* renamed from: d */
        private final Rect f1321d = new Rect();

        /* renamed from: c */
        private final Rect f1320c = new Rect();

        public C0231e(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1322e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m42817a(rect, rect2);
            this.f1318a = view;
        }

        /* renamed from: a */
        public void m42817a(Rect rect, Rect rect2) {
            this.f1319b.set(rect);
            this.f1321d.set(rect);
            Rect rect3 = this.f1321d;
            int i = this.f1322e;
            rect3.inset(-i, -i);
            this.f1320c.set(rect2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            boolean z2 = true;
            switch (motionEvent.getAction()) {
                case 0:
                    if (this.f1319b.contains(x, y)) {
                        this.f1323f = true;
                        z = true;
                        break;
                    }
                    z = false;
                    break;
                case 1:
                case 2:
                    z = this.f1323f;
                    if (z && !this.f1321d.contains(x, y)) {
                        z2 = false;
                        break;
                    }
                    break;
                case 3:
                    z = this.f1323f;
                    this.f1323f = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            if (!z2 || this.f1320c.contains(x, y)) {
                motionEvent.setLocation(x - this.f1320c.left, y - this.f1320c.top);
            } else {
                motionEvent.setLocation(this.f1318a.getWidth() / 2, this.f1318a.getHeight() / 2);
            }
            return this.f1318a.dispatchTouchEvent(motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: a */
        final Runnable f1310a;

        /* renamed from: b */
        private int f1311b;

        /* renamed from: c */
        private SearchView f1312c;

        /* renamed from: d */
        private boolean f1313d;

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C0060R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f1310a = new Runnable() { // from class: androidx.appcompat.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.m42828b();
                }
            };
            this.f1311b = getThreshold();
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        void setSearchView(SearchView searchView) {
            this.f1312c = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f1311b = i;
        }

        /* renamed from: a */
        boolean m42829a() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f1312c.hasFocus() && getVisibility() == 0) {
                this.f1313d = true;
                if (SearchView.m42870a(getContext())) {
                    m42827c();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f1312c.m42843o();
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1311b <= 0 || super.enoughToFilter();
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
                        this.f1312c.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i >= 600) {
                return PsExtractor.f17126f;
            }
            if (i < 640 || i2 < 480) {
                return 160;
            }
            return PsExtractor.f17126f;
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1313d) {
                removeCallbacks(this.f1310a);
                post(this.f1310a);
            }
            return onCreateInputConnection;
        }

        /* renamed from: b */
        void m42828b() {
            if (this.f1313d) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1313d = false;
            }
        }

        void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f1313d = false;
                removeCallbacks(this.f1310a);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f1313d = false;
                removeCallbacks(this.f1310a);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f1313d = true;
            }
        }

        /* renamed from: c */
        void m42827c() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.f1247q.m42818c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.SearchView$d */
    /* loaded from: classes.dex */
    public static class C0230d {

        /* renamed from: a */
        private Method f1315a;

        /* renamed from: b */
        private Method f1316b;

        /* renamed from: c */
        private Method f1317c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        C0230d() {
            this.f1315a = null;
            this.f1316b = null;
            this.f1317c = null;
            m42821a();
            try {
                this.f1315a = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1315a.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.f1316b = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1316b.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.f1317c = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1317c.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: a */
        void m42820a(AutoCompleteTextView autoCompleteTextView) {
            m42821a();
            Method method = this.f1315a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        void m42819b(AutoCompleteTextView autoCompleteTextView) {
            m42821a();
            Method method = this.f1316b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: c */
        void m42818c(AutoCompleteTextView autoCompleteTextView) {
            m42821a();
            Method method = this.f1317c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, true);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        private static void m42821a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }
}
