package com.one.cucumber.p292ui.favo;

import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.FavoBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.favo.FavoFragment */
/* loaded from: classes4.dex */
public class FavoFragment extends BaseRecyclerViewFragment {

    /* renamed from: e */
    private static final int f31719e = 1;

    /* renamed from: f */
    private static final int f31720f = 2;

    /* renamed from: a */
    RecyclerView f31721a;

    /* renamed from: b */
    SmartRefreshLayout f31722b;

    /* renamed from: c */
    public ArrayList<FavoBean> f31723c;

    /* renamed from: g */
    private C9513a f31725g;

    /* renamed from: i */
    private boolean f31727i;

    /* renamed from: j */
    private int f31728j;

    /* renamed from: k */
    private Gloading.Holder f31729k;

    /* renamed from: d */
    public boolean f31724d = false;

    /* renamed from: h */
    private int f31726h = 1;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31726h = 1;
        m39942a(this.f31726h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31726h;
        if (i < this.f31728j) {
            this.f31726h = i + 1;
            this.f31727i = true;
            m39942a(this.f31726h);
            return;
        }
        this.refreshLayout.mo33363d();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_history;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31721a = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f31722b = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.favo.FavoFragment$a */
    /* loaded from: classes4.dex */
    public class C9513a extends BaseQuickAdapter<FavoBean, BaseViewHolder> {
        public C9513a(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, FavoBean favoBean) {
            boolean z = false;
            baseViewHolder.setGone(C8607R.C8610id.tv_gif, favoBean.getType() == 2);
            baseViewHolder.setGone(C8607R.C8610id.iv_check, FavoFragment.this.f31724d);
            baseViewHolder.setVisible(C8607R.C8610id.iv_vip, favoBean.getVipFlag().equals("1"));
            int i = C8607R.C8610id.tv_gif;
            if (favoBean.getType() != 1) {
                z = true;
            }
            baseViewHolder.setVisible(i, z);
            baseViewHolder.setText(C8607R.C8610id.tv_gif, favoBean.getType() == 3 ? FavoFragment.this.getString(C8607R.string.tab_douyin) : "GIF");
            if (!favoBean.getMySelector().booleanValue()) {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_normal_circle);
            } else {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_selected_circle_yellow);
            }
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), favoBean.getCover(), C8930b.m41352a(10));
            baseViewHolder.setText(C8607R.C8610id.tv_title, favoBean.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_count, favoBean.getPlayCntStr());
            if (favoBean.getMovSnOri() != null) {
                baseViewHolder.setText(C8607R.C8610id.tv_number, favoBean.getMovSnOri().toUpperCase());
            }
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(favoBean.getMins()));
        }
    }

    /* renamed from: a */
    public boolean m39943a() {
        for (int i = 0; i < this.f31723c.size(); i++) {
            if (!this.f31723c.get(i).getMySelector().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public void m39937b() {
        this.f31722b.mo33364c(!this.f31724d);
    }

    /* renamed from: a */
    public void m39938a(boolean z) {
        for (int i = 0; i < this.f31723c.size(); i++) {
            this.f31723c.get(i).setMySelector(Boolean.valueOf(z));
        }
        this.f31725g.notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m39935c() {
        if (this.f31723c.size() == 0) {
            Toast.makeText(this.mContext, "请选择要删除的内容！！", 0).show();
            return;
        }
        JSONArray jSONArray = new JSONArray();
        boolean z = false;
        for (int i = 0; i < this.f31723c.size(); i++) {
            FavoBean favoBean = this.f31723c.get(i);
            if (favoBean.getMySelector().booleanValue()) {
                if (favoBean.getId() >= 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", favoBean.getId());
                        jSONObject.put("type", favoBean.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
                z = true;
            }
        }
        if (!z) {
            C10650ay.m36467a("请选择影片");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("movIds", jSONArray.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29176as);
        cucumberParams.setBodyContent(jSONObject2.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 1, new TypeToken<ArrayList<FavoBean>>() { // from class: com.one.cucumber.ui.favo.FavoFragment.1
        }.getType()));
    }

    /* renamed from: e */
    private void m39932e() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f31723c.size(); i++) {
            FavoBean favoBean = this.f31723c.get(i);
            if (favoBean.getMySelector().booleanValue()) {
                arrayList.add(favoBean);
            }
        }
        this.f31723c.removeAll(arrayList);
        this.f31725g.notifyDataSetChanged();
    }

    /* renamed from: d */
    public boolean m39933d() {
        return this.f31723c.isEmpty();
    }

    /* renamed from: f */
    private void m39931f() {
        if (this.f31723c.isEmpty()) {
            m39930g().m39947a();
            this.f31729k.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_empty_favor);
            this.f31721a.setVisibility(8);
        } else {
            this.f31729k.showLoadSuccess();
            this.f31721a.setVisibility(0);
        }
        m39937b();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31723c = new ArrayList<>();
        this.recyclerView.setBackgroundResource(C8607R.color.color_F6f8f9);
        this.f31725g = new C9513a(C8607R.C8611layout.card_info_history, this.f31723c);
        this.f31725g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.favo.FavoFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FavoBean favoBean = FavoFragment.this.f31723c.get(i);
                if (FavoFragment.this.f31724d) {
                    FavoFragment.this.m39941a(favoBean, (ImageView) view.findViewById(C8607R.C8610id.iv_check));
                    return;
                }
                C8932e.m41311a("我的", "我的喜欢", C9025c.C9102z.C9107e.f30100c, favoBean.getId() + C10724x.m35987d(favoBean.getMovName()));
                if (favoBean.getType() == 2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(favoBean.getCover());
                    CommunityDetailActivity.m37706a(FavoFragment.this.mContext, favoBean.getId(), 2, arrayList);
                } else if (favoBean.getType() == 3) {
                    ArrayList arrayList2 = new ArrayList();
                    MyVideoBean myVideoBean = new MyVideoBean();
                    if (favoBean != null) {
                        myVideoBean.setUploadIcon(favoBean.getIcon());
                        myVideoBean.setUploadInviteCode(favoBean.getMyInviteCode());
                        myVideoBean.setUploadName(favoBean.getName());
                        myVideoBean.setState(0);
                        myVideoBean.setAddress(favoBean.getAddress());
                        myVideoBean.setMovName(favoBean.getMovName());
                        myVideoBean.setCover(favoBean.getCover());
                        myVideoBean.setFavorCnt(favoBean.getFavorCnt());
                        myVideoBean.setCommentCnt(favoBean.getCommentCnt());
                        myVideoBean.setHasFavor(true);
                        myVideoBean.setMovDesc(favoBean.getMovDesc());
                        myVideoBean.setMovId(favoBean.getId());
                        myVideoBean.setTag(favoBean.getTag());
                        C10624ag.m36660a("PAPATTT", "favoBean.getId()=" + favoBean.getId());
                        arrayList2.add(myVideoBean);
                        ShortVideoSecondLevelActivity.m37396a(FavoFragment.this.mContext, favoBean.getMyInviteCode(), arrayList2, 0, false, 1, myVideoBean);
                    }
                } else {
                    VideoPlayActivity.m37181a(FavoFragment.this.mContext, favoBean.getId(), favoBean.getMovName(), favoBean.getAddress());
                }
            }
        });
        refresh();
        this.f31721a.setAdapter(this.f31725g);
        this.f31729k = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.favo.FavoFragment.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f31729k.showLoading();
        return this.f31729k.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39941a(FavoBean favoBean, ImageView imageView) {
        if (favoBean.getMySelector().booleanValue()) {
            imageView.setImageResource(C8607R.C8609drawable.common_icon_normal_circle);
            favoBean.setMySelector(false);
        } else {
            imageView.setImageResource(C8607R.C8609drawable.common_icon_selected_circle_yellow);
            favoBean.setMySelector(true);
        }
        m39930g().m39945a(m39943a());
    }

    /* renamed from: g */
    private FavoActivity m39930g() {
        return (FavoActivity) getActivity();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            m39932e();
            if (m39943a()) {
                this.f31726h = 0;
                loadMore();
            }
        } else if (i == 2) {
            this.f31728j = baseModel.pageCount;
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33363d();
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (this.f31727i) {
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f31723c.addAll(arrayList);
                }
                this.f31727i = false;
            } else {
                this.f31723c.clear();
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f31723c.addAll(arrayList);
                }
            }
            this.f31725g.notifyDataSetChanged();
            m39930g().m39945a(m39943a());
            m39931f();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.f31722b.mo33366c();
        this.f31722b.mo33363d();
        this.f31729k.showEmpty();
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m39942a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29175ar);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, i + "");
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, "10");
        cucumberParams.get(new CucumberCallback(this, 2, new TypeToken<ArrayList<FavoBean>>() { // from class: com.one.cucumber.ui.favo.FavoFragment.4
        }.getType()));
    }
}
