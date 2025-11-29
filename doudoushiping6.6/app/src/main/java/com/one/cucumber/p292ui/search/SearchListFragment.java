package com.one.cucumber.p292ui.search;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.adapter.SearchUserAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.SearchNewBean;
import com.one.cucumber.entity.UploadUserBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.mine.FeedbackVideoActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchListFragment;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10650ay;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Collection;
import org.xutils.common.Callback;

/* renamed from: com.one.cucumber.ui.search.SearchListFragment */
/* loaded from: classes4.dex */
public class SearchListFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final String f33969a = "keyword";

    /* renamed from: b */
    private static final String f33970b = "type";

    /* renamed from: c */
    private static final String f33971c = "lazy";

    /* renamed from: d */
    private static final String f33972d = "ids";

    /* renamed from: e */
    private static final String f33973e = "label_keyword";

    /* renamed from: f */
    private String f33976f;

    /* renamed from: g */
    private String f33977g;

    /* renamed from: i */
    private ArrayList<Integer> f33979i;

    /* renamed from: j */
    private boolean f33980j;

    /* renamed from: l */
    private CommunityHomeAdapter f33982l;

    /* renamed from: m */
    private RelativeLayout f33983m;

    /* renamed from: n */
    private TextView f33984n;

    /* renamed from: o */
    private TextView f33985o;

    /* renamed from: p */
    private TextView f33986p;

    /* renamed from: q */
    private RadioGroup f33987q;

    /* renamed from: r */
    private RadioButton f33988r;

    /* renamed from: s */
    private RadioButton f33989s;

    /* renamed from: t */
    private RadioButton f33990t;

    /* renamed from: w */
    private Gloading.Holder f33993w;

    /* renamed from: x */
    private SearchUserAdapter f33994x;

    /* renamed from: y */
    private Callback.Cancelable[] f33995y;

    /* renamed from: h */
    private int f33978h = -1;

    /* renamed from: k */
    private boolean f33981k = true;

    /* renamed from: u */
    private int f33991u = 1;

    /* renamed from: v */
    private int f33992v = 0;

    /* renamed from: z */
    private final int f33996z = 1001;

    /* renamed from: A */
    private final int f33974A = 1002;

    /* renamed from: B */
    private final int f33975B = 1003;

    /* renamed from: c */
    static /* synthetic */ int m38137c(SearchListFragment searchListFragment) {
        int i = searchListFragment.pageNo;
        searchListFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: i */
    static /* synthetic */ int m38131i(SearchListFragment searchListFragment) {
        int i = searchListFragment.pageNo;
        searchListFragment.pageNo = i - 1;
        return i;
    }

    /* renamed from: m */
    static /* synthetic */ int m38127m(SearchListFragment searchListFragment) {
        int i = searchListFragment.pageNo;
        searchListFragment.pageNo = i - 1;
        return i;
    }

    /* renamed from: a */
    public static SearchListFragment m38143a(@AbstractC0209ag String str, @AbstractC0209ag ArrayList<LabelSearch.SubclassBean> arrayList, int i, boolean z) {
        SearchListFragment searchListFragment = new SearchListFragment();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                arrayList2.add(Integer.valueOf(arrayList.get(i2).getId()));
                sb.append(arrayList.get(i2).getName());
                if (i2 != arrayList.size() - 1) {
                    sb.append("/");
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString(f33973e, sb.toString());
        bundle.putInt("type", i);
        bundle.putString("keyword", str);
        bundle.putBoolean(f33971c, z);
        bundle.putIntegerArrayList(f33972d, arrayList2);
        searchListFragment.setArguments(bundle);
        return searchListFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f33978h = arguments != null ? arguments.getInt("type") : -1;
        String str = null;
        this.f33976f = arguments != null ? arguments.getString("keyword") : null;
        if (arguments != null) {
            str = arguments.getString(f33973e);
        }
        this.f33977g = str;
        this.f33979i = arguments != null ? arguments.getIntegerArrayList(f33972d) : new ArrayList<>();
        this.f33980j = arguments != null && arguments.getBoolean(f33971c);
        if (this.f33979i == null) {
            this.f33979i = new ArrayList<>();
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.root == null) {
            this.root = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.f33993w = Gloading.getDefault().wrap(this.root);
            initView();
            if (!this.f33980j) {
                this.refreshLayout.mo33349h();
            }
        }
        return this.f33993w.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f33981k && this.f33980j) {
            this.refreshLayout.mo33349h();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        String[] stringArray = getResources().getStringArray(C8607R.array.txt_search_condition);
        String[] stringArray2 = getResources().getStringArray(C8607R.array.txt_number_condition);
        this.f33988r.setText(this.f33978h == 4 ? stringArray2[0] : stringArray[0]);
        this.f33989s.setText(this.f33978h == 4 ? stringArray2[1] : stringArray[1]);
        this.f33990t.setText(this.f33978h == 4 ? stringArray2[2] : stringArray[2]);
        if (this.f33978h == 6) {
            this.f33994x = new SearchUserAdapter();
            this.recyclerView.setAdapter(this.f33994x);
        } else {
            this.f33982l = new CommunityHomeAdapter(getContext());
            this.f33982l.m41963a(false);
            this.recyclerView.setAdapter(this.f33982l);
        }
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f33995y = new Callback.Cancelable[3];
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_search_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33983m = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f33984n = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f33985o = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
        this.f33986p = (TextView) findViewById(C8607R.C8610id.search_label_bottom_right);
        this.f33987q = (RadioGroup) findViewById(C8607R.C8610id.rg_search_condition);
        this.f33988r = (RadioButton) findViewById(C8607R.C8610id.rb_condition1);
        this.f33989s = (RadioButton) findViewById(C8607R.C8610id.rb_condition2);
        this.f33990t = (RadioButton) findViewById(C8607R.C8610id.rb_condition3);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.search_label_bottom_right);
        this.f33987q.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.one.cucumber.ui.search.-$$Lambda$SearchListFragment$x2ahhi6E8vQCWkvAkI3kxxXlRQw
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                SearchListFragment.this.m38147a(radioGroup, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38147a(RadioGroup radioGroup, int i) {
        Callback.Cancelable[] cancelableArr;
        if (i == C8607R.C8610id.rb_condition1) {
            this.f33991u = 1;
            this.f33992v = 0;
        } else if (i == C8607R.C8610id.rb_condition2) {
            this.f33991u = 2;
            this.f33992v = 1;
        } else if (i == C8607R.C8610id.rb_condition3) {
            this.f33991u = 3;
            this.f33992v = 2;
        }
        try {
            for (Callback.Cancelable cancelable : this.f33995y) {
                if (cancelable != null) {
                    cancelable.cancel();
                }
            }
        } catch (Exception unused) {
        }
        CommunityHomeAdapter communityHomeAdapter = this.f33982l;
        if (communityHomeAdapter != null) {
            communityHomeAdapter.m41958c();
            this.f33982l.notifyDataSetChanged();
        }
        SearchUserAdapter searchUserAdapter = this.f33994x;
        if (searchUserAdapter != null) {
            searchUserAdapter.getData().clear();
            this.f33994x.notifyDataSetChanged();
        }
        this.refreshLayout.mo33349h();
    }

    /* renamed from: a */
    private void m38149a() {
        String str;
        boolean z = false;
        this.f33981k = false;
        String str2 = "";
        for (int i = 0; i < this.f33979i.size(); i++) {
            str2 = str2 + this.f33979i.get(i);
            if (i != this.f33979i.size() - 1) {
                str2 = str2 + C16737c.f52602r;
            }
        }
        C8949d a = C8940b.m41302c(C8915i.f29304dN, SearchNewBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41249a("q", this.f33976f, !TextUtils.isEmpty(str)).m41250a("type", Integer.valueOf(this.f33978h)).m41249a(ConstantUtils.TAB_TAG_ID, str2, !TextUtils.isEmpty(str2)).m41249a("qfState", Integer.valueOf(this.f33991u), this.f33978h == 4);
        Integer valueOf = Integer.valueOf(this.f33992v);
        if (this.f33978h != 4) {
            z = true;
        }
        a.m41249a("orderType", valueOf, z).m41253a(new RequestCallback<SearchNewBean>() { // from class: com.one.cucumber.ui.search.SearchListFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void attach(Callback.Cancelable cancelable) {
                super.attach(cancelable);
                SearchListFragment.this.f33995y[SearchListFragment.this.m38138c()] = cancelable;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SearchNewBean> baseModel2, boolean z2) {
                if (baseModel2.dataList.size() > 0) {
                    SearchListFragment.m38137c(SearchListFragment.this);
                    if (SearchListFragment.this.f33978h == 6) {
                        ArrayList<UploadUserBean> userList = baseModel2.dataList.get(0).getUserList();
                        if (SearchListFragment.this.pageNo == 2) {
                            SearchListFragment.this.refreshLayout.mo33328t(false);
                            SearchListFragment.this.f33994x.setNewData(userList);
                            SearchListFragment searchListFragment = SearchListFragment.this;
                            searchListFragment.m38141a(searchListFragment.m38140b());
                            return;
                        }
                        SearchListFragment.this.f33994x.addData((Collection) userList);
                        if (userList.isEmpty()) {
                            SearchListFragment.m38131i(SearchListFragment.this);
                            SearchListFragment.this.refreshLayout.mo33328t(true);
                            return;
                        }
                        return;
                    }
                    ArrayList<CommunityBean> list = baseModel2.dataList.get(0).getList();
                    if (SearchListFragment.this.pageNo == 2) {
                        SearchListFragment.this.f33982l.m41959b(list);
                        if (SearchListFragment.this.f33978h == 0) {
                            ArrayList<UploadUserBean> userList2 = baseModel2.dataList.get(0).getUserList();
                            if (!userList2.isEmpty()) {
                                SearchListFragment.this.m38142a(userList2);
                            }
                        }
                        SearchListFragment searchListFragment2 = SearchListFragment.this;
                        searchListFragment2.m38141a(searchListFragment2.m38140b());
                    } else {
                        SearchListFragment.this.f33982l.m41955c(list);
                        if (list.isEmpty()) {
                            SearchListFragment.m38127m(SearchListFragment.this);
                            SearchListFragment.this.refreshLayout.mo33328t(true);
                        }
                    }
                    SearchListFragment.this.f33982l.notifyDataSetChanged();
                    return;
                }
                BaseModel2<SearchNewBean> baseModel22 = new BaseModel2<>();
                baseModel22.msg = "暂无相关搜索内容";
                onFail(baseModel22, null);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<SearchNewBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (SearchListFragment.this.m38140b()) {
                    SearchListFragment.this.f33993w.showNetError();
                } else {
                    C10650ay.m36467a(baseModel2.msg);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SearchListFragment.this.refreshLayout.mo33363d();
                SearchListFragment.this.refreshLayout.mo33366c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m38140b() {
        if (this.f33978h == 6) {
            return this.f33994x.getItemCount() == 0;
        }
        return this.f33982l.m41962b().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38142a(ArrayList<UploadUserBean> arrayList) {
        View inflate = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.item_search_header, (ViewGroup) null);
        inflate.findViewById(C8607R.C8610id.tv_all).setOnClickListener($$Lambda$SearchListFragment$tCyr8u18ENiPd81Ce8J92Nd6KM.INSTANCE);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.recycleView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        C101002 r2 = new C101002(C8607R.C8611layout.item_user_head);
        recyclerView.setAdapter(r2);
        r2.addData((Collection) arrayList);
        this.f33982l.m41971a(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m38148a(View view) {
        Message obtain = Message.obtain();
        obtain.what = 1002;
        EventBus.getDefault().post(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.search.SearchListFragment$2 */
    /* loaded from: classes4.dex */
    public class C101002 extends BaseQuickAdapter<UploadUserBean, BaseViewHolder> {
        C101002(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final UploadUserBean uploadUserBean) {
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), uploadUserBean.getIcon());
            baseViewHolder.setText(C8607R.C8610id.tv_name, uploadUserBean.getAliasName());
            baseViewHolder.setVisible(C8607R.C8610id.iv_badge, false);
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.search.-$$Lambda$SearchListFragment$2$tFPbtRwIQ1kA8UlK3yu_mIGVpAo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchListFragment.C101002.this.m38121a(uploadUserBean, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38121a(UploadUserBean uploadUserBean, View view) {
            UserSpaceActivity.m38662a(SearchListFragment.this.getContext(), uploadUserBean.getMyInviteCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.pageNo = 1;
        this.f33993w.showLoadSuccess();
        m38149a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m38149a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38141a(boolean z) {
        if (z) {
            this.refreshLayout.setVisibility(8);
            this.f33983m.setVisibility(0);
            this.f33984n.setText(getResources().getString(C8607R.string.search_empty, TextUtils.isEmpty(this.f33976f) ? this.f33977g : this.f33976f));
            this.f33985o.setText(getString(C8607R.string.search_no_content));
            this.f33986p.setText(getString(C8607R.string.tell_us));
            return;
        }
        this.refreshLayout.setVisibility(0);
        this.f33983m.setVisibility(8);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.search_label_bottom_right) {
            FeedbackVideoActivity.m38913a(this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m38138c() {
        int i;
        int i2 = this.f33991u;
        if (i2 == 1 || (i = this.f33992v) == 0) {
            return 0;
        }
        if (i2 == 2 || i == 1) {
            return 1;
        }
        return (i2 == 3 || i == 2) ? 2 : 0;
    }
}
