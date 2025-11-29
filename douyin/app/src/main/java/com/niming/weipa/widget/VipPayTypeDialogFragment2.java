package com.niming.weipa.widget;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.c;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.VipListsModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class VipPayTypeDialogFragment2 extends BaseDialogFragment {
    private VipListsModel A0;
    private boolean B0;
    private boolean C0;
    private float D0;
    private boolean E0;
    b F0;
    private RecyclerView q0;
    private TextView r0;
    private TextView s0;
    private TextView t0;
    private Drawable u0;
    private com.niming.weipa.widget.g.a v0;
    private String w0;
    private String x0;
    private CharSequence y0;
    private List<VipListsModel.PaymentBean> z0;

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f9365a;
        private String e;
        private String f;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9366b = true;

        /* renamed from: c  reason: collision with root package name */
        private boolean f9367c = true;

        /* renamed from: d  reason: collision with root package name */
        private boolean f9368d = true;
        private float g = 0.5f;

        public a a(String str) {
            this.e = str;
            return this;
        }

        public a b(String str) {
            this.f = str;
            return this;
        }

        public a c(boolean z) {
            this.f9368d = z;
            return this;
        }

        public a a(CharSequence charSequence) {
            this.f9365a = charSequence;
            return this;
        }

        public a b(boolean z) {
            this.f9367c = z;
            return this;
        }

        public a a(boolean z) {
            this.f9366b = z;
            return this;
        }

        public a a(float f) {
            this.g = f;
            return this;
        }

        public VipPayTypeDialogFragment2 a() {
            return VipPayTypeDialogFragment2.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2, int i, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static VipPayTypeDialogFragment2 b(a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f9365a);
        bundle.putBoolean("isCancelableOutside", aVar.f9367c);
        bundle.putBoolean("isCancelable", aVar.f9366b);
        bundle.putString("dataListString", aVar.e);
        bundle.putBoolean("isShowBottomCancel", aVar.f9368d);
        bundle.putString("moneyNum", aVar.f);
        VipPayTypeDialogFragment2 vipPayTypeDialogFragment2 = new VipPayTypeDialogFragment2();
        vipPayTypeDialogFragment2.setArguments(bundle);
        return vipPayTypeDialogFragment2;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), VipPayTypeDialogFragment2.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_vip_pay_type;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.D0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.B0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.C0;
    }

    public View o() {
        return this.r0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() != R.id.tv_pay) {
            return;
        }
        if (this.v0.getData().size() == 0) {
            ToastUtils.d("暂无支付方式呢");
            return;
        }
        VipListsModel.PaymentBean paymentBean = null;
        Iterator<VipListsModel.PaymentBean> it = this.v0.getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            VipListsModel.PaymentBean next = it.next();
            if (next.isSelected()) {
                paymentBean = next;
                break;
            }
        }
        if (paymentBean == null) {
            ToastUtils.d("请选择支付方式呢");
            return;
        }
        b bVar = this.F0;
        if (bVar != null) {
            bVar.a(this, this.A0.getId(), paymentBean.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.y0 = bundle.getCharSequence("cancelled");
            this.w0 = bundle.getString("dataListString");
            this.x0 = bundle.getString("moneyNum");
            this.E0 = bundle.getBoolean("isShowBottomCancel", this.E0);
            this.C0 = bundle.getBoolean("isCancelableOutside", true);
            this.B0 = bundle.getBoolean("isCancelable", true);
            this.D0 = bundle.getFloat("dimamount", 0.5f);
        }
        if (!TextUtils.isEmpty(this.w0)) {
            this.A0 = (VipListsModel) g.b(this.w0, VipListsModel.class);
            VipListsModel vipListsModel = this.A0;
            if (vipListsModel != null) {
                this.z0 = vipListsModel.getPayment();
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.r0 = (TextView) view.findViewById(R.id.tv_pay);
        this.s0 = (TextView) view.findViewById(R.id.tvMoneyNum);
        this.t0 = (TextView) view.findViewById(R.id.tvZhiFuJinEr);
        this.r0.setOnClickListener(this);
        this.u0 = c.c(getContext(), R.drawable.shape_pay_item_diveder);
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(getContext(), 1);
        aVar.a(this.u0);
        this.q0.addItemDecoration(aVar);
        this.v0 = new com.niming.weipa.widget.g.a(getContext());
        this.q0.setAdapter(this.v0);
        if (k0.b(this.y0)) {
            this.r0.setText(this.y0);
        }
        if (this.E0) {
            this.r0.setVisibility(0);
        } else {
            this.r0.setVisibility(8);
        }
        List<VipListsModel.PaymentBean> list = this.z0;
        if (!(list == null || list.size() == 0)) {
            this.z0.get(0).setSelected(true);
            this.v0.replaceAll(this.z0);
        }
        TextView textView = this.s0;
        textView.setText(this.x0 + "元");
        this.t0.setText(this.A0.getTitle());
    }

    public VipPayTypeDialogFragment2 a(b bVar) {
        this.F0 = bVar;
        return this;
    }
}
