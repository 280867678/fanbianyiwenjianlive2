package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.blmvl.blvl.adapter.PayWayAdapter;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.ProductPayBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.v;
import e.c.a.k.w;
import e.f.a.d.f;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* compiled from: PayWayDialog.java */
/* loaded from: classes.dex */
public class j0 extends e.f.a.a.a implements View.OnClickListener, BaseListViewAdapter.a<PayWayBean> {

    /* renamed from: b  reason: collision with root package name */
    public ProductPayBean f8371b;

    /* renamed from: c  reason: collision with root package name */
    public PayWayAdapter f8372c;

    /* renamed from: d  reason: collision with root package name */
    public a f8373d;

    /* renamed from: e  reason: collision with root package name */
    public PayWayBean f8374e;

    /* renamed from: f  reason: collision with root package name */
    public int f8375f;

    /* compiled from: PayWayDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(PayWayBean payWayBean);
    }

    public j0(@NonNull Context context, int i2, ProductPayBean productPayBean) {
        this(context, R.style.SlideDialog);
        this.f8371b = productPayBean;
        this.f8375f = i2;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            ((ImageView) window.findViewById(R.id.img_close)).setOnClickListener(this);
            CustomTextView customTextView = (CustomTextView) window.findViewById(R.id.tv_product_name);
            RecyclerView recyclerView = (RecyclerView) window.findViewById(R.id.rv_product);
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemAnimator(new DefaultItemAnimator());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            this.f8372c = new PayWayAdapter(this.f8375f);
            recyclerView.setAdapter(this.f8372c);
            this.f8372c.setOnItemClickListener(this);
            CustomTextView customTextView2 = (CustomTextView) window.findViewById(R.id.btn_pay);
            int i2 = this.f8375f;
            if (i2 == 2) {
                customTextView2.setBackgroundResource(R.drawable.btn_golden_selector);
                customTextView2.setTextColor(f.a(getContext(), R.color.white));
            } else if (i2 == 1) {
                customTextView2.setBackgroundResource(R.drawable.bg_rectangle_color_fcd935_radius_20_selector);
                customTextView2.setTextColor(f.a(getContext(), R.color.color_1a));
            }
            customTextView2.setOnClickListener(this);
            ProductPayBean productPayBean = this.f8371b;
            if (productPayBean != null) {
                customTextView.setText(String.format("%s%s", "已選擇", productPayBean.getPname()));
                if (!this.f8371b.getPw().isEmpty()) {
                    int size = this.f8371b.getPw().size();
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < size; i3++) {
                        String str = this.f8371b.getPw().get(i3);
                        PayWayBean payWayBean = new PayWayBean();
                        payWayBean.setName(w.c(str));
                        payWayBean.setResId(w.d(str));
                        payWayBean.setCode(str);
                        if (i3 == 0) {
                            this.f8374e = payWayBean;
                            payWayBean.setSelected(true);
                        }
                        arrayList.add(payWayBean);
                    }
                    this.f8372c.addItems(arrayList);
                }
                customTextView2.setText(String.format("%s %s%s", "支付", String.valueOf(this.f8371b.getP()), "元"));
            }
        }
        v.a("BL_DIALOG_PAY_WAY");
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_pay_way;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PayWayBean payWayBean;
        if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.btn_pay) {
            dismiss();
            a aVar = this.f8373d;
            if (aVar != null && (payWayBean = this.f8374e) != null) {
                aVar.a(payWayBean);
            }
        }
    }

    public void a(a aVar) {
        this.f8373d = aVar;
    }

    public void a(View view, PayWayBean payWayBean, int i2) {
        try {
            ArrayList arrayList = (ArrayList) this.f8372c.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    PayWayBean payWayBean2 = (PayWayBean) arrayList.get(i3);
                    if (i3 == i2) {
                        this.f8374e = payWayBean2;
                        payWayBean2.setSelected(true);
                    } else {
                        payWayBean2.setSelected(false);
                    }
                }
                this.f8372c.notifyDataSetChanged();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public j0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
