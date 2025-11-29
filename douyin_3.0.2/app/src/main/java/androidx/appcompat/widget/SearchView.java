package androidx.appcompat.widget;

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
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.p014c.p015a.CursorAdapter;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.gms.p182a.C2524d;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: a */
    static final boolean f1252a = false;

    /* renamed from: b */
    static final String f1253b = "SearchView";

    /* renamed from: q */
    static final C0223a f1254q = new C0223a();

    /* renamed from: s */
    private static final String f1255s = "nm";

    /* renamed from: A */
    private int[] f1256A;

    /* renamed from: B */
    private int[] f1257B;

    /* renamed from: C */
    private final ImageView f1258C;

    /* renamed from: D */
    private final Drawable f1259D;

    /* renamed from: E */
    private final int f1260E;

    /* renamed from: F */
    private final int f1261F;

    /* renamed from: G */
    private final Intent f1262G;

    /* renamed from: H */
    private final Intent f1263H;

    /* renamed from: I */
    private final CharSequence f1264I;

    /* renamed from: J */
    private AbstractC0225c f1265J;

    /* renamed from: K */
    private AbstractC0224b f1266K;

    /* renamed from: L */
    private AbstractC0226d f1267L;

    /* renamed from: M */
    private View.OnClickListener f1268M;

    /* renamed from: N */
    private boolean f1269N;

    /* renamed from: O */
    private boolean f1270O;

    /* renamed from: P */
    private boolean f1271P;

    /* renamed from: Q */
    private CharSequence f1272Q;

    /* renamed from: R */
    private boolean f1273R;

    /* renamed from: S */
    private boolean f1274S;

    /* renamed from: T */
    private int f1275T;

    /* renamed from: U */
    private boolean f1276U;

    /* renamed from: V */
    private CharSequence f1277V;

    /* renamed from: W */
    private CharSequence f1278W;

    /* renamed from: aa */
    private boolean f1279aa;

    /* renamed from: ab */
    private int f1280ab;

    /* renamed from: ac */
    private Bundle f1281ac;

    /* renamed from: ad */
    private final Runnable f1282ad;

    /* renamed from: ae */
    private Runnable f1283ae;

    /* renamed from: af */
    private final WeakHashMap<String, Drawable.ConstantState> f1284af;

    /* renamed from: ag */
    private final View.OnClickListener f1285ag;

    /* renamed from: ah */
    private final TextView.OnEditorActionListener f1286ah;

    /* renamed from: ai */
    private final AdapterView.OnItemClickListener f1287ai;

    /* renamed from: aj */
    private final AdapterView.OnItemSelectedListener f1288aj;

    /* renamed from: ak */
    private TextWatcher f1289ak;

    /* renamed from: c */
    final SearchAutoComplete f1290c;

    /* renamed from: d */
    final ImageView f1291d;

    /* renamed from: k */
    final ImageView f1292k;

    /* renamed from: l */
    final ImageView f1293l;

    /* renamed from: m */
    final ImageView f1294m;

    /* renamed from: n */
    View.OnFocusChangeListener f1295n;

    /* renamed from: o */
    CursorAdapter f1296o;

    /* renamed from: p */
    SearchableInfo f1297p;

    /* renamed from: r */
    View.OnKeyListener f1298r;

    /* renamed from: t */
    private final View f1299t;

    /* renamed from: u */
    private final View f1300u;

    /* renamed from: v */
    private final View f1301v;

    /* renamed from: w */
    private final View f1302w;

    /* renamed from: x */
    private C0227e f1303x;

    /* renamed from: y */
    private Rect f1304y;

    /* renamed from: z */
    private Rect f1305z;

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0224b {
        /* renamed from: a */
        boolean m37901a();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0225c {
        /* renamed from: a */
        boolean m37900a(String str);

        /* renamed from: b */
        boolean m37899b(String str);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0226d {
        /* renamed from: a */
        boolean m37898a(int i);

        /* renamed from: b */
        boolean m37897b(int i);
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1304y = new Rect();
        this.f1305z = new Rect();
        this.f1256A = new int[2];
        this.f1257B = new int[2];
        this.f1282ad = new Runnable() { // from class: androidx.appcompat.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.m37925g();
            }
        };
        this.f1283ae = new Runnable() { // from class: androidx.appcompat.widget.SearchView.3
            @Override // java.lang.Runnable
            public void run() {
                if (SearchView.this.f1296o instanceof SuggestionsAdapter) {
                    SearchView.this.f1296o.mo37245a((Cursor) null);
                }
            }
        };
        this.f1284af = new WeakHashMap<>();
        this.f1285ag = new View.OnClickListener() { // from class: androidx.appcompat.widget.SearchView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == SearchView.this.f1291d) {
                    SearchView.this.m37922m();
                } else if (view == SearchView.this.f1293l) {
                    SearchView.this.m37923i();
                } else if (view == SearchView.this.f1292k) {
                    SearchView.this.m37924h();
                } else if (view == SearchView.this.f1294m) {
                    SearchView.this.m37921n();
                } else if (view == SearchView.this.f1290c) {
                    SearchView.this.m37918q();
                }
            }
        };
        this.f1298r = new View.OnKeyListener() { // from class: androidx.appcompat.widget.SearchView.7
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (SearchView.this.f1297p == null) {
                    return false;
                }
                if (SearchView.this.f1290c.isPopupShowing() && SearchView.this.f1290c.getListSelection() != -1) {
                    return SearchView.this.m37943a(view, i2, keyEvent);
                }
                if (SearchView.this.f1290c.m37906a() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView = SearchView.this;
                searchView.m37948a(0, (String) null, searchView.f1290c.getText().toString());
                return true;
            }
        };
        this.f1286ah = new TextView.OnEditorActionListener() { // from class: androidx.appcompat.widget.SearchView.8
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                SearchView.this.m37924h();
                return true;
            }
        };
        this.f1287ai = new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.SearchView.9
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m37949a(i2, 0, (String) null);
            }
        };
        this.f1288aj = new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.SearchView.10
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m37950a(i2);
            }
        };
        this.f1289ak = new TextWatcher() { // from class: androidx.appcompat.widget.SearchView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView.this.m37934b(charSequence);
            }
        };
        TintTypedArray a = TintTypedArray.m37787a(context, attributeSet, C0060R.styleable.SearchView, i, 0);
        LayoutInflater.from(context).inflate(a.m37769g(C0060R.styleable.SearchView_layout, C0060R.C0063layout.abc_search_view), (ViewGroup) this, true);
        this.f1290c = (SearchAutoComplete) findViewById(C0060R.C0062id.search_src_text);
        this.f1290c.setSearchView(this);
        this.f1299t = findViewById(C0060R.C0062id.search_edit_frame);
        this.f1300u = findViewById(C0060R.C0062id.search_plate);
        this.f1301v = findViewById(C0060R.C0062id.submit_area);
        this.f1291d = (ImageView) findViewById(C0060R.C0062id.search_button);
        this.f1292k = (ImageView) findViewById(C0060R.C0062id.search_go_btn);
        this.f1293l = (ImageView) findViewById(C0060R.C0062id.search_close_btn);
        this.f1294m = (ImageView) findViewById(C0060R.C0062id.search_voice_btn);
        this.f1258C = (ImageView) findViewById(C0060R.C0062id.search_mag_icon);
        ViewCompat.m35300a(this.f1300u, a.m37797a(C0060R.styleable.SearchView_queryBackground));
        ViewCompat.m35300a(this.f1301v, a.m37797a(C0060R.styleable.SearchView_submitBackground));
        this.f1291d.setImageDrawable(a.m37797a(C0060R.styleable.SearchView_searchIcon));
        this.f1292k.setImageDrawable(a.m37797a(C0060R.styleable.SearchView_goIcon));
        this.f1293l.setImageDrawable(a.m37797a(C0060R.styleable.SearchView_closeIcon));
        this.f1294m.setImageDrawable(a.m37797a(C0060R.styleable.SearchView_voiceIcon));
        this.f1258C.setImageDrawable(a.m37797a(C0060R.styleable.SearchView_searchIcon));
        this.f1259D = a.m37797a(C0060R.styleable.SearchView_searchHintIcon);
        TooltipCompat.m37758a(this.f1291d, getResources().getString(C0060R.string.abc_searchview_description_search));
        this.f1260E = a.m37769g(C0060R.styleable.SearchView_suggestionRowLayout, C0060R.C0063layout.abc_search_dropdown_item_icons_2line);
        this.f1261F = a.m37769g(C0060R.styleable.SearchView_commitIcon, 0);
        this.f1291d.setOnClickListener(this.f1285ag);
        this.f1293l.setOnClickListener(this.f1285ag);
        this.f1292k.setOnClickListener(this.f1285ag);
        this.f1294m.setOnClickListener(this.f1285ag);
        this.f1290c.setOnClickListener(this.f1285ag);
        this.f1290c.addTextChangedListener(this.f1289ak);
        this.f1290c.setOnEditorActionListener(this.f1286ah);
        this.f1290c.setOnItemClickListener(this.f1287ai);
        this.f1290c.setOnItemSelectedListener(this.f1288aj);
        this.f1290c.setOnKeyListener(this.f1298r);
        this.f1290c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: androidx.appcompat.widget.SearchView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (SearchView.this.f1295n != null) {
                    SearchView.this.f1295n.onFocusChange(SearchView.this, z);
                }
            }
        });
        setIconifiedByDefault(a.m37790a(C0060R.styleable.SearchView_iconifiedByDefault, true));
        int e = a.m37774e(C0060R.styleable.SearchView_android_maxWidth, -1);
        if (e != -1) {
            setMaxWidth(e);
        }
        this.f1264I = a.m37778d(C0060R.styleable.SearchView_defaultQueryHint);
        this.f1272Q = a.m37778d(C0060R.styleable.SearchView_queryHint);
        int a2 = a.m37795a(C0060R.styleable.SearchView_android_imeOptions, -1);
        if (a2 != -1) {
            setImeOptions(a2);
        }
        int a3 = a.m37795a(C0060R.styleable.SearchView_android_inputType, -1);
        if (a3 != -1) {
            setInputType(a3);
        }
        setFocusable(a.m37790a(C0060R.styleable.SearchView_android_focusable, true));
        a.m37776e();
        this.f1262G = new Intent("android.speech.action.WEB_SEARCH");
        this.f1262G.addFlags(268435456);
        this.f1262G.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.f1263H = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1263H.addFlags(268435456);
        this.f1302w = findViewById(this.f1290c.getDropDownAnchor());
        View view = this.f1302w;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.appcompat.widget.SearchView.5
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    SearchView.this.m37919p();
                }
            });
        }
        m37938a(this.f1269N);
        m37912w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f1260E;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.f1261F;
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1297p = searchableInfo;
        if (this.f1297p != null) {
            m37911x();
            m37912w();
        }
        this.f1276U = m37917r();
        if (this.f1276U) {
            this.f1290c.setPrivateImeOptions(f1255s);
        }
        m37938a(m37929d());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.f1281ac = bundle;
    }

    public void setImeOptions(int i) {
        this.f1290c.setImeOptions(i);
    }

    public int getImeOptions() {
        return this.f1290c.getImeOptions();
    }

    public void setInputType(int i) {
        this.f1290c.setInputType(i);
    }

    public int getInputType() {
        return this.f1290c.getInputType();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f1274S || !isFocusable()) {
            return false;
        }
        if (m37929d()) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f1290c.requestFocus(i, rect);
        if (requestFocus) {
            m37938a(false);
        }
        return requestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1274S = true;
        super.clearFocus();
        this.f1290c.clearFocus();
        this.f1290c.setImeVisibility(false);
        this.f1274S = false;
    }

    public void setOnQueryTextListener(AbstractC0225c cVar) {
        this.f1265J = cVar;
    }

    public void setOnCloseListener(AbstractC0224b bVar) {
        this.f1266K = bVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1295n = onFocusChangeListener;
    }

    public void setOnSuggestionListener(AbstractC0226d dVar) {
        this.f1267L = dVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1268M = onClickListener;
    }

    public CharSequence getQuery() {
        return this.f1290c.getText();
    }

    /* renamed from: a */
    public void m37940a(CharSequence charSequence, boolean z) {
        this.f1290c.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1290c;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1278W = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m37924h();
        }
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f1272Q = charSequence;
        m37912w();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1272Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1297p;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f1264I;
        }
        return getContext().getText(this.f1297p.getHintId());
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f1269N != z) {
            this.f1269N = z;
            m37938a(z);
            m37912w();
        }
    }

    /* renamed from: c */
    public boolean m37932c() {
        return this.f1269N;
    }

    public void setIconified(boolean z) {
        if (z) {
            m37923i();
        } else {
            m37922m();
        }
    }

    /* renamed from: d */
    public boolean m37929d() {
        return this.f1270O;
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f1271P = z;
        m37938a(m37929d());
    }

    /* renamed from: e */
    public boolean m37928e() {
        return this.f1271P;
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f1273R = z;
        CursorAdapter aVar = this.f1296o;
        if (aVar instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) aVar).m37418a(z ? 2 : 1);
        }
    }

    /* renamed from: f */
    public boolean m37926f() {
        return this.f1273R;
    }

    public void setSuggestionsAdapter(CursorAdapter aVar) {
        this.f1296o = aVar;
        this.f1290c.setAdapter(this.f1296o);
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f1296o;
    }

    public void setMaxWidth(int i) {
        this.f1275T = i;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.f1275T;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (m37929d()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f1275T;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1275T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f1275T) > 0) {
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
            m37942a(this.f1290c, this.f1304y);
            this.f1305z.set(this.f1304y.left, 0, this.f1304y.right, i4 - i2);
            C0227e eVar = this.f1303x;
            if (eVar == null) {
                this.f1303x = new C0227e(this.f1305z, this.f1304y, this.f1290c);
                setTouchDelegate(this.f1303x);
                return;
            }
            eVar.m37896a(this.f1305z, this.f1304y);
        }
    }

    /* renamed from: a */
    private void m37942a(View view, Rect rect) {
        view.getLocationInWindow(this.f1256A);
        getLocationInWindow(this.f1257B);
        int[] iArr = this.f1256A;
        int i = iArr[1];
        int[] iArr2 = this.f1257B;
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
    private void m37938a(boolean z) {
        this.f1270O = z;
        int i = 8;
        boolean z2 = false;
        int i2 = z ? 0 : 8;
        boolean z3 = !TextUtils.isEmpty(this.f1290c.getText());
        this.f1291d.setVisibility(i2);
        m37933b(z3);
        this.f1299t.setVisibility(z ? 8 : 0);
        if (this.f1258C.getDrawable() != null && !this.f1269N) {
            i = 0;
        }
        this.f1258C.setVisibility(i);
        m37914u();
        if (!z3) {
            z2 = true;
        }
        m37930c(z2);
        m37915t();
    }

    /* renamed from: r */
    private boolean m37917r() {
        SearchableInfo searchableInfo = this.f1297p;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = null;
            if (this.f1297p.getVoiceSearchLaunchWebSearch()) {
                intent = this.f1262G;
            } else if (this.f1297p.getVoiceSearchLaunchRecognizer()) {
                intent = this.f1263H;
            }
            return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        return false;
    }

    /* renamed from: s */
    private boolean m37916s() {
        return (this.f1271P || this.f1276U) && !m37929d();
    }

    /* renamed from: b */
    private void m37933b(boolean z) {
        this.f1292k.setVisibility((!this.f1271P || !m37916s() || !hasFocus() || (!z && this.f1276U)) ? 8 : 0);
    }

    /* renamed from: t */
    private void m37915t() {
        this.f1301v.setVisibility((!m37916s() || !(this.f1292k.getVisibility() == 0 || this.f1294m.getVisibility() == 0)) ? 8 : 0);
    }

    /* renamed from: u */
    private void m37914u() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f1290c.getText());
        int i = 0;
        if (!z2 && (!this.f1269N || this.f1279aa)) {
            z = false;
        }
        ImageView imageView = this.f1293l;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f1293l.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ENABLED_STATE_SET : EMPTY_STATE_SET);
        }
    }

    /* renamed from: v */
    private void m37913v() {
        post(this.f1282ad);
    }

    /* renamed from: g */
    void m37925g() {
        int[] iArr = this.f1290c.hasFocus() ? FOCUSED_STATE_SET : EMPTY_STATE_SET;
        Drawable background = this.f1300u.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1301v.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1282ad);
        post(this.f1283ae);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37941a(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: a */
    boolean m37943a(View view, int i, KeyEvent keyEvent) {
        if (this.f1297p != null && this.f1296o != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m37949a(this.f1290c.getListSelection(), 0, (String) null);
            }
            if (i == 21 || i == 22) {
                this.f1290c.setSelection(i == 21 ? 0 : this.f1290c.length());
                this.f1290c.setListSelection(0);
                this.f1290c.clearListSelection();
                f1254q.m37903a(this.f1290c, true);
                return true;
            } else if (i != 19 || this.f1290c.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: c */
    private CharSequence m37931c(CharSequence charSequence) {
        if (!this.f1269N || this.f1259D == null) {
            return charSequence;
        }
        int textSize = (int) (this.f1290c.getTextSize() * 1.25d);
        this.f1259D.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1259D), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: w */
    private void m37912w() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1290c;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m37931c(queryHint));
    }

    /* renamed from: x */
    private void m37911x() {
        this.f1290c.setThreshold(this.f1297p.getSuggestThreshold());
        this.f1290c.setImeOptions(this.f1297p.getImeOptions());
        int inputType = this.f1297p.getInputType();
        int i = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1297p.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f1290c.setInputType(inputType);
        CursorAdapter aVar = this.f1296o;
        if (aVar != null) {
            aVar.mo37245a((Cursor) null);
        }
        if (this.f1297p.getSuggestAuthority() != null) {
            this.f1296o = new SuggestionsAdapter(getContext(), this, this.f1297p, this.f1284af);
            this.f1290c.setAdapter(this.f1296o);
            SuggestionsAdapter zVar = (SuggestionsAdapter) this.f1296o;
            if (this.f1273R) {
                i = 2;
            }
            zVar.m37418a(i);
        }
    }

    /* renamed from: c */
    private void m37930c(boolean z) {
        int i;
        if (!this.f1276U || m37929d() || !z) {
            i = 8;
        } else {
            i = 0;
            this.f1292k.setVisibility(8);
        }
        this.f1294m.setVisibility(i);
    }

    /* renamed from: b */
    void m37934b(CharSequence charSequence) {
        Editable text = this.f1290c.getText();
        this.f1278W = text;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(text);
        m37933b(z2);
        if (z2) {
            z = false;
        }
        m37930c(z);
        m37914u();
        m37915t();
        if (this.f1265J != null && !TextUtils.equals(charSequence, this.f1277V)) {
            this.f1265J.m37899b(charSequence.toString());
        }
        this.f1277V = charSequence.toString();
    }

    /* renamed from: h */
    void m37924h() {
        Editable text = this.f1290c.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            AbstractC0225c cVar = this.f1265J;
            if (cVar == null || !cVar.m37900a(text.toString())) {
                if (this.f1297p != null) {
                    m37948a(0, (String) null, text.toString());
                }
                this.f1290c.setImeVisibility(false);
                m37910y();
            }
        }
    }

    /* renamed from: y */
    private void m37910y() {
        this.f1290c.dismissDropDown();
    }

    /* renamed from: i */
    void m37923i() {
        if (!TextUtils.isEmpty(this.f1290c.getText())) {
            this.f1290c.setText("");
            this.f1290c.requestFocus();
            this.f1290c.setImeVisibility(true);
        } else if (this.f1269N) {
            AbstractC0224b bVar = this.f1266K;
            if (bVar == null || !bVar.m37901a()) {
                clearFocus();
                m37938a(true);
            }
        }
    }

    /* renamed from: m */
    void m37922m() {
        m37938a(false);
        this.f1290c.requestFocus();
        this.f1290c.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1268M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: n */
    void m37921n() {
        SearchableInfo searchableInfo = this.f1297p;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(m37945a(this.f1262G, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(m37935b(this.f1263H, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w(f1253b, "Could not find voice search activity");
            }
        }
    }

    /* renamed from: o */
    void m37920o() {
        m37938a(m37929d());
        m37913v();
        if (this.f1290c.hasFocus()) {
            m37918q();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m37913v();
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* renamed from: b */
    public void mo37937b() {
        m37940a("", false);
        clearFocus();
        m37938a(true);
        this.f1290c.setImeOptions(this.f1280ab);
        this.f1279aa = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* renamed from: a */
    public void mo37951a() {
        if (!this.f1279aa) {
            this.f1279aa = true;
            this.f1280ab = this.f1290c.getImeOptions();
            this.f1290c.setImeOptions(this.f1280ab | 33554432);
            this.f1290c.setText("");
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
        boolean f1316a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1316a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f1316a));
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1316a + C1493g.f10008d;
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1316a = m37929d();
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
        m37938a(savedState.f1316a);
        requestLayout();
    }

    /* renamed from: p */
    void m37919p() {
        int i;
        if (this.f1302w.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1300u.getPaddingLeft();
            Rect rect = new Rect();
            boolean a = ViewUtils.m37740a(this);
            int dimensionPixelSize = this.f1269N ? resources.getDimensionPixelSize(C0060R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C0060R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f1290c.getDropDownBackground().getPadding(rect);
            if (a) {
                i = -rect.left;
            } else {
                i = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.f1290c.setDropDownHorizontalOffset(i);
            this.f1290c.setDropDownWidth((((this.f1302w.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: a */
    boolean m37949a(int i, int i2, String str) {
        AbstractC0226d dVar = this.f1267L;
        if (dVar != null && dVar.m37897b(i)) {
            return false;
        }
        m37936b(i, 0, null);
        this.f1290c.setImeVisibility(false);
        m37910y();
        return true;
    }

    /* renamed from: a */
    boolean m37950a(int i) {
        AbstractC0226d dVar = this.f1267L;
        if (dVar != null && dVar.m37898a(i)) {
            return false;
        }
        m37927e(i);
        return true;
    }

    /* renamed from: e */
    private void m37927e(int i) {
        Editable text = this.f1290c.getText();
        Cursor c = this.f1296o.mo37243c();
        if (c != null) {
            if (c.moveToPosition(i)) {
                CharSequence b = this.f1296o.mo37228b(c);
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
    private boolean m37936b(int i, int i2, String str) {
        Cursor c = this.f1296o.mo37243c();
        if (c == null || !c.moveToPosition(i)) {
            return false;
        }
        m37946a(m37944a(c, i2, str));
        return true;
    }

    /* renamed from: a */
    private void m37946a(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e) {
                Log.e(f1253b, "Failed launch activity: " + intent, e);
            }
        }
    }

    private void setQuery(CharSequence charSequence) {
        this.f1290c.setText(charSequence);
        this.f1290c.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: a */
    void m37948a(int i, String str, String str2) {
        getContext().startActivity(m37939a("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i, str));
    }

    /* renamed from: a */
    private Intent m37939a(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1278W);
        if (str3 != null) {
            intent.putExtra(C2524d.f18690b, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1281ac;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1297p.getSearchActivity());
        return intent;
    }

    /* renamed from: a */
    private Intent m37945a(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: b */
    private Intent m37935b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1281ac;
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
    private Intent m37944a(Cursor cursor, int i, String str) {
        int i2;
        Uri uri;
        String a;
        try {
            String a2 = SuggestionsAdapter.m37414a(cursor, "suggest_intent_action");
            if (a2 == null) {
                a2 = this.f1297p.getSuggestIntentAction();
            }
            String str2 = a2 == null ? "android.intent.action.SEARCH" : a2;
            String a3 = SuggestionsAdapter.m37414a(cursor, "suggest_intent_data");
            if (a3 == null) {
                a3 = this.f1297p.getSuggestIntentData();
            }
            if (!(a3 == null || (a = SuggestionsAdapter.m37414a(cursor, "suggest_intent_data_id")) == null)) {
                a3 = a3 + "/" + Uri.encode(a);
            }
            if (a3 == null) {
                uri = null;
            } else {
                uri = Uri.parse(a3);
            }
            return m37939a(str2, uri, SuggestionsAdapter.m37414a(cursor, "suggest_intent_extra_data"), SuggestionsAdapter.m37414a(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e) {
            try {
                i2 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i2 = -1;
            }
            Log.w(f1253b, "Search suggestions cursor at row " + i2 + " returned exception.", e);
            return null;
        }
    }

    /* renamed from: q */
    void m37918q() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1290c.refreshAutoCompleteResults();
            return;
        }
        f1254q.m37904a(this.f1290c);
        f1254q.m37902b(this.f1290c);
    }

    /* renamed from: a */
    static boolean m37947a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    /* loaded from: classes.dex */
    private static class C0227e extends TouchDelegate {

        /* renamed from: a */
        private final View f1325a;

        /* renamed from: e */
        private final int f1329e;

        /* renamed from: f */
        private boolean f1330f;

        /* renamed from: b */
        private final Rect f1326b = new Rect();

        /* renamed from: d */
        private final Rect f1328d = new Rect();

        /* renamed from: c */
        private final Rect f1327c = new Rect();

        public C0227e(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1329e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m37896a(rect, rect2);
            this.f1325a = view;
        }

        /* renamed from: a */
        public void m37896a(Rect rect, Rect rect2) {
            this.f1326b.set(rect);
            this.f1328d.set(rect);
            Rect rect3 = this.f1328d;
            int i = this.f1329e;
            rect3.inset(-i, -i);
            this.f1327c.set(rect2);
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
                    if (this.f1326b.contains(x, y)) {
                        this.f1330f = true;
                        z = true;
                        break;
                    }
                    z = false;
                    break;
                case 1:
                case 2:
                    z = this.f1330f;
                    if (z && !this.f1328d.contains(x, y)) {
                        z2 = false;
                        break;
                    }
                    break;
                case 3:
                    z = this.f1330f;
                    this.f1330f = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            if (!z2 || this.f1327c.contains(x, y)) {
                motionEvent.setLocation(x - this.f1327c.left, y - this.f1327c.top);
            } else {
                motionEvent.setLocation(this.f1325a.getWidth() / 2, this.f1325a.getHeight() / 2);
            }
            return this.f1325a.dispatchTouchEvent(motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: a */
        final Runnable f1317a;

        /* renamed from: b */
        private int f1318b;

        /* renamed from: c */
        private SearchView f1319c;

        /* renamed from: d */
        private boolean f1320d;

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
            this.f1317a = new Runnable() { // from class: androidx.appcompat.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.m37905b();
                }
            };
            this.f1318b = getThreshold();
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        void setSearchView(SearchView searchView) {
            this.f1319c = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f1318b = i;
        }

        /* renamed from: a */
        boolean m37906a() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f1319c.hasFocus() && getVisibility() == 0) {
                this.f1320d = true;
                if (SearchView.m37947a(getContext())) {
                    SearchView.f1254q.m37903a(this, true);
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f1319c.m37920o();
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1318b <= 0 || super.enoughToFilter();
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
                        this.f1319c.clearFocus();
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
                return PsExtractor.f15100f;
            }
            if (i < 640 || i2 < 480) {
                return 160;
            }
            return PsExtractor.f15100f;
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1320d) {
                removeCallbacks(this.f1317a);
                post(this.f1317a);
            }
            return onCreateInputConnection;
        }

        /* renamed from: b */
        void m37905b() {
            if (this.f1320d) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1320d = false;
            }
        }

        void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f1320d = false;
                removeCallbacks(this.f1317a);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f1320d = false;
                removeCallbacks(this.f1317a);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f1320d = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.SearchView$a */
    /* loaded from: classes.dex */
    public static class C0223a {

        /* renamed from: a */
        private Method f1322a;

        /* renamed from: b */
        private Method f1323b;

        /* renamed from: c */
        private Method f1324c;

        C0223a() {
            try {
                this.f1322a = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1322a.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.f1323b = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1323b.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.f1324c = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1324c.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: a */
        void m37904a(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.f1322a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        void m37902b(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.f1323b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        void m37903a(AutoCompleteTextView autoCompleteTextView, boolean z) {
            Method method = this.f1324c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.valueOf(z));
                } catch (Exception unused) {
                }
            }
        }
    }
}
