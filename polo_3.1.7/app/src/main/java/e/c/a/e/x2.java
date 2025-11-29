package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blmvl.blvl.adapter.WithdrawAccountAdapter;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: WithdrawAccountVHDelegate.java */
/* loaded from: classes.dex */
public class x2 extends d<WithdrawAccountBean> {

    /* renamed from: g  reason: collision with root package name */
    public RadioButton f8290g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8291h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8292i;
    public ImageView j;
    public int k;
    public WithdrawAccountAdapter.a l;

    public x2(int i2, WithdrawAccountAdapter.a aVar) {
        this.k = i2;
        this.l = aVar;
    }

    public final void b(View view) {
        this.f8290g = (RadioButton) view.findViewById(R.id.radioButton);
        this.f8291h = (ImageView) view.findViewById(R.id.icon);
        this.f8292i = (TextView) view.findViewById(R.id.account);
        this.j = (ImageView) view.findViewById(R.id.btn_delete);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x2.this.c(view2);
            }
        });
    }

    public /* synthetic */ void c(View view) {
        if (c() != null) {
            this.l.a(c(), d());
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_withdraw_account;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(WithdrawAccountBean withdrawAccountBean, int i2) {
        super.a((x2) withdrawAccountBean, i2);
        if (withdrawAccountBean != null) {
            try {
                this.f8291h.setImageResource(R.mipmap.icon_bank);
                this.f8292i.setText(n.a(withdrawAccountBean.getAccount()));
                this.f8290g.setChecked(withdrawAccountBean.getId() == this.k);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
