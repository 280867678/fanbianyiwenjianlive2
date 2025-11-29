package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CreateCourseBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: CreateCourseTitleVHDelegate.java */
/* loaded from: classes.dex */
public class z extends d<CreateCourseBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8304g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_create_course_title;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8304g = (TextView) view.findViewById(R.id.tv_title);
    }

    public void a(CreateCourseBean createCourseBean, int i2) {
        super.a((z) createCourseBean, i2);
        if (createCourseBean != null) {
            try {
                this.f8304g.setText(n.a(createCourseBean.getName()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
