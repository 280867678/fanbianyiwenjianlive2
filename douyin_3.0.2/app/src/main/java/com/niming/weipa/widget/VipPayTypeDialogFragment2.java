package com.niming.weipa.widget;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.dialog.C4798a;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.widget.p287a.VipPayTypeDialogAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public class VipPayTypeDialogFragment2 extends BaseDialogFragment {

    /* renamed from: b */
    AbstractC5551b f29362b;

    /* renamed from: c */
    private RecyclerView f29363c;

    /* renamed from: d */
    private TextView f29364d;

    /* renamed from: e */
    private TextView f29365e;

    /* renamed from: f */
    private TextView f29366f;

    /* renamed from: g */
    private Drawable f29367g;

    /* renamed from: h */
    private VipPayTypeDialogAdapter f29368h;

    /* renamed from: i */
    private String f29369i;

    /* renamed from: j */
    private String f29370j;

    /* renamed from: k */
    private CharSequence f29371k;

    /* renamed from: l */
    private List<VipListsModel.PaymentBean> f29372l;

    /* renamed from: m */
    private VipListsModel f29373m;

    /* renamed from: n */
    private boolean f29374n;

    /* renamed from: o */
    private boolean f29375o;

    /* renamed from: p */
    private float f29376p;

    /* renamed from: q */
    private boolean f29377q;

    /* renamed from: com.niming.weipa.widget.VipPayTypeDialogFragment2$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5551b {
        /* renamed from: a */
        void mo6207a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2, int i, String str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 80;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_vip_pay_type;
    }

    /* renamed from: c */
    public void m6225c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static VipPayTypeDialogFragment2 m6227b(C5550a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f29378a);
        bundle.putBoolean("isCancelableOutside", aVar.f29380c);
        bundle.putBoolean("isCancelable", aVar.f29379b);
        bundle.putString("dataListString", aVar.f29382e);
        bundle.putBoolean("isShowBottomCancel", aVar.f29381d);
        bundle.putString("moneyNum", aVar.f29383f);
        VipPayTypeDialogFragment2 vipPayTypeDialogFragment2 = new VipPayTypeDialogFragment2();
        vipPayTypeDialogFragment2.setArguments(bundle);
        return vipPayTypeDialogFragment2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f29374n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f29375o;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f29376p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f29371k = bundle.getCharSequence("cancelled");
            this.f29369i = bundle.getString("dataListString");
            this.f29370j = bundle.getString("moneyNum");
            this.f29377q = bundle.getBoolean("isShowBottomCancel", this.f29377q);
            this.f29375o = bundle.getBoolean("isCancelableOutside", true);
            this.f29374n = bundle.getBoolean("isCancelable", true);
            this.f29376p = bundle.getFloat("dimamount", 0.5f);
        }
        if (!TextUtils.isEmpty(this.f29369i)) {
            this.f29373m = (VipListsModel) JSONUtil.m9779a(this.f29369i, VipListsModel.class);
            VipListsModel vipListsModel = this.f29373m;
            if (vipListsModel != null) {
                this.f29372l = vipListsModel.getPayment();
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f29363c = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f29364d = (TextView) view.findViewById(R.id.tv_pay);
        this.f29365e = (TextView) view.findViewById(R.id.tvMoneyNum);
        this.f29366f = (TextView) view.findViewById(R.id.tvZhiFuJinEr);
        this.f29364d.setOnClickListener(this);
        this.f29367g = ContextCompat.m35941a(getContext(), (int) R.drawable.shape_pay_item_diveder);
        C4798a aVar = new C4798a(getContext(), 1);
        aVar.m9187a(this.f29367g);
        this.f29363c.m32970a(aVar);
        this.f29368h = new VipPayTypeDialogAdapter(getContext());
        this.f29363c.setAdapter(this.f29368h);
        if (ObjectUtils.m27073b(this.f29371k)) {
            this.f29364d.setText(this.f29371k);
        }
        if (this.f29377q) {
            this.f29364d.setVisibility(0);
        } else {
            this.f29364d.setVisibility(8);
        }
        List<VipListsModel.PaymentBean> list = this.f29372l;
        if (list == null || list.size() != 0) {
            this.f29368h.setData(this.f29372l);
        }
        TextView textView = this.f29365e;
        textView.setText(this.f29370j + "元");
        this.f29366f.setText(this.f29373m.getTitle());
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tv_pay) {
            for (VipListsModel.PaymentBean paymentBean : this.f29368h.getData()) {
                if (paymentBean.isSelected()) {
                    AbstractC5551b bVar = this.f29362b;
                    if (bVar != null) {
                        bVar.mo6207a(this, this.f29373m.getId(), paymentBean.getId());
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public VipPayTypeDialogFragment2 m6228a(AbstractC5551b bVar) {
        this.f29362b = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.widget.VipPayTypeDialogFragment2$a */
    /* loaded from: classes2.dex */
    public static class C5550a {

        /* renamed from: a */
        private CharSequence f29378a;

        /* renamed from: e */
        private String f29382e;

        /* renamed from: f */
        private String f29383f;

        /* renamed from: b */
        private boolean f29379b = true;

        /* renamed from: c */
        private boolean f29380c = true;

        /* renamed from: d */
        private boolean f29381d = true;

        /* renamed from: g */
        private float f29384g = 0.5f;

        /* renamed from: a */
        public C5550a m6217a(String str) {
            this.f29382e = str;
            return this;
        }

        /* renamed from: b */
        public C5550a m6214b(String str) {
            this.f29383f = str;
            return this;
        }

        /* renamed from: a */
        public C5550a m6216a(boolean z) {
            this.f29381d = z;
            return this;
        }

        /* renamed from: a */
        public C5550a m6218a(CharSequence charSequence) {
            this.f29378a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5550a m6213b(boolean z) {
            this.f29379b = z;
            return this;
        }

        /* renamed from: c */
        public C5550a m6211c(boolean z) {
            this.f29380c = z;
            return this;
        }

        /* renamed from: a */
        public C5550a m6220a(float f) {
            this.f29384g = f;
            return this;
        }

        /* renamed from: a */
        public VipPayTypeDialogFragment2 m6221a() {
            return VipPayTypeDialogFragment2.m6227b(this);
        }
    }
}
