package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.BindView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.CloseBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.CloseRankRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class CloseRankActivity extends BaseActivity {
    private CloseRankRecyclerAdapter mCloseRankRecyclerAdapter;
    @BindView
    RecyclerView mContentRv;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_close_rank_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.close_rank_2);
        initStart();
        int intExtra = getIntent().getIntExtra("actor_id", 0);
        if (intExtra > 0) {
            getAnthorIntimateList(intExtra);
        }
    }

    private void initStart() {
        this.mContentRv.setNestedScrollingEnabled(false);
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mCloseRankRecyclerAdapter = new CloseRankRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mCloseRankRecyclerAdapter);
    }

    private void getAnthorIntimateList(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(i));
        hashMap.put("page", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21865bh).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<CloseBean>>>() { // from class: com.wasai.apk.activity.CloseRankActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<CloseBean>> baseResponse, int i2) {
                PageBean<CloseBean> pageBean;
                List<CloseBean> list;
                if (!CloseRankActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (pageBean = baseResponse.m_object) != null && (list = pageBean.data) != null && list.size() > 0) {
                    CloseRankActivity.this.mCloseRankRecyclerAdapter.m4861a(list);
                }
            }
        });
    }
}
