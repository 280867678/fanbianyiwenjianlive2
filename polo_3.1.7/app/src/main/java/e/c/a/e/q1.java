package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: SaoTalkVHDelegate.java */
/* loaded from: classes.dex */
public class q1 extends d<SaoTalkOptionBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8214g;

    public final void b(View view) {
        this.f8214g = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_sao_talk;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(SaoTalkOptionBean saoTalkOptionBean, int i2) {
        super.a((q1) saoTalkOptionBean, i2);
        if (saoTalkOptionBean != null) {
            try {
                this.f8214g.setText(n.a(saoTalkOptionBean.getTips()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
