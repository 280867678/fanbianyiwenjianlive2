package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.MyTicketBean;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.h1 */
/* loaded from: classes.dex */
public class MyTicketVHDelegate extends VHDelegateImpl<MyTicketBean> {

    /* renamed from: g */
    public TextView f12429g;

    /* renamed from: h */
    public ImageView f12430h;

    /* renamed from: i */
    public ImageView f12431i;

    /* renamed from: b */
    public final void m10118b(View view) {
        this.f12429g = (TextView) view.findViewById(R.id.tv_time);
        this.f12430h = (ImageView) view.findViewById(R.id.img_status);
        this.f12431i = (ImageView) view.findViewById(R.id.img_tag);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_my_ticket;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10118b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MyTicketBean myTicketBean, int i) {
        super.mo9233a((MyTicketVHDelegate) myTicketBean, i);
        if (ObjUtil.m9224a(myTicketBean)) {
            if (myTicketBean.getStatus() == 0) {
                this.f12431i.setImageResource(R.mipmap.ic_ticket_tag_blue);
                this.f12430h.setVisibility(8);
            } else if (myTicketBean.getStatus() == 1) {
                this.f12431i.setImageResource(R.mipmap.ic_ticket_tag_gray);
                this.f12430h.setVisibility(0);
                this.f12430h.setImageResource(R.mipmap.ic_ticket_used);
            } else if (myTicketBean.getStatus() == 2) {
                this.f12431i.setImageResource(R.mipmap.ic_ticket_tag_gray);
                this.f12430h.setVisibility(0);
                this.f12430h.setImageResource(R.mipmap.ic_ticket_expired);
            }
            this.f12429g.setText(String.format("%s到期", CustomWordUtil.m9462a(myTicketBean.getExpired_str())));
        }
    }
}
