package com.huantansheng.easyphotos.p331ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.AbstractC0772s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.p332a.C5179a;
import com.huantansheng.easyphotos.p331ui.p332a.C5206f;
import com.huantansheng.easyphotos.p331ui.p332a.C5210g;
import com.huantansheng.easyphotos.p331ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3109g;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p226b.C3119a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p234a.C3133a;
import p063c.p219j.p220a.p233q.p240g.C3150b;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity */
/* loaded from: classes.dex */
public class PuzzleSelectorActivity extends AppCompatActivity implements View.OnClickListener, C5179a.AbstractC5182c, C5206f.AbstractC5208b, C5210g.AbstractC5212b {

    /* renamed from: A */
    private PressedTextView f20128A;

    /* renamed from: C */
    private C5206f f20130C;

    /* renamed from: D */
    private RecyclerView f20131D;

    /* renamed from: G */
    private RecyclerView f20132G;

    /* renamed from: H */
    private C5210g f20133H;

    /* renamed from: J */
    private PressedTextView f20135J;

    /* renamed from: t */
    private C3119a f20136t;

    /* renamed from: u */
    private AnimatorSet f20137u;

    /* renamed from: v */
    private AnimatorSet f20138v;

    /* renamed from: w */
    private RelativeLayout f20139w;

    /* renamed from: x */
    private RelativeLayout f20140x;

    /* renamed from: y */
    private RecyclerView f20141y;

    /* renamed from: z */
    private C5179a f20142z;

    /* renamed from: B */
    private ArrayList<C3124c> f20129B = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<C3124c> f20134I = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity$a */
    /* loaded from: classes.dex */
    public class C5178a extends AnimatorListenerAdapter {
        C5178a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PuzzleSelectorActivity.this.f20139w.setVisibility(8);
        }
    }

    /* renamed from: A0 */
    private void m7979A0() {
        this.f20132G = (RecyclerView) findViewById(C3108f.f12911c0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20133H = new C5210g(this, this.f20134I, this);
        this.f20132G.setLayoutManager(linearLayoutManager);
        this.f20132G.setAdapter(this.f20133H);
    }

    /* renamed from: B0 */
    private void m7978B0() {
        m7974F0(C3108f.f12926k);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3108f.f12915e0);
        this.f20128A = pressedTextView;
        pressedTextView.setText(this.f20136t.m15039b().get(0).f13088a);
        this.f20140x = (RelativeLayout) findViewById(C3108f.f12897R);
        PressedTextView pressedTextView2 = (PressedTextView) findViewById(C3108f.f12925j0);
        this.f20135J = pressedTextView2;
        pressedTextView2.setOnClickListener(this);
        this.f20128A.setOnClickListener(this);
        m7969y0();
        m7968z0();
        m7979A0();
    }

    /* renamed from: C0 */
    private void m7977C0() {
        m7976D0();
        m7975E0();
    }

    /* renamed from: D0 */
    private void m7976D0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20141y, "translationY", 0.0f, this.f20140x.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20139w, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20138v = animatorSet;
        animatorSet.addListener(new C5178a());
        this.f20138v.setInterpolator(new AccelerateInterpolator());
        this.f20138v.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: E0 */
    private void m7975E0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20141y, "translationY", this.f20140x.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20139w, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20137u = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20137u.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: F0 */
    private void m7974F0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: G0 */
    private void m7973G0(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20137u == null) {
            m7977C0();
        }
        if (z) {
            this.f20139w.setVisibility(0);
            animatorSet = this.f20137u;
        } else {
            animatorSet = this.f20138v;
        }
        animatorSet.start();
    }

    /* renamed from: H0 */
    public static void m7972H0(Activity activity) {
        activity.startActivityForResult(new Intent(activity, PuzzleSelectorActivity.class), 16);
    }

    /* renamed from: I0 */
    private void m7971I0(int i) {
        this.f20129B.clear();
        this.f20129B.addAll(this.f20136t.m15037d(i));
        this.f20130C.notifyDataSetChanged();
        this.f20131D.m23719l1(0);
    }

    /* renamed from: y0 */
    private void m7969y0() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C3108f.f12905Z);
        this.f20139w = relativeLayout;
        relativeLayout.setOnClickListener(this);
        m7974F0(C3108f.f12924j);
        this.f20141y = (RecyclerView) findViewById(C3108f.f12907a0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f20142z = new C5179a(this, new ArrayList(this.f20136t.m15039b()), 0, this);
        this.f20141y.setLayoutManager(linearLayoutManager);
        this.f20141y.setAdapter(this.f20142z);
    }

    /* renamed from: z0 */
    private void m7968z0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C3108f.f12909b0);
        this.f20131D = recyclerView;
        ((AbstractC0772s) recyclerView.getItemAnimator()).m23102Q(false);
        this.f20129B.addAll(this.f20136t.m15037d(0));
        this.f20130C = new C5206f(this, this.f20129B, this);
        this.f20131D.setLayoutManager(new GridLayoutManager(this, getResources().getInteger(C3109g.f12955a)));
        this.f20131D.setAdapter(this.f20130C);
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5210g.AbstractC5212b
    /* renamed from: C */
    public void mo7923C(int i) {
        this.f20134I.remove(i);
        this.f20133H.notifyDataSetChanged();
        this.f20135J.setText(getString(C3112j.f12982i, new Object[]{Integer.valueOf(this.f20134I.size()), 9}));
        if (this.f20134I.size() < 2) {
            this.f20135J.setVisibility(4);
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5179a.AbstractC5182c
    /* renamed from: Q */
    public void mo7961Q(int i, int i2) {
        m7971I0(i2);
        m7973G0(false);
        this.f20128A.setText(this.f20136t.m15039b().get(i2).f13088a);
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5206f.AbstractC5208b
    /* renamed from: b */
    public void mo7925b(int i) {
        if (this.f20134I.size() > 8) {
            Toast.makeText(this, getString(C3112j.f12987n, new Object[]{9}), 0).show();
            return;
        }
        this.f20134I.add(this.f20129B.get(i));
        this.f20133H.notifyDataSetChanged();
        this.f20132G.m23695t1(this.f20134I.size() - 1);
        this.f20135J.setText(getString(C3112j.f12982i, new Object[]{Integer.valueOf(this.f20134I.size()), 9}));
        if (this.f20134I.size() <= 1) {
            return;
        }
        this.f20135J.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 15) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RelativeLayout relativeLayout = this.f20139w;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            m7973G0(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = false;
        if (C3108f.f12926k == id) {
            setResult(0);
            finish();
            return;
        }
        if (C3108f.f12915e0 == id || C3108f.f12924j == id) {
            if (8 == this.f20139w.getVisibility()) {
                z = true;
            }
        } else if (C3108f.f12905Z != id) {
            if (C3108f.f12925j0 != id) {
                return;
            }
            ArrayList<C3124c> arrayList = this.f20134I;
            PuzzleActivity.m7991Z0(this, arrayList, Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + getString(C3112j.f12974a), "IMG", 15, false, C3132a.f13115A);
            return;
        }
        m7973G0(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3110h.f12959d);
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0464b.m24647b(this, C3105c.f12861e);
            }
            if (C3133a.m14995a(statusBarColor)) {
                C3150b.m14970a().m14963h(this, true);
            }
        }
        C3119a m15036e = C3119a.m15036e();
        this.f20136t = m15036e;
        if (m15036e == null || m15036e.m15039b().isEmpty()) {
            finish();
        } else {
            m7978B0();
        }
    }
}
