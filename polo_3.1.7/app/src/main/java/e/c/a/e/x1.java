package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.SystemNoticeBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: SystemNoticeVHDelegate.java */
/* loaded from: classes.dex */
public class x1 extends d<SystemNoticeBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8287g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8288h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f8289i;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_system_notice_with_img;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8287g = (TextView) view.findViewById(R.id.tv_time);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8289i = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8288h = (TextView) view.findViewById(R.id.tv_content);
        this.f8288h.setAutoLinkMask(15);
    }

    public void a(SystemNoticeBean systemNoticeBean, int i2) {
        super.a((x1) systemNoticeBean, i2);
        if (systemNoticeBean != null) {
            try {
                this.f8287g.setText(n.a(systemNoticeBean.getCreated_at()));
                String a2 = n.a(systemNoticeBean.getDescription());
                String a3 = n.a(systemNoticeBean.getImage());
                if (!TextUtils.isEmpty(a2) && TextUtils.isEmpty(a3)) {
                    this.f8288h.setVisibility(0);
                    this.f8289i.setVisibility(8);
                    this.f8288h.setText(a2);
                } else if (TextUtils.isEmpty(a2) && !TextUtils.isEmpty(a3)) {
                    this.f8288h.setVisibility(8);
                    this.f8289i.setVisibility(0);
                    this.f8289i.setCornerRadius(e.f.a.d.n.a(b(), 5));
                    s.c(b(), a3, this.f8289i);
                } else if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a3)) {
                    this.f8288h.setVisibility(8);
                    this.f8289i.setVisibility(8);
                } else {
                    this.f8288h.setVisibility(0);
                    this.f8289i.setVisibility(0);
                    this.f8289i.setCornerRadius(e.f.a.d.n.a(b(), 5), e.f.a.d.n.a(b(), 5), 0.0f, 0.0f);
                    this.f8288h.setText(a2);
                    s.c(b(), a3, this.f8289i);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
