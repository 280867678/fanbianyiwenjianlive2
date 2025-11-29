package com.smartcity.commonbase.widget.pagestatus;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.smartcity.commonbase.widget.pagestatus.p301a.ConstraintLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p301a.FrameLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p301a.LinearLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p301a.RelativeLayoutViewStatusImp;
import com.smartcity.commonbase.widget.pagestatus.p301a.ViewStatusInterface;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.h */
/* loaded from: classes2.dex */
public class ViewStatusController {

    /* renamed from: a */
    private ViewStatusInterface f30697a;

    /* renamed from: a */
    public void m4970a(View view, View view2, LayoutParams dVar) {
        if (this.f30697a == null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup instanceof RelativeLayout) {
                this.f30697a = new RelativeLayoutViewStatusImp();
            } else if (viewGroup instanceof LinearLayout) {
                this.f30697a = new LinearLayoutViewStatusImp();
            } else if (viewGroup instanceof FrameLayout) {
                this.f30697a = new FrameLayoutViewStatusImp();
            } else if (viewGroup instanceof ConstraintLayout) {
                this.f30697a = new ConstraintLayoutViewStatusImp();
            } else if ((viewGroup instanceof ViewPager) || (viewGroup instanceof ScrollView)) {
                throw new RuntimeException("不支持直属父布局为" + viewGroup.getClass().getSimpleName() + "使用PageStatusHelper，解决方案暂为在 binview外套一层布局");
            } else {
                this.f30697a = new FrameLayoutViewStatusImp();
            }
        }
        this.f30697a.mo5013a(view, view2, dVar);
    }

    /* renamed from: a */
    public void m4971a() {
        ViewStatusInterface fVar = this.f30697a;
        if (fVar != null) {
            fVar.mo5014a();
        }
    }
}
