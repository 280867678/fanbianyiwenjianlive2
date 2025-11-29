package com.wasai.apk.activity;

import android.content.Intent;
import android.graphics.Color;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.SendAllBean;
import com.wasai.apk.p426a.SendAllRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class SendAllActivity extends BaseActivity {
    private SendAllRecyclerAdapter mAdapter;
    private List<SendAllBean> mBeans = new ArrayList();
    @BindView
    TextView tv_send;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_send_all);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.send_all);
        setRightText(R.string.add_msg);
        this.mRightTv.setTextColor(Color.parseColor("#F20758"));
        ((RelativeLayout.LayoutParams) this.mRightTv.getLayoutParams()).rightMargin = DevicesUtil.m3873a(getApplicationContext(), 12.0f);
        this.mRightTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SendAllActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SendAllActivity.this.mContext.startActivity(new Intent(SendAllActivity.this.mContext, SendAllEditedActivity.class));
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new SendAllRecyclerAdapter(this);
        recyclerView.setAdapter(this.mAdapter);
        getMsg();
    }

    private void getMsg() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21903cS).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<SendAllBean>>() { // from class: com.wasai.apk.activity.SendAllActivity.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<SendAllBean> baseListResponse, int i) {
                if (baseListResponse == null || baseListResponse.m_istatus != 1) {
                    ToastUtil.m3822a(SendAllActivity.this, (int) R.string.system_error);
                    return;
                }
                List<SendAllBean> list = baseListResponse.m_object;
                if (list != null) {
                    SendAllActivity.this.mBeans.addAll(list);
                    SendAllActivity.this.mAdapter.m4967a(SendAllActivity.this.mBeans);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
            }
        });
        this.tv_send.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SendAllActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HashMap hashMap2 = new HashMap();
                if (SendAllActivity.this.mAdapter.m4970a() == null || !SendAllActivity.this.mAdapter.m4970a().isSelected) {
                    ToastUtil.m3821a(SendAllActivity.this, "请选择内容");
                    return;
                }
                int i = SendAllActivity.this.mAdapter.m4970a().f22058id;
                hashMap2.put("userId", SendAllActivity.this.mContext.getUserId());
                hashMap2.put("messageId", String.valueOf(i));
                OkHttpUtils.m387e().m380a(ChatApi.f21905cU).m377a("param", ParamUtil.m3839a(hashMap2)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.SendAllActivity.3.1
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i2) {
                        if (baseResponse == null || baseResponse.m_istatus != 1) {
                            ToastUtil.m3821a(SendAllActivity.this, baseResponse.m_strMessage);
                        } else {
                            ToastUtil.m3821a(SendAllActivity.this, baseResponse.m_strMessage);
                        }
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i2) {
                        super.onError(eVar, exc, i2);
                    }
                });
            }
        });
    }
}
