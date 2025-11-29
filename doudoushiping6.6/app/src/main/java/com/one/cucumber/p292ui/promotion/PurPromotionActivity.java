package com.one.cucumber.p292ui.promotion;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.PutPromoBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.promotion.PurPromotionActivity */
/* loaded from: classes4.dex */
public class PurPromotionActivity extends BaseActivity {

    /* renamed from: a */
    private static final int f33875a = 1;

    /* renamed from: b */
    private Gloading.Holder f33876b;

    /* renamed from: c */
    private RelativeLayout f33877c;

    /* renamed from: a */
    public static void m38212a(Context context) {
        context.startActivity(new Intent(context, PurPromotionActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f33876b = Gloading.getDefault().wrap(this.f33877c).withRetry(new Runnable() { // from class: com.one.cucumber.ui.promotion.PurPromotionActivity.1
            @Override // java.lang.Runnable
            public void run() {
                PurPromotionActivity.this.m38209b();
            }
        });
        this.f33876b.showLoading();
        m38213a();
        m38209b();
    }

    /* renamed from: a */
    private void m38213a() {
        findViewById(C8607R.C8610id.putpromotion_back).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.promotion.PurPromotionActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PurPromotionActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38209b() {
        new CucumberParams(C8915i.m41417a(1001), C8915i.f29169al).get(new CucumberCallback(this, 1, new TypeToken<ArrayList<PutPromoBean>>() { // from class: com.one.cucumber.ui.promotion.PurPromotionActivity.3
        }.getType()));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            ArrayList<PutPromoBean> arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null) {
                m38210a(arrayList);
                this.f33876b.showLoadSuccess();
                return;
            }
            this.f33876b.showEmpty();
        }
    }

    /* renamed from: a */
    private void m38210a(ArrayList<PutPromoBean> arrayList) {
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.child_promotion_r);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.setAdapter(new PutPromoAdapter(arrayList, getmContext()));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.f33876b.showLoadFailed();
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pur_promotion;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33877c = (RelativeLayout) findViewById(C8607R.C8610id.rl_content);
    }
}
