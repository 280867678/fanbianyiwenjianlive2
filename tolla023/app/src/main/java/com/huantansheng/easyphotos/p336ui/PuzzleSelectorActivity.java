package com.huantansheng.easyphotos.p336ui;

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
import androidx.recyclerview.widget.AbstractC0779s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.p337a.C5252a;
import com.huantansheng.easyphotos.p336ui.p337a.C5279f;
import com.huantansheng.easyphotos.p336ui.p337a.C5283g;
import com.huantansheng.easyphotos.p336ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3133g;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p228b.C3143a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p236a.C3157a;
import p063c.p221k.p222a.p235q.p242g.C3174b;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity */
/* loaded from: classes.dex */
public class PuzzleSelectorActivity extends AppCompatActivity implements View.OnClickListener, C5252a.AbstractC5255c, C5279f.AbstractC5281b, C5283g.AbstractC5285b {

    /* renamed from: A */
    private PressedTextView f20301A;

    /* renamed from: C */
    private C5279f f20303C;

    /* renamed from: D */
    private RecyclerView f20304D;

    /* renamed from: G */
    private RecyclerView f20305G;

    /* renamed from: H */
    private C5283g f20306H;

    /* renamed from: J */
    private PressedTextView f20308J;

    /* renamed from: t */
    private C3143a f20309t;

    /* renamed from: u */
    private AnimatorSet f20310u;

    /* renamed from: v */
    private AnimatorSet f20311v;

    /* renamed from: w */
    private RelativeLayout f20312w;

    /* renamed from: x */
    private RelativeLayout f20313x;

    /* renamed from: y */
    private RecyclerView f20314y;

    /* renamed from: z */
    private C5252a f20315z;

