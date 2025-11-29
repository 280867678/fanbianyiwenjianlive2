package com.smartcity.commonbase.widget.pagestatus;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.smartcity.commonbase.widget.pagestatus.j.a;
import com.smartcity.commonbase.widget.pagestatus.j.b;
import com.smartcity.commonbase.widget.pagestatus.j.c;
import com.smartcity.commonbase.widget.pagestatus.j.d;
import com.smartcity.commonbase.widget.pagestatus.j.f;

/* compiled from: ViewStatusController.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private f f9600a;

    public void a(View view, View view2, d dVar) {
        if (this.f9600a == null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup instanceof RelativeLayout) {
                this.f9600a = new d();
            } else if (viewGroup instanceof LinearLayout) {
                this.f9600a = new c();
            } else if (viewGroup instanceof FrameLayout) {
                this.f9600a = new b();
            } else if (viewGroup instanceof ConstraintLayout) {
                this.f9600a = new a();
            } else if ((viewGroup instanceof ViewPager) || (viewGroup instanceof ScrollView)) {
                throw new RuntimeException("不支持直属父布局为" + viewGroup.getClass().getSimpleName() + "使用PageStatusHelper，解决方案暂为在 binview外套一层布局");
            } else {
                this.f9600a = new b();
            }
        }
        this.f9600a.a(view, view2, dVar);
    }

    public void a() {
        f fVar = this.f9600a;
        if (fVar != null) {
            fVar.a();
        }
    }
}
