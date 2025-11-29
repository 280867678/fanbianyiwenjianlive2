package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CommonProblemBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: HelpCenterVHDelegate.java */
/* loaded from: classes.dex */
public class n0 extends d<CommonProblemBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8186g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8187h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8188i;

    public final void b(View view) {
        this.f8186g = (TextView) view.findViewById(R.id.tv_no);
        this.f8187h = (TextView) view.findViewById(R.id.tv_title);
        this.f8188i = (TextView) view.findViewById(R.id.tv_content);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_help_center;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(CommonProblemBean commonProblemBean, int i2) {
        super.a((n0) commonProblemBean, i2);
        if (commonProblemBean != null) {
            try {
                this.f8186g.setText(String.format("Q%s", String.valueOf(i2 + 1)));
                this.f8187h.setText(n.a(commonProblemBean.getQuestion()));
                this.f8188i.setText(n.a(commonProblemBean.getAnswer()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
