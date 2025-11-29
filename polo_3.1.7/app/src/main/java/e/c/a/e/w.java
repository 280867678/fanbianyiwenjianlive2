package e.c.a.e;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blmvl.blvl.bean.ComplaintOptionsBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: ComplaintOptionsVHDelegate.java */
/* loaded from: classes.dex */
public class w extends d<ComplaintOptionsBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8275g;

    /* renamed from: h  reason: collision with root package name */
    public RadioButton f8276h;

    public final void b(View view) {
        this.f8275g = (TextView) view.findViewById(R.id.tv_title);
        this.f8276h = (RadioButton) view.findViewById(R.id.radioButton);
        this.f8276h.setEnabled(false);
        this.f8276h.setFocusable(false);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.layout_complaint_options;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(ComplaintOptionsBean complaintOptionsBean, int i2) {
        super.a((w) complaintOptionsBean, i2);
        if (complaintOptionsBean != null) {
            try {
                this.f8275g.setText(n.a(complaintOptionsBean.getName()));
                this.f8276h.setChecked(complaintOptionsBean.isChecked());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
