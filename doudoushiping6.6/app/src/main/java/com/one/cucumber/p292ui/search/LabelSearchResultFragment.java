package com.one.cucumber.p292ui.search;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LabelSearchList;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.tomatolive.library.http.RequestParams;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.search.LabelSearchResultFragment */
/* loaded from: classes4.dex */
public class LabelSearchResultFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    public static final String f33908a = "data";

    /* renamed from: d */
    private static final int f33909d = 1;

    /* renamed from: b */
    TagFlowLayout f33910b;

    /* renamed from: c */
    private ArrayList<Integer> f33911c;

    /* renamed from: e */
    private BaseRecyclerViewAdapter<Object> f33912e;

    /* renamed from: f */
    private AbstractC11536j f33913f;

    /* renamed from: g */
    private int f33914g = 1;

    /* renamed from: h */
    private int f33915h = 10;

    /* renamed from: i */
    private int f33916i = 0;

    /* renamed from: j */
    private boolean f33917j = false;

    /* renamed from: k */
    private RelativeLayout f33918k;

    /* renamed from: l */
    private TextView f33919l;

    /* renamed from: m */
    private TextView f33920m;

    /* renamed from: a */
    public static LabelSearchResultFragment m38187a(ArrayList<Integer> arrayList) {
        LabelSearchResultFragment labelSearchResultFragment = new LabelSearchResultFragment();
        Bundle bundle = new Bundle();
        bundle.putIntegerArrayList("data", arrayList);
        labelSearchResultFragment.setArguments(bundle);
        return labelSearchResultFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f33911c = arguments.getIntegerArrayList("data");
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m38190a();
        m38189a(this.f33914g, this.f33915h);
        this.recyclerView.setAdapter(this.f33912e);
        showWaitingDialog();
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f33913f.mo33368b(true);
        this.f33914g = 1;
        this.f33917j = false;
        m38189a(this.f33914g, this.f33915h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f33914g;
        if (i < this.f33916i) {
            this.f33914g = i + 1;
            m38189a(this.f33914g, this.f33915h);
            this.f33917j = true;
            return;
        }
        this.f33913f.mo33328t(true);
    }

    /* renamed from: a */
    public void m38190a() {
        this.f33912e = new BaseRecyclerViewAdapter<Object>(this.mContext, C8607R.C8611layout.guess_like) { // from class: com.one.cucumber.ui.search.LabelSearchResultFragment.1
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo35595b(int i) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(final BaseViewHolder baseViewHolder, Object obj) {
                super.convert(baseViewHolder, obj);
                TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_name);
                TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_play_times);
                TagFlowLayout tagFlowLayout = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.guess_pic);
                baseViewHolder.addOnClickListener(C8607R.C8610id.guess_pic);
                baseViewHolder.addOnClickListener(C8607R.C8610id.mov_name);
                LabelSearchList labelSearchList = (LabelSearchList) obj;
                int i = C8607R.C8610id.iv_vip;
                boolean z = true;
                if (labelSearchList.getVipFlag() != 1) {
                    z = false;
                }
                baseViewHolder.setVisible(i, z);
                if (!TextUtils.isEmpty(labelSearchList.getMovSnOri())) {
                    baseViewHolder.setText(C8607R.C8610id.mov_num, labelSearchList.getMovSnOri());
                } else {
                    baseViewHolder.setText(C8607R.C8610id.mov_num, "");
                }
                baseViewHolder.setText(C8607R.C8610id.tv_time, C10724x.m35985e(labelSearchList.getMins()));
                textView.setText(labelSearchList.getMovName());
                textView2.setText(labelSearchList.getStrPlayCnt());
                C8930b.m41333c(imageView, labelSearchList.getCover());
                ArrayList<LabelSearchList.RelTagNameBean> relTagName = labelSearchList.getRelTagName();
                ArrayList arrayList = new ArrayList();
                if (relTagName != null) {
                    for (int i2 = 0; i2 < relTagName.size(); i2++) {
                        arrayList.add(relTagName.get(i2).getName());
                    }
                }
                LabelSearchResultFragment.this.f33910b = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                tagFlowLayout.setAdapter(new AbstractC17453b<String>(arrayList) { // from class: com.one.cucumber.ui.search.LabelSearchResultFragment.1.1

                    /* renamed from: a */
                    final LayoutInflater f33922a;

                    {
                        this.f33922a = LayoutInflater.from(LabelSearchResultFragment.this.getActivity());
                    }

                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public View mo18231a(FlowLayout flowLayout, int i3, String str) {
                        TextView textView3 = (TextView) this.f33922a.inflate(C8607R.C8611layout.video_textview, (ViewGroup) LabelSearchResultFragment.this.f33910b, false);
                        textView3.setText(str);
                        return textView3;
                    }
                });
                LabelSearchResultFragment.this.f33910b.setOnSelectListener(new TagFlowLayout.AbstractC17450a() { // from class: com.one.cucumber.ui.search.LabelSearchResultFragment.1.2
                    @Override // com.zhy.view.flowlayout.TagFlowLayout.AbstractC17450a
                    /* renamed from: a */
                    public void mo18237a(Set<Integer> set) {
                        LabelSearchList labelSearchList2 = (LabelSearchList) LabelSearchResultFragment.this.f33912e.getData().get(baseViewHolder.getAdapterPosition());
                        Intent intent = new Intent(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                        intent.setFlags(131072);
                        Bundle bundle = new Bundle();
                        bundle.putInt("movid", labelSearchList2.getId());
                        bundle.putString(WonderfulAreaDetailActivity.f35707c, labelSearchList2.getCover());
                        bundle.putString("movieName", labelSearchList2.getMovName());
                        bundle.putParcelable("movUrl", labelSearchList2.getAddress());
                        intent.setClass(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                        intent.putExtras(bundle);
                        LabelSearchResultFragment.this.startActivity(intent);
                        EventBus.getDefault().post(new GirlMovChangeEvent(labelSearchList2.getId(), labelSearchList2.getAddress()));
                        LabelSearchResultFragment.this.getActivity().finish();
                    }
                });
            }

            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: a */
            public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.mo36967a(baseQuickAdapter, view, i);
                LabelSearchList labelSearchList = (LabelSearchList) LabelSearchResultFragment.this.f33912e.getData().get(i);
                Intent intent = new Intent(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                intent.setFlags(131072);
                Bundle bundle = new Bundle();
                bundle.putInt("movid", labelSearchList.getId());
                bundle.putString(WonderfulAreaDetailActivity.f35707c, labelSearchList.getCover());
                bundle.putString("movieName", labelSearchList.getMovName());
                bundle.putParcelable("movUrl", labelSearchList.getAddress());
                intent.setClass(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                intent.putExtras(bundle);
                LabelSearchResultFragment.this.startActivity(intent);
                EventBus.getDefault().post(new GirlMovChangeEvent(labelSearchList.getId(), labelSearchList.getAddress()));
                LabelSearchResultFragment.this.getActivity().finish();
            }

            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.mo38185b(baseQuickAdapter, view, i);
                int id = view.getId();
                if (id == C8607R.C8610id.guess_pic || id == C8607R.C8610id.mov_name) {
                    LabelSearchList labelSearchList = (LabelSearchList) LabelSearchResultFragment.this.f33912e.getData().get(i);
                    Intent intent = new Intent(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                    intent.setFlags(131072);
                    Bundle bundle = new Bundle();
                    bundle.putInt("movid", labelSearchList.getId());
                    bundle.putString(WonderfulAreaDetailActivity.f35707c, labelSearchList.getCover());
                    bundle.putString("movieName", labelSearchList.getMovName());
                    bundle.putParcelable("movUrl", labelSearchList.getAddress());
                    intent.setClass(LabelSearchResultFragment.this.getActivity(), VideoPlayActivity.class);
                    intent.putExtras(bundle);
                    LabelSearchResultFragment.this.startActivity(intent);
                    EventBus.getDefault().post(new GirlMovChangeEvent(labelSearchList.getId(), labelSearchList.getAddress()));
                    LabelSearchResultFragment.this.getActivity().finish();
                }
            }
        };
    }

    /* renamed from: a */
    public void m38189a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29379y);
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
            for (int i3 = 0; i3 < this.f33911c.size(); i3++) {
                jSONArray.put(this.f33911c.get(i3));
            }
            jSONObject.put("tagIds", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setAsJsonContent(true);
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.post(new CucumberCallback(this, 1, new TypeToken<ArrayList<LabelSearchList>>() { // from class: com.one.cucumber.ui.search.LabelSearchResultFragment.2
        }.getType()));
    }

    /* renamed from: b */
    public void m38186b(ArrayList<LabelSearchList> arrayList) {
        this.f33913f.mo33366c();
        if (this.f33914g == this.f33916i) {
            this.f33913f.mo33355f();
            this.f33913f.mo33328t(true);
        } else {
            this.f33913f.mo33328t(false);
            this.f33913f.mo33363d();
        }
        if (!this.f33917j) {
            this.f33912e.getData().clear();
            this.f33917j = false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.f33918k.setVisibility(0);
            this.f33919l.setText("没有筛选到相关影片，请尝试选");
            this.f33920m.setText("择其他标签！");
            return;
        }
        this.f33912e.addData((Collection<? extends Object>) arrayList);
        this.f33918k.setVisibility(8);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f33916i = baseModel.pageCount;
            m38186b((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_label_search_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33913f = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f33918k = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f33919l = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f33920m = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
