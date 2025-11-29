package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AnimRes;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import com.slzhibo.library.R$anim;
import com.slzhibo.library.R$styleable;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import p067e.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;
import p067e.slzhibo.library.ui.view.widget.marqueen.utli.AnimationListenerAdapter;
import p067e.slzhibo.library.ui.view.widget.marqueen.utli.C5914c;
import p067e.slzhibo.library.ui.view.widget.marqueen.utli.OnItemClickListener;

/* renamed from: com.slzhibo.library.ui.view.widget.marqueen.MarqueeView */
/* loaded from: classes2.dex */
public class MarqueeView<T extends View, E> extends ViewFlipper implements Observer {

    /* renamed from: b */
    public MarqueeFactory<T, E> f8846b;

    /* renamed from: c */
    public final int f8847c;

    /* renamed from: d */
    public final int f8848d;

    /* renamed from: e */
    public OnItemClickListener<T, E> f8849e;

    /* renamed from: f */
    public boolean f8850f;

    /* renamed from: g */
    public final View.OnClickListener f8851g;

    /* renamed from: com.slzhibo.library.ui.view.widget.marqueen.MarqueeView$a */
    /* loaded from: classes2.dex */
    public class C2913a extends AnimationListenerAdapter {

        /* renamed from: com.slzhibo.library.ui.view.widget.marqueen.MarqueeView$a$a */
        /* loaded from: classes2.dex */
        public class RunnableC2914a implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ Animation f8853b;

            public RunnableC2914a(Animation animation) {
                this.f8853b = animation;
            }

            @Override // java.lang.Runnable
            public void run() {
                MarqueeView.this.mo13814a();
                Animation animation = this.f8853b;
                if (animation != null) {
                    animation.setAnimationListener(null);
                }
            }
        }

        public C2913a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MarqueeView.this.post(new RunnableC2914a(animation));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.marqueen.MarqueeView$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2915b implements View.OnClickListener {
        public View$OnClickListenerC2915b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MarqueeView.this.f8849e != null) {
                MarqueeFactory<T, E> aVar = MarqueeView.this.f8846b;
                if (aVar == null || C5914c.m2049a(aVar.m2059a()) || MarqueeView.this.getChildCount() == 0) {
                    MarqueeView.this.f8849e.m2051a(null, null, -1);
                    return;
                }
                int displayedChild = MarqueeView.this.getDisplayedChild();
                MarqueeView.this.f8849e.m2051a(MarqueeView.this.getCurrentView(), MarqueeView.this.f8846b.m2059a().get(displayedChild), displayedChild);
            }
        }
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public void setAnimDuration(long j) {
        if (getInAnimation() != null) {
            getInAnimation().setDuration(j);
        }
        if (getOutAnimation() != null) {
            getOutAnimation().setDuration(j);
        }
    }

    public void setInAndOutAnim(Animation animation, Animation animation2) {
        setInAnimation(animation);
        setOutAnimation(animation2);
    }

    public void setMarqueeFactory(MarqueeFactory<T, E> aVar) {
        this.f8846b = aVar;
        aVar.m2058a((MarqueeView) this);
        mo13814a();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        if (this.f8850f) {
            super.setOnClickListener(onClickListener);
            this.f8850f = false;
            return;
        }
        throw new UnsupportedOperationException("The setOnClickListener method is not supported,please use setOnItemClickListener method.");
    }

    public void setOnItemClickListener(OnItemClickListener<T, E> bVar) {
        this.f8849e = bVar;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null && "UPDATE_DATA".equals(obj.toString())) {
            Animation inAnimation = getInAnimation();
            if (inAnimation == null || !inAnimation.hasStarted()) {
                mo13814a();
            } else {
                inAnimation.setAnimationListener(new C2913a());
            }
        }
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8847c = R$anim.fq_anim_marqueen_in_bottom;
        this.f8848d = R$anim.fq_anim_marqueen_out_top;
        this.f8850f = true;
        this.f8851g = new View$OnClickListenerC2915b();
        m13816a(attributeSet);
    }

    /* renamed from: a */
    public final void m13816a(AttributeSet attributeSet) {
        if (getInAnimation() == null || getOutAnimation() == null) {
            setInAnimation(getContext(), this.f8847c);
            setOutAnimation(getContext(), this.f8848d);
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MarqueeView);
        if (obtainStyledAttributes.hasValue(R$styleable.MarqueeView_marqueeAnimDuration)) {
            long j = obtainStyledAttributes.getInt(R$styleable.MarqueeView_marqueeAnimDuration, -1);
            getInAnimation().setDuration(j);
            getOutAnimation().setDuration(j);
        }
        obtainStyledAttributes.recycle();
        setOnClickListener(this.f8851g);
    }

    public void setInAndOutAnim(@AnimRes int i, @AnimRes int i2) {
        setInAnimation(getContext(), i);
        setOutAnimation(getContext(), i2);
    }

    /* renamed from: a */
    public void mo13814a() {
        try {
            if (getChildCount() > 0) {
                removeAllViews();
            }
            List<T> b = this.f8846b.m2056b();
            for (int i = 0; i < b.size(); i++) {
                addView(b.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
