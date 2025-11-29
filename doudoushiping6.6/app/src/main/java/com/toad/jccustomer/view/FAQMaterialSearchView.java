package com.toad.jccustomer.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p022v7.widget.LinearLayoutManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.presenter.FAQSearchPresenterImpl;
import com.toad.jccustomer.view.FAQSearchAdapter;
import java.lang.reflect.Field;
import java.util.List;
import p477jc.customer.p481c.AbstractC18832c;
import p477jc.customer.p482d.AbstractC18843a;
import p477jc.materialsearchview.utils.AnimationUtil;

/* loaded from: classes5.dex */
public class FAQMaterialSearchView extends FrameLayout implements Filter.FilterListener, RecyclerViewScrollListener.OnLoadListener, AbstractC18843a {

    /* renamed from: a */
    public MenuItem f48723a;

    /* renamed from: b */
    public boolean f48724b;

    /* renamed from: c */
    public int f48725c;

    /* renamed from: d */
    public boolean f48726d;

    /* renamed from: e */
    public View f48727e;

    /* renamed from: f */
    public View f48728f;

    /* renamed from: g */
    public LoadRecyclerView f48729g;

    /* renamed from: h */
    public EditText f48730h;

    /* renamed from: i */
    public ImageButton f48731i;

    /* renamed from: j */
    public ImageButton f48732j;

    /* renamed from: k */
    public RelativeLayout f48733k;

    /* renamed from: l */
    public CharSequence f48734l;

    /* renamed from: m */
    public CharSequence f48735m;

    /* renamed from: n */
    public OnQueryTextListener f48736n;

    /* renamed from: o */
    public SearchViewListener f48737o;

    /* renamed from: p */
    public FAQSearchAdapter f48738p;

    /* renamed from: q */
    public SavedState f48739q;

    /* renamed from: r */
    public Context f48740r;

    /* renamed from: s */
    public Activity f48741s;

    /* renamed from: t */
    public LinearLayout f48742t;

    /* renamed from: u */
    public TextView f48743u;

    /* renamed from: v */
    public FooterData f48744v;

    /* renamed from: w */
    public AbstractC18832c f48745w;

    /* renamed from: x */
    public RelativeLayout f48746x;

    /* renamed from: y */
    public final View.OnClickListener f48747y;

