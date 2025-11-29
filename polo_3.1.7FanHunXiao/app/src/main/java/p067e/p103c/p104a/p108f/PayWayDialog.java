package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.blmvl.blvl.adapter.PayWayAdapter;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.ProductPayBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.PayUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.ColorUtil;

/* renamed from: e.c.a.f.j0 */
/* loaded from: classes.dex */
public class PayWayDialog extends AbsDialog implements View.OnClickListener, BaseListViewAdapter.AbstractC0888a<PayWayBean> {

    /* renamed from: b */
    public ProductPayBean f12785b;

    /* renamed from: c */
    public PayWayAdapter f12786c;

    /* renamed from: d */
    public AbstractC4137a f12787d;

    /* renamed from: e */
    public PayWayBean f12788e;

    /* renamed from: f */
    public int f12789f;

    /* compiled from: PayWayDialog.java */
    /* renamed from: e.c.a.f.j0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4137a {
        /* renamed from: a */
        void mo9804a(PayWayBean payWayBean);
    }

    public PayWayDialog(@NonNull Context context, int i, ProductPayBean productPayBean) {
        this(context, R.style.SlideDialog);
        this.f12785b = productPayBean;
        this.f12789f = i;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null) {
            ((ImageView) window.findViewById(R.id.img_close)).setOnClickListener(this);
            CustomTextView customTextView = (CustomTextView) window.findViewById(R.id.tv_product_name);
            RecyclerView recyclerView = (RecyclerView) window.findViewById(R.id.rv_product);
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemAnimator(new DefaultItemAnimator());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            this.f12786c = new PayWayAdapter(this.f12789f);
            recyclerView.setAdapter(this.f12786c);
            this.f12786c.setOnItemClickListener(this);
            CustomTextView customTextView2 = (CustomTextView) window.findViewById(R.id.btn_pay);
            int i = this.f12789f;
            if (i == 2) {
                customTextView2.setBackgroundResource(R.drawable.btn_golden_selector);
                customTextView2.setTextColor(ColorUtil.m9199a(getContext(), R.color.white));
            } else if (i == 1) {
                customTextView2.setBackgroundResource(R.drawable.bg_rectangle_color_fcd935_radius_20_selector);
                customTextView2.setTextColor(ColorUtil.m9199a(getContext(), R.color.color_1a));
            }
            customTextView2.setOnClickListener(this);
            ProductPayBean productPayBean = this.f12785b;
            if (productPayBean != null) {
                customTextView.setText(String.format("%s%s", "已選擇", productPayBean.getPname()));
                if (!this.f12785b.getPw().isEmpty()) {
                    int size = this.f12785b.getPw().size();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = this.f12785b.getPw().get(i2);
                        PayWayBean payWayBean = new PayWayBean();
                        payWayBean.setName(PayUtil.m9403c(str));
                        payWayBean.setResId(PayUtil.m9402d(str));
                        payWayBean.setCode(str);
                        if (i2 == 0) {
                            this.f12788e = payWayBean;
                            payWayBean.setSelected(true);
                        }
                        arrayList.add(payWayBean);
                    }
                    this.f12786c.addItems(arrayList);
                }
                customTextView2.setText(String.format("%s %s%s", "支付", String.valueOf(this.f12785b.getP()), "元"));
            }
        }
        LogUtil.m9410a("BL_DIALOG_PAY_WAY");
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_pay_way;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PayWayBean payWayBean;
        if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.btn_pay) {
            dismiss();
            AbstractC4137a aVar = this.f12787d;
            if (aVar != null && (payWayBean = this.f12788e) != null) {
                aVar.mo9804a(payWayBean);
            }
        }
    }

    /* renamed from: a */
    public void m9908a(AbstractC4137a aVar) {
        this.f12787d = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, PayWayBean payWayBean, int i) {
        try {
            ArrayList arrayList = (ArrayList) this.f12786c.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    PayWayBean payWayBean2 = (PayWayBean) arrayList.get(i2);
                    if (i2 == i) {
                        this.f12788e = payWayBean2;
                        payWayBean2.setSelected(true);
                    } else {
                        payWayBean2.setSelected(false);
                    }
                }
                this.f12786c.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PayWayDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
