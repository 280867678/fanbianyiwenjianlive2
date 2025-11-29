package com.one.cucumber.p292ui.square.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.utils.C10708m;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.one.cucumber.ui.square.detail.SquareDetailActivity */
/* loaded from: classes4.dex */
public class SquareDetailActivity extends BaseCommonActivity {

    /* renamed from: a */
    private PageStatus f34160a;

    /* renamed from: b */
    private String f34161b;

    /* renamed from: c */
    private SquareBean f34162c;

    /* renamed from: a */
    public static void m38010a(Context context, int i) {
        m38008a(context, String.valueOf(i));
    }

    /* renamed from: a */
    public static void m38008a(Context context, String str) {
        Intent intent = new Intent(context, SquareDetailActivity.class);
        intent.putExtra("id", str);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m38009a(Context context, SquareBean squareBean) {
        Intent intent = new Intent(context, SquareDetailActivity.class);
        intent.putExtra("bean", squareBean);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_square_detail;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        C7741b.m43974d(this, (View) null);
        C7741b.m43971f(this);
        m41518l();
        C8967c.m41225a(C8987b.C9017f.C9018a.f29719e);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected boolean mo38007a(@AbstractC0208af Intent intent) {
        if (intent.hasExtra("bean")) {
            this.f34162c = (SquareBean) intent.getSerializableExtra("bean");
            this.f34161b = String.valueOf(this.f34162c.getId());
        } else {
            this.f34161b = intent.getStringExtra("id");
        }
        return super.mo38007a(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        this.f34160a = PageStatus.with(this).backgroundColor(ContextCompat.getColor(this, C8607R.color.dd_page_bg)).retry(new Runnable() { // from class: com.one.cucumber.ui.square.detail.-$$Lambda$SquareDetailActivity$BMVJwfdZtbe4rvVC66Fy7GCq9Ho
            @Override // java.lang.Runnable
            public final void run() {
                SquareDetailActivity.this.m37998n();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    protected void mo37999d() {
        m37998n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m37998n() {
        this.f34160a.showLoading();
        C8940b.m41306a(C8915i.f29342dz, SquareBean.class).m41250a("id", this.f34161b).m41253a(new RequestCallback<SquareBean>() { // from class: com.one.cucumber.ui.square.detail.SquareDetailActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SquareBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    SquareDetailActivity.this.f34162c = baseModel2.dataList.get(0);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                if (SquareDetailActivity.this.f34162c == null) {
                    SquareDetailActivity.this.f34160a.showLoadFailed();
                    return;
                }
                SquareDetailActivity.this.f34160a.hide();
                SquareDetailActivity.this.m37997o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m37997o() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", this.f34162c);
        Fragment c = m38001c(this.f34162c.getType());
        c.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_container, c).commit();
    }

    /* renamed from: c */
    private Fragment m38001c(int i) {
        if (i != 2) {
            if (i != 7) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 10) {
                            return new EssayDetailFragment();
                        }
                        if (i != 11) {
                            return new GraphicDetailFragment();
                        }
                    }
                }
            }
            return new VideoDetailFragment();
        }
        return new GifDetailFragment();
    }
}
