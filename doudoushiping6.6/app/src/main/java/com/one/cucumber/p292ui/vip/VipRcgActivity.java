package com.one.cucumber.p292ui.vip;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.FeedbackQABean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewActivity;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.vip.VipRcgActivity */
/* loaded from: classes4.dex */
public class VipRcgActivity extends BaseRecyclerViewActivity {

    /* renamed from: l */
    private static final int f35966l = 5;

    /* renamed from: h */
    SmartRefreshLayout f35967h;

    /* renamed from: i */
    private TextView f35968i;

    /* renamed from: j */
    private ImageView f35969j;

    /* renamed from: k */
    private Gloading.Holder f35970k;

    /* renamed from: m */
    private int f35971m = 1;

    /* renamed from: n */
    private int f35972n = 20;

    /* renamed from: o */
    private int f35973o = 0;

    /* renamed from: p */
    private boolean f35974p = false;

    /* renamed from: q */
    private ArrayList<FeedbackQABean> f35975q;

    /* renamed from: r */
    private BaseQuickAdapter<FeedbackQABean, BaseViewHolder> f35976r;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f35970k = Gloading.getDefault().wrap(this.f35967h).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.VipRcgActivity.1
            @Override // java.lang.Runnable
            public void run() {
                VipRcgActivity.this.mo36794c();
            }
        });
        this.f35968i.setText("充值帮助");
        this.f35968i.setVisibility(0);
        this.f35969j.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.VipRcgActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipRcgActivity.this.finish();
            }
        });
        this.f35975q = new ArrayList<>();
        this.f35976r = new BaseQuickAdapter<FeedbackQABean, BaseViewHolder>(C8607R.C8611layout.item_vip_recharge, this.f35975q) { // from class: com.one.cucumber.ui.vip.VipRcgActivity.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, FeedbackQABean feedbackQABean) {
                baseViewHolder.setText(C8607R.C8610id.tv_q, feedbackQABean.getTitle());
                baseViewHolder.setText(C8607R.C8610id.tv_a, feedbackQABean.getContent());
            }
        };
        this.f30799f.setAdapter(this.f35976r);
        this.f35970k.showLoading();
    }

    /* renamed from: a */
    public void m36796a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29150aS);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
            jSONObject.put("type", 2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5, new TypeToken<ArrayList<FeedbackQABean>>() { // from class: com.one.cucumber.ui.vip.VipRcgActivity.4
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        this.f35971m = 1;
        this.f35974p = false;
        m36796a(this.f35971m, this.f35972n);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        int i = this.f35971m;
        if (i < this.f35973o) {
            this.f35971m = i + 1;
            this.f35974p = true;
            m36796a(this.f35971m, this.f35972n);
            return;
        }
        this.f35967h.mo33363d();
    }

    /* renamed from: a */
    public void m36795a(ArrayList<FeedbackQABean> arrayList) {
        this.f35967h.mo33366c();
        this.f35967h.mo33363d();
        if (this.f35974p) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35975q.addAll(arrayList);
                this.f35970k.showLoadSuccess();
            }
            this.f35974p = false;
        } else {
            this.f35975q.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35970k.showEmpty();
            } else {
                this.f35975q.addAll(arrayList);
                this.f35970k.showLoadSuccess();
            }
        }
        this.f35976r.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (this.f35971m == 1) {
            this.f35967h.mo33366c();
            this.f35967h.mo33368b(false);
            this.f35970k.showNetError();
        } else {
            this.f35967h.mo33363d();
        }
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        this.f35970k.showLoadSuccess();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 5) {
            this.f35973o = baseModel.pageSize;
            m36795a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_vip_re_charge;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35968i = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f35969j = (ImageView) findViewById(C8607R.C8610id.iv_back);
        this.f35967h = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }
}
