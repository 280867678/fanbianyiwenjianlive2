package com.limit.cache.p348ui.page.search;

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
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.tablayout.SlidingTabLayout;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MvSearchType;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.search.SearchProductFragment;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.search.SearchActivity */
/* loaded from: classes.dex */
public final class SearchActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private RecyclerView f24887A;

    /* renamed from: B */
    private LinearLayout f24888B;

    /* renamed from: C */
    private LinearLayout f24889C;

    /* renamed from: D */
    private ViewPager f24890D;

    /* renamed from: G */
    private C5415u f24891G;

    /* renamed from: H */
    private SlidingTabLayout f24892H;

    /* renamed from: L */
    private TextView f24896L;

    /* renamed from: N */
    private ListEntity<KeyWords> f24898N;

    /* renamed from: O */
    private ListEntity<VideoTag> f24899O;

    /* renamed from: u */
    private EditText f24900u;

    /* renamed from: v */
    private ImageView f24901v;

    /* renamed from: w */
    private TextView f24902w;

    /* renamed from: x */
    private ImageView f24903x;

    /* renamed from: y */
    private ScrollView f24904y;

    /* renamed from: z */
    private RecyclerView f24905z;

    /* renamed from: I */
    private final List<Fragment> f24893I = new ArrayList();

    /* renamed from: J */
    private final List<String> f24894J = new ArrayList();

    /* renamed from: K */
    private String f24895K = "";

    /* renamed from: M */
    private String f24897M = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$a */
    /* loaded from: classes.dex */
    public static final class C6320a extends AbstractC5583c<Object> {
        C6320a() {
            super(SearchActivity.this, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            SearchActivity.this.findViewById(R.id.rl_his_search).setVisibility(8);
            SearchActivity.this.findViewById(R.id.tfl_history).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$b */
    /* loaded from: classes.dex */
    public static final class C6321b implements TextWatcher {
        C6321b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ImageView imageView;
            C7603l.m1980e(charSequence, C6817am.f26892aB);
            int i4 = 0;
            if (charSequence.length() == 0) {
                imageView = SearchActivity.this.f24901v;
                if (imageView == null) {
                    return;
                }
                i4 = 8;
            } else {
                imageView = SearchActivity.this.f24901v;
                if (imageView == null) {
                    return;
                }
            }
            imageView.setVisibility(i4);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$c */
    /* loaded from: classes.dex */
    public static final class C6322c implements ViewPager.AbstractC0835j {
        C6322c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$d */
    /* loaded from: classes.dex */
    public static final class C6323d extends AbstractC5583c<MvSearchType> {
        C6323d() {
            super(SearchActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MvSearchType mvSearchType) {
            SearchActivity.this.m5860c1(mvSearchType);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$e */
    /* loaded from: classes.dex */
    public static final class C6324e extends AbstractC5583c<ListEntity<KeyWords>> {
        C6324e() {
            super(SearchActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<KeyWords> listEntity) {
            SearchActivity.this.f24898N = listEntity;
            SearchActivity.this.m5864Y0(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: U0 */
    private final void m5868U0() {
        C5594i.m7839b().m7949M0().m2583k(C1493w.m21634f(this)).mo2505d(new C6320a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if ((r0.length() > 0) == true) goto L4;
     */
    /* renamed from: V0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m5867V0() {
        this.f24897M = getIntent().getStringExtra("strTag");
        this.f24898N = (ListEntity) getIntent().getSerializableExtra("mHistoryList");
        this.f24899O = (ListEntity) getIntent().getSerializableExtra("mHotKeyList");
        String str = this.f24897M;
        boolean z = true;
        if (str != null) {
        }
        z = false;
        if (z) {
            m5855h1(this.f24897M);
            return;
        }
        EditText editText = this.f24900u;
        if (editText != null) {
            editText.requestFocus();
        }
        m5854i1();
    }

    /* renamed from: W0 */
    private final void m5866W0() {
        TextView textView = this.f24902w;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f24901v;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f24903x;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        EditText editText = this.f24900u;
        if (editText != null) {
            editText.addTextChangedListener(new C6321b());
        }
        EditText editText2 = this.f24900u;
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.ui.page.search.b
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    boolean m5865X0;
                    m5865X0 = SearchActivity.m5865X0(SearchActivity.this, textView2, i, keyEvent);
                    return m5865X0;
                }
            });
        }
        ViewPager viewPager = this.f24890D;
        if (viewPager == null) {
            return;
        }
        viewPager.addOnPageChangeListener(new C6322c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final boolean m5865X0(SearchActivity searchActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7603l.m1980e(searchActivity, "this$0");
        if (i == 3) {
            EditText editText = searchActivity.f24900u;
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            if (TextUtils.isEmpty(valueOf)) {
                C1467b0.m21713e(searchActivity, "搜索关键字不能为空");
                return true;
            } else if (C1465a0.m21730a(valueOf)) {
                C1467b0.m21713e(ApplicationC5437b.f23061h, searchActivity.getString(R.string.contain_emoji));
                return false;
            } else {
                searchActivity.m5855h1(valueOf);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m5864Y0(List<KeyWords> list) {
        final List<KeyWords> subList = (list == null ? 0 : list.size()) > 30 ? list == null ? null : list.subList(0, 30) : list;
        if (list != null && list.size() == 0) {
            ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(8);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(0);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f24905z;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, subList);
        keywordsTagAdapter.bindToRecyclerView(this.f24905z);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m5863Z0(subList, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m5863Z0(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        C7603l.m1980e(searchActivity, "this$0");
        String str = null;
        if (list != null && (keyWords = (KeyWords) list.get(i)) != null) {
            str = keyWords.getKeywords();
        }
        if (str != null) {
            searchActivity.f24895K = str;
        }
        if (C1465a0.m21730a(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m5855h1(str);
        }
    }

    /* renamed from: a1 */
    private final void m5862a1(final List<VideoTag> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f24887A;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(this.f24887A);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m5861b1(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m5861b1(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VideoTag videoTag;
        C7603l.m1980e(searchActivity, "this$0");
        String str = null;
        if (list != null && (videoTag = (VideoTag) list.get(i)) != null) {
            str = videoTag.getTitle();
        }
        if (C1465a0.m21730a(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m5855h1(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: c1 */
    public final void m5860c1(MvSearchType mvSearchType) {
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
                        LinearLayout linearLayout = this.f24889C;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.f24888B;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        ScrollView scrollView = this.f24904y;
                        if (scrollView != null) {
                            scrollView.setVisibility(0);
                        }
                        TextView textView = this.f24896L;
                        if (textView != null) {
                            textView.setText("抱歉~ 没有找到" + this.f24895K + "相关内容");
                        }
                        m5854i1();
                        return;
                    }
                }
            }
        }
        this.f24893I.clear();
        this.f24894J.clear();
        Integer num = null;
        if (((mvSearchType == null || (movie_count2 = mvSearchType.getMovie_count()) == null) ? 0 : movie_count2.intValue()) > 0) {
            List<String> list = this.f24894J;
            Object[] objArr = new Object[1];
            objArr[0] = mvSearchType == null ? null : mvSearchType.getMovie_count();
            String string = getString(R.string.search_movie, objArr);
            C7603l.m1981d(string, "getString(R.string.search_movie, entity?.movie_count)");
            list.add(string);
            this.f24893I.add(SearchMovieFragment.f24910f.m5845a(this.f24895K, mvSearchType == null ? null : mvSearchType.getMovie_count()));
        }
        if (((mvSearchType == null || (tag_movie_count = mvSearchType.getTag_movie_count()) == null) ? 0 : tag_movie_count.intValue()) > 0) {
            List<String> list2 = this.f24894J;
            Object[] objArr2 = new Object[1];
            objArr2[0] = mvSearchType == null ? null : mvSearchType.getTag_movie_count();
            String string2 = getString(R.string.search_tag, objArr2);
            C7603l.m1981d(string2, "getString(R.string.search_tag, entity?.tag_movie_count)");
            list2.add(string2);
            this.f24893I.add(SearchTagFragment.f24931f.m5811a(this.f24895K, mvSearchType == null ? null : mvSearchType.getTag_movie_count(), mvSearchType == null ? null : mvSearchType.getTags()));
        }
        if (((mvSearchType == null || (star_count = mvSearchType.getStar_count()) == null) ? 0 : star_count.intValue()) > 0) {
            List<String> list3 = this.f24894J;
            Object[] objArr3 = new Object[1];
            objArr3[0] = mvSearchType == null ? null : mvSearchType.getStar_count();
            String string3 = getString(R.string.search_star, objArr3);
            C7603l.m1981d(string3, "getString(R.string.search_star, entity?.star_count)");
            list3.add(string3);
            this.f24893I.add(SearchStarFragment.f24923f.m5824a(this.f24895K, mvSearchType == null ? null : mvSearchType.getStar_count()));
        }
        if (((mvSearchType == null || (products_count = mvSearchType.getProducts_count()) == null) ? 0 : products_count.intValue()) > 0) {
            List<String> list4 = this.f24894J;
            Object[] objArr4 = new Object[1];
            objArr4[0] = mvSearchType == null ? null : mvSearchType.getProducts_count();
            String string4 = getString(R.string.search_product, objArr4);
            C7603l.m1981d(string4, "getString(R.string.search_product, entity?.products_count)");
            list4.add(string4);
            List<Fragment> list5 = this.f24893I;
            SearchProductFragment.C6327a c6327a = SearchProductFragment.f24915f;
            String str = this.f24895K;
            if (mvSearchType != null) {
                num = mvSearchType.getProducts_count();
            }
            list5.add(c6327a.m5835a(str, num));
        }
        C5415u c5415u = this.f24891G;
        if (c5415u != null) {
            c5415u.m23881l();
        }
        SlidingTabLayout slidingTabLayout = this.f24892H;
        if (slidingTabLayout != null) {
            slidingTabLayout.m13321l();
        }
        ScrollView scrollView2 = this.f24904y;
        if (scrollView2 != null) {
            scrollView2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.f24888B;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(0);
    }

    /* renamed from: d1 */
    private final void m5859d1() {
        this.f24903x = (ImageView) findViewById(R.id.iv_del_key);
        this.f24900u = (EditText) findViewById(R.id.mian_search_text);
        this.f24901v = (ImageView) findViewById(R.id.back_button);
        this.f24902w = (TextView) findViewById(R.id.cancel_button);
        this.f24904y = (ScrollView) findViewById(R.id.sv_lable);
        this.f24905z = (RecyclerView) findViewById(R.id.tfl_history);
        this.f24887A = (RecyclerView) findViewById(R.id.tfl_hot);
        this.f24896L = (TextView) findViewById(R.id.tv_not_found);
        this.f24888B = (LinearLayout) findViewById(R.id.ly_movies_list);
        this.f24889C = (LinearLayout) findViewById(R.id.not_found_layout);
        this.f24892H = (SlidingTabLayout) findViewById(R.id.searchResultTabs);
        this.f24894J.clear();
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        this.f24891G = new C5415u(m25370m0, this.f24893I, this.f24894J);
        ViewPager viewPager = (ViewPager) findViewById(R.id.searchViewPager);
        this.f24890D = viewPager;
        if (viewPager != null) {
            viewPager.setAdapter(this.f24891G);
        }
        SlidingTabLayout slidingTabLayout = this.f24892H;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f24890D);
        }
        ViewPager viewPager2 = this.f24890D;
        if (viewPager2 == null) {
            return;
        }
        viewPager2.setOffscreenPageLimit(4);
    }

    /* renamed from: h1 */
    private final void m5855h1(String str) {
        CharSequence m2212u0;
        String obj;
        CharSequence m2212u02;
        if (str == null) {
            obj = null;
        } else {
            m2212u0 = C7465q.m2212u0(str);
            obj = m2212u0.toString();
        }
        if (TextUtils.isEmpty(obj)) {
            C1467b0.m21713e(this, "搜索关键字不能为空");
            return;
        }
        EditText editText = this.f24900u;
        if (editText != null) {
            editText.setText(str);
        }
        String str2 = "";
        if (str != null) {
            m2212u02 = C7465q.m2212u0(str);
            String obj2 = m2212u02.toString();
            if (obj2 != null) {
                str2 = obj2;
            }
        }
        this.f24895K = str2;
        C5594i.m7839b().m7942Q(str, SdkVersion.MINI_VERSION).m2583k(C1493w.m21634f(this)).mo2505d(new C6323d());
    }

    /* renamed from: i1 */
    private final void m5854i1() {
        List<VideoTag> list;
        ListEntity<KeyWords> listEntity = this.f24898N;
        List<VideoTag> list2 = null;
        m5864Y0(listEntity == null ? null : listEntity.getList());
        ListEntity<VideoTag> listEntity2 = this.f24899O;
        if ((listEntity2 == null ? null : listEntity2.getList()) != null) {
            ListEntity<VideoTag> listEntity3 = this.f24899O;
            boolean z = false;
            if (listEntity3 != null && (list = listEntity3.getList()) != null && list.size() == 0) {
                z = true;
            }
            if (!z) {
                ListEntity<VideoTag> listEntity4 = this.f24899O;
                if (listEntity4 != null) {
                    list2 = listEntity4.getList();
                }
                m5862a1(list2);
            }
        }
        C5594i.m7839b().m7947N0().m2583k(C1493w.m21634f(this)).mo2505d(new C6324e());
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        int id = view.getId();
        if (id != R.id.back_button) {
            if (id == R.id.cancel_button) {
                finish();
                return;
            } else if (id != R.id.iv_del_key) {
                return;
            } else {
                m5868U0();
                return;
            }
        }
        this.f24897M = "";
        EditText editText = this.f24900u;
        if (editText != null) {
            editText.setText("");
        }
        LinearLayout linearLayout = this.f24888B;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ScrollView scrollView = this.f24904y;
        if (scrollView != null) {
            scrollView.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.f24889C;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        m5854i1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_search);
        m15552L0(findViewById(R.id.search_bar));
        m5859d1();
        m5866W0();
        m5867V0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }
}
