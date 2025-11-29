package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.InviteRecordBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: InviteRecordVHDelegate.java */
/* loaded from: classes.dex */
public class u0 extends d<InviteRecordBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8251g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8252h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8253i;

    public final void b(View view) {
        this.f8251g = (TextView) view.findViewById(R.id.tv_name);
        this.f8252h = (TextView) view.findViewById(R.id.tv_date);
        this.f8253i = (TextView) view.findViewById(R.id.tv_reg_status);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_invite_record;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(InviteRecordBean inviteRecordBean, int i2) {
        super.a((u0) inviteRecordBean, i2);
        if (inviteRecordBean != null) {
            try {
                this.f8251g.setText(n.a(inviteRecordBean.getNickname()));
                this.f8252h.setText(n.a(inviteRecordBean.getRegdate_str()));
                if (inviteRecordBean.getIs_reg() == 1) {
                    this.f8253i.setText(b().getString(R.string.str_registered));
                    this.f8253i.setTextColor(b().getResources().getColor(R.color.color_333));
                } else if (inviteRecordBean.getIs_reg() == 0) {
                    this.f8253i.setText(b().getString(R.string.str_unregistered));
                    this.f8253i.setTextColor(b().getResources().getColor(R.color.color_ff4a4a));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