    /* renamed from: com.toad.jccustomer.view.FAQMaterialSearchView$11 */
    /* loaded from: classes5.dex */
    public class RunnableC1416811 implements Runnable {
        public RunnableC1416811() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FAQMaterialSearchView fAQMaterialSearchView = FAQMaterialSearchView.this;
            fAQMaterialSearchView.f48729g.setEmptyView(fAQMaterialSearchView.findViewById(C14030R.C14033id.jccore_layout_progressBar));
        }
    }

    /* loaded from: classes5.dex */
    public interface OnQueryTextListener {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.SavedState.1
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
        };
        public boolean isSearchOpen;
        public String query;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.query = parcel.readString();
            this.isSearchOpen = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.query);
            parcel.writeInt(this.isSearchOpen ? 1 : 0);
        }
    }

    /* loaded from: classes5.dex */
    public interface SearchViewListener {
        void onSearchViewClosed();

        void onSearchViewShown();
    }

    public FAQMaterialSearchView(Context context) {
        this(context, null);
    }

    public FAQMaterialSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FAQMaterialSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f48724b = false;
        this.f48747y = new View.OnClickListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FAQMaterialSearchView fAQMaterialSearchView = FAQMaterialSearchView.this;
                if (view != fAQMaterialSearchView.f48731i) {
                    if (view == fAQMaterialSearchView.f48732j) {
                        fAQMaterialSearchView.f48730h.setText((CharSequence) null);
                        return;
                    } else if (view == fAQMaterialSearchView.f48730h) {
                        fAQMaterialSearchView.m25322e();
                        return;
                    } else if (view != fAQMaterialSearchView.f48728f) {
                        return;
                    }
                }
                fAQMaterialSearchView.m25325b();
            }
        };
        this.f48740r = context;
        m25324c();
        m25330a(attributeSet, i);
    }

    /* renamed from: a */
    public void m25332a() {
        Activity activity = this.f48741s;
        if (activity != null && !activity.isFinishing()) {
            this.f48741s.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.16
                @Override // java.lang.Runnable
                public void run() {
                    FAQSearchAdapter fAQSearchAdapter = FAQMaterialSearchView.this.f48738p;
                    fAQSearchAdapter.f48749b.clear();
                    fAQSearchAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25331a(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 == r0) goto L4d
            if (r4 == 0) goto L35
            if (r4 == r1) goto L1d
            r0 = 2
            if (r4 == r0) goto Ld
            goto L6b
        Ld:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48729g
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48729g
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48729g
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48729g
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48744v
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            com.toad.jccustomer.view.FAQSearchAdapter r4 = r3.f48738p
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f48744v
            r4.f48751d = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.FAQMaterialSearchView.m25331a(int):void");
    }

    /* renamed from: a */
    public final void m25330a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.f48740r.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_MaterialSearchView, i, 0);
        if (obtainStyledAttributes != null) {
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchBackground)) {
                setBackground(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchBackground));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_textColor)) {
                setTextColor(obtainStyledAttributes.getColor(C1908R.styleable.jccore_MaterialSearchView_android_textColor, 0));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_textColorHint)) {
                setHintTextColor(obtainStyledAttributes.getColor(C1908R.styleable.jccore_MaterialSearchView_android_textColorHint, 0));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_hint)) {
                setHint(obtainStyledAttributes.getString(C1908R.styleable.jccore_MaterialSearchView_android_hint));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchVoiceIcon)) {
                setVoiceIcon(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchVoiceIcon));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchCloseIcon)) {
                setCloseIcon(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchCloseIcon));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchBackIcon)) {
                setBackIcon(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchBackIcon));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchSuggestionIcon)) {
                setSuggestionIcon(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchSuggestionIcon));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_inputType)) {
                setInputType(obtainStyledAttributes.getInt(C1908R.styleable.jccore_MaterialSearchView_android_inputType, 0));
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m25328a(CharSequence charSequence, boolean z) {
        this.f48730h.setText(charSequence);
        if (charSequence != null) {
            EditText editText = this.f48730h;
            editText.setSelection(editText.length());
            this.f48735m = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m25323d();
        }
    }

    /* renamed from: a */
    public void m25327a(final List<ProblemBean> list) {
        Activity activity = this.f48741s;
        if (activity != null && !activity.isFinishing()) {
            this.f48741s.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.14
                @Override // java.lang.Runnable
                public void run() {
                    FAQSearchAdapter fAQSearchAdapter = FAQMaterialSearchView.this.f48738p;
                    List list2 = list;
                    fAQSearchAdapter.f48749b.clear();
                    fAQSearchAdapter.f48749b.addAll(list2);
                    fAQSearchAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    /* renamed from: b */
    public void m25325b() {
        if (this.f48724b) {
            this.f48730h.setText((CharSequence) null);
            if (this.f48746x.getVisibility() == 0) {
                this.f48746x.setVisibility(8);
            }
            clearFocus();
            this.f48727e.setVisibility(8);
            SearchViewListener searchViewListener = this.f48737o;
            if (searchViewListener != null) {
                searchViewListener.onSearchViewClosed();
            }
            this.f48724b = false;
        }
    }

    /* renamed from: c */
    public final void m25324c() {
        this.f48745w = new FAQSearchPresenterImpl(this);
        LayoutInflater.from(this.f48740r).inflate(C1908R.C1912layout.jccore_search_recyclerview, (ViewGroup) this, true);
        View findViewById = findViewById(C1908R.C1911id.search_layout);
        this.f48727e = findViewById;
        this.f48733k = (RelativeLayout) findViewById.findViewById(C1908R.C1911id.search_top_bar);
        this.f48729g = (LoadRecyclerView) this.f48727e.findViewById(C1908R.C1911id.recycler_view_list);
        this.f48742t = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48743u = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((FAQSearchPresenterImpl) FAQMaterialSearchView.this.f48745w).m25366a("", "");
            }
        });
        this.f48746x = (RelativeLayout) findViewById(C1908R.C1911id.layout_bg);
        this.f48729g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f48744v = new FooterData(false, false, getResources().getString(C14030R.string.jccustomer_load_more_before));
        this.f48729g.setOnLoadListener(this);
        FAQSearchAdapter fAQSearchAdapter = new FAQSearchAdapter(getContext());
        this.f48738p = fAQSearchAdapter;
        this.f48729g.setAdapter(fAQSearchAdapter);
        this.f48738p.f48750c = new FAQSearchAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.2
            @Override // com.toad.jccustomer.view.FAQSearchAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                Object obj = FAQMaterialSearchView.this.f48738p.f48749b.get(i);
                if (obj instanceof ProblemBean) {
                    ProblemBean problemBean = (ProblemBean) obj;
                    Intent intent = new Intent(FAQMaterialSearchView.this.f48741s, ProblemDetailActivity.class);
                    intent.putExtra("id", problemBean.getId());
                    intent.putExtra("name", problemBean.getName());
                    FAQMaterialSearchView.this.f48741s.startActivity(intent);
                }
            }
        };
        setOnQueryTextListener(new OnQueryTextListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.3
            @Override // com.toad.jccustomer.view.FAQMaterialSearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (JCCoreHttpInterface.isNull(str)) {
                    FAQMaterialSearchView.this.m25332a();
                    FAQMaterialSearchView.this.f48729g.setEmptyView(null);
                    FAQMaterialSearchView.this.f48728f.setVisibility(0);
                } else {
                    FAQMaterialSearchView.this.f48728f.setVisibility(8);
                    ((FAQSearchPresenterImpl) FAQMaterialSearchView.this.f48745w).m25366a(str, "");
                }
                return false;
            }

            @Override // com.toad.jccustomer.view.FAQMaterialSearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                Log.e("搜索结束", "" + str);
                View rootView = FAQMaterialSearchView.this.getRootView();
                ((InputMethodManager) rootView.getContext().getSystemService("input_method")).hideSoftInputFromWindow(rootView.getWindowToken(), 0);
                return true;
            }
        });
        this.f48730h = (EditText) this.f48727e.findViewById(C1908R.C1911id.searchTextView);
        this.f48731i = (ImageButton) this.f48727e.findViewById(C1908R.C1911id.action_up_btn);
        this.f48732j = (ImageButton) this.f48727e.findViewById(C1908R.C1911id.action_empty_btn);
        this.f48728f = this.f48727e.findViewById(C1908R.C1911id.transparent_view);
        this.f48730h.setOnClickListener(this.f48747y);
        this.f48731i.setOnClickListener(this.f48747y);
        this.f48732j.setOnClickListener(this.f48747y);
        this.f48728f.setOnClickListener(this.f48747y);
        m25321f();
        this.f48730h.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                FAQMaterialSearchView.this.m25323d();
                return true;
            }
        });
        this.f48730h.addTextChangedListener(new TextWatcher() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int i4;
                ImageButton imageButton;
                FAQMaterialSearchView fAQMaterialSearchView = FAQMaterialSearchView.this;
                fAQMaterialSearchView.f48735m = charSequence;
                FAQSearchAdapter fAQSearchAdapter2 = fAQMaterialSearchView.f48738p;
                if (fAQSearchAdapter2 != null && (fAQSearchAdapter2 instanceof Filterable)) {
                    ((Filterable) fAQSearchAdapter2).getFilter().filter(charSequence, fAQMaterialSearchView);
                }
                FAQMaterialSearchView fAQMaterialSearchView2 = FAQMaterialSearchView.this;
                Editable text = fAQMaterialSearchView2.f48730h.getText();
                fAQMaterialSearchView2.f48735m = text;
                if (!TextUtils.isEmpty(text)) {
                    imageButton = fAQMaterialSearchView2.f48732j;
                    i4 = 0;
                } else {
                    imageButton = fAQMaterialSearchView2.f48732j;
                    i4 = 8;
                }
                imageButton.setVisibility(i4);
                fAQMaterialSearchView2.m25321f();
                if (fAQMaterialSearchView2.f48736n != null && !TextUtils.equals(charSequence, fAQMaterialSearchView2.f48734l)) {
                    fAQMaterialSearchView2.f48736n.onQueryTextChange(charSequence.toString());
                }
                fAQMaterialSearchView2.f48734l = charSequence.toString();
            }
        });
        this.f48730h.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.6
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    FAQMaterialSearchView fAQMaterialSearchView = FAQMaterialSearchView.this;
                    EditText editText = fAQMaterialSearchView.f48730h;
                    if (fAQMaterialSearchView != null) {
                        if (Build.VERSION.SDK_INT <= 10 && editText.hasFocus()) {
                            editText.clearFocus();
                        }
                        editText.requestFocus();
                        ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                        FAQMaterialSearchView.this.m25322e();
                        return;
                    }
                    throw null;
                }
            }
        });
        this.f48729g.setVisibility(8);
        this.f48746x.setVisibility(8);
        this.f48728f.setVisibility(0);
        setAnimationDuration(AnimationUtil.ANIMATION_DURATION_MEDIUM);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f48726d = true;
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
        super.clearFocus();
        this.f48730h.clearFocus();
        this.f48726d = false;
    }

    /* renamed from: d */
    public final void m25323d() {
        Editable text = this.f48730h.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            OnQueryTextListener onQueryTextListener = this.f48736n;
            if (onQueryTextListener == null || !onQueryTextListener.onQueryTextSubmit(text.toString())) {
                m25325b();
                this.f48730h.setText((CharSequence) null);
            }
        }
    }

    /* renamed from: e */
    public void m25322e() {
        if (this.f48746x.getVisibility() == 8) {
            this.f48746x.setVisibility(0);
        }
    }

    /* renamed from: f */
    public void m25321f() {
    }

    public Activity getActivity() {
        return this.f48741s;
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int i) {
        if (i > 0) {
            m25322e();
        } else if (this.f48746x.getVisibility() == 0) {
            this.f48746x.setVisibility(8);
        }
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        int i;
        if (((FAQSearchPresenterImpl) this.f48745w).f48652e) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.10
                @Override // java.lang.Runnable
                public void run() {
                    FAQSearchPresenterImpl fAQSearchPresenterImpl = (FAQSearchPresenterImpl) FAQMaterialSearchView.this.f48745w;
                    fAQSearchPresenterImpl.f48650c++;
                    fAQSearchPresenterImpl.m25366a("", "");
                }
            }, 1000L);
            i = 1;
        } else {
            i = 2;
        }
        m25331a(i);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f48739q = savedState;
        if (savedState.isSearchOpen) {
            m25326a(false);
            m25328a((CharSequence) this.f48739q.query, false);
        }
        super.onRestoreInstanceState(this.f48739q.getSuperState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        this.f48739q = savedState;
        CharSequence charSequence = this.f48735m;
        savedState.query = charSequence != null ? charSequence.toString() : null;
        SavedState savedState2 = this.f48739q;
        savedState2.isSearchOpen = this.f48724b;
        return savedState2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (!this.f48726d && isFocusable()) {
            return this.f48730h.requestFocus(i, rect);
        }
        return false;
    }

    public void setActivity(Activity activity) {
        this.f48741s = activity;
    }

    public void setAnimationDuration(int i) {
        this.f48725c = i;
    }

    public void setBackIcon(Drawable drawable) {
        this.f48731i.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f48733k.setBackground(drawable);
        } else {
            this.f48733k.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f48733k.setBackgroundColor(i);
    }

    public void setCloseIcon(Drawable drawable) {
        this.f48732j.setImageDrawable(drawable);
    }

    public void setCursorDrawable(int i) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this.f48730h, Integer.valueOf(i));
        } catch (Exception e) {
            Log.e("MaterialSearchView", e.toString());
        }
    }

    public void setEllipsize(boolean z) {
    }

    public void setHint(CharSequence charSequence) {
        this.f48730h.setHint(charSequence);
    }

    public void setHintTextColor(int i) {
        this.f48730h.setHintTextColor(i);
    }

    public void setInputType(int i) {
        this.f48730h.setInputType(i);
    }

    public void setMenuItem(MenuItem menuItem) {
        this.f48723a = menuItem;
        menuItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.8
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem2) {
                FAQMaterialSearchView.this.m25326a(true);
                return true;
            }
        });
    }

    public void setOnQueryTextListener(OnQueryTextListener onQueryTextListener) {
        this.f48736n = onQueryTextListener;
    }

    public void setOnSearchViewListener(SearchViewListener searchViewListener) {
        this.f48737o = searchViewListener;
    }

    public void setSubmitOnClick(boolean z) {
    }

    public void setSuggestionIcon(Drawable drawable) {
    }

    public void setTextColor(int i) {
        this.f48730h.setTextColor(i);
    }

    public void setVoiceIcon(Drawable drawable) {
    }

    public void setVoiceSearch(boolean z) {
    }

    /* renamed from: a */
    public void m25326a(boolean z) {
        if (!this.f48724b) {
            this.f48730h.setText((CharSequence) null);
            this.f48730h.requestFocus();
            if (z) {
                AnimationUtil.AnimationListener animationListener = new AnimationUtil.AnimationListener() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.9
                    @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
                    public boolean onAnimationCancel(View view) {
                        return false;
                    }

                    @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
                    public boolean onAnimationEnd(View view) {
                        SearchViewListener searchViewListener = FAQMaterialSearchView.this.f48737o;
                        if (searchViewListener == null) {
                            return false;
                        }
                        searchViewListener.onSearchViewShown();
                        return false;
                    }

                    @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
                    public boolean onAnimationStart(View view) {
                        return false;
                    }
                };
                if (Build.VERSION.SDK_INT >= 21) {
                    this.f48727e.setVisibility(0);
                    AnimationUtil.reveal(this.f48733k, animationListener);
                } else {
                    AnimationUtil.fadeInView(this.f48727e, this.f48725c, animationListener);
                }
            } else {
                this.f48727e.setVisibility(0);
                SearchViewListener searchViewListener = this.f48737o;
                if (searchViewListener != null) {
                    searchViewListener.onSearchViewShown();
                }
            }
            this.f48724b = true;
        }
    }
}
