package com.huantansheng.easyphotos.p332ui;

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
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.AbstractC0755s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.p333a.C5154a;
import com.huantansheng.easyphotos.p332ui.p333a.C5181f;
import com.huantansheng.easyphotos.p332ui.p333a.C5185g;
import com.huantansheng.easyphotos.p332ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3091g;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p226b.C3101a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p234a.C3115a;
import p063c.p219j.p220a.p233q.p240g.C3132b;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity */
/* loaded from: classes.dex */
public class PuzzleSelectorActivity extends AppCompatActivity implements View.OnClickListener, C5154a.AbstractC5157c, C5181f.AbstractC5183b, C5185g.AbstractC5187b {

    /* renamed from: A */
    private PressedTextView f20115A;

    /* renamed from: C */
    private C5181f f20117C;

    /* renamed from: D */
    private RecyclerView f20118D;

    /* renamed from: G */
    private RecyclerView f20119G;

    /* renamed from: H */
    private C5185g f20120H;

    /* renamed from: J */
    private PressedTextView f20122J;

    /* renamed from: t */
    private C3101a f20123t;

    /* renamed from: u */
    private AnimatorSet f20124u;

    /* renamed from: v */
    private AnimatorSet f20125v;

    /* renamed from: w */
    private RelativeLayout f20126w;

    /* renamed from: x */
    private RelativeLayout f20127x;

    /* renamed from: y */
    private RecyclerView f20128y;

    /* renamed from: z */
    private C5154a f20129z;

    /* renamed from: B */
    private ArrayList<C3106c> f20116B = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<C3106c> f20121I = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity$a */
    /* loaded from: classes.dex */
    public class C5153a extends AnimatorListenerAdapter {
        C5153a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PuzzleSelectorActivity.this.f20126w.setVisibility(8);
        }
    }

    /* renamed from: A0 */
    private void m23254A0() {
        this.f20119G = (RecyclerView) findViewById(C3090f.f12905c0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20120H = new C5185g(this, this.f20121I, this);
        this.f20119G.setLayoutManager(linearLayoutManager);
        this.f20119G.setAdapter(this.f20120H);
    }

    /* renamed from: B0 */
    private void m23255B0() {
        m23259F0(C3090f.f12920k);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3090f.f12909e0);
        this.f20115A = pressedTextView;
        pressedTextView.setText(this.f20123t.mo10518b().get(0).f13082a);
        this.f20127x = (RelativeLayout) findViewById(C3090f.f12891R);
        PressedTextView pressedTextView2 = (PressedTextView) findViewById(C3090f.f12919j0);
        this.f20122J = pressedTextView2;
        pressedTextView2.setOnClickListener(this);
        this.f20115A.setOnClickListener(this);
        m23264y0();
        m23265z0();
        m23254A0();
    }

    /* renamed from: C0 */
    private void m23256C0() {
        m23257D0();
        m23258E0();
    }

    /* renamed from: D0 */
    private void m23257D0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20128y, "translationY", 0.0f, this.f20127x.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20126w, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20125v = animatorSet;
        animatorSet.addListener(new C5153a());
        this.f20125v.setInterpolator(new AccelerateInterpolator());
        this.f20125v.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: E0 */
    private void m23258E0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20128y, "translationY", this.f20127x.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20126w, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20124u = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20124u.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: F0 */
    private void m23259F0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: G0 */
    private void m23260G0(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20124u == null) {
            m23256C0();
        }
        if (z) {
            this.f20126w.setVisibility(0);
            animatorSet = this.f20124u;
        } else {
            animatorSet = this.f20125v;
        }
        animatorSet.start();
    }

    /* renamed from: H0 */
    public static void m23261H0(Activity activity) {
        activity.startActivityForResult(new Intent(activity, PuzzleSelectorActivity.class), 16);
    }

    /* renamed from: I0 */
    private void m23262I0(int i) {
        this.f20116B.clear();
        this.f20116B.addAll(this.f20123t.mo10520d(i));
        this.f20117C.notifyDataSetChanged();
        this.f20118D.mo3848l1(0);
    }

    /* renamed from: y0 */
    private void m23264y0() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C3090f.f12899Z);
        this.f20126w = relativeLayout;
        relativeLayout.setOnClickListener(this);
        m23259F0(C3090f.f12918j);
        this.f20128y = (RecyclerView) findViewById(C3090f.f12901a0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f20129z = new C5154a(this, new ArrayList(this.f20123t.mo10518b()), 0, this);
        this.f20128y.setLayoutManager(linearLayoutManager);
        this.f20128y.setAdapter(this.f20129z);
    }

    /* renamed from: z0 */
    private void m23265z0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C3090f.f12903b0);
        this.f20118D = recyclerView;
        ((AbstractC0755s) recyclerView.getItemAnimator()).mo4576Q(false);
        this.f20116B.addAll(this.f20123t.mo10520d(0));
        this.f20117C = new C5181f(this, this.f20116B, this);
        this.f20118D.setLayoutManager(new GridLayoutManager(this, getResources().getInteger(C3091g.f12949a)));
        this.f20118D.setAdapter(this.f20117C);
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5185g.AbstractC5187b
    /* renamed from: C */
    public void mo18721C(int i) {
        this.f20121I.remove(i);
        this.f20120H.notifyDataSetChanged();
        this.f20122J.setText(getString(C3094j.f12976i, new Object[]{Integer.valueOf(this.f20121I.size()), 9}));
        if (this.f20121I.size() < 2) {
            this.f20122J.setVisibility(4);
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5154a.AbstractC5157c
    /* renamed from: Q */
    public void mo18688Q(int i, int i2) {
        m23262I0(i2);
        m23260G0(false);
        this.f20115A.setText(this.f20123t.mo10518b().get(i2).f13082a);
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5181f.AbstractC5183b
    /* renamed from: b */
    public void mo18722b(int i) {
        if (this.f20121I.size() > 8) {
            Toast.makeText(this, getString(C3094j.f12981n, new Object[]{9}), 0).show();
            return;
        }
        this.f20121I.add(this.f20116B.get(i));
        this.f20120H.notifyDataSetChanged();
        this.f20119G.mo3905t1(this.f20121I.size() - 1);
        this.f20122J.setText(getString(C3094j.f12976i, new Object[]{Integer.valueOf(this.f20121I.size()), 9}));
        if (this.f20121I.size() <= 1) {
            return;
        }
        this.f20122J.setVisibility(0);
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
        RelativeLayout relativeLayout = this.f20126w;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            m23260G0(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = false;
        if (C3090f.f12920k == id) {
            setResult(0);
            finish();
            return;
        }
        if (C3090f.f12909e0 == id || C3090f.f12918j == id) {
            if (8 == this.f20126w.getVisibility()) {
                z = true;
            }
        } else if (C3090f.f12899Z != id) {
            if (C3090f.f12919j0 != id) {
                return;
            }
            ArrayList<C3106c> arrayList = this.f20121I;
            PuzzleActivity.m23236Z0(this, arrayList, Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + getString(C3094j.f12968a), "IMG", 15, false, C3114a.f13109A);
            return;
        }
        m23260G0(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3092h.f12953d);
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0453b.m2466b(this, C3087c.f12855e);
            }
            if (C3115a.m14769a(statusBarColor)) {
                C3132b.m14800a().mo10567h(this, true);
            }
        }
        C3101a m14721e = C3101a.m14721e();
        this.f20123t = m14721e;
        if (m14721e == null || m14721e.mo10518b().isEmpty()) {
            finish();
        } else {
            m23255B0();
        }
    }
}
