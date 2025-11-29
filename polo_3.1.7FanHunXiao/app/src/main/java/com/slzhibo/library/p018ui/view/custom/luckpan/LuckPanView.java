package com.slzhibo.library.p018ui.view.custom.luckpan;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.custom.luckpan.LuckPanView;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener;

/* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView */
/* loaded from: classes2.dex */
public class LuckPanView extends FrameLayout {

    /* renamed from: b */
    public WheelSurfPanView f6525b;

    /* renamed from: c */
    public ArcProgress f6526c;

    /* renamed from: d */
    public ImageView f6527d;

    /* renamed from: e */
    public ImageView f6528e;

    /* renamed from: f */
    public ImageView f6529f;

    /* renamed from: g */
    public RotateListener f6530g;

    /* renamed from: h */
    public float f6531h;

    /* renamed from: i */
    public float f6532i;

    /* renamed from: j */
    public int f6533j;

    /* renamed from: k */
    public int f6534k;

    /* renamed from: l */
    public int f6535l;

    /* renamed from: m */
    public boolean f6536m;

    /* renamed from: n */
    public List<Integer> f6537n;

    /* renamed from: o */
    public boolean f6538o;

    /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView$a */
    /* loaded from: classes2.dex */
    public class C2404a extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ int f6539b;

