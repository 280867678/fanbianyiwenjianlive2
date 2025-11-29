package android.support.p036v7.widget;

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
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.CursorAdapter;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.CollapsibleActionView;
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
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.SearchView */
/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: i */
    static final C0693a f3579i = new C0693a();

    /* renamed from: A */
    private AbstractC0695c f3580A;

    /* renamed from: B */
    private AbstractC0694b f3581B;

    /* renamed from: C */
    private AbstractC0696d f3582C;

    /* renamed from: D */
    private View.OnClickListener f3583D;

    /* renamed from: E */
    private boolean f3584E;

    /* renamed from: F */
    private boolean f3585F;

    /* renamed from: G */
    private boolean f3586G;

    /* renamed from: H */
    private CharSequence f3587H;

    /* renamed from: I */
    private boolean f3588I;

    /* renamed from: J */
    private boolean f3589J;

    /* renamed from: K */
    private int f3590K;

    /* renamed from: L */
    private boolean f3591L;

    /* renamed from: M */
    private CharSequence f3592M;

    /* renamed from: N */
    private CharSequence f3593N;

    /* renamed from: O */
    private boolean f3594O;

    /* renamed from: P */
    private int f3595P;

    /* renamed from: Q */
    private Bundle f3596Q;

    /* renamed from: R */
    private final Runnable f3597R;

    /* renamed from: S */
    private Runnable f3598S;

    /* renamed from: T */
    private final WeakHashMap<String, Drawable.ConstantState> f3599T;

    /* renamed from: U */
    private final View.OnClickListener f3600U;

    /* renamed from: V */
    private final TextView.OnEditorActionListener f3601V;

    /* renamed from: W */
    private final AdapterView.OnItemClickListener f3602W;

    /* renamed from: a */
    final SearchAutoComplete f3603a;

    /* renamed from: aa */
    private final AdapterView.OnItemSelectedListener f3604aa;

    /* renamed from: ab */
    private TextWatcher f3605ab;

    /* renamed from: b */
    final ImageView f3606b;

    /* renamed from: c */
    final ImageView f3607c;

    /* renamed from: d */
    final ImageView f3608d;

    /* renamed from: e */
    final ImageView f3609e;

    /* renamed from: f */
    View.OnFocusChangeListener f3610f;

    /* renamed from: g */
    CursorAdapter f3611g;

    /* renamed from: h */
    SearchableInfo f3612h;

    /* renamed from: j */
    View.OnKeyListener f3613j;

    /* renamed from: k */
    private final View f3614k;

    /* renamed from: l */
    private final View f3615l;

    /* renamed from: m */
    private final View f3616m;

    /* renamed from: n */
    private final View f3617n;

    /* renamed from: o */
    private C0699f f3618o;

    /* renamed from: p */
    private Rect f3619p;

    /* renamed from: q */
    private Rect f3620q;

    /* renamed from: r */
    private int[] f3621r;

    /* renamed from: s */
    private int[] f3622s;

    /* renamed from: t */
    private final ImageView f3623t;

    /* renamed from: u */
    private final Drawable f3624u;

    /* renamed from: v */
    private final int f3625v;

    /* renamed from: w */
    private final int f3626w;

    /* renamed from: x */
    private final Intent f3627x;

    /* renamed from: y */
    private final Intent f3628y;

    /* renamed from: z */
    private final CharSequence f3629z;

    /* renamed from: android.support.v7.widget.SearchView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0694b {
        /* renamed from: a */
        boolean m22594a();
    }

    /* renamed from: android.support.v7.widget.SearchView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0695c {
        /* renamed from: a */
        boolean m22593a(String str);

        /* renamed from: b */
        boolean m22592b(String str);
    }

    /* renamed from: android.support.v7.widget.SearchView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0696d {
        /* renamed from: a */
        boolean m22591a(int i);

        /* renamed from: b */
        boolean m22590b(int i);
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3619p = new Rect();
        this.f3620q = new Rect();
        this.f3621r = new int[2];
        this.f3622s = new int[2];
        this.f3597R = new Runnable() { // from class: android.support.v7.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.m22616d();
            }
        };
        this.f3598S = new Runnable() { // from class: android.support.v7.widget.SearchView.3
            @Override // java.lang.Runnable
            public void run() {
                if (SearchView.this.f3611g != null && (SearchView.this.f3611g instanceof SuggestionsAdapter)) {
                    SearchView.this.f3611g.mo22042a((Cursor) null);
                }
            }
        };
        this.f3599T = new WeakHashMap<>();
        this.f3600U = new View.OnClickListener() { // from class: android.support.v7.widget.SearchView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == SearchView.this.f3606b) {
                    SearchView.this.m22612g();
                } else if (view == SearchView.this.f3608d) {
                    SearchView.this.m22613f();
                } else if (view == SearchView.this.f3607c) {
                    SearchView.this.m22615e();
                } else if (view == SearchView.this.f3609e) {
                    SearchView.this.m22611h();
                } else if (view == SearchView.this.f3603a) {
                    SearchView.this.m22608l();
                }
            }
        };
        this.f3613j = new View.OnKeyListener() { // from class: android.support.v7.widget.SearchView.7
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (SearchView.this.f3612h == null) {
                    return false;
                }
                if (SearchView.this.f3603a.isPopupShowing() && SearchView.this.f3603a.getListSelection() != -1) {
                    return SearchView.this.m22630a(view, i2, keyEvent);
                }
                if (SearchView.this.f3603a.m22599a() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView = SearchView.this;
                searchView.m22635a(0, (String) null, searchView.f3603a.getText().toString());
                return true;
            }
        };
        this.f3601V = new TextView.OnEditorActionListener() { // from class: android.support.v7.widget.SearchView.8
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                SearchView.this.m22615e();
                return true;
            }
        };
        this.f3602W = new AdapterView.OnItemClickListener() { // from class: android.support.v7.widget.SearchView.9
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m22636a(i2, 0, (String) null);
            }
        };
        this.f3604aa = new AdapterView.OnItemSelectedListener() { // from class: android.support.v7.widget.SearchView.10
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.m22637a(i2);
            }
        };
        this.f3605ab = new TextWatcher() { // from class: android.support.v7.widget.SearchView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView.this.m22621b(charSequence);
            }
        };
        TintTypedArray a = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.SearchView, i, 0);
        LayoutInflater.from(context).inflate(a.m21993g(C0512a.C0522j.SearchView_layout, C0512a.C0519g.abc_search_view), (ViewGroup) this, true);
        this.f3603a = (SearchAutoComplete) findViewById(C0512a.C0518f.search_src_text);
        this.f3603a.setSearchView(this);
        this.f3614k = findViewById(C0512a.C0518f.search_edit_frame);
        this.f3615l = findViewById(C0512a.C0518f.search_plate);
        this.f3616m = findViewById(C0512a.C0518f.submit_area);
        this.f3606b = (ImageView) findViewById(C0512a.C0518f.search_button);
        this.f3607c = (ImageView) findViewById(C0512a.C0518f.search_go_btn);
        this.f3608d = (ImageView) findViewById(C0512a.C0518f.search_close_btn);
        this.f3609e = (ImageView) findViewById(C0512a.C0518f.search_voice_btn);
        this.f3623t = (ImageView) findViewById(C0512a.C0518f.search_mag_icon);
        ViewCompat.m23692a(this.f3615l, a.m22012a(C0512a.C0522j.SearchView_queryBackground));
        ViewCompat.m23692a(this.f3616m, a.m22012a(C0512a.C0522j.SearchView_submitBackground));
        this.f3606b.setImageDrawable(a.m22012a(C0512a.C0522j.SearchView_searchIcon));
        this.f3607c.setImageDrawable(a.m22012a(C0512a.C0522j.SearchView_goIcon));
        this.f3608d.setImageDrawable(a.m22012a(C0512a.C0522j.SearchView_closeIcon));
        this.f3609e.setImageDrawable(a.m22012a(C0512a.C0522j.SearchView_voiceIcon));
        this.f3623t.setImageDrawable(a.m22012a(C0512a.C0522j.SearchView_searchIcon));
        this.f3624u = a.m22012a(C0512a.C0522j.SearchView_searchHintIcon);
        TooltipCompat.m21946a(this.f3606b, getResources().getString(C0512a.C0520h.abc_searchview_description_search));
        this.f3625v = a.m21993g(C0512a.C0522j.SearchView_suggestionRowLayout, C0512a.C0519g.abc_search_dropdown_item_icons_2line);
        this.f3626w = a.m21993g(C0512a.C0522j.SearchView_commitIcon, 0);
        this.f3606b.setOnClickListener(this.f3600U);
        this.f3608d.setOnClickListener(this.f3600U);
        this.f3607c.setOnClickListener(this.f3600U);
        this.f3609e.setOnClickListener(this.f3600U);
        this.f3603a.setOnClickListener(this.f3600U);
        this.f3603a.addTextChangedListener(this.f3605ab);
        this.f3603a.setOnEditorActionListener(this.f3601V);
        this.f3603a.setOnItemClickListener(this.f3602W);
        this.f3603a.setOnItemSelectedListener(this.f3604aa);
        this.f3603a.setOnKeyListener(this.f3613j);
        this.f3603a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: android.support.v7.widget.SearchView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (SearchView.this.f3610f != null) {
                    SearchView.this.f3610f.onFocusChange(SearchView.this, z);
                }
            }
        });
        setIconifiedByDefault(a.m22008a(C0512a.C0522j.SearchView_iconifiedByDefault, true));
        int e = a.m21997e(C0512a.C0522j.SearchView_android_maxWidth, -1);
        if (e != -1) {
            setMaxWidth(e);
        }
        this.f3629z = a.m22002c(C0512a.C0522j.SearchView_defaultQueryHint);
        this.f3587H = a.m22002c(C0512a.C0522j.SearchView_queryHint);
        int a2 = a.m22010a(C0512a.C0522j.SearchView_android_imeOptions, -1);
        if (a2 != -1) {
            setImeOptions(a2);
        }
        int a3 = a.m22010a(C0512a.C0522j.SearchView_android_inputType, -1);
        if (a3 != -1) {
            setInputType(a3);
        }
        setFocusable(a.m22008a(C0512a.C0522j.SearchView_android_focusable, true));
        a.m22013a();
        this.f3627x = new Intent("android.speech.action.WEB_SEARCH");
        this.f3627x.addFlags(268435456);
        this.f3627x.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.f3628y = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f3628y.addFlags(268435456);
        this.f3617n = findViewById(this.f3603a.getDropDownAnchor());
        View view = this.f3617n;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: android.support.v7.widget.SearchView.5
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    SearchView.this.m22609k();
                }
            });
        }
        m22625a(this.f3584E);
        m22602r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f3625v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.f3626w;
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f3612h = searchableInfo;
        if (this.f3612h != null) {
            m22601s();
            m22602r();
        }
        this.f3591L = m22607m();
        if (this.f3591L) {
            this.f3603a.setPrivateImeOptions("nm");
        }
        m22625a(m22619c());
    }

    public void setAppSearchData(Bundle bundle) {
        this.f3596Q = bundle;
    }

    public void setImeOptions(int i) {
        this.f3603a.setImeOptions(i);
    }

    public int getImeOptions() {
        return this.f3603a.getImeOptions();
    }

    public void setInputType(int i) {
        this.f3603a.setInputType(i);
    }

    public int getInputType() {
        return this.f3603a.getInputType();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f3589J || !isFocusable()) {
            return false;
        }
        if (m22619c()) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f3603a.requestFocus(i, rect);
        if (requestFocus) {
            m22625a(false);
        }
        return requestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f3589J = true;
        super.clearFocus();
        this.f3603a.clearFocus();
        this.f3603a.setImeVisibility(false);
        this.f3589J = false;
    }

    public void setOnQueryTextListener(AbstractC0695c cVar) {
        this.f3580A = cVar;
    }

    public void setOnCloseListener(AbstractC0694b bVar) {
        this.f3581B = bVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f3610f = onFocusChangeListener;
    }

    public void setOnSuggestionListener(AbstractC0696d dVar) {
        this.f3582C = dVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f3583D = onClickListener;
    }

    public CharSequence getQuery() {
        return this.f3603a.getText();
    }

    /* renamed from: a */
    public void m22627a(CharSequence charSequence, boolean z) {
        this.f3603a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f3603a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f3593N = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m22615e();
        }
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f3587H = charSequence;
        m22602r();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f3587H;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f3612h;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f3629z;
        }
        return getContext().getText(this.f3612h.getHintId());
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f3584E != z) {
            this.f3584E = z;
            m22625a(z);
            m22602r();
        }
    }

    public void setIconified(boolean z) {
        if (z) {
            m22613f();
        } else {
            m22612g();
        }
    }

    /* renamed from: c */
    public boolean m22619c() {
        return this.f3585F;
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f3586G = z;
        m22625a(m22619c());
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f3588I = z;
        CursorAdapter dVar = this.f3611g;
        if (dVar instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) dVar).m22046a(z ? 2 : 1);
        }
    }

    public void setSuggestionsAdapter(CursorAdapter dVar) {
        this.f3611g = dVar;
        this.f3603a.setAdapter(this.f3611g);
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f3611g;
    }

    public void setMaxWidth(int i) {
        this.f3590K = i;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.f3590K;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (m22619c()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f3590K;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f3590K;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f3590K) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), View.MeasureSpec.makeMeasureSpec(size2, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m22629a(this.f3603a, this.f3619p);
            this.f3620q.set(this.f3619p.left, 0, this.f3619p.right, i4 - i2);
            C0699f fVar = this.f3618o;
            if (fVar == null) {
                this.f3618o = new C0699f(this.f3620q, this.f3619p, this.f3603a);
                setTouchDelegate(this.f3618o);
                return;
            }
            fVar.m22586a(this.f3620q, this.f3619p);
        }
    }

    /* renamed from: a */
    private void m22629a(View view, Rect rect) {
        view.getLocationInWindow(this.f3621r);
        getLocationInWindow(this.f3622s);
        int[] iArr = this.f3621r;
        int i = iArr[1];
        int[] iArr2 = this.f3622s;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C0512a.C0516d.abc_search_view_preferred_width);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C0512a.C0516d.abc_search_view_preferred_height);
    }

    /* renamed from: a */
    private void m22625a(boolean z) {
        this.f3585F = z;
        int i = 8;
        boolean z2 = false;
        int i2 = z ? 0 : 8;
        boolean z3 = !TextUtils.isEmpty(this.f3603a.getText());
        this.f3606b.setVisibility(i2);
        m22620b(z3);
        this.f3614k.setVisibility(z ? 8 : 0);
        if (this.f3623t.getDrawable() != null && !this.f3584E) {
            i = 0;
        }
        this.f3623t.setVisibility(i);
        m22604p();
        if (!z3) {
            z2 = true;
        }
        m22617c(z2);
        m22605o();
    }

    /* renamed from: m */
    private boolean m22607m() {
        SearchableInfo searchableInfo = this.f3612h;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = null;
            if (this.f3612h.getVoiceSearchLaunchWebSearch()) {
                intent = this.f3627x;
            } else if (this.f3612h.getVoiceSearchLaunchRecognizer()) {
                intent = this.f3628y;
            }
            return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        return false;
    }

    /* renamed from: n */
    private boolean m22606n() {
        return (this.f3586G || this.f3591L) && !m22619c();
    }

    /* renamed from: b */
    private void m22620b(boolean z) {
        this.f3607c.setVisibility((!this.f3586G || !m22606n() || !hasFocus() || (!z && this.f3591L)) ? 8 : 0);
    }

    /* renamed from: o */
    private void m22605o() {
        this.f3616m.setVisibility((!m22606n() || !(this.f3607c.getVisibility() == 0 || this.f3609e.getVisibility() == 0)) ? 8 : 0);
    }

    /* renamed from: p */
    private void m22604p() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f3603a.getText());
        int i = 0;
        if (!z2 && (!this.f3584E || this.f3594O)) {
            z = false;
        }
        ImageView imageView = this.f3608d;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.f3608d.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ENABLED_STATE_SET : EMPTY_STATE_SET);
        }
    }

    /* renamed from: q */
    private void m22603q() {
        post(this.f3597R);
    }

    /* renamed from: d */
    void m22616d() {
        int[] iArr = this.f3603a.hasFocus() ? FOCUSED_STATE_SET : EMPTY_STATE_SET;
        Drawable background = this.f3615l.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f3616m.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f3597R);
        post(this.f3598S);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22628a(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: a */
    boolean m22630a(View view, int i, KeyEvent keyEvent) {
        if (this.f3612h != null && this.f3611g != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m22636a(this.f3603a.getListSelection(), 0, (String) null);
            }
            if (i == 21 || i == 22) {
                this.f3603a.setSelection(i == 21 ? 0 : this.f3603a.length());
                this.f3603a.setListSelection(0);
                this.f3603a.clearListSelection();
                f3579i.m22596a(this.f3603a, true);
                return true;
            } else if (i != 19 || this.f3603a.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: c */
    private CharSequence m22618c(CharSequence charSequence) {
        if (!this.f3584E || this.f3624u == null) {
            return charSequence;
        }
        int textSize = (int) (this.f3603a.getTextSize() * 1.25d);
        this.f3624u.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f3624u), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: r */
    private void m22602r() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f3603a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m22618c(queryHint));
    }

    /* renamed from: s */
    private void m22601s() {
        this.f3603a.setThreshold(this.f3612h.getSuggestThreshold());
        this.f3603a.setImeOptions(this.f3612h.getImeOptions());
        int inputType = this.f3612h.getInputType();
        int i = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f3612h.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | NTLMConstants.FLAG_NEGOTIATE_NTLM2;
            }
        }
        this.f3603a.setInputType(inputType);
        CursorAdapter dVar = this.f3611g;
        if (dVar != null) {
            dVar.mo22042a((Cursor) null);
        }
        if (this.f3612h.getSuggestAuthority() != null) {
            this.f3611g = new SuggestionsAdapter(getContext(), this, this.f3612h, this.f3599T);
            this.f3603a.setAdapter(this.f3611g);
            SuggestionsAdapter bkVar = (SuggestionsAdapter) this.f3611g;
            if (this.f3588I) {
                i = 2;
            }
            bkVar.m22046a(i);
        }
    }

    /* renamed from: c */
    private void m22617c(boolean z) {
        int i;
        if (!this.f3591L || m22619c() || !z) {
            i = 8;
        } else {
            i = 0;
            this.f3607c.setVisibility(8);
        }
        this.f3609e.setVisibility(i);
    }

    /* renamed from: b */
    void m22621b(CharSequence charSequence) {
        Editable text = this.f3603a.getText();
        this.f3593N = text;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(text);
        m22620b(z2);
        if (z2) {
            z = false;
        }
        m22617c(z);
        m22604p();
        m22605o();
        if (this.f3580A != null && !TextUtils.equals(charSequence, this.f3592M)) {
            this.f3580A.m22592b(charSequence.toString());
        }
        this.f3592M = charSequence.toString();
    }

    /* renamed from: e */
    void m22615e() {
        Editable text = this.f3603a.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            AbstractC0695c cVar = this.f3580A;
            if (cVar == null || !cVar.m22593a(text.toString())) {
                if (this.f3612h != null) {
                    m22635a(0, (String) null, text.toString());
                }
                this.f3603a.setImeVisibility(false);
                m22600t();
            }
        }
    }

    /* renamed from: t */
    private void m22600t() {
        this.f3603a.dismissDropDown();
    }

    /* renamed from: f */
    void m22613f() {
        if (!TextUtils.isEmpty(this.f3603a.getText())) {
            this.f3603a.setText("");
            this.f3603a.requestFocus();
            this.f3603a.setImeVisibility(true);
        } else if (this.f3584E) {
            AbstractC0694b bVar = this.f3581B;
            if (bVar == null || !bVar.m22594a()) {
                clearFocus();
                m22625a(true);
            }
        }
    }

    /* renamed from: g */
    void m22612g() {
        m22625a(false);
        this.f3603a.requestFocus();
        this.f3603a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f3583D;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: h */
    void m22611h() {
        SearchableInfo searchableInfo = this.f3612h;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(m22632a(this.f3627x, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(m22622b(this.f3628y, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    /* renamed from: i */
    void m22610i() {
        m22625a(m22619c());
        m22603q();
        if (this.f3603a.hasFocus()) {
            m22608l();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m22603q();
    }

    @Override // android.support.p036v7.view.CollapsibleActionView
    /* renamed from: b */
    public void mo22624b() {
        m22627a("", false);
        clearFocus();
        m22625a(true);
        this.f3603a.setImeOptions(this.f3595P);
        this.f3594O = false;
    }

    @Override // android.support.p036v7.view.CollapsibleActionView
    /* renamed from: a */
    public void mo22638a() {
        if (!this.f3594O) {
            this.f3594O = true;
            this.f3595P = this.f3603a.getImeOptions();
            this.f3603a.setImeOptions(this.f3595P | NTLMConstants.FLAG_UNIDENTIFIED_8);
            this.f3603a.setText("");
            setIconified(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.SearchView$e */
    /* loaded from: classes.dex */
    public static class C0697e extends AbsSavedState {
        public static final Parcelable.Creator<C0697e> CREATOR = new Parcelable.ClassLoaderCreator<C0697e>() { // from class: android.support.v7.widget.SearchView.e.1
            /* renamed from: a */
            public C0697e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0697e(parcel, classLoader);
            }

            /* renamed from: a */
            public C0697e createFromParcel(Parcel parcel) {
                return new C0697e(parcel, null);
            }

            /* renamed from: a */
            public C0697e[] newArray(int i) {
                return new C0697e[i];
            }
        };

        /* renamed from: a */
        boolean f3648a;

        C0697e(Parcelable parcelable) {
            super(parcelable);
        }

        public C0697e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3648a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f3648a));
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f3648a + "}";
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0697e eVar = new C0697e(super.onSaveInstanceState());
        eVar.f3648a = m22619c();
        return eVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0697e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0697e eVar = (C0697e) parcelable;
        super.onRestoreInstanceState(eVar.m23825a());
        m22625a(eVar.f3648a);
        requestLayout();
    }

    /* renamed from: k */
    void m22609k() {
        int i;
        if (this.f3617n.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f3615l.getPaddingLeft();
            Rect rect = new Rect();
            boolean a = C0776by.m21893a(this);
            int dimensionPixelSize = this.f3584E ? resources.getDimensionPixelSize(C0512a.C0516d.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C0512a.C0516d.abc_dropdownitem_text_padding_left) : 0;
            this.f3603a.getDropDownBackground().getPadding(rect);
            if (a) {
                i = -rect.left;
            } else {
                i = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.f3603a.setDropDownHorizontalOffset(i);
            this.f3603a.setDropDownWidth((((this.f3617n.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: a */
    boolean m22636a(int i, int i2, String str) {
        AbstractC0696d dVar = this.f3582C;
        if (dVar != null && dVar.m22590b(i)) {
            return false;
        }
        m22623b(i, 0, null);
        this.f3603a.setImeVisibility(false);
        m22600t();
        return true;
    }

    /* renamed from: a */
    boolean m22637a(int i) {
        AbstractC0696d dVar = this.f3582C;
        if (dVar != null && dVar.m22591a(i)) {
            return false;
        }
        m22614e(i);
        return true;
    }

    /* renamed from: e */
    private void m22614e(int i) {
        Editable text = this.f3603a.getText();
        Cursor a = this.f3611g.mo23538a();
        if (a != null) {
            if (a.moveToPosition(i)) {
                CharSequence c = this.f3611g.mo22028c(a);
                if (c != null) {
                    setQuery(c);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    /* renamed from: b */
    private boolean m22623b(int i, int i2, String str) {
        Cursor a = this.f3611g.mo23538a();
        if (a == null || !a.moveToPosition(i)) {
            return false;
        }
        m22633a(m22631a(a, i2, str));
        return true;
    }

    /* renamed from: a */
    private void m22633a(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e) {
                Log.e("SearchView", "Failed launch activity: " + intent, e);
            }
        }
    }

    private void setQuery(CharSequence charSequence) {
        this.f3603a.setText(charSequence);
        this.f3603a.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: a */
    void m22635a(int i, String str, String str2) {
        getContext().startActivity(m22626a("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i, str));
    }

    /* renamed from: a */
    private Intent m22626a(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f3593N);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f3596Q;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f3612h.getSearchActivity());
        return intent;
    }

    /* renamed from: a */
    private Intent m22632a(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: b */
    private Intent m22622b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3596Q;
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
    private Intent m22631a(Cursor cursor, int i, String str) {
        int i2;
        Uri uri;
        String a;
        try {
            String a2 = SuggestionsAdapter.m22040a(cursor, "suggest_intent_action");
            if (a2 == null) {
                a2 = this.f3612h.getSuggestIntentAction();
            }
            String str2 = a2 == null ? "android.intent.action.SEARCH" : a2;
            String a3 = SuggestionsAdapter.m22040a(cursor, "suggest_intent_data");
            if (a3 == null) {
                a3 = this.f3612h.getSuggestIntentData();
            }
            if (!(a3 == null || (a = SuggestionsAdapter.m22040a(cursor, "suggest_intent_data_id")) == null)) {
                a3 = a3 + "/" + Uri.encode(a);
            }
            if (a3 == null) {
                uri = null;
            } else {
                uri = Uri.parse(a3);
            }
            return m22626a(str2, uri, SuggestionsAdapter.m22040a(cursor, "suggest_intent_extra_data"), SuggestionsAdapter.m22040a(cursor, "suggest_intent_query"), i, str);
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

    /* renamed from: l */
    void m22608l() {
        f3579i.m22597a(this.f3603a);
        f3579i.m22595b(this.f3603a);
    }

    /* renamed from: a */
    static boolean m22634a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* renamed from: android.support.v7.widget.SearchView$f */
    /* loaded from: classes.dex */
    private static class C0699f extends TouchDelegate {

        /* renamed from: a */
        private final View f3649a;

        /* renamed from: e */
        private final int f3653e;

        /* renamed from: f */
        private boolean f3654f;

        /* renamed from: b */
        private final Rect f3650b = new Rect();

        /* renamed from: d */
        private final Rect f3652d = new Rect();

        /* renamed from: c */
        private final Rect f3651c = new Rect();

        public C0699f(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f3653e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            m22586a(rect, rect2);
            this.f3649a = view;
        }

        /* renamed from: a */
        public void m22586a(Rect rect, Rect rect2) {
            this.f3650b.set(rect);
            this.f3652d.set(rect);
            Rect rect3 = this.f3652d;
            int i = this.f3653e;
            rect3.inset(-i, -i);
            this.f3651c.set(rect2);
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
                    if (this.f3650b.contains(x, y)) {
                        this.f3654f = true;
                        z = true;
                        break;
                    }
                    z = false;
                    break;
                case 1:
                case 2:
                    z = this.f3654f;
                    if (z && !this.f3652d.contains(x, y)) {
                        z2 = false;
                        break;
                    }
                    break;
                case 3:
                    z = this.f3654f;
                    this.f3654f = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            if (!z2 || this.f3651c.contains(x, y)) {
                motionEvent.setLocation(x - this.f3651c.left, y - this.f3651c.top);
            } else {
                motionEvent.setLocation(this.f3649a.getWidth() / 2, this.f3649a.getHeight() / 2);
            }
            return this.f3649a.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: android.support.v7.widget.SearchView$SearchAutoComplete */
    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: a */
        final Runnable f3640a;

        /* renamed from: b */
        private int f3641b;

        /* renamed from: c */
        private SearchView f3642c;

        /* renamed from: d */
        private boolean f3643d;

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C0512a.C0513a.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f3640a = new Runnable() { // from class: android.support.v7.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.m22598b();
                }
            };
            this.f3641b = getThreshold();
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        void setSearchView(SearchView searchView) {
            this.f3642c = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f3641b = i;
        }

        /* renamed from: a */
        boolean m22599a() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f3642c.hasFocus() && getVisibility() == 0) {
                this.f3643d = true;
                if (SearchView.m22634a(getContext())) {
                    SearchView.f3579i.m22596a(this, true);
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f3642c.m22610i();
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f3641b <= 0 || super.enoughToFilter();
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
                        this.f3642c.clearFocus();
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
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.support.p036v7.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f3643d) {
                removeCallbacks(this.f3640a);
                post(this.f3640a);
            }
            return onCreateInputConnection;
        }

        /* renamed from: b */
        void m22598b() {
            if (this.f3643d) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f3643d = false;
            }
        }

        void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f3643d = false;
                removeCallbacks(this.f3640a);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f3643d = false;
                removeCallbacks(this.f3640a);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f3643d = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.SearchView$a */
    /* loaded from: classes.dex */
    public static class C0693a {

        /* renamed from: a */
        private Method f3645a;

        /* renamed from: b */
        private Method f3646b;

        /* renamed from: c */
        private Method f3647c;

        C0693a() {
            try {
                this.f3645a = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f3645a.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.f3646b = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f3646b.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.f3647c = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f3647c.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: a */
        void m22597a(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.f3645a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        void m22595b(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.f3646b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        void m22596a(AutoCompleteTextView autoCompleteTextView, boolean z) {
            Method method = this.f3647c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.valueOf(z));
                } catch (Exception unused) {
                }
            }
        }
    }
}
