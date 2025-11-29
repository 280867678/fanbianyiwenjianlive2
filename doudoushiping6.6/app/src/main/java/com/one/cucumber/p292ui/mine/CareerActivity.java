package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CareerAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10703i;
import com.one.cucumber.widget.GridItemDecoration;

/* renamed from: com.one.cucumber.ui.mine.CareerActivity */
/* loaded from: classes4.dex */
public class CareerActivity extends BackBaseActivity {

    /* renamed from: d */
    public static final String f32891d = "career";

    /* renamed from: e */
    private RecyclerView f32892e;

    /* renamed from: f */
    private RecyclerView f32893f;

    /* renamed from: g */
    private CareerAdapter f32894g;

    /* renamed from: h */
    private CareerAdapter f32895h;

    /* renamed from: i */
    private C10703i f32896i;

    /* renamed from: j */
    private String f32897j;

    /* renamed from: a */
    public static void m39095a(Activity activity, String str, int i) {
        Intent intent = new Intent(activity, CareerActivity.class);
        intent.putExtra(f32891d, str);
        activity.startActivityForResult(intent, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f32897j = getIntent().getStringExtra(f32891d);
        this.f32896i = new C10703i(this);
        this.f32896i.m36175b(this.f32897j);
        this.f32892e.setLayoutManager(new LinearLayoutManager(this));
        this.f32893f.setLayoutManager(new LinearLayoutManager(this));
        this.f32894g = new CareerAdapter(1);
        this.f32895h = new CareerAdapter(2);
        this.f32892e.setAdapter(this.f32894g);
        this.f32893f.setAdapter(this.f32895h);
        this.f32893f.addItemDecoration(new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dimen_1).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.line).m35332a(true).m35335a());
        this.f32894g.m41999a(new CareerAdapter.AbstractC8640b() { // from class: com.one.cucumber.ui.mine.CareerActivity.1
            @Override // com.one.cucumber.adapter.CareerAdapter.AbstractC8640b
            /* renamed from: a */
            public void mo39089a(String str, int i, int i2) {
                CareerActivity.this.f32895h.m42002a(i2, CareerActivity.this.f32896i.m36180a());
                CareerActivity.this.f32894g.m42003a(i2);
            }
        });
        this.f32895h.m41999a(new CareerAdapter.AbstractC8640b() { // from class: com.one.cucumber.ui.mine.CareerActivity.2
            @Override // com.one.cucumber.adapter.CareerAdapter.AbstractC8640b
            /* renamed from: a */
            public void mo39089a(String str, int i, int i2) {
                CareerActivity.this.m39094a(new Point(i, i2), str);
            }
        });
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.job;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Point c = this.f32896i.m36174c(this.f32897j);
        this.f32894g.m41998a(this.f32896i.m36180a());
        if (c != null) {
            this.f32894g.m42003a(c.x);
            this.f32895h.m42002a(c.x, this.f32896i.m36180a());
            this.f32895h.notifyDataSetChanged();
            return;
        }
        this.f32895h.m42002a(0, this.f32896i.m36180a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39094a(Point point, final String str) {
        final String a = this.f32896i.m36178a(point);
        if (!TextUtils.isEmpty(a)) {
            showWaitingDialog();
            C8940b.m41303c(C8915i.f29223bm).m41250a("job", a).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.CareerActivity.3
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    CareerActivity.this.hideWaitingDialog();
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    l.setJob(a);
                    C10633an.m36595a().m36587a(l);
                    Intent intent = new Intent();
                    intent.putExtra(CareerActivity.f32891d, str);
                    CareerActivity.this.setResult(-1, intent);
                    CareerActivity.this.finish();
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    CareerActivity.this.hideWaitingDialog();
                    C10650ay.m36467a(baseModel2.msg);
                }
            });
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_career;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32892e = (RecyclerView) findViewById(C8607R.C8610id.left_recyclerView);
        this.f32893f = (RecyclerView) findViewById(C8607R.C8610id.right_recyclerView);
    }
}
