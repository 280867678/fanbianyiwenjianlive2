package com.one.cucumber.p292ui.mine;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.HistoryBean;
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
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.tomatolive.library.http.RequestParams;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.mine.HistoryFragment */
/* loaded from: classes4.dex */
public class HistoryFragment extends BaseRecyclerViewFragment {

    /* renamed from: c */
    private static final int f33185c = 1;

    /* renamed from: d */
    private static final int f33186d = 2;

    /* renamed from: f */
    private static final String f33187f = "type";

    /* renamed from: a */
    public ArrayList<HistoryBean> f33188a;

    /* renamed from: e */
    private C9895a f33190e;

    /* renamed from: g */
    private String f33191g;

    /* renamed from: i */
    private boolean f33193i;

    /* renamed from: j */
    private int f33194j;

    /* renamed from: k */
    private Gloading.Holder f33195k;

    /* renamed from: b */
    public boolean f33189b = false;

    /* renamed from: h */
    private int f33192h = 1;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static HistoryFragment m38885a(String str) {
        HistoryFragment historyFragment = new HistoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("type", str);
        historyFragment.setArguments(bundle);
        return historyFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f33191g = getArguments().getString("type");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f33192h = 1;
        m38889a(this.f33192h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f33192h;
        if (i < this.f33194j) {
            this.f33192h = i + 1;
            this.f33193i = true;
            m38889a(this.f33192h);
            return;
        }
        this.refreshLayout.mo33363d();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_history;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.HistoryFragment$a */
    /* loaded from: classes4.dex */
    public class C9895a extends BaseQuickAdapter<HistoryBean, BaseViewHolder> {
        public C9895a(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, HistoryBean historyBean) {
            baseViewHolder.setGone(C8607R.C8610id.iv_check, HistoryFragment.this.f33189b);
            boolean z = false;
            baseViewHolder.setVisible(C8607R.C8610id.iv_vip, historyBean.getVipFlag() == 1);
            baseViewHolder.setVisible(C8607R.C8610id.tv_gif, historyBean.getType() == 2);
            int i = C8607R.C8610id.tv_length;
            if (historyBean.getType() != 2) {
                z = true;
            }
            baseViewHolder.setVisible(i, z);
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34963a(historyBean);
            }
            if (!historyBean.getMySelector().booleanValue()) {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_normal_circle);
            } else {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_selected_circle_yellow);
            }
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), historyBean.getCover(), C8930b.m41352a(10));
            baseViewHolder.setText(C8607R.C8610id.tv_title, historyBean.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_count, C10724x.m35985e(historyBean.getPlayCntStr()));
            baseViewHolder.setText(C8607R.C8610id.tv_number, historyBean.getMovSnOri().toUpperCase());
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(historyBean.getMins()));
            HistoryFragment.this.m38878e();
        }
    }

    /* renamed from: a */
    public boolean m38890a() {
        if (this.f33188a == null) {
            return false;
        }
        for (int i = 0; i < this.f33188a.size(); i++) {
            if (!this.f33188a.get(i).getMySelector().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public void m38883b() {
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33364c(!this.f33189b);
        }
    }

    /* renamed from: a */
    public void m38884a(boolean z) {
        if (this.f33188a != null) {
            for (int i = 0; i < this.f33188a.size(); i++) {
                this.f33188a.get(i).setMySelector(Boolean.valueOf(z));
            }
            this.f33190e.notifyDataSetChanged();
        }
    }

    /* renamed from: c */
    public void m38881c() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f33188a.size() == 0) {
            Toast.makeText(this.mContext, "请选择要删除的内容！！", 0).show();
            return;
        }
        boolean z = false;
        for (int i = 0; i < this.f33188a.size(); i++) {
            if (this.f33188a.get(i).getMySelector().booleanValue()) {
                stringBuffer.append(this.f33188a.get(i).getMovId() + C16737c.f52602r);
                z = true;
            }
        }
        if (!z) {
            C10650ay.m36467a("请选择影片");
            return;
        }
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29174aq);
        String stringBuffer2 = stringBuffer.deleteCharAt(stringBuffer.length() - 1).toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movIds", stringBuffer2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 1, new TypeToken<ArrayList<HistoryBean>>() { // from class: com.one.cucumber.ui.mine.HistoryFragment.1
        }.getType()));
    }

    /* renamed from: f */
    private void m38877f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f33188a.size(); i++) {
            HistoryBean historyBean = this.f33188a.get(i);
            if (historyBean.getMySelector().booleanValue()) {
                arrayList.add(historyBean);
            }
        }
        this.f33188a.removeAll(arrayList);
        this.f33190e.notifyDataSetChanged();
    }

    /* renamed from: d */
    public boolean m38879d() {
        ArrayList<HistoryBean> arrayList = this.f33188a;
        if (arrayList == null) {
            return true;
        }
        return arrayList.isEmpty();
    }

    /* renamed from: g */
    private void m38876g() {
        if (this.f33188a.isEmpty()) {
            m38875h().m38900a();
            this.f33195k.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_empty_history);
            this.recyclerView.setVisibility(8);
        } else {
            this.f33195k.showLoadSuccess();
            this.recyclerView.setVisibility(0);
        }
        m38883b();
        if (this.f33191g.equals("1")) {
            m38875h().m38897a(m38879d());
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f33188a = new ArrayList<>();
        this.f33190e = new C9895a(C8607R.C8611layout.card_info_history, this.f33188a);
        this.f33190e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.mine.HistoryFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HistoryBean historyBean = HistoryFragment.this.f33188a.get(i);
                if (HistoryFragment.this.f33189b) {
                    HistoryFragment.this.m38888a(historyBean, (ImageView) view.findViewById(C8607R.C8610id.iv_check));
                } else {
                    int type = historyBean.getType();
                    if (type == 1) {
                        VideoPlayActivity.m37181a(HistoryFragment.this.mContext, historyBean.getMovId(), historyBean.getMovName(), historyBean.getAddress());
                    } else if (type != 2) {
                        if (type == 3) {
                            ArrayList arrayList = new ArrayList();
                            MyVideoBean myVideoBean = new MyVideoBean();
                            if (historyBean != null) {
                                myVideoBean.setUploadIcon(historyBean.getIcon());
                                myVideoBean.setUploadInviteCode(historyBean.getMyInviteCode());
                                myVideoBean.setUploadName(historyBean.getName());
                                myVideoBean.setState(0);
                                myVideoBean.setAddress(historyBean.getAddress());
                                myVideoBean.setMovName(historyBean.getMovName());
                                myVideoBean.setCover(historyBean.getCover());
                                myVideoBean.setFavorCnt(historyBean.getFavorCnt());
                                myVideoBean.setCommentCnt(historyBean.getCommentCnt());
                                myVideoBean.setHasFavor(historyBean.isHasFavor());
                                myVideoBean.setMovDesc(historyBean.getMovDesc());
                                myVideoBean.setMovId(historyBean.getMovId());
                                myVideoBean.setTag(historyBean.getTag());
                                C10624ag.m36660a("PAPATTT", "historyBean.getMovId()=" + historyBean.getMovId());
                                arrayList.add(myVideoBean);
                                ShortVideoSecondLevelActivity.m37396a(HistoryFragment.this.mContext, historyBean.getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
                            } else {
                                return;
                            }
                        }
                    } else if (C10633an.m36595a().m36558l() != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(historyBean.getCover());
                        CommunityDetailActivity.m37706a(HistoryFragment.this.mContext, historyBean.getId(), 2, arrayList2);
                    }
                    C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, C9025c.C9102z.C9109g.f30114c, historyBean.getMovId() + C10724x.m35987d(historyBean.getMovName()));
                }
                HistoryFragment.this.m38878e();
            }
        });
        this.recyclerView.setAdapter(this.f33190e);
        refresh();
        this.f33195k = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.HistoryFragment.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f33195k.showLoading();
        return this.f33195k.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38888a(HistoryBean historyBean, ImageView imageView) {
        if (historyBean.getMySelector().booleanValue()) {
            imageView.setImageResource(C8607R.C8609drawable.common_icon_normal_circle);
            historyBean.setMySelector(false);
        } else {
            imageView.setImageResource(C8607R.C8609drawable.common_icon_selected_circle_yellow);
            historyBean.setMySelector(true);
        }
        m38875h().m38894b(m38890a());
    }

    /* renamed from: h */
    private HistoryActivity m38875h() {
        return (HistoryActivity) getActivity();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i != 1) {
            if (i == 2 && !getActivity().isFinishing()) {
                this.f33194j = baseModel.pageCount;
                this.refreshLayout.mo33366c();
                this.refreshLayout.mo33363d();
                ArrayList arrayList = (ArrayList) baseModel.obj;
                if (this.f33193i) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        this.f33188a.addAll(arrayList);
                    }
                    this.f33193i = false;
                } else {
                    this.f33188a.clear();
                    if (arrayList != null && !arrayList.isEmpty()) {
                        this.f33188a.addAll(arrayList);
                    }
                }
                this.f33190e.notifyDataSetChanged();
                m38875h().m38894b(m38890a());
                m38876g();
            }
        } else if (!getActivity().isFinishing()) {
            m38877f();
            if (m38890a()) {
                this.f33192h = 0;
                loadMore();
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.refreshLayout.mo33366c();
        this.refreshLayout.mo33363d();
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m38889a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29173ap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i + "");
            jSONObject.put(RequestParams.PAGE_SIZE, "10");
            jSONObject.put("type", this.f33191g);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<HistoryBean>>() { // from class: com.one.cucumber.ui.mine.HistoryFragment.4
        }.getType()));
    }

    /* renamed from: e */
    public void m38878e() {
        int i;
        ArrayList<HistoryBean> arrayList = this.f33188a;
        if (arrayList == null || arrayList.size() == 0) {
            i = 0;
        } else {
            i = 0;
            for (int i2 = 0; i2 < this.f33188a.size(); i2++) {
                if (this.f33188a.get(i2).getMySelector().booleanValue()) {
                    i++;
                }
            }
        }
        if (i != 0) {
            TextView textView = m38875h().f33169a;
            textView.setText(getString(C8607R.string.txt_delete) + " (" + i + ")");
            m38875h().f33169a.setTextColor(getResources().getColor(C8607R.color.dd_theme));
            return;
        }
        m38875h().f33169a.setText(getString(C8607R.string.txt_delete));
        m38875h().f33169a.setTextColor(getResources().getColor(C8607R.color.dd_desc));
    }
}
