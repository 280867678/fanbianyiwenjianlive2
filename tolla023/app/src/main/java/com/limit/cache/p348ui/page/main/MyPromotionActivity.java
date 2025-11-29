package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MyPromoAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.MyPromotionActivity */
/* loaded from: classes.dex */
public final class MyPromotionActivity extends PlayerBaseActivity {

    /* renamed from: u */
    private LoadService<Object> f24451u;

    /* renamed from: v */
    private int f24452v = 1;

    /* renamed from: w */
    private boolean f24453w;

    /* renamed from: x */
    private MyPromoAdapter f24454x;

    /* renamed from: com.limit.cache.ui.page.main.MyPromotionActivity$a */
    /* loaded from: classes.dex */
    public static final class C6077a extends AbstractC5583c<ListEntity<MyShareHistoryItemEntity>> {
        C6077a() {
            super(MyPromotionActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MyShareHistoryItemEntity> listEntity) {
            LoadService loadService = MyPromotionActivity.this.f24451u;
            if (loadService != null) {
                loadService.showSuccess();
            }
            LayoutInflater from = LayoutInflater.from(MyPromotionActivity.this);
            MyPromotionActivity myPromotionActivity = MyPromotionActivity.this;
            int i = R$id.recyclerView;
            boolean z = false;
            View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) ((RecyclerView) myPromotionActivity.findViewById(i)), false);
            MyPromoAdapter myPromoAdapter = (MyPromoAdapter) ((RecyclerView) MyPromotionActivity.this.findViewById(i)).getAdapter();
            if (myPromoAdapter != null) {
                myPromoAdapter.setEmptyView(inflate);
            }
            if (MyPromotionActivity.this.f24452v == 1) {
                ((SmartRefreshLayout) MyPromotionActivity.this.findViewById(R$id.refreshLayout)).m5242w();
            } else {
                ((SmartRefreshLayout) MyPromotionActivity.this.findViewById(R$id.refreshLayout)).m5247r();
            }
            if ((listEntity == null ? null : listEntity.getList()) != null) {
                MyPromotionActivity myPromotionActivity2 = MyPromotionActivity.this;
                if (listEntity.getList().size() < 10) {
                    z = true;
                }
                myPromotionActivity2.f24453w = z;
                ((SmartRefreshLayout) MyPromotionActivity.this.findViewById(R$id.refreshLayout)).m5269I(true ^ MyPromotionActivity.this.f24453w);
                MyPromotionActivity myPromotionActivity3 = MyPromotionActivity.this;
                List<MyShareHistoryItemEntity> list = listEntity.getList();
                C7603l.m1981d(list, "t.list");
                myPromotionActivity3.m6473b1(list);
            }
        }
    }

    /* renamed from: V0 */
    private final void m6479V0() {
        C5594i.m7839b().m7940R(this.f24452v).m2583k(C1493w.m21634f(this)).mo2505d(new C6077a());
    }

    /* renamed from: W0 */
    private final void m6478W0() {
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(new LinearLayoutManager(this));
        MyPromoAdapter myPromoAdapter = new MyPromoAdapter(R.layout.card_put_promo);
        this.f24454x = myPromoAdapter;
        if (myPromoAdapter != null) {
            myPromoAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        }
        int i2 = R$id.refreshLayout;
        ((SmartRefreshLayout) findViewById(i2)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.main.y
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                MyPromotionActivity.m6477X0(MyPromotionActivity.this, abstractC6532f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.page.main.x
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                MyPromotionActivity.m6476Y0(MyPromotionActivity.this, abstractC6532f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6477X0(MyPromotionActivity myPromotionActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(myPromotionActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        myPromotionActivity.f24452v = 1;
        myPromotionActivity.m6479V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m6476Y0(MyPromotionActivity myPromotionActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(myPromotionActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        if (!myPromotionActivity.f24453w) {
            myPromotionActivity.f24452v++;
            myPromotionActivity.m6479V0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public final void m6473b1(List<? extends MyShareHistoryItemEntity> list) {
        if (this.f24452v == 1) {
            MyPromoAdapter myPromoAdapter = this.f24454x;
            if (myPromoAdapter == null) {
                return;
            }
            myPromoAdapter.setNewData(list);
            return;
        }
        MyPromoAdapter myPromoAdapter2 = this.f24454x;
        if (myPromoAdapter2 == null) {
            return;
        }
        myPromoAdapter2.addData((Collection) list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pur_promotion);
        this.f24451u = LoadSir.getDefault().register(findViewById(R.id.refreshLayout));
        m15548P0(getString(R.string.my_promotion));
        m15551M0();
        m6478W0();
        m6479V0();
    }
}
