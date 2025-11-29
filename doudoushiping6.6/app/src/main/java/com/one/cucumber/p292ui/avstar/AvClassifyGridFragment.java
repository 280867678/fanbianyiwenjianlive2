package com.one.cucumber.p292ui.avstar;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AvStarBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.avstar.AvClassifyGridFragment */
/* loaded from: classes4.dex */
public class AvClassifyGridFragment extends BaseRecyclerViewFragment {

    /* renamed from: i */
    private static final int f31212i = 1;

    /* renamed from: a */
    public int f31213a;

    /* renamed from: b */
    protected ClassicsFooter f31214b;

    /* renamed from: c */
    private String f31215c;

    /* renamed from: d */
    private int f31216d = 1;

    /* renamed from: e */
    private int f31217e = 15;

    /* renamed from: f */
    private int f31218f = 0;

    /* renamed from: g */
    private boolean f31219g = false;

    /* renamed from: h */
    private SmartRefreshLayout f31220h;

    /* renamed from: j */
    private BaseQuickAdapter<AvStarBean, BaseViewHolder> f31221j;

    /* renamed from: k */
    private List<AvStarBean> f31222k;

    /* renamed from: l */
    private Gloading.Holder f31223l;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31222k = new ArrayList();
        configGridLayoutManager(this.recyclerView, 3);
        this.f31221j = new BaseQuickAdapter<AvStarBean, BaseViewHolder>(C8607R.C8611layout.item_grid_view_av, this.f31222k) { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, AvStarBean avStarBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_name, avStarBean.getNameCn());
                C8930b.m41341a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), avStarBean.getPhotoUrl(), C8607R.C8609drawable.customize_head_small_bg);
            }

            /* renamed from: a */
            private void m40187a(BaseViewHolder baseViewHolder) {
                int adapterPosition = baseViewHolder.getAdapterPosition() % 6;
                if (adapterPosition == 0) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg1);
                } else if (adapterPosition == 1) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg2);
                } else if (adapterPosition == 2) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg3);
                } else if (adapterPosition == 3) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg4);
                } else if (adapterPosition == 4) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg5);
                } else if (adapterPosition == 5) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.ll_background, C8607R.C8609drawable.shape_av_star_bg6);
                }
            }
        };
        this.f31221j.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AvStarBean avStarBean = (AvStarBean) AvClassifyGridFragment.this.f31222k.get(i);
                UserSpaceActivity.m38662a(AvClassifyGridFragment.this.mContext, avStarBean.getMyInviteCode());
                C8932e.m41311a("发现", C9025c.C9058c.C9061c.f29903a, avStarBean.getNameCn());
            }
        });
        this.recyclerView.setAdapter(this.f31221j);
        this.f31220h.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.3
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AvClassifyGridFragment.this.loadMore();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(final AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jVar.mo33368b(true);
                        AvClassifyGridFragment.this.refresh();
                    }
                }, 500L);
            }
        });
        this.f31223l = Gloading.getDefault().wrap(this.f31220h).withRetry(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.4
            @Override // java.lang.Runnable
            public void run() {
                AvClassifyGridFragment.this.refresh();
            }
        });
        this.f31223l.showLoading();
        refresh();
        return onCreateView;
    }

    /* renamed from: a */
    public void m40190a(String str, int i) {
        this.f31215c = str;
        this.f31213a = i;
    }

    /* renamed from: a */
    public void m40193a() {
        this.f31220h.mo33349h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31216d = 1;
        this.f31219g = false;
        m40192a(this.f31216d, this.f31217e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31216d;
        if (i < this.f31218f) {
            this.f31216d = i + 1;
            m40192a(this.f31216d, this.f31217e);
            this.f31219g = true;
            return;
        }
        this.f31220h.mo33363d();
        this.f31220h.mo33355f();
    }

    /* renamed from: a */
    public void m40192a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29182ay);
        cucumberParams.addParameter("queryType", Integer.valueOf(this.f31213a));
        cucumberParams.addParameter("cupType", this.f31215c);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<AvStarBean>>() { // from class: com.one.cucumber.ui.avstar.AvClassifyGridFragment.5
        }.getType()));
    }

    /* renamed from: a */
    public void m40189a(ArrayList<AvStarBean> arrayList) {
        this.f31223l.showLoadSuccess();
        this.f31220h.mo33366c();
        if (this.f31216d == this.f31218f) {
            this.f31220h.mo33355f();
            this.f31220h.mo33328t(true);
        } else {
            this.f31220h.mo33363d();
            this.f31220h.mo33328t(false);
        }
        if (this.f31219g) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f31222k.addAll(arrayList);
            }
            this.f31219g = false;
        } else {
            this.f31222k.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f31223l.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_empty);
            } else {
                this.f31222k.addAll(arrayList);
            }
        }
        this.f31221j.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31218f = baseModel.pageCount;
            m40189a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_little_classify_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31220h = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }
}
