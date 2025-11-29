package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.FeedbackDetailAdapter;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.FeedDetailBean;
import com.one.cucumber.entity.FeedbackBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.mine.FeedTalkFragment;
import com.one.cucumber.utils.C10633an;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.FeedbackDetailActivity */
/* loaded from: classes4.dex */
public class FeedbackDetailActivity extends BaseActivity implements FeedTalkFragment.AbstractC9875a {

    /* renamed from: j */
    private static FeedbackBean f33103j;

    /* renamed from: a */
    private ImageView f33104a;

    /* renamed from: b */
    private TextView f33105b;

    /* renamed from: c */
    private ImageView f33106c;

    /* renamed from: d */
    private TextView f33107d;

    /* renamed from: e */
    private TextView f33108e;

    /* renamed from: f */
    private TextView f33109f;

    /* renamed from: g */
    private RecyclerView f33110g;

    /* renamed from: h */
    private TextView f33111h;

    /* renamed from: i */
    private UserInfoBean f33112i;

    /* renamed from: k */
    private FeedbackDetailAdapter f33113k;

    /* renamed from: l */
    private ArrayList<FeedDetailBean> f33114l;

    /* renamed from: m */
    private FeedTalkFragment f33115m;

    /* renamed from: a */
    public static void m38928a(Context context, FeedbackBean feedbackBean) {
        context.startActivity(new Intent(context, FeedbackDetailActivity.class));
        f33103j = feedbackBean;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m38926b();
        m38929a();
    }

    /* renamed from: a */
    private void m38929a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                arrayList.add(new FeedDetailBean(null, "校长", "2018-04-12", "这个app太卡了，我在看视频的时候，卡了千百回，动都动不了", "hh"));
            } else {
                arrayList.add(new FeedDetailBean(null, "官方回复", "2018-04-12", "感谢你的反馈，我们会尽快处理您的问题。", null));
            }
        }
        this.f33113k.m41879a().addAll(arrayList);
        this.f33113k.notifyDataSetChanged();
    }

    /* renamed from: b */
    private void m38926b() {
        this.f33114l = new ArrayList<>();
        this.f33113k = new FeedbackDetailAdapter(this.f33114l);
        this.f33110g.setLayoutManager(new LinearLayoutManager(this));
        this.f33110g.setAdapter(this.f33113k);
        this.f33110g.setFocusable(false);
        this.f33112i = C10633an.m36595a().m36558l();
        this.f33107d.setText(f33103j.getTags());
        this.f33108e.setText(f33103j.getGmtCreate());
        this.f33109f.setText(f33103j.getContent());
        if (TextUtils.isEmpty(this.f33112i.getIcon())) {
            this.f33106c.setImageResource(C8607R.C8609drawable.icon_pay_head);
        } else {
            C8930b.m41342a(this.f33106c, this.f33112i.getIcon());
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_feedback_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_talk);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33104a = (ImageView) findViewById(C8607R.C8610id.iv_icon);
        this.f33105b = (TextView) findViewById(C8607R.C8610id.tv_status);
        this.f33106c = (ImageView) findViewById(C8607R.C8610id.iv_head);
        this.f33107d = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33108e = (TextView) findViewById(C8607R.C8610id.tv_time);
        this.f33109f = (TextView) findViewById(C8607R.C8610id.tv_content);
        this.f33110g = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f33111h = (TextView) findViewById(C8607R.C8610id.tv_talk);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_talk) {
            if (this.f33115m == null) {
                this.f33115m = FeedTalkFragment.m38942a();
                this.f33115m.m38937a(this);
            }
            this.f33115m.show(getSupportFragmentManager(), "type");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001) {
            this.f33115m.m38940a(intent);
        }
    }

    @Override // com.one.cucumber.p292ui.mine.FeedTalkFragment.AbstractC9875a
    /* renamed from: a */
    public void mo38927a(String str, List<String> list) {
        list.size();
    }
}
