package me.bakumon.library.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import p447g.p448a.p449a.C7631a;
import p447g.p448a.p449a.C7632b;
import p447g.p448a.p449a.p450c.AbstractC7633a;

/* loaded from: classes2.dex */
public class BulletinView extends ViewFlipper implements View.OnClickListener {

    /* renamed from: a */
    private static final int f31548a = C7631a.f29978a;

    /* renamed from: b */
    private static final int f31549b = C7631a.f29979b;

    /* renamed from: c */
    private int f31550c;

    /* renamed from: d */
    private int f31551d;

    /* renamed from: e */
    private int f31552e;

    /* renamed from: f */
    private AbstractC8148a f31553f;

    /* renamed from: me.bakumon.library.view.BulletinView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC8148a {
        /* renamed from: a */
        void mo207a(int i);
    }

    public BulletinView(Context context) {
        super(context);
        this.f31550c = 3000;
        this.f31551d = f31548a;
        this.f31552e = f31549b;
        m208a();
    }

    public BulletinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31550c = 3000;
        int i = f31548a;
        this.f31551d = i;
        int i2 = f31549b;
        this.f31552e = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7632b.f29980a);
        this.f31550c = obtainStyledAttributes.getInt(C7632b.f29982c, 3000);
        this.f31551d = obtainStyledAttributes.getResourceId(C7632b.f29981b, i);
        this.f31552e = obtainStyledAttributes.getResourceId(C7632b.f29983d, i2);
        obtainStyledAttributes.recycle();
        m208a();
    }

    /* renamed from: a */
    private void m208a() {
        setFlipInterval(this.f31550c);
        setInAnimation(AnimationUtils.loadAnimation(getContext(), this.f31551d));
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), this.f31552e));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        AbstractC8148a abstractC8148a = this.f31553f;
        if (abstractC8148a != null) {
            abstractC8148a.mo207a(intValue);
        }
    }

    public void setAdapter(AbstractC7633a abstractC7633a) {
        if (abstractC7633a == null) {
            return;
        }
        for (int i = 0; i < abstractC7633a.m1912a(); i++) {
            View mo1910c = abstractC7633a.mo1910c(i);
            mo1910c.setTag(Integer.valueOf(i));
            addView(mo1910c);
            mo1910c.setOnClickListener(this);
        }
        startFlipping();
    }

    public void setOnBulletinItemClickListener(AbstractC8148a abstractC8148a) {
        this.f31553f = abstractC8148a;
    }
}
