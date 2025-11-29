package com.wasai.apk.activity;

import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.GifResponseBean;
import com.wasai.apk.bean.GiftPackBean;
import com.wasai.apk.p426a.GiftPackRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftPackActivity extends BaseActivity {
    private GiftPackRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mGiftNumberTv;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_gift_pack_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.gift_pack_title);
        initRecycler();
        int intExtra = getIntent().getIntExtra("actor_id", 0);
        if (intExtra > 0) {
            getAnthorGiftList(intExtra);
        }
    }

    private void getAnthorGiftList(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21864bg).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<GifResponseBean<GiftPackBean>>>() { // from class: com.wasai.apk.activity.GiftPackActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<GifResponseBean<GiftPackBean>> baseResponse, int i2) {
                GifResponseBean<GiftPackBean> gifResponseBean;
                if (!GiftPackActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (gifResponseBean = baseResponse.m_object) != null) {
                    int i3 = gifResponseBean.total;
                    if (i3 > 0) {
                        GiftPackActivity.this.mGiftNumberTv.setText(i3 + GiftPackActivity.this.getResources().getString(R.string.per));
                    }
                    List<GiftPackBean> list = gifResponseBean.data;
                    ArrayList arrayList = new ArrayList();
                    for (GiftPackBean giftPackBean : list) {
                        if (giftPackBean.totalCount > 0) {
                            arrayList.add(giftPackBean);
                        }
                    }
                    if (list != null && list.size() > 0 && arrayList.size() > 0) {
                        GiftPackActivity.this.mAdapter.m4831a(arrayList);
                    }
                }
            }
        });
    }

    private void initRecycler() {
        this.mContentRv.setLayoutManager(new GridLayoutManager(this, 4));
        this.mAdapter = new GiftPackRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
