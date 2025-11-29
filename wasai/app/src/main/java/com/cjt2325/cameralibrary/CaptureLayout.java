package com.cjt2325.cameralibrary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cjt2325.cameralibrary.p261a.CaptureListener;
import com.cjt2325.cameralibrary.p261a.ClickListener;
import com.cjt2325.cameralibrary.p261a.ReturnListener;
import com.cjt2325.cameralibrary.p261a.TypeListener;

/* loaded from: classes.dex */
public class CaptureLayout extends FrameLayout {

    /* renamed from: a */
    private CaptureListener f14387a;

    /* renamed from: b */
    private TypeListener f14388b;

    /* renamed from: c */
    private ReturnListener f14389c;

    /* renamed from: d */
    private ClickListener f14390d;

    /* renamed from: e */
    private ClickListener f14391e;

    /* renamed from: f */
    private CaptureButton f14392f;

    /* renamed from: g */
    private TypeButton f14393g;

    /* renamed from: h */
    private TypeButton f14394h;

    /* renamed from: i */
    private ReturnButton f14395i;

    /* renamed from: j */
    private ImageView f14396j;

    /* renamed from: k */
    private ImageView f14397k;

    /* renamed from: l */
    private TextView f14398l;

    /* renamed from: m */
    private int f14399m;

    /* renamed from: n */
    private int f14400n;

    /* renamed from: o */
    private int f14401o;

    /* renamed from: p */
    private int f14402p;

    /* renamed from: q */
    private int f14403q;

    /* renamed from: r */
    private boolean f14404r;

    public void setTypeLisenter(TypeListener fVar) {
        this.f14388b = fVar;
    }

    public void setCaptureLisenter(CaptureListener aVar) {
        this.f14387a = aVar;
    }

    public void setReturnLisenter(ReturnListener eVar) {
        this.f14389c = eVar;
    }

