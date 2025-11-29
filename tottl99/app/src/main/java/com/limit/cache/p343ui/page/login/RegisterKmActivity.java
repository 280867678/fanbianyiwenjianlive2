package com.limit.cache.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.dialog.AbsDialogFragment;
import com.limit.cache.adapter.RightAdapter;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.UpdateBuyEvent;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6520d;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p393d.p394a.AbstractC6883g;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class VipPayTipsDialog extends AbsDialogFragment {

    /* renamed from: a */
    public static final C5401a f20875a = new C5401a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static VipPayTipsDialog f20876b;

    /* renamed from: c */
    private final Context f20877c;

    /* renamed from: d */
    private final AbstractC5402b f20878d;

    /* renamed from: e */
    private RightAdapter f20879e;

    /* renamed from: f */
    private List<? extends MyVipEntity.MyVipInfoEntity> f20880f = new ArrayList();

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$a */
    /* loaded from: classes.dex */
    public static final class C5401a {
        private C5401a() {
        }

        public /* synthetic */ C5401a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final VipPayTipsDialog mo20925a(Context context) {
            C7234l.m30617e(context, C6520d.f24300R);
            if (VipPayTipsDialog.f20876b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f20876b == null) {
                        C5401a c5401a = VipPayTipsDialog.f20875a;
                        VipPayTipsDialog.f20876b = new VipPayTipsDialog(context, null);
                    }
                    C7118r c7118r = C7118r.f26294a;
                }
            }
            return VipPayTipsDialog.f20876b;
        }

        /* renamed from: b */
        public final VipPayTipsDialog mo20926b(Context context, AbstractC5402b abstractC5402b) {
            C7234l.m30617e(context, C6520d.f24300R);
            C7234l.m30617e(abstractC5402b, "onConfirmCallback");
            if (VipPayTipsDialog.f20876b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f20876b == null) {
                        C5401a c5401a = VipPayTipsDialog.f20875a;
                        VipPayTipsDialog.f20876b = new VipPayTipsDialog(context, abstractC5402b);
                    }
                    C7118r c7118r = C7118r.f26294a;
                }
            }
            return VipPayTipsDialog.f20876b;
        }
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$b */
    /* loaded from: classes.dex */
    public interface AbstractC5402b {
        /* renamed from: a */
        void mo20927a();
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$c */
    /* loaded from: classes.dex */
    public static final class C5403c extends AbstractC5445c<MyVipEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5403c(Context context) {
            super((Activity) context, false);
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MyVipEntity myVipEntity) {
            List<MyVipEntity.MyVipInfoEntity> info;
            if (myVipEntity == null || (info = myVipEntity.getInfo()) == null) {
                return;
            }
            VipPayTipsDialog.this.m24116Q(info);
        }
    }

    public VipPayTipsDialog(Context context, AbstractC5402b abstractC5402b) {
        C7234l.m30617e(context, "mContext");
        this.f20877c = context;
        this.f20878d = abstractC5402b;
    }

    /* renamed from: L */
    private final C7118r m24111L() {
        List<MyVipEntity.MyVipInfoEntity> vip_info;
        if (C5354k.m23866f() != null) {
            ConfigEntity m23866f = C5354k.m23866f();
            List<MyVipEntity.MyVipInfoEntity> list = null;
            if ((m23866f == null ? null : m23866f.getVip_info()) != null) {
                ConfigEntity m23866f2 = C5354k.m23866f();
                Integer valueOf = (m23866f2 == null || (vip_info = m23866f2.getVip_info()) == null) ? null : Integer.valueOf(vip_info.size());
                C7234l.m30615c(valueOf);
                if (valueOf.intValue() > 0) {
                    ConfigEntity m23866f3 = C5354k.m23866f();
                    if (m23866f3 != null) {
                        list = m23866f3.getVip_info();
                    }
                    m24116Q(list);
                    return C7118r.f26294a;
                }
            }
        }
        AbstractC6883g<BaseEntity<MyVipEntity>> mo20986E = C5456i.m24297b().mo20986E();
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo20986E.mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5403c(getContext()));
        return C7118r.f26294a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m24114O(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7234l.m30617e(vipPayTipsDialog, "this$0");
        AbstractC5402b abstractC5402b = vipPayTipsDialog.f20878d;
        if (abstractC5402b == null) {
            C5352i.m23805G(vipPayTipsDialog.getContext());
        } else {
            abstractC5402b.mo20927a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m24115P(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7234l.m30617e(vipPayTipsDialog, "this$0");
        vipPayTipsDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public final void m24116Q(List<? extends MyVipEntity.MyVipInfoEntity> list) {
        RightAdapter rightAdapter;
        if ((list == null ? 0 : list.size()) > 4) {
            list = list == null ? null : list.subList(0, 4);
            if (list != null) {
                this.f20880f = list;
            }
            rightAdapter = this.f20879e;
            if (rightAdapter == null) {
                return;
            }
        } else {
            rightAdapter = this.f20879e;
            if (rightAdapter == null) {
                return;
            }
        }
        rightAdapter.setNewData(list);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return false;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.update_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_pay_tips;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View findViewById = findViewById(R.id.btn_open);
        View findViewById2 = findViewById(R.id.ic_close);
        View findViewById3 = findViewById(R.id.rv_right);
        Objects.requireNonNull(findViewById3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) findViewById3;
        final Context context = getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.limit.cache.dialog.VipPayTipsDialog$onActivityCreated$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: v */
            public boolean mo3721v() {
                return false;
            }
        });
        RightAdapter rightAdapter = new RightAdapter();
        this.f20879e = rightAdapter;
        if (rightAdapter != null) {
            rightAdapter.setNewData(this.f20880f);
        }
        recyclerView.setAdapter(this.f20879e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m24114O(VipPayTipsDialog.this, view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m24115P(VipPayTipsDialog.this, view);
            }
        });
        m24111L();
    }

    @AbstractC7775m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        dismissAllowingStateLoss();
        f20876b = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7759c.m32683c().mo26426p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        C7234l.m30617e(window, "window");
        try {
            Object systemService = requireContext().getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(new DisplayMetrics());
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity |= 17;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
