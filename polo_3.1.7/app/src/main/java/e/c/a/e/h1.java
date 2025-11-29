package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.MyTicketBean;
import e.c.a.k.n;
import e.f.a.b.d;
import e.f.a.d.a0;
import me.pzyhe.gdlrup.R;

/* compiled from: MyTicketVHDelegate.java */
/* loaded from: classes.dex */
public class h1 extends d<MyTicketBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8127g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8128h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f8129i;

    public final void b(View view) {
        this.f8127g = (TextView) view.findViewById(R.id.tv_time);
        this.f8128h = (ImageView) view.findViewById(R.id.img_status);
        this.f8129i = (ImageView) view.findViewById(R.id.img_tag);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_my_ticket;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(MyTicketBean myTicketBean, int i2) {
        super.a((h1) myTicketBean, i2);
        if (a0.a(myTicketBean)) {
            if (myTicketBean.getStatus() == 0) {
                this.f8129i.setImageResource(R.mipmap.ic_ticket_tag_blue);
                this.f8128h.setVisibility(8);
            } else if (myTicketBean.getStatus() == 1) {
                this.f8129i.setImageResource(R.mipmap.ic_ticket_tag_gray);
                this.f8128h.setVisibility(0);
                this.f8128h.setImageResource(R.mipmap.ic_ticket_used);
            } else if (myTicketBean.getStatus() == 2) {
                this.f8129i.setImageResource(R.mipmap.ic_ticket_tag_gray);
                this.f8128h.setVisibility(0);
                this.f8128h.setImageResource(R.mipmap.ic_ticket_expired);
            }
            this.f8127g.setText(String.format("%s到期", n.a(myTicketBean.getExpired_str())));
        }
    }
}
