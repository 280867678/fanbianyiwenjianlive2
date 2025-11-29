package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.blmvl.blvl.adapter.GamePayWayAdapter;
import com.blmvl.blvl.bean.GamePayWayBean;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.w;
import e.f.a.d.a0;
import e.f.a.d.f;
import e.f.a.d.v;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* compiled from: GameRechargeWayDialog.java */
/* loaded from: classes.dex */
public class f0 extends e.f.a.a.a implements View.OnClickListener, BaseListViewAdapter.a<PayWayBean> {

    /* renamed from: b  reason: collision with root package name */
    public GameProductBean f8347b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f8348c;

    /* renamed from: d  reason: collision with root package name */
    public CustomTextView f8349d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f8350e;

    /* renamed from: f  reason: collision with root package name */
    public CustomTextView f8351f;

    /* renamed from: g  reason: collision with root package name */
    public GamePayWayAdapter f8352g;

    /* renamed from: h  reason: collision with root package name */
    public PayWayBean f8353h;

    /* renamed from: i  reason: collision with root package name */
    public a f8354i;

    /* compiled from: GameRechargeWayDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(GameProductBean gameProductBean, PayWayBean payWayBean);
    }

    public f0(@NonNull Context context, GameProductBean gameProductBean) {
        this(context, (int) R.style.SlideDialog);
        this.f8347b = gameProductBean;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        try {
            if (a0.a(this.f8347b)) {
                this.f8349d.setText(String.format("%s%s", "已選擇", this.f8347b.getName()));
                if (v.b(this.f8347b.getWay())) {
                    int size = this.f8347b.getWay().size();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < size; i2++) {
                        GamePayWayBean gamePayWayBean = this.f8347b.getWay().get(i2);
                        String payway = gamePayWayBean.getPayway();
                        PayWayBean payWayBean = new PayWayBean();
                        payWayBean.setName(w.b(payway));
                        payWayBean.setResId(w.a(payway));
                        payWayBean.setCode(payway);
                        payWayBean.setTips(gamePayWayBean.getTips());
                        if (i2 == 0) {
                            this.f8353h = payWayBean;
                            payWayBean.setSelected(true);
                        }
                        arrayList.add(payWayBean);
                    }
                    this.f8352g.addItems(arrayList);
                }
                this.f8351f.setText(String.format("%s %s%s", "支付", String.valueOf(this.f8347b.getPrice()), "元"));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    public final void c(Window window) {
        this.f8348c = (ImageView) window.findViewById(R.id.img_close);
        this.f8348c.setOnClickListener(this);
        this.f8349d = (CustomTextView) window.findViewById(R.id.tv_product_name);
        this.f8350e = (RecyclerView) window.findViewById(R.id.rv_product);
        this.f8351f = (CustomTextView) window.findViewById(R.id.btn_pay);
        this.f8350e.setHasFixedSize(true);
        this.f8350e.setItemAnimator(new DefaultItemAnimator());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f8350e.setLayoutManager(linearLayoutManager);
        this.f8351f.setBackgroundResource(R.drawable.bg_rectangle_color_fcd935_radius_20_selector);
        this.f8351f.setTextColor(f.a(getContext(), R.color.color_1a));
        this.f8351f.setOnClickListener(this);
        this.f8352g = new GamePayWayAdapter();
        this.f8350e.setAdapter(this.f8352g);
        this.f8352g.setOnItemClickListener(this);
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
            a aVar = this.f8354i;
            if (aVar != null && (payWayBean = this.f8353h) != null) {
                aVar.a(this.f8347b, payWayBean);
            }
        }
    }

    public void a(View view, PayWayBean payWayBean, int i2) {
        try {
            ArrayList arrayList = (ArrayList) this.f8352g.getItems();
            if (v.b(arrayList)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    PayWayBean payWayBean2 = (PayWayBean) arrayList.get(i3);
                    if (i3 == i2) {
                        this.f8353h = payWayBean2;
                        payWayBean2.setSelected(true);
                    } else {
                        payWayBean2.setSelected(false);
                    }
                }
                this.f8352g.notifyDataSetChanged();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public f0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(a aVar) {
        this.f8354i = aVar;
    }
}
