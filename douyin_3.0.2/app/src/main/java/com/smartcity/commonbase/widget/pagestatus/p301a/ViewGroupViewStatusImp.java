package com.smartcity.commonbase.widget.pagestatus.p301a;

import android.view.View;
import android.view.ViewGroup;
import com.smartcity.commonbase.widget.pagestatus.C5714i;
import com.smartcity.commonbase.widget.pagestatus.LayoutParams;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.e */
/* loaded from: classes2.dex */
public abstract class ViewGroupViewStatusImp implements ViewStatusInterface {

    /* renamed from: e */
    private static final String f30647e = "ViewGroupViewStatusImp";

    /* renamed from: a */
    protected View f30648a;

    /* renamed from: b */
    protected View f30649b;

    /* renamed from: c */
    protected View f30650c;

    /* renamed from: f */
    private int f30651f = -1;

    /* renamed from: g */
    private int f30652g = -1;

    /* renamed from: a */
    protected abstract void mo5019a(ViewGroup.LayoutParams layoutParams);

    @Override // com.smartcity.commonbase.widget.pagestatus.p301a.ViewStatusInterface
    /* renamed from: a */
    public void mo5013a(final View view, final View view2, LayoutParams dVar) {
        this.f30648a = view2;
        this.f30649b = view;
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        View view3 = this.f30650c;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.f30650c = view2;
        if (view2.getTag() == null) {
            if (dVar.f30696k) {
                view2.post(new Runnable() { // from class: com.smartcity.commonbase.widget.pagestatus.a.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        View view4 = ViewGroupViewStatusImp.this.f30648a;
                        View view5 = view2;
                        if (view4 != view5) {
                            ((ViewGroup) view5.getParent()).removeView(view2);
                            return;
                        }
                        if (ViewGroupViewStatusImp.this.f30651f == -1) {
                            int[] c = C5714i.m4966c(view);
                            ViewGroupViewStatusImp.this.f30651f = c[0];
                            ViewGroupViewStatusImp.this.f30652g = c[1];
                        }
                        int width = view2.getWidth();
                        int height = view2.getHeight();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        marginLayoutParams.setMargins((ViewGroupViewStatusImp.this.f30651f - width) / 2, (ViewGroupViewStatusImp.this.f30652g - height) / 2, 0, 0);
                        ViewGroupViewStatusImp.this.mo5019a(marginLayoutParams);
                        view2.setTag(ViewStatusInterface.f30656d);
                        View view6 = view2;
                        view6.setLayoutParams(view6.getLayoutParams());
                        view2.setVisibility(0);
                    }
                });
            } else {
                view2.setPadding(dVar.f30686a, dVar.f30687b, dVar.f30688c, dVar.f30689d);
            }
            if (view2.getId() == -1) {
                view2.setId(View.generateViewId());
            }
            if (view2.getParent() == null) {
                viewGroup.addView(view2);
            }
            mo5020a(view);
            return;
        }
        this.f30650c = view2;
        view2.setVisibility(0);
        mo5020a(view);
    }

    /* renamed from: a */
    public void mo5020a(View view) {
        view.setVisibility(4);
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.p301a.ViewStatusInterface
    /* renamed from: a */
    public void mo5014a() {
        this.f30649b.setVisibility(0);
        this.f30648a.setVisibility(8);
    }
}