        /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView$a$a */
        /* loaded from: classes2.dex */
        public class RunnableC2405a implements Runnable {
            public RunnableC2405a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LuckPanView.this.f6536m = false;
                LuckPanView.this.f6525b.m15922d();
                LuckPanView.this.f6529f.setImageResource(R$drawable.fq_ic_lottery_turntable_start_lottery_word);
                if (LuckPanView.this.f6530g != null) {
                    LuckPanView.this.f6530g.mo3483a(C2404a.this.f6539b, "");
                }
            }
        }

        public C2404a(int i) {
            this.f6539b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            LuckPanView.this.post(new RunnableC2405a());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView$b */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC2406b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public final /* synthetic */ View f6542b;

        /* renamed from: c */
        public final /* synthetic */ float f6543c;

        public ViewTreeObserver$OnGlobalLayoutListenerC2406b(LuckPanView luckPanView, View view, float f) {
            this.f6542b = view;
            this.f6543c = f;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(19)
        public void onGlobalLayout() {
            this.f6542b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            float f = this.f6543c;
            double d = f;
            Double.isNaN(d);
            double d2 = f;
            Double.isNaN(d2);
            Double.isNaN(r1);
            Double.isNaN(r0);
            ViewGroup.LayoutParams layoutParams = this.f6542b.getLayoutParams();
            layoutParams.width = (int) (d * 0.25d);
            layoutParams.height = (int) (((d2 * 0.25d) * r1) / r0);
            this.f6542b.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView$c */
    /* loaded from: classes2.dex */
    public static final class C2407c {

        /* renamed from: b */
        public String[] f6545b;

        /* renamed from: c */
        public String[] f6546c;

        /* renamed from: d */
        public List<Bitmap> f6547d;

        /* renamed from: e */
        public Integer[] f6548e;

        /* renamed from: h */
        public int f6551h;

        /* renamed from: i */
        public List<Integer> f6552i;

        /* renamed from: a */
        public int f6544a = 0;

        /* renamed from: f */
        public Integer f6549f = 0;

        /* renamed from: g */
        public int f6550g = -1;

        /* renamed from: a */
        public final C2407c m15952a() {
            return this;
        }

        /* renamed from: a */
        public final C2407c m15947a(String[] strArr) {
            this.f6546c = strArr;
            return this;
        }

        /* renamed from: b */
        public final C2407c m15943b(String[] strArr) {
            this.f6545b = strArr;
            return this;
        }

        /* renamed from: c */
        public final C2407c m15942c(int i) {
            this.f6544a = i;
            return this;
        }

        /* renamed from: a */
        public final C2407c m15948a(Integer[] numArr) {
            this.f6548e = numArr;
            return this;
        }

        /* renamed from: b */
        public final C2407c m15944b(List<Bitmap> list) {
            this.f6547d = list;
            return this;
        }

        /* renamed from: a */
        public final C2407c m15949a(List<Integer> list) {
            this.f6552i = list;
            return this;
        }

        /* renamed from: b */
        public C2407c m15946b(int i) {
            this.f6550g = i;
            return this;
        }

        /* renamed from: a */
        public C2407c m15951a(int i) {
            this.f6551h = i;
            return this;
        }
    }

    public LuckPanView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(FrameLayout.getDefaultSize(0, i), FrameLayout.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        if (this.f6538o) {
            this.f6538o = false;
            float f = measuredHeight;
            m15961a(this.f6527d, f);
            m15961a(this.f6528e, f);
            m15961a(this.f6529f, f);
        }
        super.onMeasure(i, i2);
    }

    public void setConfig(C2407c cVar) {
        this.f6537n = cVar.f6552i;
        if (cVar.f6548e != null) {
            this.f6525b.setmColors(cVar.f6548e);
        }
        if (cVar.f6545b != null) {
            this.f6525b.setNum(cVar.f6545b);
        }
        if (cVar.f6546c != null) {
            this.f6525b.setName(cVar.f6546c);
        }
        if (cVar.f6549f.intValue() != 0) {
            this.f6525b.setmHuanImgRes(cVar.f6549f);
        }
        if (cVar.f6547d != null) {
            this.f6525b.setmIcons(cVar.f6547d);
        }
        if (cVar.f6549f.intValue() != 0) {
            this.f6525b.setmHuanImgRes(cVar.f6549f);
        }
        if (cVar.f6544a != 0) {
            this.f6525b.setmTypeNum(cVar.f6544a);
        }
        this.f6525b.setBoomStatus(m15958a(cVar.f6552i, cVar.f6550g));
        this.f6525b.setBoomMultiple(cVar.f6551h);
        this.f6525b.m15925b();
    }

    public void setProgress(float f) {
        if (f > 400.0f) {
            f = 400.0f;
        }
        this.f6526c.setProgress(f);
        if (f == 0.0f) {
            this.f6525b.m15926a(false);
            this.f6527d.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_begin);
            this.f6528e.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_red);
        }
    }

    public void setRotateListener(RotateListener cVar) {
        this.f6525b.setRotateListener(cVar);
        this.f6530g = cVar;
    }

    public LuckPanView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m15956b(int i) {
        float f = this.f6531h;
        float f2 = (this.f6535l * 360) + (i * f);
        float f3 = this.f6532i;
        float f4 = (int) ((f2 + f3) - (this.f6533j * f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6527d, "rotation", f3, f4);
        this.f6532i = f4;
        this.f6533j = i;
        ofFloat.setDuration(4000L);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        ofFloat.addListener(new C2404a(i));
        ofFloat.start();
        this.f6536m = true;
    }

    /* renamed from: c */
    public void m15954c() {
        this.f6525b.m15926a(true);
        this.f6527d.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_begin_boom);
        this.f6528e.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_red_boom);
    }

    public LuckPanView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6532i = 0.0f;
        this.f6533j = 0;
        this.f6534k = 9;
        this.f6535l = 5;
        this.f6538o = true;
        m15963a(context);
    }

    /* renamed from: a */
    public final void m15963a(Context context) {
        FrameLayout.inflate(context, R$layout.fq_luck_pan_view, this);
        this.f6525b = (WheelSurfPanView) findViewById(R$id.pan_view);
        this.f6526c = (ArcProgress) findViewById(R$id.arc_progress);
        this.f6527d = (ImageView) findViewById(R$id.iv_start);
        this.f6526c.setMax(400);
        this.f6528e = (ImageView) findViewById(R$id.iv_red);
        this.f6529f = (ImageView) findViewById(R$id.iv_text);
        this.f6527d.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.y1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckPanView.this.m15962a(view);
            }
        });
        double d = this.f6534k;
        Double.isNaN(d);
        this.f6531h = (float) (360.0d / d);
    }

    /* renamed from: b */
    public void m15957b() {
        this.f6532i = 0.0f;
        this.f6533j = 0;
        this.f6527d.setRotation(0.0f);
        setProgress(0.0f);
    }

    /* renamed from: a */
    public /* synthetic */ void m15962a(View view) {
        RotateListener cVar;
        if (!this.f6536m && (cVar = this.f6530g) != null) {
            cVar.mo3484a();
        }
    }

    /* renamed from: a */
    public void m15964a(int i) {
        this.f6525b.m15923c();
        this.f6529f.setImageResource(R$drawable.fq_ic_lottery_turntable_waiting_lottery_word);
        m15956b(m15958a(this.f6537n, i));
    }

    /* renamed from: a */
    public void m15965a() {
        WheelSurfPanView wheelSurfPanView = this.f6525b;
        if (wheelSurfPanView != null) {
            wheelSurfPanView.m15934a();
        }
        if (this.f6530g != null) {
            this.f6530g = null;
        }
    }

    /* renamed from: a */
    public final void m15961a(View view, float f) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2406b(this, view, f));
    }

    /* renamed from: a */
    public final int m15958a(List<Integer> list, int i) {
        return list.indexOf(Integer.valueOf(i));
    }
}
