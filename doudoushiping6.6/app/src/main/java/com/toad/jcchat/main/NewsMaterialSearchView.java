package com.toad.jcchat.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.main.NewsSearchAdapter;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.view.MessageActivity;
import com.toad.jcchat.view.UserDetailActivity;
import java.lang.reflect.Field;
import p477jc.materialsearchview.utils.AnimationUtil;

/* loaded from: classes5.dex */
public class NewsMaterialSearchView extends FrameLayout implements Filter.FilterListener {

    /* renamed from: a */
    RelativeLayout f47598a;

    /* renamed from: b */
    LinearLayout f47599b;

    /* renamed from: c */
    private MenuItem f47600c;

    /* renamed from: d */
    private boolean f47601d;

    /* renamed from: e */
    private int f47602e;

    /* renamed from: f */
    private boolean f47603f;

    /* renamed from: g */
    private View f47604g;

    /* renamed from: h */
    private View f47605h;

    /* renamed from: i */
    private LoadRecyclerView f47606i;

    /* renamed from: j */
    private EditText f47607j;

    /* renamed from: k */
    private ImageButton f47608k;

    /* renamed from: l */
    private ImageButton f47609l;

    /* renamed from: m */
    private RelativeLayout f47610m;

    /* renamed from: n */
    private CharSequence f47611n;

    /* renamed from: o */
    private CharSequence f47612o;

    /* renamed from: p */
    private AbstractC13701a f47613p;

    /* renamed from: q */
    private AbstractC13702b f47614q;

    /* renamed from: r */
    private NewsSearchAdapter f47615r;

    /* renamed from: s */
    private SavedState f47616s;

    /* renamed from: t */
    private Context f47617t;

    /* renamed from: u */
    private Activity f47618u;

    /* renamed from: v */
    private final View.OnClickListener f47619v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.SavedState.1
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
        String f47633a;

