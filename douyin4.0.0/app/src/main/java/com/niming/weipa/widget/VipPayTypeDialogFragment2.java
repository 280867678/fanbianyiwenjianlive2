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
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.dialog.C5203a;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.widget.p316a.VipPayTypeDialogAdapter;
import com.wechat.gogogo_0423.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class VipPayTypeDialogFragment2 extends BaseDialogFragment {

    /* renamed from: a */
    AbstractC6610b f32958a;

    /* renamed from: b */
    private RecyclerView f32959b;

    /* renamed from: d */
    private TextView f32960d;

    /* renamed from: e */
    private TextView f32961e;

    /* renamed from: f */
    private TextView f32962f;

    /* renamed from: g */
    private Drawable f32963g;

    /* renamed from: h */
    private VipPayTypeDialogAdapter f32964h;

    /* renamed from: i */
    private String f32965i;

    /* renamed from: j */
    private String f32966j;

    /* renamed from: k */
    private CharSequence f32967k;

    /* renamed from: l */
    private List<VipListsModel.PaymentBean> f32968l;

    /* renamed from: m */
    private VipListsModel f32969m;

    /* renamed from: n */
    private boolean f32970n;

    /* renamed from: o */
    private boolean f32971o;

    /* renamed from: p */
    private float f32972p;

    /* renamed from: q */
    private boolean f32973q;

    /* renamed from: com.niming.weipa.widget.VipPayTypeDialogFragment2$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6610b {
        /* renamed from: a */
        void mo6160a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2, int i, String str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_vip_pay_type;
    }

    /* renamed from: a */
    public void m6185a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static VipPayTypeDialogFragment2 m6179b(C6609a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f32974a);
        bundle.putBoolean("isCancelableOutside", aVar.f32976c);
        bundle.putBoolean("isCancelable", aVar.f32975b);
        bundle.putString("dataListString", aVar.f32978e);
        bundle.putBoolean("isShowBottomCancel", aVar.f32977d);
        bundle.putString("moneyNum", aVar.f32979f);
        VipPayTypeDialogFragment2 vipPayTypeDialogFragment2 = new VipPayTypeDialogFragment2();
        vipPayTypeDialogFragment2.setArguments(bundle);
        return vipPayTypeDialogFragment2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32970n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32971o;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f32972p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f32967k = bundle.getCharSequence("cancelled");
            this.f32965i = bundle.getString("dataListString");
            this.f32966j = bundle.getString("moneyNum");
            this.f32973q = bundle.getBoolean("isShowBottomCancel", this.f32973q);
            this.f32971o = bundle.getBoolean("isCancelableOutside", true);
            this.f32970n = bundle.getBoolean("isCancelable", true);
            this.f32972p = bundle.getFloat("dimamount", 0.5f);
        }
        if (!TextUtils.isEmpty(this.f32965i)) {
            this.f32969m = (VipListsModel) JSONUtil.m12169a(this.f32965i, VipListsModel.class);
            VipListsModel vipListsModel = this.f32969m;
            if (vipListsModel != null) {
                this.f32968l = vipListsModel.getPayment();
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32959b = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f32960d = (TextView) view.findViewById(R.id.tv_pay);
        this.f32961e = (TextView) view.findViewById(R.id.tvMoneyNum);
        this.f32962f = (TextView) view.findViewById(R.id.tvZhiFuJinEr);
        this.f32960d.setOnClickListener(this);
        this.f32963g = ContextCompat.m39737a(getContext(), (int) R.drawable.shape_pay_item_diveder);
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(this.f32963g);
        this.f32959b.addItemDecoration(aVar);
        this.f32964h = new VipPayTypeDialogAdapter(getContext());
        this.f32959b.setAdapter(this.f32964h);
        if (ObjectUtils.m30699b(this.f32967k)) {
            this.f32960d.setText(this.f32967k);
        }
        if (this.f32973q) {
            this.f32960d.setVisibility(0);
        } else {
            this.f32960d.setVisibility(8);
        }
        List<VipListsModel.PaymentBean> list = this.f32968l;
        if (!(list == null || list.size() == 0)) {
            this.f32968l.get(0).setSelected(true);
            this.f32964h.replaceAll(this.f32968l);
        }
        TextView textView = this.f32961e;
        textView.setText(this.f32966j + "元");
        this.f32962f.setText(this.f32969m.getTitle());
    }

    /* renamed from: e */
    public View m6176e() {
        return this.f32960d;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() != R.id.tv_pay) {
            return;
        }
        if (this.f32964h.getData().size() == 0) {
            ToastUtils.m30055a("暂无支付方式呢");
            return;
        }
        VipListsModel.PaymentBean paymentBean = null;
        Iterator<VipListsModel.PaymentBean> it = this.f32964h.getData().iterator();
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
            ToastUtils.m30055a("请选择支付方式呢");
            return;
        }
        AbstractC6610b bVar = this.f32958a;
        if (bVar != null) {
            bVar.mo6160a(this, this.f32969m.getId(), paymentBean.getId());
        }
    }

    /* renamed from: a */
    public VipPayTypeDialogFragment2 m6181a(AbstractC6610b bVar) {
        this.f32958a = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.widget.VipPayTypeDialogFragment2$a */
    /* loaded from: classes2.dex */
    public static class C6609a {

        /* renamed from: a */
        private CharSequence f32974a;

        /* renamed from: e */
        private String f32978e;

        /* renamed from: f */
        private String f32979f;

        /* renamed from: b */
        private boolean f32975b = true;

        /* renamed from: c */
        private boolean f32976c = true;

        /* renamed from: d */
        private boolean f32977d = true;

        /* renamed from: g */
        private float f32980g = 0.5f;

        /* renamed from: a */
        public C6609a m6170a(String str) {
            this.f32978e = str;
            return this;
        }

        /* renamed from: b */
        public C6609a m6167b(String str) {
            this.f32979f = str;
            return this;
        }

        /* renamed from: a */
        public C6609a m6169a(boolean z) {
            this.f32977d = z;
            return this;
        }

        /* renamed from: a */
        public C6609a m6171a(CharSequence charSequence) {
            this.f32974a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C6609a m6166b(boolean z) {
            this.f32975b = z;
            return this;
        }

        /* renamed from: c */
        public C6609a m6164c(boolean z) {
            this.f32976c = z;
            return this;
        }

        /* renamed from: a */
        public C6609a m6173a(float f) {
            this.f32980g = f;
            return this;
        }

        /* renamed from: a */
        public VipPayTypeDialogFragment2 m6174a() {
            return VipPayTypeDialogFragment2.m6179b(this);
        }
    }
}
