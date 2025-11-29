package com.limit.cache.p348ui.page.mine;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.blankj.utilcode.util.C3476p;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MyShareAdapter;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.MyShareHistoryEntity;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.limit.cache.dialog.DialogC5553h0;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5680s;
import com.limit.cache.p346h.C5690z;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.MyShareActivity */
/* loaded from: classes.dex */
public final class MyShareActivity extends BaseActivity {

    /* renamed from: u */
    private MyShareAdapter f24741u;

    /* renamed from: v */
    private DialogC5553h0 f24742v;

    /* renamed from: w */
    private MyShareEntity f24743w;

    /* renamed from: x */
    private View f24744x;

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$a */
    /* loaded from: classes.dex */
    public static final class C6220a extends AbstractC5583c<MyShareEntity> {
        C6220a() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MyShareEntity myShareEntity) {
            MyShareActivity.this.m6073k1(myShareEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$b */
    /* loaded from: classes.dex */
    public static final class C6221b extends AbstractC5583c<MyShareHistoryEntity> {
        C6221b() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MyShareHistoryEntity myShareHistoryEntity) {
            MyShareActivity.this.m6075i1(myShareHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$c */
    /* loaded from: classes.dex */
    public static final class C6222c implements C3476p.AbstractC3478b {
        C6222c() {
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C7603l.m1980e(list, "permissionsGranted");
            MyShareActivity.this.m6077g1();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "permissionsDeniedForever");
            C7603l.m1980e(list2, "permissionsDenied");
            MyShareActivity myShareActivity = MyShareActivity.this;
            C1467b0.m21713e(myShareActivity, myShareActivity.getString(R.string.open_camer_hint));
        }
    }

    /* renamed from: T0 */
    private final void m6090T0() {
        MyShareEntity myShareEntity = this.f24743w;
        if (myShareEntity != null) {
            String str = null;
            if (TextUtils.isEmpty(myShareEntity == null ? null : myShareEntity.getPromo_links())) {
                return;
            }
            MyShareEntity myShareEntity2 = this.f24743w;
            if (myShareEntity2 != null) {
                str = myShareEntity2.getPromo_links();
            }
            C1465a0.m21729b(str, this);
        }
    }

    /* renamed from: U0 */
    private final C7487r m6089U0() {
        C5594i.m7839b().m7902g1().m2583k(C1493w.m21634f(this)).mo2505d(new C6220a());
        C5594i.m7839b().m7913d().m2583k(C1493w.m21634f(this)).mo2505d(new C6221b());
        return C7487r.f29901a;
    }

    /* renamed from: V0 */
    private final void m6088V0() {
        DialogC5553h0 dialogC5553h0 = new DialogC5553h0(this, 1);
        this.f24742v = dialogC5553h0;
        if (dialogC5553h0 == null) {
            return;
        }
        dialogC5553h0.m7998h(new DialogC5553h0.AbstractC5554a() { // from class: com.limit.cache.ui.page.mine.o
            @Override // com.limit.cache.dialog.DialogC5553h0.AbstractC5554a
            /* renamed from: a */
            public final void mo5974a(String str) {
                MyShareActivity.m6087W0(MyShareActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6087W0(MyShareActivity myShareActivity, String str) {
        C7603l.m1980e(myShareActivity, "this$0");
        C7603l.m1980e(str, "item");
        myShareActivity.m6078f1(str);
    }

    /* renamed from: X0 */
    private final void m6086X0() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Object systemService = getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        layoutParams.height = (int) (((WindowManager) systemService).getDefaultDisplay().getWidth() * 1.4337662337662338d);
        ((LinearLayout) findViewById(R$id.lly_my_share_head_bg)).setLayoutParams(layoutParams);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        MyShareAdapter myShareAdapter = new MyShareAdapter(R.layout.item_share_number);
        this.f24741u = myShareAdapter;
        recyclerView.setAdapter(myShareAdapter);
    }

    /* renamed from: Y0 */
    private final void m6085Y0() {
        m6086X0();
        m6084Z0();
        m6073k1(this.f24743w);
        m6088V0();
    }

    /* renamed from: Z0 */
    private final void m6084Z0() {
        ((TextView) findViewById(R$id.tv_my_share_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m6083a1(MyShareActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_my_share_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m6082b1(MyShareActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m6083a1(MyShareActivity myShareActivity, View view) {
        C7603l.m1980e(myShareActivity, "this$0");
        myShareActivity.m6090T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m6082b1(MyShareActivity myShareActivity, View view) {
        C7603l.m1980e(myShareActivity, "this$0");
        DialogC5553h0 dialogC5553h0 = myShareActivity.f24742v;
        if (dialogC5553h0 == null) {
            return;
        }
        dialogC5553h0.show();
    }

    /* renamed from: f1 */
    private final void m6078f1(String str) {
        if (!C7603l.m1984a(str, getString(R.string.dialog_share_copy))) {
            m6076h1();
            return;
        }
        m6090T0();
        DialogC5553h0 dialogC5553h0 = this.f24742v;
        if (dialogC5553h0 == null) {
            return;
        }
        dialogC5553h0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: g1 */
    public final void m6077g1() {
        View view = this.f24744x;
        C5680s.m7626b(view, this, "limit" + System.currentTimeMillis() + ".png");
        DialogC5553h0 dialogC5553h0 = this.f24742v;
        if (dialogC5553h0 == null) {
            return;
        }
        dialogC5553h0.dismiss();
    }

    /* renamed from: h1 */
    private final void m6076h1() {
        C3476p.m15173x("STORAGE", "CAMERA").m15183n(new C6222c()).m15171z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public final void m6075i1(MyShareHistoryEntity myShareHistoryEntity) {
        if (myShareHistoryEntity == null || myShareHistoryEntity.getList() == null || myShareHistoryEntity.getList().size() <= 0) {
            ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(8);
            return;
        }
        ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(0);
        List<MyShareHistoryItemEntity> list = myShareHistoryEntity.getList();
        MyShareAdapter myShareAdapter = this.f24741u;
        if (myShareAdapter == null) {
            return;
        }
        myShareAdapter.setNewData(list);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: j1 */
    private final void m6074j1() {
        this.f24744x = findViewById(R.id.cly_my_share_save);
        TextView textView = (TextView) findViewById(R$id.iv_my_share_save_code);
        MyShareEntity myShareEntity = this.f24743w;
        String str = null;
        textView.setText(C7603l.m1974k(myShareEntity == null ? null : myShareEntity.getPromo_code(), ""));
        MyShareEntity myShareEntity2 = this.f24743w;
        if (myShareEntity2 != null) {
            str = myShareEntity2.getPromo_links();
        }
        ((ImageView) findViewById(R$id.iv_my_share_save_qr)).setImageBitmap(C5690z.m7598a(C7603l.m1974k(str, ""), 480, 480));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: k1 */
    public final void m6073k1(MyShareEntity myShareEntity) {
        if (myShareEntity == null) {
            return;
        }
        C5479l.m8269I(myShareEntity);
        this.f24743w = myShareEntity;
        ((ImageView) findViewById(R$id.iv_my_share_qr)).setImageBitmap(C5690z.m7598a(C7603l.m1974k(myShareEntity.getPromo_links(), ""), 480, 480));
        ((TextView) findViewById(R$id.iv_my_share_hint)).setText(myShareEntity.getPromo_code());
        m6074j1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_share);
        m15552L0(findViewById(R.id.toolbar));
        this.f24743w = C5479l.m8247o();
        m15553K0().setText(R.string.add_share_hint);
        m6085Y0();
        m6089U0();
        C1498z.f6887a.m21614g("mine_my_share");
    }
}
