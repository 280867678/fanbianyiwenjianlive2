package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CreateCourseBean;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.z */
/* loaded from: classes.dex */
public class CreateCourseTitleVHDelegate extends VHDelegateImpl<CreateCourseBean> {

    /* renamed from: g */
    public TextView f12709g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_create_course_title;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12709g = (TextView) view.findViewById(R.id.tv_title);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CreateCourseBean createCourseBean, int i) {
        super.mo9233a((CreateCourseTitleVHDelegate) createCourseBean, i);
        if (createCourseBean != null) {
            try {
                this.f12709g.setText(CustomWordUtil.m9462a(createCourseBean.getName()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
