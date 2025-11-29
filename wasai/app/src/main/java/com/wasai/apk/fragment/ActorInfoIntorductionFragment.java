package com.wasai.apk.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.CloseRankActivity;
import com.wasai.apk.activity.GiftPackActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.IntimateBean;
import com.wasai.apk.bean.IntimateDetailBean;
import com.wasai.apk.dialog.GiftDialog;
import com.wasai.apk.p426a.CloseGiftRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class ActorInfoIntorductionFragment extends BaseFragment {
    private int otherId;
    private int six;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_actor_info_intorduction;
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.otherId = getActivity().getIntent().getIntExtra("actor_id", 0);
        this.six = getActivity().getIntent().getIntExtra("six", 0);
        getIntimateGift();
        findViewById(R.id.chat_gift).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoIntorductionFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!AppManager.m4489h().m4491f().isSameSexToast(ActorInfoIntorductionFragment.this.mContext, ActorInfoIntorductionFragment.this.six)) {
                    new GiftDialog(ActorInfoIntorductionFragment.this.mContext, ActorInfoIntorductionFragment.this.otherId, ActorInfoIntorductionFragment.this).show();
                }
            }
        });
    }

    public void getIntimateGift() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(this.otherId));
        OkHttpUtils.m387e().m380a(ChatApi.f21862be).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<IntimateBean<IntimateDetailBean>>>() { // from class: com.wasai.apk.fragment.ActorInfoIntorductionFragment.2
            /* renamed from: a */
            public void onResponse(BaseResponse<IntimateBean<IntimateDetailBean>> baseResponse, int i) {
                IntimateBean<IntimateDetailBean> intimateBean;
                if (!(ActorInfoIntorductionFragment.this.getActivity() == null || ActorInfoIntorductionFragment.this.getActivity().isFinishing() || baseResponse == null || baseResponse.m_istatus != 1 || (intimateBean = baseResponse.m_object) == null)) {
                    List<IntimateDetailBean> list = intimateBean.intimates;
                    List<IntimateDetailBean> list2 = intimateBean.gifts;
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < list2.size(); i2++) {
                            if (list2.get(i2).t_gift_still_url == null) {
                                arrayList.add(list2.get(i2));
                            }
                        }
                        list2.removeAll(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    ((TextView) ActorInfoIntorductionFragment.this.findViewById(R.id.close_tv)).setText(String.format("守护（%d人）", Integer.valueOf(list.size())));
                    ((TextView) ActorInfoIntorductionFragment.this.findViewById(R.id.gift_tv)).setText(String.format("收到礼物（%d个）", Integer.valueOf(list2.size())));
                    C6047k.m3848c("介绍", "intimates= " + list.size());
                    C6047k.m3848c("介绍", "gifts= " + list2.size());
                    RecyclerView recyclerView = (RecyclerView) ActorInfoIntorductionFragment.this.findViewById(R.id.close_rv);
                    recyclerView.setNestedScrollingEnabled(false);
                    if (list != null && list.size() > 0) {
                        ((View) recyclerView.getParent()).setVisibility(0);
                        ((View) recyclerView.getParent()).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoIntorductionFragment.2.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Intent intent = new Intent(ActorInfoIntorductionFragment.this.mContext, CloseRankActivity.class);
                                intent.putExtra("actor_id", ActorInfoIntorductionFragment.this.otherId);
                                ActorInfoIntorductionFragment.this.startActivity(intent);
                            }
                        });
                        ActorInfoIntorductionFragment.this.setRecyclerView(recyclerView, list, 0);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) ActorInfoIntorductionFragment.this.findViewById(R.id.gift_rv);
                    recyclerView2.setNestedScrollingEnabled(false);
                    if (list2 != null && list2.size() > 0) {
                        ((View) recyclerView2.getParent()).setVisibility(0);
                        ((View) recyclerView2.getParent()).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoIntorductionFragment.2.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Intent intent = new Intent(ActorInfoIntorductionFragment.this.mContext, GiftPackActivity.class);
                                intent.putExtra("actor_id", ActorInfoIntorductionFragment.this.otherId);
                                ActorInfoIntorductionFragment.this.startActivity(intent);
                            }
                        });
                        ActorInfoIntorductionFragment.this.setRecyclerView(recyclerView2, list2, 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setRecyclerView(RecyclerView recyclerView, List<IntimateDetailBean> list, int i) {
        if (list != 0 && list.size() > 6) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            list.clear();
            for (int i2 = 0; i2 < 6; i2++) {
                list.add(arrayList.get(i2));
            }
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 6));
        CloseGiftRecyclerAdapter kVar = new CloseGiftRecyclerAdapter(this.mContext, i);
        recyclerView.setAdapter(kVar);
        kVar.m4863a(list);
    }
}
