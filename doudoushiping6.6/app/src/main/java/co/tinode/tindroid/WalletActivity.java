package co.tinode.tindroid;

import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.WalletAdapter;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tindroid.presenter.WalletPresenterImpl;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import java.util.List;
import p477jc.mall.p487e.AbstractC18993j;
import p477jc.mall.p488f.AbstractC19001h;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class WalletActivity extends JCCoreBasicActivity implements WalletAdapter.OnWidgetsClickListener, AbstractC19001h {

    /* renamed from: a */
    public RecyclerView f3854a;

    /* renamed from: b */
    public WalletAdapter f3855b;

    /* renamed from: c */
    public View f3856c;

    /* renamed from: d */
    public View f3857d;

    /* renamed from: e */
    public TextView f3858e;

    /* renamed from: f */
    public Toolbar f3859f;

    /* renamed from: g */
    public AbstractC18993j f3860g;

    /* renamed from: h */
    public SkeletonScreen f3861h;

    /* renamed from: co.tinode.tindroid.WalletActivity$3 */
    /* loaded from: classes2.dex */
    public class RunnableC15473 implements Runnable {
        public final /* synthetic */ List val$walletInfoBeanList;

        public RunnableC15473(List list) {
            this.val$walletInfoBeanList = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            WalletAdapter walletAdapter = WalletActivity.this.f3855b;
            List list = this.val$walletInfoBeanList;
            walletAdapter.f3864c.clear();
            if (list != null) {
                walletAdapter.f3864c.addAll(list);
            }
            walletAdapter.notifyDataSetChanged();
        }
    }

    @Override // co.tinode.tindroid.WalletAdapter.OnWidgetsClickListener
    public void OnMyOrderListener(int i) {
        startActivity(new Intent(this, OrderActivity.class));
    }

    @Override // co.tinode.tindroid.WalletAdapter.OnWidgetsClickListener
    public void OnRecordListener(int i) {
        WalletInfoBean a = this.f3855b.m68516a(i);
        Intent intent = new Intent(this, BillActivity.class);
        intent.putExtra("sourceCurrencyId", a.getCurrencyId());
        startActivity(intent);
    }

    @Override // co.tinode.tindroid.WalletAdapter.OnWidgetsClickListener
    public void OnTixianListener(int i) {
        if (JCCoreInterface.getInstance().getJcCoreUserData().isBusPwd()) {
            WalletInfoBean a = this.f3855b.m68516a(i);
            Intent intent = new Intent(this, CashOutActivity.class);
            intent.putExtra("data", a);
            startActivity(intent);
            return;
        }
        startActivity(new Intent(this, PwdNewActivity.class));
    }

    @Override // co.tinode.tindroid.WalletAdapter.OnWidgetsClickListener
    public void OnZhuanhuanListener(int i) {
        if (JCCoreInterface.getInstance().getJcCoreUserData().isBusPwd()) {
            WalletInfoBean a = this.f3855b.m68516a(i);
            Intent intent = new Intent(this, ConvertActivity.class);
            intent.putExtra("data", a);
            startActivity(intent);
            return;
        }
        startActivity(new Intent(this, PwdNewActivity.class));
    }

    /* renamed from: a */
    public void m68517a(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.WalletActivity.2
            @Override // java.lang.Runnable
            public void run() {
                View view;
                int i2 = i;
                if (i2 == 0) {
                    SkeletonScreen skeletonScreen = WalletActivity.this.f3861h;
                    if (skeletonScreen != null) {
                        skeletonScreen.hide();
                    }
                    View view2 = WalletActivity.this.f3857d;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    view = WalletActivity.this.f3856c;
                    if (view == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    WalletActivity walletActivity = WalletActivity.this;
                    SkeletonScreen skeletonScreen2 = walletActivity.f3861h;
                    if (skeletonScreen2 == null) {
                        walletActivity.f3861h = Skeleton.bind(walletActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_wode).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    View view3 = WalletActivity.this.f3857d;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    view = WalletActivity.this.f3856c;
                    if (view == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    View view4 = WalletActivity.this.f3857d;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    SkeletonScreen skeletonScreen3 = WalletActivity.this.f3861h;
                    if (skeletonScreen3 != null) {
                        skeletonScreen3.hide();
                    }
                    view = WalletActivity.this.f3856c;
                    if (view == null) {
                        return;
                    }
                } else if (i2 == 3) {
                    WalletActivity.this.f3856c.setVisibility(0);
                    SkeletonScreen skeletonScreen4 = WalletActivity.this.f3861h;
                    if (skeletonScreen4 != null) {
                        skeletonScreen4.hide();
                    }
                    view = WalletActivity.this.f3857d;
                    if (view == null) {
                        return;
                    }
                } else {
                    return;
                }
                view.setVisibility(8);
            }
        });
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_wallet);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3859f = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("我的");
        this.f3860g = new WalletPresenterImpl(this);
        this.f3856c = findViewById(C1528R.C1531id.jccore_layout_empty);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3857d = findViewById(C1528R.C1531id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3858e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WalletActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WalletActivity walletActivity = WalletActivity.this;
                SkeletonScreen skeletonScreen = walletActivity.f3861h;
                if (skeletonScreen == null) {
                    walletActivity.f3861h = Skeleton.bind(walletActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_order).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                } else {
                    skeletonScreen.show();
                }
                ((WalletPresenterImpl) WalletActivity.this.f3860g).m68479a();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(C1528R.C1531id.recycleVieworder);
        this.f3854a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        WalletAdapter walletAdapter = new WalletAdapter(this, this);
        this.f3855b = walletAdapter;
        this.f3854a.setAdapter(walletAdapter);
        ((WalletPresenterImpl) this.f3860g).m68479a();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        ((WalletPresenterImpl) this.f3860g).m68479a();
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
