package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.MemberWelfareBean;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MemberWelfareVHDelegate.java */
/* loaded from: classes.dex */
public class d1 extends d<MemberWelfareBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8091g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8092h;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_member_welfare;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8091g = (ImageView) view.findViewById(R.id.img_member_welfare);
        this.f8092h = (TextView) view.findViewById(R.id.tv_member_welfare);
    }

    public void a(MemberWelfareBean memberWelfareBean, int i2) {
        super.a((d1) memberWelfareBean, i2);
        if (memberWelfareBean != null) {
            try {
                s.a(b(), n.a(memberWelfareBean.getImgUrl()), this.f8091g, R.drawable.bg_square_default);
                this.f8092h.setText(n.a(memberWelfareBean.getName()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
