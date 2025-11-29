package com.limit.cache.p343ui.page.search;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.tablayout.SlidingTabLayout;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MvSearchType;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.search.SearchProductFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.search.SearchActivity */
/* loaded from: classes.dex */
public final class SearchActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private RecyclerView f22082A;

    /* renamed from: B */
    private LinearLayout f22083B;

    /* renamed from: C */
    private LinearLayout f22084C;

    /* renamed from: D */
    private ViewPager f22085D;

    /* renamed from: G */
    private C5298q f22086G;

    /* renamed from: H */
    private SlidingTabLayout f22087H;

    /* renamed from: L */
    private TextView f22091L;

    /* renamed from: N */
    private ListEntity<KeyWords> f22093N;

    /* renamed from: O */
    private ListEntity<VideoTag> f22094O;

    /* renamed from: u */
    private EditText f22095u;

    /* renamed from: v */
    private ImageView f22096v;

    /* renamed from: w */
    private TextView f22097w;

    /* renamed from: x */
    private ImageView f22098x;

    /* renamed from: y */
    private ScrollView f22099y;

    /* renamed from: z */
    private RecyclerView f22100z;

    /* renamed from: I */
    private final List<Fragment> f22088I = new ArrayList();

    /* renamed from: J */
    private final List<String> f22089J = new ArrayList();

    /* renamed from: K */
    private String f22090K = "";

    /* renamed from: M */
    private String f22092M = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$a */
    /* loaded from: classes.dex */
    public static final class C5998a extends AbstractC5445c<Object> {
        C5998a() {
            super(SearchActivity.this, false);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            SearchActivity.this.findViewById(R.id.rl_his_search).setVisibility(8);
            SearchActivity.this.findViewById(R.id.tfl_history).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$b */
    /* loaded from: classes.dex */
    public static final class C5999b implements TextWatcher {
        C5999b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7234l.m30617e(editable, C6448am.f23973aB);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7234l.m30617e(charSequence, C6448am.f23973aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ImageView imageView;
            C7234l.m30617e(charSequence, C6448am.f23973aB);
            int i4 = 0;
            if (charSequence.length() == 0) {
                imageView = SearchActivity.this.f22096v;
                if (imageView == null) {
                    return;
                }
                i4 = 8;
            } else {
                imageView = SearchActivity.this.f22096v;
                if (imageView == null) {
                    return;
                }
            }
            imageView.setVisibility(i4);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$c */
    /* loaded from: classes.dex */
    public static final class C6000c implements ViewPager.AbstractC0811j {
        C6000c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$d */
    /* loaded from: classes.dex */
    public static final class C6001d extends AbstractC5445c<MvSearchType> {
        C6001d() {
            super(SearchActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MvSearchType mvSearchType) {
            SearchActivity.this.m26255S0(mvSearchType);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$e */
    /* loaded from: classes.dex */
    public static final class C6002e extends AbstractC5445c<ListEntity<KeyWords>> {
        C6002e() {
            super(SearchActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<KeyWords> listEntity) {
            SearchActivity.this.f22093N = listEntity;
            SearchActivity.this.m26251O0(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: K0 */
    private final void m26247K0() {
        C5456i.m24297b().mo21061s0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5998a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if ((r0.length() > 0) == true) goto L4;
     */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m26248L0() {
        this.f22092M = getIntent().getStringExtra("strTag");
        this.f22093N = (ListEntity) getIntent().getSerializableExtra("mHistoryList");
        this.f22094O = (ListEntity) getIntent().getSerializableExtra("mHotKeyList");
        String str = this.f22092M;
        boolean z = true;
        if (str != null) {
        }
        z = false;
        if (z) {
            m26260X0(this.f22092M);
            return;
        }
        EditText editText = this.f22095u;
        if (editText != null) {
            editText.requestFocus();
        }
        m26261Y0();
    }

    /* renamed from: M0 */
    private final void m26249M0() {
        TextView textView = this.f22097w;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f22096v;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f22098x;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        EditText editText = this.f22095u;
        if (editText != null) {
            editText.addTextChangedListener(new C5999b());
        }
        EditText editText2 = this.f22095u;
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.ui.page.search.b
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    boolean m26250N0;
                    m26250N0 = SearchActivity.m26250N0(SearchActivity.this, textView2, i, keyEvent);
                    return m26250N0;
                }
            });
        }
        ViewPager viewPager = this.f22085D;
        if (viewPager == null) {
            return;
        }
        viewPager.mo4866c(new C6000c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final boolean m26250N0(SearchActivity searchActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7234l.m30617e(searchActivity, "this$0");
        if (i == 3) {
            EditText editText = searchActivity.f22095u;
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            if (TextUtils.isEmpty(valueOf)) {
                C1465z.m7463e(searchActivity, "搜索关键字不能为空");
                return true;
            } else if (C1464y.m7448a(valueOf)) {
                C1465z.m7463e(ApplicationC5319b.f20658h, searchActivity.getString(R.string.contain_emoji));
                return false;
            } else {
                searchActivity.m26260X0(valueOf);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m26251O0(List<KeyWords> list) {
        final List<KeyWords> subList = (list == null ? 0 : list.size()) > 30 ? list == null ? null : list.subList(0, 30) : list;
        if (list != null && list.size() == 0) {
            ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(8);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(0);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f22100z;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, subList);
        keywordsTagAdapter.bindToRecyclerView(this.f22100z);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m26252P0(subList, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m26252P0(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        C7234l.m30617e(searchActivity, "this$0");
        String str = null;
        if (list != null && (keyWords = (KeyWords) list.get(i)) != null) {
            str = keyWords.getKeywords();
        }
        if (str != null) {
            searchActivity.f22090K = str;
        }
        if (C1464y.m7448a(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m26260X0(str);
        }
    }

    /* renamed from: Q0 */
    private final void m26253Q0(final List<VideoTag> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f22082A;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(this.f22082A);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m26254R0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m26254R0(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VideoTag videoTag;
        C7234l.m30617e(searchActivity, "this$0");
        String str = null;
        if (list != null && (videoTag = (VideoTag) list.get(i)) != null) {
            str = videoTag.getTitle();
        }
        if (C1464y.m7448a(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m26260X0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: S0 */
    public final void m26255S0(MvSearchType mvSearchType) {
        Integer movie_count;
        Integer movie_count2;
        Integer tag_movie_count;
        Integer star_count;
        Integer products_count;
        Integer products_count2;
        Integer star_count2;
        Integer tag_movie_count2;
        if (((mvSearchType == null || (movie_count = mvSearchType.getMovie_count()) == null) ? 0 : movie_count.intValue()) == 0) {
            if (((mvSearchType == null || (products_count2 = mvSearchType.getProducts_count()) == null) ? 0 : products_count2.intValue()) == 0) {
                if (((mvSearchType == null || (star_count2 = mvSearchType.getStar_count()) == null) ? 0 : star_count2.intValue()) == 0) {
                    if (((mvSearchType == null || (tag_movie_count2 = mvSearchType.getTag_movie_count()) == null) ? 0 : tag_movie_count2.intValue()) == 0) {
                        LinearLayout linearLayout = this.f22084C;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.f22083B;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        ScrollView scrollView = this.f22099y;
                        if (scrollView != null) {
                            scrollView.setVisibility(0);
                        }
                        TextView textView = this.f22091L;
                        if (textView != null) {
                            textView.setText("抱歉~ 没有找到" + this.f22090K + "相关内容");
                        }
                        m26261Y0();
                        return;
                    }
                }
            }
        }
        this.f22088I.clear();
        this.f22089J.clear();
        Integer num = null;
        if (((mvSearchType == null || (movie_count2 = mvSearchType.getMovie_count()) == null) ? 0 : movie_count2.intValue()) > 0) {
            List<String> list = this.f22089J;
            Object[] objArr = new Object[1];
            objArr[0] = mvSearchType == null ? null : mvSearchType.getMovie_count();
            String string = getString(R.string.search_movie, objArr);
            C7234l.m30616d(string, "getString(R.string.search_movie, entity?.movie_count)");
            list.add(string);
            this.f22088I.add(SearchMovieFragment.f22105f.mo21699a(this.f22090K, mvSearchType == null ? null : mvSearchType.getMovie_count()));
        }
        if (((mvSearchType == null || (tag_movie_count = mvSearchType.getTag_movie_count()) == null) ? 0 : tag_movie_count.intValue()) > 0) {
            List<String> list2 = this.f22089J;
            Object[] objArr2 = new Object[1];
            objArr2[0] = mvSearchType == null ? null : mvSearchType.getTag_movie_count();
            String string2 = getString(R.string.search_tag, objArr2);
            C7234l.m30616d(string2, "getString(R.string.search_tag, entity?.tag_movie_count)");
            list2.add(string2);
            this.f22088I.add(SearchTagFragment.f22126f.mo21707a(this.f22090K, mvSearchType == null ? null : mvSearchType.getTag_movie_count(), mvSearchType == null ? null : mvSearchType.getTags()));
        }
        if (((mvSearchType == null || (star_count = mvSearchType.getStar_count()) == null) ? 0 : star_count.intValue()) > 0) {
            List<String> list3 = this.f22089J;
            Object[] objArr3 = new Object[1];
            objArr3[0] = mvSearchType == null ? null : mvSearchType.getStar_count();
            String string3 = getString(R.string.search_star, objArr3);
            C7234l.m30616d(string3, "getString(R.string.search_star, entity?.star_count)");
            list3.add(string3);
            this.f22088I.add(SearchStarFragment.f22118f.mo21704a(this.f22090K, mvSearchType == null ? null : mvSearchType.getStar_count()));
        }
        if (((mvSearchType == null || (products_count = mvSearchType.getProducts_count()) == null) ? 0 : products_count.intValue()) > 0) {
            List<String> list4 = this.f22089J;
            Object[] objArr4 = new Object[1];
            objArr4[0] = mvSearchType == null ? null : mvSearchType.getProducts_count();
            String string4 = getString(R.string.search_product, objArr4);
            C7234l.m30616d(string4, "getString(R.string.search_product, entity?.products_count)");
            list4.add(string4);
            List<Fragment> list5 = this.f22088I;
            SearchProductFragment.C6005a c6005a = SearchProductFragment.f22110f;
            String str = this.f22090K;
            if (mvSearchType != null) {
                num = mvSearchType.getProducts_count();
            }
            list5.add(c6005a.mo21701a(str, num));
        }
        C5298q c5298q = this.f22086G;
        if (c5298q != null) {
            c5298q.mo4936l();
        }
        SlidingTabLayout slidingTabLayout = this.f22087H;
        if (slidingTabLayout != null) {
            slidingTabLayout.mo14854l();
        }
        ScrollView scrollView2 = this.f22099y;
        if (scrollView2 != null) {
            scrollView2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.f22083B;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(0);
    }

    /* renamed from: T0 */
    private final void m26256T0() {
        this.f22098x = (ImageView) findViewById(R.id.iv_del_key);
        this.f22095u = (EditText) findViewById(R.id.mian_search_text);
        this.f22096v = (ImageView) findViewById(R.id.back_button);
        this.f22097w = (TextView) findViewById(R.id.cancel_button);
        this.f22099y = (ScrollView) findViewById(R.id.sv_lable);
        this.f22100z = (RecyclerView) findViewById(R.id.tfl_history);
        this.f22082A = (RecyclerView) findViewById(R.id.tfl_hot);
        this.f22091L = (TextView) findViewById(R.id.tv_not_found);
        this.f22083B = (LinearLayout) findViewById(R.id.ly_movies_list);
        this.f22084C = (LinearLayout) findViewById(R.id.not_found_layout);
        this.f22087H = (SlidingTabLayout) findViewById(R.id.searchResultTabs);
        this.f22089J.clear();
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        this.f22086G = new C5298q(mo3155c0, this.f22088I, this.f22089J);
        ViewPager viewPager = (ViewPager) findViewById(R.id.searchViewPager);
        this.f22085D = viewPager;
        if (viewPager != null) {
            viewPager.setAdapter(this.f22086G);
        }
        SlidingTabLayout slidingTabLayout = this.f22087H;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f22085D);
        }
        ViewPager viewPager2 = this.f22085D;
        if (viewPager2 == null) {
            return;
        }
        viewPager2.setOffscreenPageLimit(4);
    }

    /* renamed from: X0 */
    private final void m26260X0(String str) {
        CharSequence m30372r0;
        String obj;
        CharSequence m30372r02;
        if (str == null) {
            obj = null;
        } else {
            m30372r0 = C7096q.m30372r0(str);
            obj = m30372r0.toString();
        }
        if (TextUtils.isEmpty(obj)) {
            C1465z.m7463e(this, "搜索关键字不能为空");
            return;
        }
        EditText editText = this.f22095u;
        if (editText != null) {
            editText.setText(str);
        }
        String str2 = "";
        if (str != null) {
            m30372r02 = C7096q.m30372r0(str);
            String obj2 = m30372r02.toString();
            if (obj2 != null) {
                str2 = obj2;
            }
        }
        this.f22090K = str2;
        C5456i.m24297b().mo20994I(str, SdkVersion.MINI_VERSION).mo24599k(C1459v.m7424f(this)).mo24598d(new C6001d());
    }

    /* renamed from: Y0 */
    private final void m26261Y0() {
        List<VideoTag> list;
        ListEntity<KeyWords> listEntity = this.f22093N;
        List<VideoTag> list2 = null;
        m26251O0(listEntity == null ? null : listEntity.getList());
        ListEntity<VideoTag> listEntity2 = this.f22094O;
        if ((listEntity2 == null ? null : listEntity2.getList()) != null) {
            ListEntity<VideoTag> listEntity3 = this.f22094O;
            boolean z = false;
            if (listEntity3 != null && (list = listEntity3.getList()) != null && list.size() == 0) {
                z = true;
            }
            if (!z) {
                ListEntity<VideoTag> listEntity4 = this.f22094O;
                if (listEntity4 != null) {
                    list2 = listEntity4.getList();
                }
                m26253Q0(list2);
            }
        }
        C5456i.m24297b().mo21063t0().mo24599k(C1459v.m7424f(this)).mo24598d(new C6002e());
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        int id = view.getId();
        if (id != R.id.back_button) {
            if (id == R.id.cancel_button) {
                finish();
                return;
            } else if (id != R.id.iv_del_key) {
                return;
            } else {
                m26247K0();
                return;
            }
        }
        this.f22092M = "";
        EditText editText = this.f22095u;
        if (editText != null) {
            editText.setText("");
        }
        LinearLayout linearLayout = this.f22083B;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ScrollView scrollView = this.f22099y;
        if (scrollView != null) {
            scrollView.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.f22084C;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        m26261Y0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_search);
        mo12187B0(findViewById(R.id.search_bar));
        m26256T0();
        m26249M0();
        m26248L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }
}
