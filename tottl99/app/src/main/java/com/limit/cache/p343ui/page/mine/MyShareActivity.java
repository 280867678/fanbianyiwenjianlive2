package com.limit.cache.p343ui.page.mine;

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
import com.blankj.utilcode.util.C3385p;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MyShareAdapter;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.MyShareHistoryEntity;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.limit.cache.dialog.DialogC5411c0;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5511n;
import com.limit.cache.p341h.C5521u;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.MyShareActivity */
/* loaded from: classes.dex */
public final class MyShareActivity extends BaseActivity {

    /* renamed from: u */
    private MyShareAdapter f21941u;

    /* renamed from: v */
    private DialogC5411c0 f21942v;

    /* renamed from: w */
    private MyShareEntity f21943w;

    /* renamed from: x */
    private View f21944x;

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$a */
    /* loaded from: classes.dex */
    public static final class C5900a extends AbstractC5445c<MyShareEntity> {
        C5900a() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MyShareEntity myShareEntity) {
            MyShareActivity.this.m25979a1(myShareEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$b */
    /* loaded from: classes.dex */
    public static final class C5901b extends AbstractC5445c<MyShareHistoryEntity> {
        C5901b() {
            super(MyShareActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MyShareHistoryEntity myShareHistoryEntity) {
            MyShareActivity.this.m25977Y0(myShareHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MyShareActivity$c */
    /* loaded from: classes.dex */
    public static final class C5902c implements C3385p.AbstractC3387b {
        C5902c() {
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C7234l.m30617e(list, "permissionsGranted");
            MyShareActivity.this.m25975W0();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C7234l.m30617e(list, "permissionsDeniedForever");
            C7234l.m30617e(list2, "permissionsDenied");
            MyShareActivity myShareActivity = MyShareActivity.this;
            C1465z.m7463e(myShareActivity, myShareActivity.getString(R.string.open_camer_hint));
        }
    }

    /* renamed from: J0 */
    private final void m25962J0() {
        MyShareEntity myShareEntity = this.f21943w;
        if (myShareEntity != null) {
            String str = null;
            if (TextUtils.isEmpty(myShareEntity == null ? null : myShareEntity.getPromo_links())) {
                return;
            }
            MyShareEntity myShareEntity2 = this.f21943w;
            if (myShareEntity2 != null) {
                str = myShareEntity2.getPromo_links();
            }
            C1464y.m7449b(str, this);
        }
    }

    /* renamed from: K0 */
    private final C7118r m25963K0() {
        C5456i.m24297b().mo20999K0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5900a());
        C5456i.m24297b().mo21030d().mo24599k(C1459v.m7424f(this)).mo24598d(new C5901b());
        return C7118r.f26294a;
    }

    /* renamed from: L0 */
    private final void m25964L0() {
        DialogC5411c0 dialogC5411c0 = new DialogC5411c0(this, 1);
        this.f21942v = dialogC5411c0;
        if (dialogC5411c0 == null) {
            return;
        }
        dialogC5411c0.mo20943h(new DialogC5411c0.AbstractC5412a() { // from class: com.limit.cache.ui.page.mine.o
            @Override // com.limit.cache.dialog.DialogC5411c0.AbstractC5412a
            /* renamed from: a */
            public final void mo20945a(String str) {
                MyShareActivity.m25965M0(MyShareActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m25965M0(MyShareActivity myShareActivity, String str) {
        C7234l.m30617e(myShareActivity, "this$0");
        C7234l.m30617e(str, "item");
        myShareActivity.m25974V0(str);
    }

    /* renamed from: N0 */
    private final void m25966N0() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Object systemService = getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        layoutParams.height = (int) (((WindowManager) systemService).getDefaultDisplay().getWidth() * 1.4337662337662338d);
        ((LinearLayout) findViewById(R$id.lly_my_share_head_bg)).setLayoutParams(layoutParams);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        MyShareAdapter myShareAdapter = new MyShareAdapter(R.layout.item_share_number);
        this.f21941u = myShareAdapter;
        recyclerView.setAdapter(myShareAdapter);
    }

    /* renamed from: O0 */
    private final void m25967O0() {
        m25966N0();
        m25968P0();
        m25979a1(this.f21943w);
        m25964L0();
    }

    /* renamed from: P0 */
    private final void m25968P0() {
        ((TextView) findViewById(R$id.tv_my_share_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m25969Q0(MyShareActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_my_share_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyShareActivity.m25970R0(MyShareActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m25969Q0(MyShareActivity myShareActivity, View view) {
        C7234l.m30617e(myShareActivity, "this$0");
        myShareActivity.m25962J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m25970R0(MyShareActivity myShareActivity, View view) {
        C7234l.m30617e(myShareActivity, "this$0");
        DialogC5411c0 dialogC5411c0 = myShareActivity.f21942v;
        if (dialogC5411c0 == null) {
            return;
        }
        dialogC5411c0.show();
    }

    /* renamed from: V0 */
    private final void m25974V0(String str) {
        if (!C7234l.m30613a(str, getString(R.string.dialog_share_copy))) {
            m25976X0();
            return;
        }
        m25962J0();
        DialogC5411c0 dialogC5411c0 = this.f21942v;
        if (dialogC5411c0 == null) {
            return;
        }
        dialogC5411c0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: W0 */
    public final void m25975W0() {
        View view = this.f21944x;
        C5511n.m24470b(view, this, "limit" + System.currentTimeMillis() + ".png");
        DialogC5411c0 dialogC5411c0 = this.f21942v;
        if (dialogC5411c0 == null) {
            return;
        }
        dialogC5411c0.dismiss();
    }

    /* renamed from: X0 */
    private final void m25976X0() {
        C3385p.m15561x("STORAGE", "CAMERA").mo12680n(new C5902c()).mo12681z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m25977Y0(MyShareHistoryEntity myShareHistoryEntity) {
        if (myShareHistoryEntity == null || myShareHistoryEntity.getList() == null || myShareHistoryEntity.getList().size() <= 0) {
            ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(8);
            return;
        }
        ((LinearLayout) findViewById(R$id.lly_my_share_history)).setVisibility(0);
        List<MyShareHistoryItemEntity> list = myShareHistoryEntity.getList();
        MyShareAdapter myShareAdapter = this.f21941u;
        if (myShareAdapter == null) {
            return;
        }
        myShareAdapter.setNewData(list);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: Z0 */
    private final void m25978Z0() {
        this.f21944x = findViewById(R.id.cly_my_share_save);
        TextView textView = (TextView) findViewById(R$id.iv_my_share_save_code);
        MyShareEntity myShareEntity = this.f21943w;
        String str = null;
        textView.setText(C7234l.m30623k(myShareEntity == null ? null : myShareEntity.getPromo_code(), ""));
        MyShareEntity myShareEntity2 = this.f21943w;
        if (myShareEntity2 != null) {
            str = myShareEntity2.getPromo_links();
        }
        ((ImageView) findViewById(R$id.iv_my_share_save_qr)).setImageBitmap(C5521u.m24501a(C7234l.m30623k(str, ""), 480, 480));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a1 */
    public final void m25979a1(MyShareEntity myShareEntity) {
        if (myShareEntity == null) {
            return;
        }
        C5354k.m23858C(myShareEntity);
        this.f21943w = myShareEntity;
        ((ImageView) findViewById(R$id.iv_my_share_qr)).setImageBitmap(C5521u.m24501a(C7234l.m30623k(myShareEntity.getPromo_links(), ""), 480, 480));
        ((TextView) findViewById(R$id.iv_my_share_hint)).setText(myShareEntity.getPromo_code());
        m25978Z0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_share);
        mo12187B0(findViewById(R.id.toolbar));
        this.f21943w = C5354k.m23872l();
        mo12186A0().setText(R.string.add_share_hint);
        m25967O0();
        m25963K0();
        C1463x.f6874a.mo6790g("mine_my_share");
    }
}
