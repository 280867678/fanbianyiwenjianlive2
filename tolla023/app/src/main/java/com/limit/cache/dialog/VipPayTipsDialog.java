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
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6889d;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p397d.p398a.AbstractC7252g;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class VipPayTipsDialog extends AbsDialogFragment {

    /* renamed from: a */
    public static final C5532a f23322a = new C5532a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static VipPayTipsDialog f23323b;

    /* renamed from: c */
    private final Context f23324c;

    /* renamed from: d */
    private final AbstractC5533b f23325d;

    /* renamed from: e */
    private RightAdapter f23326e;

    /* renamed from: f */
    private List<? extends MyVipEntity.MyVipInfoEntity> f23327f = new ArrayList();

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$a */
    /* loaded from: classes.dex */
    public static final class C5532a {
        private C5532a() {
        }

        public /* synthetic */ C5532a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final VipPayTipsDialog m8021a(Context context) {
            C7603l.m1980e(context, C6889d.f27219R);
            if (VipPayTipsDialog.f23323b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f23323b == null) {
                        C5532a c5532a = VipPayTipsDialog.f23322a;
                        VipPayTipsDialog.f23323b = new VipPayTipsDialog(context, null);
                    }
                    C7487r c7487r = C7487r.f29901a;
                }
            }
            return VipPayTipsDialog.f23323b;
        }

        /* renamed from: b */
        public final VipPayTipsDialog m8020b(Context context, AbstractC5533b abstractC5533b) {
            C7603l.m1980e(context, C6889d.f27219R);
            C7603l.m1980e(abstractC5533b, "onConfirmCallback");
            if (VipPayTipsDialog.f23323b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f23323b == null) {
                        C5532a c5532a = VipPayTipsDialog.f23322a;
                        VipPayTipsDialog.f23323b = new VipPayTipsDialog(context, abstractC5533b);
                    }
                    C7487r c7487r = C7487r.f29901a;
                }
            }
            return VipPayTipsDialog.f23323b;
        }
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$b */
    /* loaded from: classes.dex */
    public interface AbstractC5533b {
        /* renamed from: a */
        void mo5711a();
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$c */
    /* loaded from: classes.dex */
    public static final class C5534c extends AbstractC5583c<MyVipEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5534c(Context context) {
            super((Activity) context, false);
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MyVipEntity myVipEntity) {
            List<MyVipEntity.MyVipInfoEntity> info;
            if (myVipEntity == null || (info = myVipEntity.getInfo()) == null) {
                return;
            }
            VipPayTipsDialog.this.m8022V(info);
        }
    }

    public VipPayTipsDialog(Context context, AbstractC5533b abstractC5533b) {
        C7603l.m1980e(context, "mContext");
        this.f23324c = context;
        this.f23325d = abstractC5533b;
    }

    /* renamed from: P */
    private final C7487r m8027P() {
        List<MyVipEntity.MyVipInfoEntity> vip_info;
        if (C5479l.m8256f() != null) {
            ConfigEntity m8256f = C5479l.m8256f();
            List<MyVipEntity.MyVipInfoEntity> list = null;
            if ((m8256f == null ? null : m8256f.getVip_info()) != null) {
                ConfigEntity m8256f2 = C5479l.m8256f();
                Integer valueOf = (m8256f2 == null || (vip_info = m8256f2.getVip_info()) == null) ? null : Integer.valueOf(vip_info.size());
                C7603l.m1982c(valueOf);
                if (valueOf.intValue() > 0) {
                    ConfigEntity m8256f3 = C5479l.m8256f();
                    if (m8256f3 != null) {
                        list = m8256f3.getVip_info();
                    }
                    m8022V(list);
                    return C7487r.f29901a;
                }
            }
        }
        AbstractC7252g<BaseEntity<MyVipEntity>> m7952L = C5594i.m7839b().m7952L();
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7952L.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5534c(getContext()));
        return C7487r.f29901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m8024T(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7603l.m1980e(vipPayTipsDialog, "this$0");
        AbstractC5533b abstractC5533b = vipPayTipsDialog.f23325d;
        if (abstractC5533b == null) {
            C5477j.m8330M(vipPayTipsDialog.getContext());
        } else {
            abstractC5533b.mo5711a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m8023U(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7603l.m1980e(vipPayTipsDialog, "this$0");
        vipPayTipsDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public final void m8022V(List<? extends MyVipEntity.MyVipInfoEntity> list) {
        RightAdapter rightAdapter;
        if ((list == null ? 0 : list.size()) > 4) {
            list = list == null ? null : list.subList(0, 4);
            if (list != null) {
                this.f23327f = list;
            }
            rightAdapter = this.f23326e;
            if (rightAdapter == null) {
                return;
            }
        } else {
            rightAdapter = this.f23326e;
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
            public boolean mo5423v() {
                return false;
            }
        });
        RightAdapter rightAdapter = new RightAdapter();
        this.f23326e = rightAdapter;
        if (rightAdapter != null) {
            rightAdapter.setNewData(this.f23327f);
        }
        recyclerView.setAdapter(this.f23326e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m8024T(VipPayTipsDialog.this, view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m8023U(VipPayTipsDialog.this, view);
            }
        });
        m8027P();
    }

    @AbstractC8178m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        dismissAllowingStateLoss();
        f23323b = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8162c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        C7603l.m1980e(window, "window");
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
