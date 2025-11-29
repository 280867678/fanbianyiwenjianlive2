package com.smartcity.commonbase.widget.pagestatus;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.smartcity.commonbase.widget.pagestatus.p330a.ConstraintLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p330a.FrameLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p330a.LinearLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p330a.RelativeLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p330a.ViewStatusInterface;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.h */
/* loaded from: classes2.dex */
public class ViewStatusController {

    /* renamed from: a */
    private ViewStatusInterface f34330a;

    /* renamed from: a */
    public void m4886a(View view, View view2, LayoutParams dVar) {
        if (this.f34330a == null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup instanceof RelativeLayout) {
                this.f34330a = new RelativeLayoutViewStatusImp();
            } else if (viewGroup instanceof LinearLayout) {
                this.f34330a = new LinearLayoutViewStatusImp();
            } else if (viewGroup instanceof FrameLayout) {
                this.f34330a = new FrameLayoutViewStatusImp();
            } else if (viewGroup instanceof ConstraintLayout) {
                this.f34330a = new ConstraintLayoutViewStatusImp();
            } else if ((viewGroup instanceof ViewPager) || (viewGroup instanceof ScrollView)) {
                throw new RuntimeException("不支持直属父布局为" + viewGroup.getClass().getSimpleName() + "使用PageStatusHelper，解决方案暂为在 binview外套一层布局");
            } else {
                this.f34330a = new FrameLayoutViewStatusImp();
            }
        }
        this.f34330a.mo4929a(view, view2, dVar);
    }

    /* renamed from: a */
    public void m4887a() {
        ViewStatusInterface fVar = this.f34330a;
        if (fVar != null) {
            fVar.mo4930a();
        }
    }
}
