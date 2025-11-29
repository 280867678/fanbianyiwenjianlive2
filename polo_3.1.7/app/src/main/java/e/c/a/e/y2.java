package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.WithdrawRecordBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.n;
import e.f.a.b.d;
import e.f.a.d.i;
import me.pzyhe.gdlrup.R;

/* compiled from: WithdrawRecordVHDelegate.java */
/* loaded from: classes.dex */
public class y2 extends d<WithdrawRecordBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8301g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8302h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8303i;

    public final void b(View view) {
        this.f8301g = (CustomTextView) view.findViewById(R.id.tv_date);
        this.f8302h = (TextView) view.findViewById(R.id.tv_status);
        this.f8303i = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_withdraw_record;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(WithdrawRecordBean withdrawRecordBean, int i2) {
        super.a((y2) withdrawRecordBean, i2);
        if (withdrawRecordBean != null) {
            try {
                if (!TextUtils.isEmpty(withdrawRecordBean.getCreated_at_str())) {
                    this.f8301g.setText(i.a(withdrawRecordBean.getCreated_at_str()));
                } else {
                    this.f8301g.setText("");
                }
                this.f8302h.setText(n.a(withdrawRecordBean.getStatus_str()));
                if (withdrawRecordBean.getStatus() == 4) {
                    this.f8302h.setTextColor(b().getResources().getColor(R.color.color_ff4a4a));
                } else {
                    this.f8302h.setTextColor(b().getResources().getColor(R.color.color_333));
                }
                this.f8303i.setText(String.valueOf(withdrawRecordBean.getAmount()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
