package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.WorkManageActionBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: WorkManageActionVHDelegate.java */
/* loaded from: classes.dex */
public class a3 extends d<WorkManageActionBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8062g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8063h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8064i;

    public final void b(View view) {
        this.f8062g = (ImageView) view.findViewById(R.id.img_type);
        this.f8063h = (TextView) view.findViewById(R.id.tv_title);
        this.f8064i = (TextView) view.findViewById(R.id.tv_desc);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_work_manage_action;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(WorkManageActionBean workManageActionBean, int i2) {
        super.a((a3) workManageActionBean, i2);
        if (workManageActionBean != null) {
            try {
                this.f8062g.setImageResource(workManageActionBean.getIconType());
                this.f8063h.setText(n.a(workManageActionBean.getTitle()));
                this.f8064i.setText(n.a(workManageActionBean.getDesc()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