        /* renamed from: b */
        boolean f47634b;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f47633a = parcel.readString();
            this.f47634b = parcel.readInt() != 1 ? false : true;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f47633a);
            parcel.writeInt(this.f47634b ? 1 : 0);
        }
    }

    /* renamed from: com.toad.jcchat.main.NewsMaterialSearchView$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13701a {
        /* renamed from: a */
        boolean mo25784a(String str);

        /* renamed from: b */
        boolean mo25783b(String str);
    }

    /* renamed from: com.toad.jcchat.main.NewsMaterialSearchView$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13702b {
        /* renamed from: a */
        void mo25782a();

        /* renamed from: b */
        void mo25781b();
    }

    public NewsMaterialSearchView(Context context) {
        this(context, null);
    }

    public NewsMaterialSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewsMaterialSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f47601d = false;
        this.f47619v = new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != NewsMaterialSearchView.this.f47608k) {
                    if (view == NewsMaterialSearchView.this.f47609l) {
                        NewsMaterialSearchView.this.f47607j.setText((CharSequence) null);
                        return;
                    } else if (view == NewsMaterialSearchView.this.f47607j) {
                        NewsMaterialSearchView.this.m25806b();
                        return;
                    } else if (view != NewsMaterialSearchView.this.f47605h) {
                        return;
                    }
                }
                NewsMaterialSearchView.this.m25794f();
            }
        };
        this.f47617t = context;
        m25792g();
        m25813a(attributeSet, i);
    }

    /* renamed from: a */
    private void m25813a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.f47617t.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_MaterialSearchView, i, 0);
        if (obtainStyledAttributes != null) {
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_searchBackground)) {
                setBackground(obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MaterialSearchView_searchBackground));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_textColorHint)) {
                setHintTextColor(obtainStyledAttributes.getColor(C1908R.styleable.jccore_MaterialSearchView_android_textColorHint, 0));
            }
            if (obtainStyledAttributes.hasValue(C1908R.styleable.jccore_MaterialSearchView_android_hint)) {
                setHint(obtainStyledAttributes.getString(C1908R.styleable.jccore_MaterialSearchView_android_hint));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25809a(CharSequence charSequence) {
        NewsSearchAdapter newsSearchAdapter = this.f47615r;
        if (newsSearchAdapter != null && (newsSearchAdapter instanceof Filterable)) {
            ((Filterable) newsSearchAdapter).getFilter().filter(charSequence, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25802b(CharSequence charSequence) {
        int i;
        ImageButton imageButton;
        String trim = charSequence.toString().trim();
        String trim2 = this.f47607j.getText().toString().trim();
        this.f47612o = trim2;
        if (!TextUtils.isEmpty(trim2)) {
            imageButton = this.f47609l;
            i = 0;
        } else {
            imageButton = this.f47609l;
            i = 8;
        }
        imageButton.setVisibility(i);
        if (this.f47613p != null && !TextUtils.equals(trim, this.f47611n)) {
            this.f47613p.mo25783b(trim.toString());
        }
        this.f47611n = trim.toString();
    }

    /* renamed from: g */
    private void m25792g() {
        LayoutInflater.from(this.f47617t).inflate(C1908R.C1912layout.jccore_search_recyclerview, (ViewGroup) this, true);
        View findViewById = findViewById(C1908R.C1911id.search_layout);
        this.f47604g = findViewById;
        this.f47610m = (RelativeLayout) findViewById.findViewById(C1908R.C1911id.search_top_bar);
        this.f47606i = (LoadRecyclerView) this.f47604g.findViewById(C1908R.C1911id.recycler_view_list);
        this.f47599b = (LinearLayout) findViewById(C1908R.C1911id.jccore_layout_empty);
        this.f47598a = (RelativeLayout) findViewById(C1908R.C1911id.layout_bg);
        this.f47606i.setLayoutManager(new LinearLayoutManager(getContext()));
        NewsSearchAdapter newsSearchAdapter = new NewsSearchAdapter(getContext(), new NewsSearchAdapter.AbstractC13710d() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.1
            @Override // com.toad.jcchat.main.NewsSearchAdapter.AbstractC13710d
            /* renamed from: a */
            public void mo25776a(int i) {
                if (NewsMaterialSearchView.this.getActivity() != null && !NewsMaterialSearchView.this.getActivity().isFinishing() && !NewsMaterialSearchView.this.getActivity().isDestroyed()) {
                    Object a = NewsMaterialSearchView.this.f47615r.m25779a(i);
                    if (a instanceof JCCoreUserData) {
                        C13472a.m26100a().m26088a(NewsMaterialSearchView.this.getActivity(), (JCCoreUserData) a, new AbstractC13499f() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.1.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                NewsMaterialSearchView.this.getActivity().startActivity(new Intent(NewsMaterialSearchView.this.getActivity(), MessageActivity.class));
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i2, String str) {
                                JCCoreApplication.showJcToast(str);
                            }
                        });
                    } else if (a instanceof StoredMessage) {
                        final StoredMessage storedMessage = (StoredMessage) a;
                        try {
                            C13472a.m26100a().m26063b(NewsMaterialSearchView.this.getActivity(), Cache.getTinode().getTopic(storedMessage.topic), new AbstractC13499f() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.1.2
                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25620a() {
                                    Intent intent = new Intent(NewsMaterialSearchView.this.getActivity(), MessageActivity.class);
                                    intent.putExtra("jumpmsgid", storedMessage.getId());
                                    NewsMaterialSearchView.this.getActivity().startActivity(intent);
                                }

                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25619a(int i2, String str) {
                                    JCCoreApplication.showJcToast(str);
                                }
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else if (a instanceof GroupBean) {
                        GroupBean groupBean = (GroupBean) a;
                        Topic topic = Cache.getTinode().getTopic(TopicData.group2Object(groupBean.getId(), groupBean.getLogo(), groupBean.getName(), groupBean.getTopic()));
                        if (topic != null) {
                            C13472a.m26100a().m26063b(NewsMaterialSearchView.this.getActivity(), topic, new AbstractC13499f() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.1.3
                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25620a() {
                                    NewsMaterialSearchView.this.getActivity().startActivity(new Intent(NewsMaterialSearchView.this.getActivity(), MessageActivity.class));
                                }

                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25619a(int i2, String str) {
                                    JCCoreApplication.showJcToast(str);
                                }
                            });
                        } else {
                            C13472a.m26100a().m26089a(NewsMaterialSearchView.this.getActivity(), groupBean, new AbstractC13499f() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.1.4
                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25620a() {
                                    NewsMaterialSearchView.this.getActivity().startActivity(new Intent(NewsMaterialSearchView.this.getActivity(), MessageActivity.class));
                                }

                                @Override // com.toad.jcchat.p397a.AbstractC13499f
                                /* renamed from: a */
                                public void mo25619a(int i2, String str) {
                                    JCCoreApplication.showJcToast(str);
                                }
                            });
                        }
                    }
                }
            }

            @Override // com.toad.jcchat.main.NewsSearchAdapter.AbstractC13710d
            /* renamed from: b */
            public void mo25775b(int i) {
                if (NewsMaterialSearchView.this.getActivity() != null && !NewsMaterialSearchView.this.getActivity().isFinishing() && !NewsMaterialSearchView.this.getActivity().isDestroyed()) {
                    Object a = NewsMaterialSearchView.this.f47615r.m25779a(i);
                    if (a instanceof JCCoreUserData) {
                        Intent intent = new Intent(NewsMaterialSearchView.this.getActivity(), UserDetailActivity.class);
                        intent.putExtra(TopicDb.COLUMN_NAME_USERID, ((JCCoreUserData) a).getId());
                        NewsMaterialSearchView.this.getActivity().startActivity(intent);
                    }
                }
            }
        });
        this.f47615r = newsSearchAdapter;
        this.f47606i.setAdapter(newsSearchAdapter);
        setOnQueryTextListener(new AbstractC13701a() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.2
            @Override // com.toad.jcchat.main.NewsMaterialSearchView.AbstractC13701a
            /* renamed from: a */
            public boolean mo25784a(String str) {
                NewsMaterialSearchView newsMaterialSearchView = NewsMaterialSearchView.this;
                newsMaterialSearchView.m25812a(newsMaterialSearchView.getRootView());
                return true;
            }

            @Override // com.toad.jcchat.main.NewsMaterialSearchView.AbstractC13701a
            /* renamed from: b */
            public boolean mo25783b(String str) {
                if (JCCoreHttpInterface.isNull(str)) {
                    NewsMaterialSearchView.this.f47615r.m25780a();
                    NewsMaterialSearchView.this.f47606i.setEmptyView(null);
                    NewsMaterialSearchView.this.f47605h.setVisibility(0);
                    NewsMaterialSearchView.this.f47606i.setVisibility(8);
                } else {
                    NewsMaterialSearchView.this.f47605h.setVisibility(8);
                    NewsMaterialSearchView.this.f47606i.setVisibility(0);
                    NewsMaterialSearchView.this.f47615r.m25777a(str);
                    if (NewsMaterialSearchView.this.f47615r.getItemCount() <= 0) {
                        NewsMaterialSearchView.this.f47599b.setVisibility(0);
                        return false;
                    }
                }
                NewsMaterialSearchView.this.f47599b.setVisibility(8);
                return false;
            }
        });
        this.f47607j = (EditText) this.f47604g.findViewById(C1908R.C1911id.searchTextView);
        this.f47608k = (ImageButton) this.f47604g.findViewById(C1908R.C1911id.action_up_btn);
        this.f47609l = (ImageButton) this.f47604g.findViewById(C1908R.C1911id.action_empty_btn);
        this.f47605h = this.f47604g.findViewById(C1908R.C1911id.transparent_view);
        this.f47607j.setOnClickListener(this.f47619v);
        this.f47608k.setOnClickListener(this.f47619v);
        this.f47609l.setOnClickListener(this.f47619v);
        this.f47605h.setOnClickListener(this.f47619v);
        m25790h();
        this.f47606i.setVisibility(8);
        this.f47598a.setVisibility(8);
        this.f47605h.setVisibility(0);
        setAnimationDuration(AnimationUtil.ANIMATION_DURATION_MEDIUM);
    }

    /* renamed from: h */
    private void m25790h() {
        this.f47607j.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                NewsMaterialSearchView.this.m25788i();
                return true;
            }
        });
        this.f47607j.addTextChangedListener(new TextWatcher() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                NewsMaterialSearchView.this.f47612o = charSequence;
                NewsMaterialSearchView.this.m25809a(charSequence);
                NewsMaterialSearchView.this.m25802b(charSequence);
            }
        });
        this.f47607j.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.5
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    NewsMaterialSearchView newsMaterialSearchView = NewsMaterialSearchView.this;
                    newsMaterialSearchView.m25805b(newsMaterialSearchView.f47607j);
                    NewsMaterialSearchView.this.m25806b();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m25788i() {
        Editable text = this.f47607j.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            AbstractC13701a aVar = this.f47613p;
            if (aVar == null || !aVar.mo25784a(text.toString())) {
                m25794f();
                this.f47607j.setText((CharSequence) null);
            }
        }
    }

    /* renamed from: j */
    private void m25787j() {
        AnimationUtil.AnimationListener animationListener = new AnimationUtil.AnimationListener() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.8
            @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
            public boolean onAnimationCancel(View view) {
                return false;
            }

            @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
            public boolean onAnimationEnd(View view) {
                if (NewsMaterialSearchView.this.f47614q == null) {
                    return false;
                }
                NewsMaterialSearchView.this.f47614q.mo25782a();
                return false;
            }

            @Override // p477jc.materialsearchview.utils.AnimationUtil.AnimationListener
            public boolean onAnimationStart(View view) {
                return false;
            }
        };
        if (Build.VERSION.SDK_INT >= 21) {
            this.f47604g.setVisibility(0);
            AnimationUtil.reveal(this.f47610m, animationListener);
            return;
        }
        AnimationUtil.fadeInView(this.f47604g, this.f47602e, animationListener);
    }

    /* renamed from: a */
    public void m25814a() {
        this.f47615r.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m25812a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: a */
    public void m25808a(CharSequence charSequence, boolean z) {
        this.f47607j.setText(charSequence);
        if (charSequence != null) {
            EditText editText = this.f47607j;
            editText.setSelection(editText.length());
            this.f47612o = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            m25788i();
        }
    }

    /* renamed from: a */
    public void m25807a(boolean z) {
        if (!m25798d()) {
            this.f47607j.setText((CharSequence) null);
            this.f47607j.requestFocus();
            if (z) {
                m25787j();
            } else {
                this.f47604g.setVisibility(0);
                AbstractC13702b bVar = this.f47614q;
                if (bVar != null) {
                    bVar.mo25782a();
                }
            }
            this.f47601d = true;
        }
    }

    /* renamed from: b */
    public void m25806b() {
        if (this.f47598a.getVisibility() == 8) {
            this.f47598a.setVisibility(0);
        }
    }

    /* renamed from: b */
    public void m25805b(View view) {
        if (Build.VERSION.SDK_INT <= 10 && view.hasFocus()) {
            view.clearFocus();
        }
        view.requestFocus();
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    /* renamed from: c */
    public void m25801c() {
        if (this.f47598a.getVisibility() == 0) {
            this.f47598a.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f47603f = true;
        m25812a((View) this);
        super.clearFocus();
        this.f47607j.clearFocus();
        this.f47603f = false;
    }

    /* renamed from: d */
    public boolean m25798d() {
        return this.f47601d;
    }

    /* renamed from: e */
    public void m25796e() {
        m25807a(true);
    }

    /* renamed from: f */
    public void m25794f() {
        if (m25798d()) {
            this.f47607j.setText((CharSequence) null);
            m25801c();
            clearFocus();
            this.f47604g.setVisibility(8);
            AbstractC13702b bVar = this.f47614q;
            if (bVar != null) {
                bVar.mo25781b();
            }
            this.f47601d = false;
        }
    }

    public Activity getActivity() {
        return this.f47618u;
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int i) {
        if (i > 0) {
            m25806b();
        } else {
            m25801c();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f47616s = savedState;
        if (savedState.f47634b) {
            m25807a(false);
            m25808a((CharSequence) this.f47616s.f47633a, false);
        }
        super.onRestoreInstanceState(this.f47616s.getSuperState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        this.f47616s = savedState;
        CharSequence charSequence = this.f47612o;
        savedState.f47633a = charSequence != null ? charSequence.toString() : null;
        SavedState savedState2 = this.f47616s;
        savedState2.f47634b = this.f47601d;
        return savedState2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (!this.f47603f && isFocusable()) {
            return this.f47607j.requestFocus(i, rect);
        }
        return false;
    }

    public void setActivity(Activity activity) {
        this.f47618u = activity;
    }

    public void setAnimationDuration(int i) {
        this.f47602e = i;
    }

    public void setBackIcon(Drawable drawable) {
        this.f47608k.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f47610m.setBackground(drawable);
        } else {
            this.f47610m.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f47610m.setBackgroundColor(i);
    }

    public void setCloseIcon(Drawable drawable) {
        this.f47609l.setImageDrawable(drawable);
    }

    public void setCursorDrawable(int i) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this.f47607j, Integer.valueOf(i));
        } catch (Exception e) {
            Log.e("MaterialSearchView", e.toString());
        }
    }

    public void setEllipsize(boolean z) {
    }

    public void setHint(CharSequence charSequence) {
        this.f47607j.setHint(charSequence);
    }

    public void setHintTextColor(int i) {
        this.f47607j.setHintTextColor(i);
    }

    public void setInputType(int i) {
        this.f47607j.setInputType(i);
    }

    public void setMenuItem(MenuItem menuItem) {
        this.f47600c = menuItem;
        menuItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.main.NewsMaterialSearchView.7
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem2) {
                NewsMaterialSearchView.this.m25796e();
                return true;
            }
        });
    }

    public void setOnQueryTextListener(AbstractC13701a aVar) {
        this.f47613p = aVar;
    }

    public void setOnSearchViewListener(AbstractC13702b bVar) {
        this.f47614q = bVar;
    }

    public void setSubmitOnClick(boolean z) {
    }

    public void setSuggestionIcon(Drawable drawable) {
    }

    public void setVoiceSearch(boolean z) {
    }
}
