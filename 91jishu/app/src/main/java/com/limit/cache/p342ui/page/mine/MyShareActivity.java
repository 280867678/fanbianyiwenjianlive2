package com.limit.cache.p342ui.page.mine;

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
import com.blankj.utilcode.util.C3403p;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MyShareAdapter;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.MyShareHistoryEntity;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.limit.cache.dialog.DialogC5436b0;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5537n;
import com.limit.cache.p340h.C5547u;
import com.p481cw.p482x173d658.R;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.MyShareActivity */
/* loaded from: classes.dex */
public final class MyShareActivity extends BaseActivity {

    /* renamed from: u */
    private MyShareAdapter f24093u;

    /* renamed from: v */
    private DialogC5436b0 f24094v;

    /* renamed from: w */
    private MyShareEntity f24095w;

    /* renamed from: x */
    private View f24096x;

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$a */
    /* loaded from: classes.dex */
    public static final class C5927a extends AbstractC5471c<MyShareEntity> {
        C5927a() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MyShareEntity myShareEntity) {
            MyShareActivity.this.m5809a1(myShareEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$b */
    /* loaded from: classes.dex */
    public static final class C5928b extends AbstractC5471c<MyShareHistoryEntity> {
        C5928b() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MyShareHistoryEntity myShareHistoryEntity) {
            MyShareActivity.this.m5811Y0(myShareHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$c */
    /* loaded from: classes.dex */
    public static final class C5929c implements C3403p.AbstractC3405b {
        C5929c() {
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C7261l.m1863e(list, "permissionsGranted");
            MyShareActivity.this.m5813W0();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C7261l.m1863e(list, "permissionsDeniedForever");
            C7261l.m1863e(list2, "permissionsDenied");
            MyShareActivity myShareActivity = MyShareActivity.this;
            C1483z.m20581e(myShareActivity, myShareActivity.getString(R.string.open_camer_hint));
        }
    }

    /* renamed from: J0 */
    private final void m5826J0() {
        MyShareEntity myShareEntity = this.f24095w;
        if (myShareEntity != null) {
            String str = null;
            if (TextUtils.isEmpty(myShareEntity == null ? null : myShareEntity.getPromo_links())) {
                return;
            }
            MyShareEntity myShareEntity2 = this.f24095w;
            if (myShareEntity2 != null) {
                str = myShareEntity2.getPromo_links();
            }
            C1482y.m20596b(str, this);
        }
    }

    /* renamed from: K0 */
    private final C7145r m5825K0() {
        C5482i.m7101b().m7192K0().m2454k(C1477v.m20621f(this)).mo2376d(new C5927a());
        C5482i.m7101b().m7161d().m2454k(C1477v.m20621f(this)).mo2376d(new C5928b());
        return C7145r.f29143a;
    }

    /* renamed from: L0 */
    private final void m5824L0() {
        DialogC5436b0 dialogC5436b0 = new DialogC5436b0(this, 1);
        this.f24094v = dialogC5436b0;
        if (dialogC5436b0 == null) {
            return;
        }
        dialogC5436b0.m7240h(new DialogC5436b0.AbstractC5437a() { // from class: com.limit.cache.ui.page.mine.o
            @Override // com.limit.cache.dialog.DialogC5436b0.AbstractC5437a
            /* renamed from: a */
            public final void mo5708a(String str) {
                MyShareActivity.m5823M0(MyShareActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m5823M0(MyShareActivity myShareActivity, String str) {
        C7261l.m1863e(myShareActivity, "this$0");
        C7261l.m1863e(str, "item");
        myShareActivity.m5814V0(str);
    }

    /* renamed from: N0 */
    private final void m5822N0() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Object systemService = getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        layoutParams.height = (int) (((WindowManager) systemService).getDefaultDisplay().getWidth() * 1.4337662337662338d);
        ((LinearLayout) findViewById(R$id.lly_my_share_head_bg)).setLayoutParams(layoutParams);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        MyShareAdapter myShareAdapter = new MyShareAdapter(R.layout.item_share_number);
        this.f24093u = myShareAdapter;
        recyclerView.setAdapter(myShareAdapter);
    }

    /* renamed from: O0 */
    private final void m5821O0() {
        m5822N0();
        m5820P0();
        m5809a1(this.f24095w);
        m5824L0();
    }

    /* renamed from: P0 */
    private final void m5820P0() {
        ((TextView) findViewById(R$id.tv_my_share_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m5819Q0(MyShareActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_my_share_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m5818R0(MyShareActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m5819Q0(MyShareActivity myShareActivity, View view) {
        C7261l.m1863e(myShareActivity, "this$0");
        myShareActivity.m5826J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5818R0(MyShareActivity myShareActivity, View view) {
        C7261l.m1863e(myShareActivity, "this$0");
        DialogC5436b0 dialogC5436b0 = myShareActivity.f24094v;
        if (dialogC5436b0 == null) {
            return;
        }
        dialogC5436b0.show();
    }

    /* renamed from: V0 */
    private final void m5814V0(String str) {
        if (!C7261l.m1867a(str, getString(R.string.dialog_share_copy))) {
            m5812X0();
            return;
        }
        m5826J0();
        DialogC5436b0 dialogC5436b0 = this.f24094v;
        if (dialogC5436b0 == null) {
            return;
        }
        dialogC5436b0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: W0 */
    public final void m5813W0() {
        View view = this.f24096x;
        C5537n.m6971b(view, this, "limit" + System.currentTimeMillis() + ".png");
        DialogC5436b0 dialogC5436b0 = this.f24094v;
        if (dialogC5436b0 == null) {
            return;
        }
        dialogC5436b0.dismiss();
    }

    /* renamed from: X0 */
    private final void m5812X0() {
        C3403p.m14262x("STORAGE", "CAMERA").m14272n(new C5929c()).m14260z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m5811Y0(MyShareHistoryEntity myShareHistoryEntity) {
        if (myShareHistoryEntity == null || myShareHistoryEntity.getList() == null || myShareHistoryEntity.getList().size() <= 0) {
            ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(8);
            return;
        }
        ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(0);
        List<MyShareHistoryItemEntity> list = myShareHistoryEntity.getList();
        MyShareAdapter myShareAdapter = this.f24093u;
        if (myShareAdapter == null) {
            return;
        }
        myShareAdapter.setNewData(list);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: Z0 */
    private final void m5810Z0() {
        this.f24096x = findViewById(R.id.cly_my_share_save);
        TextView textView = (TextView) findViewById(R$id.iv_my_share_save_code);
        MyShareEntity myShareEntity = this.f24095w;
        String str = null;
        textView.setText(C7261l.m1857k(myShareEntity == null ? null : myShareEntity.getPromo_code(), ""));
        MyShareEntity myShareEntity2 = this.f24095w;
        if (myShareEntity2 != null) {
            str = myShareEntity2.getPromo_links();
        }
        ((ImageView) findViewById(R$id.iv_my_share_save_qr)).setImageBitmap(C5547u.m6943a(C7261l.m1857k(str, ""), 480, 480));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a1 */
    public final void m5809a1(MyShareEntity myShareEntity) {
        if (myShareEntity == null) {
            return;
        }
        C5379k.m7476C(myShareEntity);
        this.f24095w = myShareEntity;
        ((ImageView) findViewById(R$id.iv_my_share_qr)).setImageBitmap(C5547u.m6943a(C7261l.m1857k(myShareEntity.getPromo_links(), ""), 480, 480));
        ((TextView) findViewById(R$id.iv_my_share_hint)).setText(myShareEntity.getPromo_code());
        m5810Z0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_share);
        m14616B0(findViewById(R.id.toolbar));
        this.f24095w = C5379k.m7458l();
        m14617A0().setText(R.string.add_share_hint);
        m5821O0();
        m5825K0();
        C1481x.f6880a.m20602g("mine_my_share");
    }
}
