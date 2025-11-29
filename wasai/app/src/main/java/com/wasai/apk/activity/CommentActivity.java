package com.wasai.apk.activity;

import android.content.Intent;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RatingBar;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.p426a.LabelRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class CommentActivity extends BaseActivity {
    private int mActorId;
    private LabelRecyclerAdapter mAdapter;
    @BindView
    RatingBar mStarRb;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_comment_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.send_comment);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        initRecycler();
        getLabelList(this.mActorId);
    }

    private void initRecycler() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new GridLayoutManager(getBaseContext(), 4));
        this.mAdapter = new LabelRecyclerAdapter(getBaseContext());
        recyclerView.setAdapter(this.mAdapter);
    }

    private void getLabelList(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(i));
        hashMap.put("useType", 2);
        OkHttpUtils.m387e().m380a(ChatApi.f21945j).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<LabelBean>>() { // from class: com.wasai.apk.activity.CommentActivity.1
            /* renamed from: a */
            public void onResponse(BaseListResponse<LabelBean> baseListResponse, int i2) {
                List<LabelBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    Random random = new Random();
                    for (LabelBean labelBean : list) {
                        labelBean.selected = false;
                    }
                    int nextInt = random.nextInt(list.size());
                    int nextInt2 = random.nextInt(list.size());
                    list.get(nextInt).selected = true;
                    if (nextInt != nextInt2) {
                        list.get(nextInt2).selected = true;
                    } else {
                        int i3 = nextInt2 + 1;
                        if (i3 == list.size()) {
                            list.get(nextInt2 - 1).selected = true;
                        } else {
                            list.get(i3).selected = true;
                        }
                    }
                    CommentActivity.this.mAdapter.m5020a(list);
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.complain_tv) {
            Intent intent = new Intent(getApplicationContext(), ReportActivity.class);
            intent.putExtra("actor_id", this.mActorId);
            startActivity(intent);
        } else if (id == R.id.submit_tv) {
            commentActor();
        }
    }

    private void commentActor() {
        List<LabelBean> a = this.mAdapter.m5024a();
        int rating = (int) this.mStarRb.getRating();
        StringBuilder sb = new StringBuilder();
        if (a != null && a.size() > 0) {
            Iterator<LabelBean> it2 = a.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next().t_id + ",");
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverCommUserId", String.valueOf(this.mActorId));
        hashMap.put("commScore", String.valueOf(rating));
        hashMap.put("lables", TextUtils.isEmpty(sb) ? "" : sb.toString());
        OkHttpUtils.m387e().m380a(ChatApi.f21816al).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.CommentActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                CommentActivity.this.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(CommentActivity.this.getApplicationContext(), (int) R.string.comment_fail);
                    return;
                }
                ToastUtil.m3822a(CommentActivity.this.getApplicationContext(), (int) R.string.comment_success);
                CommentActivity.this.finish();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                CommentActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(CommentActivity.this.getApplicationContext(), (int) R.string.comment_fail);
                CommentActivity.this.dismissLoadingDialog();
            }
        });
    }
}
