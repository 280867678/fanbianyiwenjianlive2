package com.one.cucumber.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.support.p019v4.view.GravityCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.video.p301a.AbstractC10812b;

/* renamed from: com.one.cucumber.video.g */
/* loaded from: classes4.dex */
public class View$OnClickListenerC10827g extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    private static final int f36879a = Color.parseColor("#33FFFFFF");

    /* renamed from: b */
    private static final int f36880b = Color.parseColor("#00000000");

    /* renamed from: c */
    private static final long f36881c = 300;

    /* renamed from: d */
    private final Context f36882d;

    /* renamed from: e */
    private View f36883e;

    /* renamed from: f */
    private ViewGroup f36884f;

    /* renamed from: g */
    private ImageView f36885g;

    /* renamed from: h */
    private TextView f36886h;

    /* renamed from: i */
    private Animation f36887i;

    /* renamed from: j */
    private TextView f36888j;

    /* renamed from: k */
    private final AbstractC10812b f36889k;

    public View$OnClickListenerC10827g(Context context, AbstractC10812b bVar) {
        super(context);
        this.f36882d = context;
        this.f36887i = AnimationUtils.loadAnimation(this.f36882d, C8607R.C8608anim.anim_capture_success);
        this.f36889k = bVar;
        m35668a(context);
    }

    /* renamed from: a */
    public void m35668a(Context context) {
        View inflate = LinearLayout.inflate(context, C8607R.C8611layout.layout_video_capture_success, null);
        setWidth(-1);
        setHeight(-1);
        setContentView(inflate);
        setBackgroundDrawable(null);
        m35663b(inflate);
        m35664b();
    }

    /* renamed from: b */
    private void m35663b(View view) {
        this.f36883e = view.findViewById(C8607R.C8610id.root_zone);
        this.f36884f = (ViewGroup) view.findViewById(C8607R.C8610id.content_zone);
        this.f36885g = (ImageView) view.findViewById(C8607R.C8610id.iv_capture);
        this.f36886h = (TextView) view.findViewById(C8607R.C8610id.tv_share_capture);
        this.f36888j = (TextView) view.findViewById(C8607R.C8610id.tv_tip);
    }

    /* renamed from: b */
    private void m35664b() {
        this.f36883e.setOnClickListener(this);
        this.f36886h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.root_zone) {
            dismiss();
        } else if (view.getId() == C8607R.C8610id.tv_share_capture) {
            dismiss();
            AbstractC10812b bVar = this.f36889k;
            if (bVar != null) {
                bVar.mo35720d();
            }
        }
    }

    /* renamed from: a */
    public void m35666a(View view) {
        showAtLocation(view, GravityCompat.END, 0, 0);
        this.f36884f.setVisibility(8);
        this.f36888j.setVisibility(8);
        this.f36883e.setBackgroundColor(f36879a);
        this.f36883e.postDelayed(new Runnable() { // from class: com.one.cucumber.video.g.1
            @Override // java.lang.Runnable
            public void run() {
                View$OnClickListenerC10827g.this.f36883e.setBackgroundColor(View$OnClickListenerC10827g.f36880b);
                View$OnClickListenerC10827g.this.f36884f.setVisibility(0);
                View$OnClickListenerC10827g.this.f36887i.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.video.g.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (View$OnClickListenerC10827g.this.f36888j != null) {
                            View$OnClickListenerC10827g.this.f36888j.setVisibility(0);
                        }
                    }
                });
                View$OnClickListenerC10827g.this.f36884f.startAnimation(View$OnClickListenerC10827g.this.f36887i);
            }
        }, 300L);
    }

    /* renamed from: a */
    public void m35667a(Bitmap bitmap) {
        this.f36885g.setImageBitmap(bitmap);
    }
}
