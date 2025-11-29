package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.p001v4.app.NotificationCompat;
import android.support.p004v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.adapter.VideoMakerConditionsAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoMakerConditionsBean;
import com.blmvl.blvl.event.VideoMakerApplySuccessEvent;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.RecyclerViewUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;
import org1.greenrobot.eventbus.EventBus;

/* loaded from: classes.dex */
public class BecomeVideoMakerActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b */
    public TextView f368b;

    /* renamed from: c */
    public TextView f369c;

    /* renamed from: d */
    public TextView f370d;

    /* renamed from: e */
    public RecyclerView f371e;

    /* renamed from: f */
    public VideoMakerConditionsAdapter f372f;

    /* renamed from: g */
    public TextView f373g;

    /* renamed from: h */
    public TextView f374h;

    /* renamed from: i */
    public TextView f375i;

    /* renamed from: j */
    public TextView f376j;

    /* renamed from: k */
    public TextView f377k;

    /* renamed from: com.blmvl.blvl.activity.BecomeVideoMakerActivity$a */
    /* loaded from: classes.dex */
    public class C0594a extends HttpCallback {
        public C0594a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List<VideoMakerConditionsBean> parseArray;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!(TextUtils.isEmpty(str) || (parseArray = JSON.parseArray(str, VideoMakerConditionsBean.class)) == null || parseArray.isEmpty())) {
                    BecomeVideoMakerActivity.this.f372f.refreshAddItems(parseArray);
                    BecomeVideoMakerActivity.this.f373g.setVisibility(0);
                    for (VideoMakerConditionsBean videoMakerConditionsBean : parseArray) {
                        if (videoMakerConditionsBean.getReached() == 1) {
                            BecomeVideoMakerActivity.this.f373g.setEnabled(true);
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.BecomeVideoMakerActivity$b */
    /* loaded from: classes.dex */
    public class C0595b extends HttpCallback {
        public C0595b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            BecomeVideoMakerActivity becomeVideoMakerActivity = BecomeVideoMakerActivity.this;
            ToastUtil.m9102c(becomeVideoMakerActivity, becomeVideoMakerActivity.getString(R.string.str_apply_fail));
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(BecomeVideoMakerActivity.this, str);
                return;
            }
            BecomeVideoMakerActivity becomeVideoMakerActivity = BecomeVideoMakerActivity.this;
            ToastUtil.m9102c(becomeVideoMakerActivity, becomeVideoMakerActivity.getString(R.string.str_apply_fail));
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    int intValue = parseObject.getIntValue("status");
                    UserBean user = AppUser.getInstance().getUser();
                    if (user != null) {
                        user.setAuth_status(intValue);
                    }
                    AppUser.getInstance().setUser(user);
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        ToastUtil.m9102c(BecomeVideoMakerActivity.this, string);
                    }
                    EventBus.m309d().m320a(new VideoMakerApplySuccessEvent());
                    IntentUtil.m9081a(BecomeVideoMakerActivity.this, VideoMakerApplySubmitResultActivity.class);
                }
                BecomeVideoMakerActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m21265G() {
        HttpUtil.m9765a(new C0595b());
    }

    /* renamed from: N */
    public final void m21264N() {
        HttpUtil.m9640w(new C0594a());
    }

    /* renamed from: Q */
    public final void m21263Q() {
        this.f368b = (TextView) findViewById(R.id.tv_privilege_1);
        this.f369c = (TextView) findViewById(R.id.tv_privilege_2);
        this.f370d = (TextView) findViewById(R.id.tv_privilege_3);
        TextView textView = (TextView) findViewById(R.id.tv_privilege_4);
        this.f371e = (RecyclerView) findViewById(R.id.recyclerView);
        this.f373g = (TextView) findViewById(R.id.btn_apply);
        this.f373g.setText("申請成為UP主");
        this.f373g.setVisibility(8);
        this.f373g.setEnabled(false);
        this.f373g.setOnClickListener(this);
        this.f374h = (TextView) findViewById(R.id.tv_what_video_maker);
        this.f374h.setText("什麼是菠蘿UP主？");
        this.f375i = (TextView) findViewById(R.id.tv_video_maker_privilege_hint);
        this.f375i.setText("菠蘿UP主是官方認證的優質視頻發布者，UP主享有特權：");
        this.f376j = (TextView) findViewById(R.id.tv_how_become_video_maker_hint);
        this.f376j.setText("如何成為菠蘿UP主？");
        this.f377k = (TextView) findViewById(R.id.tv_meet_to_conditions_hint);
        this.f377k.setText("滿足以下條件即可申請成為菠蘿UP主");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m21265G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_becocme_video_maker;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21290i(R.mipmap.ic_back_white);
        m21294C();
        m21263Q();
        String string = getString(R.string.str_privilege_1_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), 16, string.length(), 33);
        this.f368b.setText(spannableStringBuilder);
        String string2 = getString(R.string.str_privilege_2_hint);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) string2);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-3041452), 4, 7, 33);
        this.f369c.setText(spannableStringBuilder2);
        String string3 = getString(R.string.str_privilege_3_hint);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) string3);
        spannableStringBuilder3.setSpan(new ForegroundColorSpan(-3041452), 2, string3.length(), 33);
        this.f370d.setText(spannableStringBuilder3);
        this.f371e.setLayoutManager(RecyclerViewUtil.m9212a(this));
        this.f372f = new VideoMakerConditionsAdapter();
        this.f371e.setAdapter(this.f372f);
        m21264N();
    }
}
