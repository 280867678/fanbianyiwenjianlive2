package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppCenterTitleBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: AppCenterTitleVHDelegate.java */
/* loaded from: classes.dex */
public class r extends d<AppCenterTitleBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8218g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_app_center_title;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8218g = (TextView) view.findViewById(R.id.tv_title);
    }

    public void a(AppCenterTitleBean appCenterTitleBean, int i2) {
        super.a((r) appCenterTitleBean, i2);
        if (appCenterTitleBean != null) {
            try {
                this.f8218g.setText(n.a(appCenterTitleBean.getName()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