    public CaptureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CaptureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14402p = 0;
        this.f14403q = 0;
        this.f14404r = true;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        if (getResources().getConfiguration().orientation == 1) {
            this.f14399m = displayMetrics.widthPixels;
        } else {
            this.f14399m = displayMetrics.widthPixels / 2;
        }
        this.f14401o = (int) (this.f14399m / 4.5f);
        int i2 = this.f14401o;
        this.f14400n = i2 + ((i2 / 5) * 2) + 100;
        m10394e();
        m10403a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f14399m, this.f14400n);
    }

    /* renamed from: a */
    public void m10403a() {
        this.f14397k.setVisibility(8);
        this.f14394h.setVisibility(8);
        this.f14393g.setVisibility(8);
    }

    /* renamed from: b */
    public void m10400b() {
        if (this.f14402p != 0) {
            this.f14396j.setVisibility(8);
        } else {
            this.f14395i.setVisibility(8);
        }
        if (this.f14403q != 0) {
            this.f14397k.setVisibility(8);
        }
        this.f14392f.setVisibility(8);
        this.f14394h.setVisibility(0);
        this.f14393g.setVisibility(0);
        this.f14394h.setClickable(false);
        this.f14393g.setClickable(false);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14394h, "translationX", this.f14399m / 4, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f14393g, "translationX", (-this.f14399m) / 4, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.cjt2325.cameralibrary.CaptureLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CaptureLayout.this.f14394h.setClickable(true);
                CaptureLayout.this.f14393g.setClickable(true);
            }
        });
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    /* renamed from: e */
    private void m10394e() {
        setWillNotDraw(false);
        this.f14392f = new CaptureButton(getContext(), this.f14401o);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f14392f.setLayoutParams(layoutParams);
        this.f14392f.setCaptureLisenter(new CaptureListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.2
            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10366a() {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10366a();
                }
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10331a(long j, long j2) {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10331a(j, j2);
                }
                CaptureLayout.this.m10396d();
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: b */
            public void mo10330b() {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10330b();
                }
                CaptureLayout.this.m10396d();
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10332a(long j) {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10332a(j);
                }
                CaptureLayout.this.m10396d();
                CaptureLayout.this.m10400b();
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10333a(float f) {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10333a(f);
                }
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: c */
            public void mo10329c() {
                if (CaptureLayout.this.f14387a != null) {
                    CaptureLayout.this.f14387a.mo10329c();
                }
            }
        });
        this.f14394h = new TypeButton(getContext(), 1, this.f14401o);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 16;
        layoutParams2.setMargins((this.f14399m / 4) - (this.f14401o / 2), 0, 0, 0);
        this.f14394h.setLayoutParams(layoutParams2);
        this.f14394h.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CaptureLayout.this.f14388b != null) {
                    CaptureLayout.this.f14388b.mo10328a();
                }
                CaptureLayout.this.m10396d();
            }
        });
        this.f14393g = new TypeButton(getContext(), 2, this.f14401o);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 21;
        layoutParams3.setMargins(0, 0, (this.f14399m / 4) - (this.f14401o / 2), 0);
        this.f14393g.setLayoutParams(layoutParams3);
        this.f14393g.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CaptureLayout.this.f14388b != null) {
                    CaptureLayout.this.f14388b.mo10327b();
                }
                CaptureLayout.this.m10396d();
            }
        });
        this.f14395i = new ReturnButton(getContext(), (int) (this.f14401o / 2.5f));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.setMargins(this.f14399m / 6, 0, 0, 0);
        this.f14395i.setLayoutParams(layoutParams4);
        this.f14395i.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CaptureLayout.this.f14390d != null) {
                    CaptureLayout.this.f14390d.mo4743a();
                }
            }
        });
        this.f14396j = new ImageView(getContext());
        int i = this.f14401o;
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams((int) (i / 2.5f), (int) (i / 2.5f));
        layoutParams5.gravity = 16;
        layoutParams5.setMargins(this.f14399m / 6, 0, 0, 0);
        this.f14396j.setLayoutParams(layoutParams5);
        this.f14396j.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CaptureLayout.this.f14390d != null) {
                    CaptureLayout.this.f14390d.mo4743a();
                }
            }
        });
        this.f14397k = new ImageView(getContext());
        int i2 = this.f14401o;
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) (i2 / 2.5f), (int) (i2 / 2.5f));
        layoutParams6.gravity = 21;
        layoutParams6.setMargins(0, 0, this.f14399m / 6, 0);
        this.f14397k.setLayoutParams(layoutParams6);
        this.f14397k.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.CaptureLayout.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CaptureLayout.this.f14391e != null) {
                    CaptureLayout.this.f14391e.mo4743a();
                }
            }
        });
        this.f14398l = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams7.gravity = 1;
        layoutParams7.setMargins(0, 0, 0, 0);
        this.f14398l.setText("轻触拍照，长按摄像");
        this.f14398l.setTextColor(-1);
        this.f14398l.setGravity(17);
        this.f14398l.setLayoutParams(layoutParams7);
        addView(this.f14392f);
        addView(this.f14394h);
        addView(this.f14393g);
        addView(this.f14395i);
        addView(this.f14396j);
        addView(this.f14397k);
        addView(this.f14398l);
    }

    /* renamed from: c */
    public void m10398c() {
        this.f14392f.m10326a();
        this.f14394h.setVisibility(8);
        this.f14393g.setVisibility(8);
        this.f14392f.setVisibility(0);
        if (this.f14402p != 0) {
            this.f14396j.setVisibility(0);
        } else {
            this.f14395i.setVisibility(0);
        }
        if (this.f14403q != 0) {
            this.f14397k.setVisibility(0);
        }
    }

    /* renamed from: d */
    public void m10396d() {
        if (this.f14404r) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14398l, "alpha", 1.0f, 0.0f);
            ofFloat.setDuration(500L);
            ofFloat.start();
            this.f14404r = false;
        }
    }

    public void setTextWithAnimation(String str) {
        this.f14398l.setText(str);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14398l, "alpha", 0.0f, 1.0f, 1.0f, 0.0f);
        ofFloat.setDuration(2500L);
        ofFloat.start();
    }

    public void setDuration(int i) {
        this.f14392f.setDuration(i);
    }

    public void setButtonFeatures(int i) {
        this.f14392f.setButtonFeatures(i);
    }

    public void setTip(String str) {
        this.f14398l.setText(str);
    }

    /* renamed from: a */
    public void m10402a(int i, int i2) {
        this.f14402p = i;
        this.f14403q = i2;
        if (this.f14402p != 0) {
            this.f14396j.setImageResource(i);
            this.f14396j.setVisibility(0);
            this.f14395i.setVisibility(8);
        } else {
            this.f14396j.setVisibility(8);
            this.f14395i.setVisibility(0);
        }
        if (this.f14403q != 0) {
            this.f14397k.setImageResource(i2);
            this.f14397k.setVisibility(0);
            return;
        }
        this.f14397k.setVisibility(8);
    }

    public void setLeftClickListener(ClickListener bVar) {
        this.f14390d = bVar;
    }

    public void setRightClickListener(ClickListener bVar) {
        this.f14391e = bVar;
    }
}
