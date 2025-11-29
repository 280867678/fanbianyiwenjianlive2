package com.luck.picture.lib.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;

/* compiled from: PhotoPopupWindow.java */
/* loaded from: classes.dex */
public class b extends PopupWindow implements View.OnClickListener {
    private TextView a;
    private TextView b;
    private TextView c;
    private LinearLayout d;
    private FrameLayout e;
    private Animation f;
    private Animation g;
    private boolean h = false;
    private c i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoPopupWindow.java */
    /* loaded from: classes.dex */
    public class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            b.this.h = false;
            if (Build.VERSION.SDK_INT <= 16) {
                b.this.a();
            } else {
                b.super.dismiss();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoPopupWindow.java */
    /* renamed from: com.luck.picture.lib.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0073b implements Runnable {
        RunnableC0073b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.super.dismiss();
        }
    }

    /* compiled from: PhotoPopupWindow.java */
    /* loaded from: classes.dex */
    public interface c {
        void f(int i);
    }

    public b(Context context) {
        super(context);
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture_camera_pop_layout, (ViewGroup) null);
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable());
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        setBackgroundDrawable(new ColorDrawable());
        setContentView(inflate);
        this.f = AnimationUtils.loadAnimation(context, R$anim.up_in);
        this.g = AnimationUtils.loadAnimation(context, R$anim.down_out);
        this.d = (LinearLayout) inflate.findViewById(R$id.ll_root);
        this.e = (FrameLayout) inflate.findViewById(R$id.fl_content);
        this.a = (TextView) inflate.findViewById(R$id.picture_tv_photo);
        this.c = (TextView) inflate.findViewById(R$id.picture_tv_cancel);
        this.b = (TextView) inflate.findViewById(R$id.picture_tv_video);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.e.setOnClickListener(this);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.h) {
            this.h = true;
            this.d.startAnimation(this.g);
            dismiss();
            this.g.setAnimationListener(new a());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c cVar;
        c cVar2;
        int id = view.getId();
        if (id == R$id.picture_tv_photo && (cVar2 = this.i) != null) {
            cVar2.f(0);
            super.dismiss();
        }
        if (id == R$id.picture_tv_video && (cVar = this.i) != null) {
            cVar.f(1);
            super.dismiss();
        }
        dismiss();
    }

    public void setOnItemClickListener(c cVar) {
        this.i = cVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                showAtLocation(view, 80, iArr[0], iArr[1] + view.getHeight());
            } else {
                showAtLocation(view, 80, 0, 0);
            }
            this.h = false;
            this.d.startAnimation(this.f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        new Handler().post(new RunnableC0073b());
    }
}
