package com.smartcity.commonbase.widget.pagestatus.p330a;

import android.view.View;
import android.view.ViewGroup;
import com.smartcity.commonbase.widget.pagestatus.C6786i;
import com.smartcity.commonbase.widget.pagestatus.LayoutParams;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.e */
/* loaded from: classes2.dex */
public abstract class ViewGroupViewStatusImp implements ViewStatusInterface {

    /* renamed from: e */
    private static final String f34280e = "ViewGroupViewStatusImp";

    /* renamed from: a */
    protected View f34281a;

    /* renamed from: b */
    protected View f34282b;

    /* renamed from: c */
    protected View f34283c;

    /* renamed from: f */
    private int f34284f = -1;

    /* renamed from: g */
    private int f34285g = -1;

    /* renamed from: a */
    protected abstract void mo4935a(ViewGroup.LayoutParams layoutParams);

    @Override // com.smartcity.commonbase.widget.pagestatus.p330a.ViewStatusInterface
    /* renamed from: a */
    public void mo4929a(final View view, final View view2, LayoutParams dVar) {
        this.f34281a = view2;
        this.f34282b = view;
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        View view3 = this.f34283c;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.f34283c = view2;
        if (view2.getTag() == null) {
            if (dVar.f34329k) {
                view2.post(new Runnable() { // from class: com.smartcity.commonbase.widget.pagestatus.a.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        View view4 = ViewGroupViewStatusImp.this.f34281a;
                        View view5 = view2;
                        if (view4 != view5) {
                            ((ViewGroup) view5.getParent()).removeView(view2);
                            return;
                        }
                        if (ViewGroupViewStatusImp.this.f34284f == -1) {
                            int[] c = C6786i.m4882c(view);
                            ViewGroupViewStatusImp.this.f34284f = c[0];
                            ViewGroupViewStatusImp.this.f34285g = c[1];
                        }
                        int width = view2.getWidth();
                        int height = view2.getHeight();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        marginLayoutParams.setMargins((ViewGroupViewStatusImp.this.f34284f - width) / 2, (ViewGroupViewStatusImp.this.f34285g - height) / 2, 0, 0);
                        ViewGroupViewStatusImp.this.mo4935a(marginLayoutParams);
                        view2.setTag(ViewStatusInterface.f34289d);
                        View view6 = view2;
                        view6.setLayoutParams(view6.getLayoutParams());
                        view2.setVisibility(0);
                    }
                });
            } else {
                view2.setPadding(dVar.f34319a, dVar.f34320b, dVar.f34321c, dVar.f34322d);
            }
            if (view2.getId() == -1) {
                view2.setId(View.generateViewId());
            }
            if (view2.getParent() == null) {
                viewGroup.addView(view2);
            }
            mo4936a(view);
            return;
        }
        this.f34283c = view2;
        view2.setVisibility(0);
        mo4936a(view);
    }

    /* renamed from: a */
    public void mo4936a(View view) {
        view.setVisibility(4);
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.p330a.ViewStatusInterface
    /* renamed from: a */
    public void mo4930a() {
        this.f34282b.setVisibility(0);
        this.f34281a.setVisibility(8);
    }
}
