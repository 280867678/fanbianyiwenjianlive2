package com.slzhibo.library.ui.view.custom;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.model.LeftAnimEntity;
import p067e.slzhibo.library.ui.interfaces.OnAnimPlayListener;

/* renamed from: com.slzhibo.library.ui.view.custom.LeftAnimView */
/* loaded from: classes2.dex */
public abstract class LeftAnimView extends RelativeLayout {

    /* renamed from: b */
    public Context f6059b;

    /* renamed from: d */
    public boolean f6061d;

    /* renamed from: e */
    public LeftAnimEntity f6062e;

    /* renamed from: f */
    public AnimatorSet f6063f;

    /* renamed from: h */
    public OnAnimPlayListener f6065h;

    /* renamed from: c */
    public int f6060c = -1;

    /* renamed from: g */
    public String f6064g = "translationX";

    public LeftAnimView(Context context) {
        super(context);
        m16458a(context);
    }

    /* renamed from: a */
    public void m16459a() {
        OnAnimPlayListener bVar = this.f6065h;
        if (bVar != null) {
            bVar.mo1327a(this);
        }
    }

    /* renamed from: a */
    public abstract void mo16174a(LeftAnimEntity leftAnimEntity);

    /* renamed from: b */
    public void m16457b() {
        AnimatorSet animatorSet = this.f6063f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f6063f.removeAllListeners();
        }
    }

    /* renamed from: b */
    public abstract void mo16170b(Context context);

    /* renamed from: c */
    public void m16456c() {
        if (this.f6065h != null) {
            setRootViewVisibility(0);
            this.f6065h.onStart();
        }
    }

    public void setOnAnimPlayListener(OnAnimPlayListener bVar) {
        this.f6065h = bVar;
    }

    public void setRootViewVisibility(int i) {
        setVisibility(i);
    }

    /* renamed from: a */
    public final void m16458a(Context context) {
        this.f6059b = context;
        this.f6063f = new AnimatorSet();
        mo16170b(context);
    }

    public LeftAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16458a(context);
    }

    public LeftAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m16458a(context);
    }
}
