package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R$id;
import com.gen.mh.webapp_extensions.R$layout;

/* loaded from: classes.dex */
public class PlayerDialogFrameLayout extends FrameLayout {
    private int a;
    private com.gen.mh.webapp_extensions.views.player.a b;
    private View c;
    private LinearLayout d;
    private View e;
    private LinearLayout f;
    private boolean g;
    private int h;
    int i;
    private c j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PlayerDialogFrameLayout.this.setVisibility(8);
            PlayerDialogFrameLayout.this.b.d();
            PlayerDialogFrameLayout.this.d.removeAllViewsInLayout();
            if (PlayerDialogFrameLayout.this.j != null) {
                PlayerDialogFrameLayout.this.j.a(PlayerDialogFrameLayout.this.i);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                PlayerDialogFrameLayout.this.f();
                if (PlayerDialogFrameLayout.this.j != null) {
                    PlayerDialogFrameLayout.this.j.a();
                }
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();

        void a(int i);

        void b(int i);
    }

    public PlayerDialogFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    public PlayerDialogFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 300;
        this.h = 0;
        this.i = -1;
        this.c = LayoutInflater.from(context).inflate(R$layout.web_sdk_view_player_dialog_container, (ViewGroup) null);
        addView(this.c);
        h();
    }

    private PlayerDialogFrameLayout b(com.gen.mh.webapp_extensions.views.player.a aVar) {
        if (aVar == null) {
            return this;
        }
        this.b = aVar;
        a();
        c(false);
        b();
        this.d.addView(this.b.a());
        this.g = false;
        return this;
    }

    private void h() {
        TextView textView = (TextView) this.c.findViewById(R$id.tv_player_dialog_title);
        this.c.findViewById(R$id.view_player_dialog_title_line);
        this.d = (LinearLayout) this.c.findViewById(R$id.ll_player_dialog_half_container);
        this.e = this.c.findViewById(R$id.view_player_dialog_half_left);
        this.f = (LinearLayout) this.c.findViewById(R$id.view_player_dialog_half_right);
    }

    private void i() {
    }

    public PlayerDialogFrameLayout a() {
        this.d.setGravity(17);
        return this;
    }

    public PlayerDialogFrameLayout a(com.gen.mh.webapp_extensions.views.player.a aVar) {
        if (aVar == null) {
            return this;
        }
        if (this.g) {
            this.b.d();
            this.d.removeAllViewsInLayout();
        }
        b(aVar);
        this.h = 0;
        return this;
    }

    public void a(int i) {
        a(true);
        this.i = i;
    }

    public void a(boolean z) {
        this.g = false;
        com.gen.mh.webapp_extensions.views.player.a aVar = this.b;
        if (aVar != null) {
            if (z) {
                TranslateAnimation e = e();
                e.setAnimationListener(new a());
                this.f.startAnimation(e);
            } else {
                aVar.d();
                this.d.removeAllViewsInLayout();
            }
            this.h = 0;
        }
    }

    public PlayerDialogFrameLayout b() {
        this.e.setVisibility(0);
        i();
        return this;
    }

    public PlayerDialogFrameLayout b(boolean z) {
        if (!z) {
            return this;
        }
        setOnTouchListener(new b());
        return this;
    }

    public PlayerDialogFrameLayout c(boolean z) {
        return this;
    }

    public void c() {
        this.g = true;
        setVisibility(0);
        d();
    }

    public void d() {
        this.f.startAnimation(com.gen.mh.webapp_extensions.utils.a.b(this.a));
    }

    public TranslateAnimation e() {
        return com.gen.mh.webapp_extensions.utils.a.a(this.a);
    }

    public void f() {
        a(true);
        this.i = -1;
    }

    public boolean g() {
        return this.g;
    }

    public int getDialogType() {
        return this.h;
    }

    public void setCallback(c cVar) {
        this.j = cVar;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        c cVar = this.j;
        if (cVar != null) {
            cVar.b(i);
        }
    }
}