    /* renamed from: B */
    private ArrayList<C3148c> f20302B = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<C3148c> f20307I = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleSelectorActivity$a */
    /* loaded from: classes.dex */
    public class C5251a extends AnimatorListenerAdapter {
        C5251a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PuzzleSelectorActivity.this.f20312w.setVisibility(8);
        }
    }

    /* renamed from: I0 */
    private void m8888I0() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C3132f.f12933Z);
        this.f20312w = relativeLayout;
        relativeLayout.setOnClickListener(this);
        m8881P0(C3132f.f12952j);
        this.f20314y = (RecyclerView) findViewById(C3132f.f12935a0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f20315z = new C5252a(this, new ArrayList(this.f20309t.m16040b()), 0, this);
        this.f20314y.setLayoutManager(linearLayoutManager);
        this.f20314y.setAdapter(this.f20315z);
    }

    /* renamed from: J0 */
    private void m8887J0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C3132f.f12937b0);
        this.f20304D = recyclerView;
        ((AbstractC0779s) recyclerView.getItemAnimator()).m24103R(false);
        this.f20302B.addAll(this.f20309t.m16038d(0));
        this.f20303C = new C5279f(this, this.f20302B, this);
        this.f20304D.setLayoutManager(new GridLayoutManager(this, getResources().getInteger(C3133g.f12983a)));
        this.f20304D.setAdapter(this.f20303C);
    }

    /* renamed from: K0 */
    private void m8886K0() {
        this.f20305G = (RecyclerView) findViewById(C3132f.f12939c0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20306H = new C5283g(this, this.f20307I, this);
        this.f20305G.setLayoutManager(linearLayoutManager);
        this.f20305G.setAdapter(this.f20306H);
    }

    /* renamed from: L0 */
    private void m8885L0() {
        m8881P0(C3132f.f12954k);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3132f.f12943e0);
        this.f20301A = pressedTextView;
        pressedTextView.setText(this.f20309t.m16040b().get(0).f13116a);
        this.f20313x = (RelativeLayout) findViewById(C3132f.f12925R);
        PressedTextView pressedTextView2 = (PressedTextView) findViewById(C3132f.f12953j0);
        this.f20308J = pressedTextView2;
        pressedTextView2.setOnClickListener(this);
        this.f20301A.setOnClickListener(this);
        m8888I0();
        m8887J0();
        m8886K0();
    }

    /* renamed from: M0 */
    private void m8884M0() {
        m8883N0();
        m8882O0();
    }

    /* renamed from: N0 */
    private void m8883N0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20314y, "translationY", 0.0f, this.f20313x.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20312w, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20311v = animatorSet;
        animatorSet.addListener(new C5251a());
        this.f20311v.setInterpolator(new AccelerateInterpolator());
        this.f20311v.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: O0 */
    private void m8882O0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20314y, "translationY", this.f20313x.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20312w, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20310u = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20310u.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: P0 */
    private void m8881P0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: Q0 */
    private void m8880Q0(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20310u == null) {
            m8884M0();
        }
        if (z) {
            this.f20312w.setVisibility(0);
            animatorSet = this.f20310u;
        } else {
            animatorSet = this.f20311v;
        }
        animatorSet.start();
    }

    /* renamed from: R0 */
    public static void m8879R0(Activity activity) {
        activity.startActivityForResult(new Intent(activity, PuzzleSelectorActivity.class), 16);
    }

    /* renamed from: S0 */
    private void m8878S0(int i) {
        this.f20302B.clear();
        this.f20302B.addAll(this.f20309t.m16038d(i));
        this.f20303C.notifyDataSetChanged();
        this.f20304D.m24750m1(0);
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5283g.AbstractC5285b
    /* renamed from: J */
    public void mo8833J(int i) {
        this.f20307I.remove(i);
        this.f20306H.notifyDataSetChanged();
        this.f20308J.setText(getString(C3136j.f13010i, new Object[]{Integer.valueOf(this.f20307I.size()), 9}));
        if (this.f20307I.size() < 2) {
            this.f20308J.setVisibility(4);
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5252a.AbstractC5255c
    /* renamed from: a0 */
    public void mo8871a0(int i, int i2) {
        m8878S0(i2);
        m8880Q0(false);
        this.f20301A.setText(this.f20309t.m16040b().get(i2).f13116a);
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5279f.AbstractC5281b
    /* renamed from: b */
    public void mo8835b(int i) {
        if (this.f20307I.size() > 8) {
            Toast.makeText(this, getString(C3136j.f13015n, new Object[]{9}), 0).show();
            return;
        }
        this.f20307I.add(this.f20302B.get(i));
        this.f20306H.notifyDataSetChanged();
        this.f20305G.m24726u1(this.f20307I.size() - 1);
        this.f20308J.setText(getString(C3136j.f13010i, new Object[]{Integer.valueOf(this.f20307I.size()), 9}));
        if (this.f20307I.size() <= 1) {
            return;
        }
        this.f20308J.setVisibility(0);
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
        RelativeLayout relativeLayout = this.f20312w;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            m8880Q0(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = false;
        if (C3132f.f12954k == id) {
            setResult(0);
            finish();
            return;
        }
        if (C3132f.f12943e0 == id || C3132f.f12952j == id) {
            if (8 == this.f20312w.getVisibility()) {
                z = true;
            }
        } else if (C3132f.f12933Z != id) {
            if (C3132f.f12953j0 != id) {
                return;
            }
            ArrayList<C3148c> arrayList = this.f20307I;
            PuzzleActivity.m8898j1(this, arrayList, Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + getString(C3136j.f13002a), "IMG", 15, false, C3156a.f13143A);
            return;
        }
        m8880Q0(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3134h.f12987d);
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0464b.m25682b(this, C3129c.f12889e);
            }
            if (C3157a.m15996a(statusBarColor)) {
                C3174b.m15971a().m15964h(this, true);
            }
        }
        C3143a m16037e = C3143a.m16037e();
        this.f20309t = m16037e;
        if (m16037e == null || m16037e.m16040b().isEmpty()) {
            finish();
        } else {
            m8885L0();
        }
    }
}
