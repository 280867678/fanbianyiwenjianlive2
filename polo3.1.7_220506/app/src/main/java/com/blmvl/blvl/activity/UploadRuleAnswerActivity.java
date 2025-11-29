package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.UploadRuleAnswerActivity;
import com.blmvl.blvl.adapter.UploadRuleAnswerAdapter;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class UploadRuleAnswerActivity extends AbsActivity {

    /* renamed from: b */
    public LinearLayout f840b;

    /* renamed from: c */
    public RecyclerView f841c;

    /* renamed from: d */
    public UploadRuleAnswerAdapter f842d;

    /* renamed from: e */
    public TextView f843e;

    /* renamed from: com.blmvl.blvl.activity.UploadRuleAnswerActivity$a */
    /* loaded from: classes.dex */
    public class C0685a extends LinearLayoutManager {
        public C0685a(UploadRuleAnswerActivity uploadRuleAnswerActivity, Context context) {
            super(context);
        }

        @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return false;
        }

        @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }
    }

    /* renamed from: com.blmvl.blvl.activity.UploadRuleAnswerActivity$b */
    /* loaded from: classes.dex */
    public class C0686b extends HttpCallback {
        public C0686b() {
        }

        /* renamed from: a */
        public /* synthetic */ void m20779a(String str, View view) {
            PlainTextActivity.m20998a(UploadRuleAnswerActivity.this, str, "菠蘿直播上傳規範");
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject != null) {
                        String string = parseObject.getString("answer");
                        final String string2 = parseObject.getString("rule_text");
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            UploadRuleAnswerActivity.this.finish();
                        } else {
                            List parseArray = JSON.parseArray(string, UploadRuleAnswerItemBean.class);
                            if (parseArray == null || parseArray.isEmpty()) {
                                UploadRuleAnswerActivity.this.finish();
                            } else {
                                UploadRuleAnswerActivity.this.f842d.refreshAddItems(parseArray);
                                UploadRuleAnswerActivity.this.f840b.setVisibility(0);
                                UploadRuleAnswerActivity.this.f840b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.t1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        UploadRuleAnswerActivity.C0686b.this.m20779a(string2, view);
                                    }
                                });
                            }
                        }
                    } else {
                        UploadRuleAnswerActivity.this.finish();
                    }
                } else {
                    UploadRuleAnswerActivity.this.finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
                UploadRuleAnswerActivity.this.finish();
            }
        }
    }

    /* renamed from: G */
    public final void m20784G() {
        HttpUtil.m9645s(new C0686b());
    }

    /* renamed from: N */
    public final void m20783N() {
        this.f840b = (LinearLayout) findViewById(R.id.layout_rule);
        this.f840b.setVisibility(8);
        this.f841c = (RecyclerView) findViewById(R.id.recyclerView);
        this.f843e = (TextView) findViewById(R.id.tv_read_rule_hint);
        this.f843e.setText("答題前可先閱讀《菠蘿直播上傳規範》");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_upload_rule_answer;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20783N();
        m21291d("菠蘿直播上傳規範答題");
        C0685a aVar = new C0685a(this, this);
        aVar.setOrientation(0);
        this.f841c.setLayoutManager(aVar);
        this.f842d = new UploadRuleAnswerAdapter();
        this.f841c.setAdapter(this.f842d);
        this.f842d.setOnNextClickListener(new UploadRuleAnswerAdapter.AbstractC0715a() { // from class: e.c.a.c.u1
            @Override // com.blmvl.blvl.adapter.UploadRuleAnswerAdapter.AbstractC0715a
            /* renamed from: a */
            public final void mo10185a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i) {
                UploadRuleAnswerActivity.this.m20782a(view, uploadRuleAnswerItemBean, i);
            }
        });
        m20784G();
    }

    /* renamed from: a */
    public /* synthetic */ void m20782a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i) {
        try {
            if (i < this.f842d.getItemCount() - 1) {
                this.f841c.scrollToPosition(i + 1);
            } else {
                SpUtil.m9573D().m9546d(true);
                IntentUtil.m9081a(this, PostVideoActivity.class);
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
