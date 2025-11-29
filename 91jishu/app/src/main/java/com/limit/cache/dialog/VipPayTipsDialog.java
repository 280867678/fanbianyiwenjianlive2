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
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6547d;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p392d.p393a.AbstractC6910g;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class VipPayTipsDialog extends AbsDialogFragment {

    /* renamed from: a */
    public static final C5427a f23028a = new C5427a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static VipPayTipsDialog f23029b;

    /* renamed from: c */
    private final Context f23030c;

    /* renamed from: d */
    private final AbstractC5428b f23031d;

    /* renamed from: e */
    private RightAdapter f23032e;

    /* renamed from: f */
    private List<? extends MyVipEntity.MyVipInfoEntity> f23033f = new ArrayList();

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$a */
    /* loaded from: classes.dex */
    public static final class C5427a {
        private C5427a() {
        }

        public /* synthetic */ C5427a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final VipPayTipsDialog m7258a(Context context) {
            C7261l.m1863e(context, C6547d.f26461R);
            if (VipPayTipsDialog.f23029b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f23029b == null) {
                        C5427a c5427a = VipPayTipsDialog.f23028a;
                        VipPayTipsDialog.f23029b = new VipPayTipsDialog(context, null);
                    }
                    C7145r c7145r = C7145r.f29143a;
                }
            }
            return VipPayTipsDialog.f23029b;
        }

        /* renamed from: b */
        public final VipPayTipsDialog m7257b(Context context, AbstractC5428b abstractC5428b) {
            C7261l.m1863e(context, C6547d.f26461R);
            C7261l.m1863e(abstractC5428b, "onConfirmCallback");
            if (VipPayTipsDialog.f23029b == null) {
                synchronized (VipPayTipsDialog.class) {
                    if (VipPayTipsDialog.f23029b == null) {
                        C5427a c5427a = VipPayTipsDialog.f23028a;
                        VipPayTipsDialog.f23029b = new VipPayTipsDialog(context, abstractC5428b);
                    }
                    C7145r c7145r = C7145r.f29143a;
                }
            }
            return VipPayTipsDialog.f23029b;
        }
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$b */
    /* loaded from: classes.dex */
    public interface AbstractC5428b {
        /* renamed from: a */
        void mo5483a();
    }

    /* renamed from: com.limit.cache.dialog.VipPayTipsDialog$c */
    /* loaded from: classes.dex */
    public static final class C5429c extends AbstractC5471c<MyVipEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5429c(Context context) {
            super((Activity) context, false);
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MyVipEntity myVipEntity) {
            List<MyVipEntity.MyVipInfoEntity> info;
            if (myVipEntity == null || (info = myVipEntity.getInfo()) == null) {
                return;
            }
            VipPayTipsDialog.this.m7259Q(info);
        }
    }

    public VipPayTipsDialog(Context context, AbstractC5428b abstractC5428b) {
        C7261l.m1863e(context, "mContext");
        this.f23030c = context;
        this.f23031d = abstractC5428b;
    }

    /* renamed from: L */
    private final C7145r m7264L() {
        List<MyVipEntity.MyVipInfoEntity> vip_info;
        if (C5379k.m7464f() != null) {
            ConfigEntity m7464f = C5379k.m7464f();
            List<MyVipEntity.MyVipInfoEntity> list = null;
            if ((m7464f == null ? null : m7464f.getVip_info()) != null) {
                ConfigEntity m7464f2 = C5379k.m7464f();
                Integer valueOf = (m7464f2 == null || (vip_info = m7464f2.getVip_info()) == null) ? null : Integer.valueOf(vip_info.size());
                C7261l.m1865c(valueOf);
                if (valueOf.intValue() > 0) {
                    ConfigEntity m7464f3 = C5379k.m7464f();
                    if (m7464f3 != null) {
                        list = m7464f3.getVip_info();
                    }
                    m7259Q(list);
                    return C7145r.f29143a;
                }
            }
        }
        AbstractC6910g<BaseEntity<MyVipEntity>> m7205E = C5482i.m7101b().m7205E();
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7205E.m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5429c(getContext()));
        return C7145r.f29143a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m7261O(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7261l.m1863e(vipPayTipsDialog, "this$0");
        AbstractC5428b abstractC5428b = vipPayTipsDialog.f23031d;
        if (abstractC5428b == null) {
            C5377i.m7531G(vipPayTipsDialog.getContext());
        } else {
            abstractC5428b.mo5483a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m7260P(VipPayTipsDialog vipPayTipsDialog, View view) {
        C7261l.m1863e(vipPayTipsDialog, "this$0");
        vipPayTipsDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public final void m7259Q(List<? extends MyVipEntity.MyVipInfoEntity> list) {
        RightAdapter rightAdapter;
        if ((list == null ? 0 : list.size()) > 4) {
            list = list == null ? null : list.subList(0, 4);
            if (list != null) {
                this.f23033f = list;
            }
            rightAdapter = this.f23032e;
            if (rightAdapter == null) {
                return;
            }
        } else {
            rightAdapter = this.f23032e;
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
            public boolean mo5292v() {
                return false;
            }
        });
        RightAdapter rightAdapter = new RightAdapter();
        this.f23032e = rightAdapter;
        if (rightAdapter != null) {
            rightAdapter.setNewData(this.f23033f);
        }
        recyclerView.setAdapter(this.f23032e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m7261O(VipPayTipsDialog.this, view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPayTipsDialog.m7260P(VipPayTipsDialog.this, view);
            }
        });
        m7264L();
    }

    @AbstractC7802m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        dismissAllowingStateLoss();
        f23029b = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7786c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        C7261l.m1863e(window, "window");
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
