package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ShortVideoRecommendListAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.TagBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.loading.LoadingStatusView;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.video.model.TagType;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.main.ShortVideoListByTagFragment */
/* loaded from: classes4.dex */
public class ShortVideoListByTagFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f32672a = 1;

    /* renamed from: b */
    private static final String f32673b = "tag_type";

    /* renamed from: c */
    private static final String f32674c = "tag_bean";

    /* renamed from: d */
    private Gloading.Holder f32675d;

    /* renamed from: e */
    private SmartRefreshLayout f32676e;

    /* renamed from: f */
    private RecyclerView f32677f;

    /* renamed from: g */
    private ShortVideoRecommendListAdapter f32678g;

    /* renamed from: h */
    private int f32679h;

    /* renamed from: j */
    private ClassicsFooter f32681j;

    /* renamed from: k */
    private boolean f32682k;

    /* renamed from: m */
    private TagBean f32684m;

    /* renamed from: i */
    private final ArrayList<ShortVideoBean> f32680i = new ArrayList<>();

    /* renamed from: l */
    private TagType f32683l = TagType.LATEST;

    /* renamed from: f */
    static /* synthetic */ int m39276f(ShortVideoListByTagFragment shortVideoListByTagFragment) {
        int i = shortVideoListByTagFragment.f32679h;
        shortVideoListByTagFragment.f32679h = i + 1;
        return i;
    }

    /* renamed from: a */
    public static ShortVideoListByTagFragment m39283a(TagType tagType, TagBean tagBean) {
        ShortVideoListByTagFragment shortVideoListByTagFragment = new ShortVideoListByTagFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(f32673b, tagType);
        bundle.putParcelable(f32674c, tagBean);
        shortVideoListByTagFragment.setArguments(bundle);
        return shortVideoListByTagFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        super.initExtras();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32683l = (TagType) arguments.getSerializable(f32673b);
            this.f32684m = (TagBean) arguments.getParcelable(f32674c);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_list_by_tag;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32681j = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f32677f = (RecyclerView) findViewById(C8607R.C8610id.recycler_latest);
        this.f32676e = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f32676e.mo33330r(true);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.recycler_latest);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        view.getId();
        int i = C8607R.C8610id.recycler_latest;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f32675d = Gloading.getDefault().wrap(this.f32676e, LoadingStatusView.StyleMode.BLACK).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$ShortVideoListByTagFragment$nsS0dyIbLDU3FNpfwjMKlgX-BEM
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoListByTagFragment.this.m39280c();
            }
        });
        m39282b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m39280c() {
        this.f32675d.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.f32675d.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m39286a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32680i.clear();
        this.f32682k = false;
        this.f32679h = 1;
        this.f32676e.mo33368b(true);
        m39286a();
    }

    /* renamed from: b */
    private void m39282b() {
        this.f32677f.setLayoutManager(new GridLayoutManager(this.mContext, 2, 1, false));
        this.f32678g = new ShortVideoRecommendListAdapter(getActivity(), this.f32680i);
        this.f32677f.setAdapter(this.f32678g);
        this.f32678g.m41778a(new ShortVideoRecommendListAdapter.AbstractC8719b() { // from class: com.one.cucumber.ui.main.ShortVideoListByTagFragment.1
            @Override // com.one.cucumber.adapter.ShortVideoRecommendListAdapter.AbstractC8719b
            /* renamed from: a */
            public void mo39252a(ShortVideoBean shortVideoBean, int i) {
                ArrayList arrayList = new ArrayList();
                MyVideoBean myVideoBean = new MyVideoBean();
                myVideoBean.setUploadIcon(shortVideoBean.getIcon());
                myVideoBean.setUploadInviteCode("");
                myVideoBean.setUploadName(shortVideoBean.getUploaderName());
                myVideoBean.setState(0);
                AddressBean addressBean = new AddressBean();
                addressBean.set_$480P(shortVideoBean.getVideo());
                myVideoBean.setAddress(addressBean);
                myVideoBean.setMovName(shortVideoBean.getMovName());
                myVideoBean.setCover(shortVideoBean.getCover());
                myVideoBean.setFavorCnt(shortVideoBean.getFavorCnt());
                myVideoBean.setCommentCnt(shortVideoBean.getCommentCnt());
                myVideoBean.setHasFavor(false);
                myVideoBean.setMovDesc(shortVideoBean.getMovDesc());
                myVideoBean.setMovId(shortVideoBean.getId());
                for (int i2 = 0; i2 < ShortVideoListByTagFragment.this.f32680i.size(); i2++) {
                    MyVideoBean myVideoBean2 = new MyVideoBean();
                    AddressBean addressBean2 = new AddressBean();
                    addressBean2.set_$480P(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getVideo());
                    myVideoBean2.setAddress(addressBean2);
                    myVideoBean2.setCover(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getCover());
                    myVideoBean2.setMovDesc(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getMovDesc());
                    myVideoBean2.setMovName(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getMovName());
                    myVideoBean2.setMovId(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getId());
                    myVideoBean2.setFavorCnt(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getFavorCnt());
                    myVideoBean2.setCommentCnt(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getCommentCnt());
                    myVideoBean2.setTag(((ShortVideoBean) ShortVideoListByTagFragment.this.f32680i.get(i2)).getTag());
                    arrayList.add(myVideoBean2);
                }
                ShortVideoSecondLevelActivity.m37395a(ShortVideoListByTagFragment.this.getActivity(), "", arrayList, i, false, ShortVideoListByTagFragment.this.f32679h, myVideoBean, 2, ShortVideoListByTagFragment.this.f32682k);
            }
        });
    }

    /* renamed from: a */
    public void m39286a() {
        C8940b.m41306a(C8915i.f29315dY, ShortVideoBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f32679h)).m41250a(C16398a.f51285S, this.f32684m.getName()).m41250a("orderBy", Integer.valueOf(this.f32683l.getType())).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.main.ShortVideoListByTagFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                if (ShortVideoListByTagFragment.this.f32679h != 1 || baseModel2.dataList.size() > 0) {
                    ShortVideoListByTagFragment.this.f32675d.showLoadSuccess();
                    if (baseModel2.dataList.size() > 0) {
                        ShortVideoListByTagFragment.this.f32680i.addAll(baseModel2.dataList);
                        ShortVideoListByTagFragment.this.f32678g.notifyDataSetChanged();
                        ShortVideoListByTagFragment.m39276f(ShortVideoListByTagFragment.this);
                    }
                    if (baseModel2.dataList.size() < 10) {
                        ShortVideoListByTagFragment.this.f32681j.setVisibility(0);
                        ShortVideoListByTagFragment.this.f32682k = true;
                        ShortVideoListByTagFragment.this.refreshLayout.mo33334n(true);
                        ShortVideoListByTagFragment.this.refreshLayout.mo33358e(50.0f);
                        ShortVideoListByTagFragment.this.refreshLayout.mo33355f();
                        return;
                    }
                    ShortVideoListByTagFragment.this.f32682k = false;
                    return;
                }
                ShortVideoListByTagFragment.this.f32675d.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_short_video_empty);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (ShortVideoListByTagFragment.this.f32679h != 1) {
                    return;
                }
                if (!C4450b.m55742c(ShortVideoListByTagFragment.this.mContext)) {
                    ShortVideoListByTagFragment.this.f32675d.showNetError();
                } else {
                    ShortVideoListByTagFragment.this.f32675d.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                ShortVideoListByTagFragment.this.refreshLayout.mo33366c();
                ShortVideoListByTagFragment.this.refreshLayout.mo33363d();
            }
        });
    }
}
