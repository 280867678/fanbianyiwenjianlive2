package com.one.cucumber.p292ui.usernotification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.widget.RelativeLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.UserMessageAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UserMessageBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.usernotification.UserMessageActivity */
/* loaded from: classes4.dex */
public class UserMessageActivity extends BackBaseActivity implements AbstractC11542e {

    /* renamed from: d */
    public static final int f34290d = 1;

    /* renamed from: e */
    public static final int f34291e = 2;

    /* renamed from: i */
    private static final int f34292i = 1;

    /* renamed from: f */
    private AbstractC11536j f34293f;

    /* renamed from: g */
    private RecyclerView f34294g;

    /* renamed from: h */
    private RelativeLayout f34295h;

    /* renamed from: j */
    private List<UserMessageBean> f34296j;

    /* renamed from: k */
    private UserMessageAdapter f34297k;

    /* renamed from: m */
    private boolean f34299m;

    /* renamed from: l */
    private boolean f34298l = false;

    /* renamed from: n */
    private int f34300n = 1;

    /* renamed from: o */
    private int f34301o = 1;

    /* renamed from: a */
    public static void m37872a(Context context) {
        if (C10537c.m36867b(context)) {
            context.startActivity(new Intent(context, UserMessageActivity.class));
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f34298l = true;
        this.f34299m = true;
        if (this.f34298l && isLogin()) {
            initView();
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.comment_reply;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        C10633an.m36595a().m36580a(C8911g.f29044ae, false);
        this.f34298l = false;
        this.f34294g.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f34297k = new UserMessageAdapter(this, C8607R.C8611layout.item_user_message_index);
        this.f34294g.setAdapter(this.f34297k);
        this.f34293f.mo33349h();
        this.f34293f.mo33373a((AbstractC11542e) this);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_user_message;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34293f = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f34294g = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_user_message);
        this.f34295h = (RelativeLayout) findViewById(C8607R.C8610id.user_message_empty_view);
    }

    /* renamed from: a */
    private void m37873a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29142aK, 3);
        cucumberParams.addParameter("maxId", Integer.valueOf(i2));
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<UserMessageBean>>() { // from class: com.one.cucumber.ui.usernotification.UserMessageActivity.1
        }.getType(), i));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            int i = message.arg1;
            if (this.f34299m) {
                m37871b(baseModel.result);
            }
            this.f34296j = (ArrayList) baseModel.obj;
            m37874a(i);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (message.arg1 == 1) {
            this.f34293f.mo33366c();
            this.f34295h.setVisibility(0);
            this.f34293f.mo33364c(false);
        } else if (message.arg1 == 2) {
            this.f34293f.mo33363d();
            this.f34293f.mo33368b(false);
        }
        this.f34293f.getLayout().setVisibility(8);
        return false;
    }

    /* renamed from: a */
    private void m37874a(int i) {
        List<UserMessageBean> list = this.f34296j;
        if (list != null) {
            if (list.size() != 0) {
                if (i == 1) {
                    this.f34293f.mo33366c();
                    this.f34297k.setNewData(this.f34296j);
                } else if (i == 2) {
                    this.f34293f.mo33363d();
                    this.f34297k.addData((Collection) this.f34296j);
                }
            } else if (i == 1) {
                this.f34293f.mo33366c();
                this.f34295h.setVisibility(0);
                this.f34293f.getLayout().setVisibility(8);
                this.f34293f.mo33364c(false);
            } else if (i == 2) {
                this.f34293f.mo33363d();
                this.f34293f.mo33368b(false);
            }
        } else if (i == 1) {
            this.f34293f.mo33366c();
            this.f34295h.setVisibility(0);
            this.f34293f.getLayout().setVisibility(8);
            this.f34293f.mo33364c(false);
        } else if (i == 2) {
            this.f34293f.mo33363d();
            this.f34293f.mo33368b(false);
        }
    }

    /* renamed from: c */
    private void m37870c() {
        List<UserMessageBean> list = this.f34296j;
        if (list == null) {
            this.f34293f.mo33363d();
            this.f34293f.mo33368b(false);
        } else if (list.size() > 0) {
            List<UserMessageBean> list2 = this.f34296j;
            m37873a(2, list2.get(list2.size() - 1).getId());
        } else {
            this.f34293f.mo33363d();
            this.f34293f.mo33368b(false);
        }
    }

    /* renamed from: b */
    private void m37871b(String str) {
        try {
            this.f34299m = false;
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f34300n = jSONObject.getInt("switch_discuz_show");
            this.f34301o = jSONObject.getInt("switch_discuz_talk");
            m37869d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m37869d() {
        if (this.f34300n == 0) {
            this.f34295h.setVisibility(0);
            this.f34293f.getLayout().setVisibility(8);
        } else {
            this.f34295h.setVisibility(8);
            this.f34293f.getLayout().setVisibility(0);
        }
        this.f34297k.m41695a(this.f34301o);
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
    public void onLoadMore(AbstractC11536j jVar) {
        m37870c();
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
    public void onRefresh(AbstractC11536j jVar) {
        m37873a(1, -1);
    }
}
