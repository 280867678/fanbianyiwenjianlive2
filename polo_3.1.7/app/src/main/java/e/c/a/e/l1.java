package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.PromoteIncomeListBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: PromoteIncomeVHDelegate.java */
/* loaded from: classes.dex */
public class l1 extends d<PromoteIncomeListBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8172g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8173h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8174i;

    public final void b(View view) {
        this.f8172g = (TextView) view.findViewById(R.id.tv_name);
        this.f8173h = (CustomTextView) view.findViewById(R.id.tv_date);
        this.f8174i = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_promote_income;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(PromoteIncomeListBean promoteIncomeListBean, int i2) {
        super.a((l1) promoteIncomeListBean, i2);
        if (promoteIncomeListBean != null) {
            try {
                this.f8172g.setText(n.a(promoteIncomeListBean.getNickname()));
                this.f8173h.setText(n.a(promoteIncomeListBean.getCreate_str()));
                this.f8174i.setText(String.format("+%s", n.a(promoteIncomeListBean.getAmount())));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
