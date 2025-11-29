package me.bakumon.library.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import p442g.p443a.p444a.C7288a;
import p442g.p443a.p444a.C7289b;
import p442g.p443a.p444a.p445c.AbstractC7290a;

/* loaded from: classes2.dex */
public class BulletinView extends ViewFlipper implements View.OnClickListener {

    /* renamed from: a */
    private static final int f30650a = C7288a.f29219a;

    /* renamed from: b */
    private static final int f30651b = C7288a.f29220b;

    /* renamed from: c */
    private int f30652c;

    /* renamed from: d */
    private int f30653d;

    /* renamed from: e */
    private int f30654e;

    /* renamed from: f */
    private AbstractC7772a f30655f;

    /* renamed from: me.bakumon.library.view.BulletinView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7772a {
        /* renamed from: a */
        void mo207a(int i);
    }

    public BulletinView(Context context) {
        super(context);
        this.f30652c = 3000;
        this.f30653d = f30650a;
        this.f30654e = f30651b;
        m208a();
    }

    public BulletinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30652c = 3000;
        int i = f30650a;
        this.f30653d = i;
        int i2 = f30651b;
        this.f30654e = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7289b.f29221a);
        this.f30652c = obtainStyledAttributes.getInt(C7289b.f29223c, 3000);
        this.f30653d = obtainStyledAttributes.getResourceId(C7289b.f29222b, i);
        this.f30654e = obtainStyledAttributes.getResourceId(C7289b.f29224d, i2);
        obtainStyledAttributes.recycle();
        m208a();
    }

    /* renamed from: a */
    private void m208a() {
        setFlipInterval(this.f30652c);
        setInAnimation(AnimationUtils.loadAnimation(getContext(), this.f30653d));
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), this.f30654e));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        AbstractC7772a abstractC7772a = this.f30655f;
        if (abstractC7772a != null) {
            abstractC7772a.mo207a(intValue);
        }
    }

    public void setAdapter(AbstractC7290a abstractC7290a) {
        if (abstractC7290a == null) {
            return;
        }
        for (int i = 0; i < abstractC7290a.m1795a(); i++) {
            View mo1793c = abstractC7290a.mo1793c(i);
            mo1793c.setTag(Integer.valueOf(i));
            addView(mo1793c);
            mo1793c.setOnClickListener(this);
        }
        startFlipping();
    }

    public void setOnBulletinItemClickListener(AbstractC7772a abstractC7772a) {
        this.f30655f = abstractC7772a;
    }
}
