package com.limit.cache.p342ui.page.search;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5323q;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MvSearchType;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.search.SearchProductFragment;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.search.SearchActivity */
/* loaded from: classes.dex */
public final class SearchActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private RecyclerView f24234A;

    /* renamed from: B */
    private LinearLayout f24235B;

    /* renamed from: C */
    private LinearLayout f24236C;

    /* renamed from: D */
    private ViewPager f24237D;

    /* renamed from: G */
    private C5323q f24238G;

    /* renamed from: H */
    private SlidingTabLayout f24239H;

    /* renamed from: L */
    private TextView f24243L;

    /* renamed from: N */
    private ListEntity<KeyWords> f24245N;

    /* renamed from: O */
    private ListEntity<VideoTag> f24246O;

    /* renamed from: u */
    private EditText f24247u;

    /* renamed from: v */
    private ImageView f24248v;

    /* renamed from: w */
    private TextView f24249w;

    /* renamed from: x */
    private ImageView f24250x;

    /* renamed from: y */
    private ScrollView f24251y;

    /* renamed from: z */
    private RecyclerView f24252z;

    /* renamed from: I */
    private final List<Fragment> f24240I = new ArrayList();

    /* renamed from: J */
    private final List<String> f24241J = new ArrayList();

    /* renamed from: K */
    private String f24242K = "";

    /* renamed from: M */
    private String f24244M = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$a */
    /* loaded from: classes.dex */
    public static final class C6025a extends AbstractC5471c<Object> {
        C6025a() {
            super(SearchActivity.this, false);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            SearchActivity.this.findViewById(R.id.rl_his_search).setVisibility(8);
            SearchActivity.this.findViewById(R.id.tfl_history).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$b */
    /* loaded from: classes.dex */
    public static final class C6026b implements TextWatcher {
        C6026b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7261l.m1863e(editable, C6475am.f26134aB);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ImageView imageView;
            C7261l.m1863e(charSequence, C6475am.f26134aB);
            int i4 = 0;
            if (charSequence.length() == 0) {
                imageView = SearchActivity.this.f24248v;
                if (imageView == null) {
                    return;
                }
                i4 = 8;
            } else {
                imageView = SearchActivity.this.f24248v;
                if (imageView == null) {
                    return;
                }
            }
            imageView.setVisibility(i4);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$c */
    /* loaded from: classes.dex */
    public static final class C6027c implements ViewPager.AbstractC0828j {
        C6027c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$d */
    /* loaded from: classes.dex */
    public static final class C6028d extends AbstractC5471c<MvSearchType> {
        C6028d() {
            super(SearchActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MvSearchType mvSearchType) {
            SearchActivity.this.m5600S0(mvSearchType);
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchActivity$e */
    /* loaded from: classes.dex */
    public static final class C6029e extends AbstractC5471c<ListEntity<KeyWords>> {
        C6029e() {
            super(SearchActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<KeyWords> listEntity) {
            SearchActivity.this.f24245N = listEntity;
            SearchActivity.this.m5604O0(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: K0 */
    private final void m5608K0() {
        C5482i.m7101b().m7130s0().m2454k(C1477v.m20621f(this)).mo2376d(new C6025a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if ((r0.length() > 0) == true) goto L4;
     */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m5607L0() {
        this.f24244M = getIntent().getStringExtra("strTag");
        this.f24245N = (ListEntity) getIntent().getSerializableExtra("mHistoryList");
        this.f24246O = (ListEntity) getIntent().getSerializableExtra("mHotKeyList");
        String str = this.f24244M;
        boolean z = true;
        if (str != null) {
        }
        z = false;
        if (z) {
            m5595X0(this.f24244M);
            return;
        }
        EditText editText = this.f24247u;
        if (editText != null) {
            editText.requestFocus();
        }
        m5594Y0();
    }

    /* renamed from: M0 */
    private final void m5606M0() {
        TextView textView = this.f24249w;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f24248v;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f24250x;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        EditText editText = this.f24247u;
        if (editText != null) {
            editText.addTextChangedListener(new C6026b());
        }
        EditText editText2 = this.f24247u;
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.ui.page.search.b
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    boolean m5605N0;
                    m5605N0 = SearchActivity.m5605N0(SearchActivity.this, textView2, i, keyEvent);
                    return m5605N0;
                }
            });
        }
        ViewPager viewPager = this.f24237D;
        if (viewPager == null) {
            return;
        }
        viewPager.m22871c(new C6027c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final boolean m5605N0(SearchActivity searchActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7261l.m1863e(searchActivity, "this$0");
        if (i == 3) {
            EditText editText = searchActivity.f24247u;
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            if (TextUtils.isEmpty(valueOf)) {
                C1483z.m20581e(searchActivity, "搜索关键字不能为空");
                return true;
            } else if (C1482y.m20597a(valueOf)) {
                C1483z.m20581e(ApplicationC5344b.f22811h, searchActivity.getString(R.string.contain_emoji));
                return false;
            } else {
                searchActivity.m5595X0(valueOf);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m5604O0(List<KeyWords> list) {
        final List<KeyWords> subList = (list == null ? 0 : list.size()) > 30 ? list == null ? null : list.subList(0, 30) : list;
        if (list != null && list.size() == 0) {
            ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(8);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rl_his_search)).setVisibility(0);
        ((RecyclerView) findViewById(R$id.tfl_history)).setVisibility(0);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f24252z;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, subList);
        keywordsTagAdapter.bindToRecyclerView(this.f24252z);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m5603P0(subList, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m5603P0(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        C7261l.m1863e(searchActivity, "this$0");
        String str = null;
        if (list != null && (keyWords = (KeyWords) list.get(i)) != null) {
            str = keyWords.getKeywords();
        }
        if (str != null) {
            searchActivity.f24242K = str;
        }
        if (C1482y.m20597a(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m5595X0(str);
        }
    }

    /* renamed from: Q0 */
    private final void m5602Q0(final List<VideoTag> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        RecyclerView recyclerView = this.f24234A;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(this.f24234A);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.m5601R0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5601R0(List list, SearchActivity searchActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VideoTag videoTag;
        C7261l.m1863e(searchActivity, "this$0");
        String str = null;
        if (list != null && (videoTag = (VideoTag) list.get(i)) != null) {
            str = videoTag.getTitle();
        }
        if (C1482y.m20597a(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, searchActivity.getString(R.string.contain_emoji));
        } else if (str == null) {
        } else {
            searchActivity.m5595X0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: S0 */
    public final void m5600S0(MvSearchType mvSearchType) {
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
                        LinearLayout linearLayout = this.f24236C;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.f24235B;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        ScrollView scrollView = this.f24251y;
                        if (scrollView != null) {
                            scrollView.setVisibility(0);
                        }
                        TextView textView = this.f24243L;
                        if (textView != null) {
                            textView.setText("抱歉~ 没有找到" + this.f24242K + "相关内容");
                        }
                        m5594Y0();
                        return;
                    }
                }
            }
        }
        this.f24240I.clear();
        this.f24241J.clear();
        Integer num = null;
        if (((mvSearchType == null || (movie_count2 = mvSearchType.getMovie_count()) == null) ? 0 : movie_count2.intValue()) > 0) {
            List<String> list = this.f24241J;
            Object[] objArr = new Object[1];
            objArr[0] = mvSearchType == null ? null : mvSearchType.getMovie_count();
            String string = getString(R.string.search_movie, objArr);
            C7261l.m1864d(string, "getString(R.string.search_movie, entity?.movie_count)");
            list.add(string);
            this.f24240I.add(SearchMovieFragment.f24257f.m5585a(this.f24242K, mvSearchType == null ? null : mvSearchType.getMovie_count()));
        }
        if (((mvSearchType == null || (tag_movie_count = mvSearchType.getTag_movie_count()) == null) ? 0 : tag_movie_count.intValue()) > 0) {
            List<String> list2 = this.f24241J;
            Object[] objArr2 = new Object[1];
            objArr2[0] = mvSearchType == null ? null : mvSearchType.getTag_movie_count();
            String string2 = getString(R.string.search_tag, objArr2);
            C7261l.m1864d(string2, "getString(R.string.search_tag, entity?.tag_movie_count)");
            list2.add(string2);
            this.f24240I.add(SearchTagFragment.f24278f.m5553a(this.f24242K, mvSearchType == null ? null : mvSearchType.getTag_movie_count(), mvSearchType == null ? null : mvSearchType.getTags()));
        }
        if (((mvSearchType == null || (star_count = mvSearchType.getStar_count()) == null) ? 0 : star_count.intValue()) > 0) {
            List<String> list3 = this.f24241J;
            Object[] objArr3 = new Object[1];
            objArr3[0] = mvSearchType == null ? null : mvSearchType.getStar_count();
            String string3 = getString(R.string.search_star, objArr3);
            C7261l.m1864d(string3, "getString(R.string.search_star, entity?.star_count)");
            list3.add(string3);
            this.f24240I.add(SearchStarFragment.f24270f.m5564a(this.f24242K, mvSearchType == null ? null : mvSearchType.getStar_count()));
        }
        if (((mvSearchType == null || (products_count = mvSearchType.getProducts_count()) == null) ? 0 : products_count.intValue()) > 0) {
            List<String> list4 = this.f24241J;
            Object[] objArr4 = new Object[1];
            objArr4[0] = mvSearchType == null ? null : mvSearchType.getProducts_count();
            String string4 = getString(R.string.search_product, objArr4);
            C7261l.m1864d(string4, "getString(R.string.search_product, entity?.products_count)");
            list4.add(string4);
            List<Fragment> list5 = this.f24240I;
            SearchProductFragment.C6032a c6032a = SearchProductFragment.f24262f;
            String str = this.f24242K;
            if (mvSearchType != null) {
                num = mvSearchType.getProducts_count();
            }
            list5.add(c6032a.m5575a(str, num));
        }
        C5323q c5323q = this.f24238G;
        if (c5323q != null) {
            c5323q.m22836l();
        }
        SlidingTabLayout slidingTabLayout = this.f24239H;
        if (slidingTabLayout != null) {
            slidingTabLayout.m12410l();
        }
        ScrollView scrollView2 = this.f24251y;
        if (scrollView2 != null) {
            scrollView2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.f24235B;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(0);
    }

    /* renamed from: T0 */
    private final void m5599T0() {
        this.f24250x = (ImageView) findViewById(R.id.iv_del_key);
        this.f24247u = (EditText) findViewById(R.id.mian_search_text);
        this.f24248v = (ImageView) findViewById(R.id.back_button);
        this.f24249w = (TextView) findViewById(R.id.cancel_button);
        this.f24251y = (ScrollView) findViewById(R.id.sv_lable);
        this.f24252z = (RecyclerView) findViewById(R.id.tfl_history);
        this.f24234A = (RecyclerView) findViewById(R.id.tfl_hot);
        this.f24243L = (TextView) findViewById(R.id.tv_not_found);
        this.f24235B = (LinearLayout) findViewById(R.id.ly_movies_list);
        this.f24236C = (LinearLayout) findViewById(R.id.not_found_layout);
        this.f24239H = (SlidingTabLayout) findViewById(R.id.searchResultTabs);
        this.f24241J.clear();
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        this.f24238G = new C5323q(m24335c0, this.f24240I, this.f24241J);
        ViewPager viewPager = (ViewPager) findViewById(R.id.searchViewPager);
        this.f24237D = viewPager;
        if (viewPager != null) {
            viewPager.setAdapter(this.f24238G);
        }
        SlidingTabLayout slidingTabLayout = this.f24239H;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f24237D);
        }
        ViewPager viewPager2 = this.f24237D;
        if (viewPager2 == null) {
            return;
        }
        viewPager2.setOffscreenPageLimit(4);
    }

    /* renamed from: X0 */
    private final void m5595X0(String str) {
        CharSequence m2088r0;
        String obj;
        CharSequence m2088r02;
        if (str == null) {
            obj = null;
        } else {
            m2088r0 = C7123q.m2088r0(str);
            obj = m2088r0.toString();
        }
        if (TextUtils.isEmpty(obj)) {
            C1483z.m20581e(this, "搜索关键字不能为空");
            return;
        }
        EditText editText = this.f24247u;
        if (editText != null) {
            editText.setText(str);
        }
        String str2 = "";
        if (str != null) {
            m2088r02 = C7123q.m2088r0(str);
            String obj2 = m2088r02.toString();
            if (obj2 != null) {
                str2 = obj2;
            }
        }
        this.f24242K = str2;
        C5482i.m7101b().m7197I(str, SdkVersion.MINI_VERSION).m2454k(C1477v.m20621f(this)).mo2376d(new C6028d());
    }

    /* renamed from: Y0 */
    private final void m5594Y0() {
        List<VideoTag> list;
        ListEntity<KeyWords> listEntity = this.f24245N;
        List<VideoTag> list2 = null;
        m5604O0(listEntity == null ? null : listEntity.getList());
        ListEntity<VideoTag> listEntity2 = this.f24246O;
        if ((listEntity2 == null ? null : listEntity2.getList()) != null) {
            ListEntity<VideoTag> listEntity3 = this.f24246O;
            boolean z = false;
            if (listEntity3 != null && (list = listEntity3.getList()) != null && list.size() == 0) {
                z = true;
            }
            if (!z) {
                ListEntity<VideoTag> listEntity4 = this.f24246O;
                if (listEntity4 != null) {
                    list2 = listEntity4.getList();
                }
                m5602Q0(list2);
            }
        }
        C5482i.m7101b().m7128t0().m2454k(C1477v.m20621f(this)).mo2376d(new C6029e());
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        int id = view.getId();
        if (id != R.id.back_button) {
            if (id == R.id.cancel_button) {
                finish();
                return;
            } else if (id != R.id.iv_del_key) {
                return;
            } else {
                m5608K0();
                return;
            }
        }
        this.f24244M = "";
        EditText editText = this.f24247u;
        if (editText != null) {
            editText.setText("");
        }
        LinearLayout linearLayout = this.f24235B;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ScrollView scrollView = this.f24251y;
        if (scrollView != null) {
            scrollView.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.f24236C;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        m5594Y0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_search);
        m14616B0(findViewById(R.id.search_bar));
        m5599T0();
        m5606M0();
        m5607L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }
}
