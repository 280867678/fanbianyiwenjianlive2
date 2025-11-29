package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.blmvl.blvl.adapter.GamePayWayAdapter;
import com.blmvl.blvl.bean.GamePayWayBean;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import java.util.ArrayList;
import p067e.p103c.p104a.p113k.PayUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.ColorUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.f0 */
/* loaded from: classes.dex */
public class GameRechargeWayDialog extends AbsDialog implements View.OnClickListener, BaseListViewAdapter.AbstractC0888a<PayWayBean> {

    /* renamed from: b */
    public GameProductBean f12761b;

    /* renamed from: c */
    public ImageView f12762c;

    /* renamed from: d */
    public CustomTextView f12763d;

    /* renamed from: e */
    public RecyclerView f12764e;

    /* renamed from: f */
    public CustomTextView f12765f;

    /* renamed from: g */
    public GamePayWayAdapter f12766g;

    /* renamed from: h */
    public PayWayBean f12767h;

    /* renamed from: i */
    public AbstractC4129a f12768i;

    /* compiled from: GameRechargeWayDialog.java */
    /* renamed from: e.c.a.f.f0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4129a {
        /* renamed from: a */
        void mo9919a(GameProductBean gameProductBean, PayWayBean payWayBean);
    }

    public GameRechargeWayDialog(@NonNull Context context, GameProductBean gameProductBean) {
        this(context, (int) R.style.SlideDialog);
        this.f12761b = gameProductBean;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9920c(window);
        try {
            if (ObjUtil.m9224a(this.f12761b)) {
                this.f12763d.setText(String.format("%s%s", "已選擇", this.f12761b.getName()));
                if (ListUtil.m9075b(this.f12761b.getWay())) {
                    int size = this.f12761b.getWay().size();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < size; i++) {
                        GamePayWayBean gamePayWayBean = this.f12761b.getWay().get(i);
                        String payway = gamePayWayBean.getPayway();
                        PayWayBean payWayBean = new PayWayBean();
                        payWayBean.setName(PayUtil.m9404b(payway));
                        payWayBean.setResId(PayUtil.m9405a(payway));
                        payWayBean.setCode(payway);
                        payWayBean.setTips(gamePayWayBean.getTips());
                        if (i == 0) {
                            this.f12767h = payWayBean;
                            payWayBean.setSelected(true);
                        }
                        arrayList.add(payWayBean);
                    }
                    this.f12766g.addItems(arrayList);
                }
                this.f12765f.setText(String.format("%s %s%s", "支付", String.valueOf(this.f12761b.getPrice()), "元"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    /* renamed from: c */
    public final void m9920c(Window window) {
        this.f12762c = (ImageView) window.findViewById(R.id.img_close);
        this.f12762c.setOnClickListener(this);
        this.f12763d = (CustomTextView) window.findViewById(R.id.tv_product_name);
        this.f12764e = (RecyclerView) window.findViewById(R.id.rv_product);
        this.f12765f = (CustomTextView) window.findViewById(R.id.btn_pay);
        this.f12764e.setHasFixedSize(true);
        this.f12764e.setItemAnimator(new DefaultItemAnimator());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f12764e.setLayoutManager(linearLayoutManager);
        this.f12765f.setBackgroundResource(R.drawable.bg_rectangle_color_fcd935_radius_20_selector);
        this.f12765f.setTextColor(ColorUtil.m9199a(getContext(), R.color.color_1a));
        this.f12765f.setOnClickListener(this);
        this.f12766g = new GamePayWayAdapter();
        this.f12764e.setAdapter(this.f12766g);
        this.f12766g.setOnItemClickListener(this);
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
            AbstractC4129a aVar = this.f12768i;
            if (aVar != null && (payWayBean = this.f12767h) != null) {
                aVar.mo9919a(this.f12761b, payWayBean);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, PayWayBean payWayBean, int i) {
        try {
            ArrayList arrayList = (ArrayList) this.f12766g.getItems();
            if (ListUtil.m9075b(arrayList)) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    PayWayBean payWayBean2 = (PayWayBean) arrayList.get(i2);
                    if (i2 == i) {
                        this.f12767h = payWayBean2;
                        payWayBean2.setSelected(true);
                    } else {
                        payWayBean2.setSelected(false);
                    }
                }
                this.f12766g.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public GameRechargeWayDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public void m9921a(AbstractC4129a aVar) {
        this.f12768i = aVar;
    }
}
