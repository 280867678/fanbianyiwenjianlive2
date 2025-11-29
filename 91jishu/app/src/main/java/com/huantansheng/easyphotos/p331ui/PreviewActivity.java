package com.huantansheng.easyphotos.p331ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.C0767p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.PreviewFragment;
import com.huantansheng.easyphotos.p331ui.p332a.C5190c;
import com.huantansheng.easyphotos.p331ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3107e;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p226b.C3119a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p234a.C3133a;
import p063c.p219j.p220a.p233q.p240g.C3150b;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity */
/* loaded from: classes.dex */
public class PreviewActivity extends AppCompatActivity implements C5190c.AbstractC5196f, View.OnClickListener, PreviewFragment.AbstractC5166a {

    /* renamed from: A */
    private TextView f20058A;

    /* renamed from: B */
    private TextView f20059B;

    /* renamed from: C */
    private PressedTextView f20060C;

    /* renamed from: D */
    private ImageView f20061D;

    /* renamed from: G */
    private RecyclerView f20062G;

    /* renamed from: H */
    private C5190c f20063H;

    /* renamed from: I */
    private C0767p f20064I;

    /* renamed from: J */
    private LinearLayoutManager f20065J;

    /* renamed from: K */
    private int f20066K;

    /* renamed from: O */
    private boolean f20070O;

    /* renamed from: P */
    private boolean f20071P;

    /* renamed from: Q */
    private FrameLayout f20072Q;

    /* renamed from: R */
    private PreviewFragment f20073R;

    /* renamed from: S */
    private int f20074S;

    /* renamed from: v */
    private RelativeLayout f20077v;

    /* renamed from: w */
    private FrameLayout f20078w;

    /* renamed from: y */
    private boolean f20080y;

    /* renamed from: z */
    View f20081z;

    /* renamed from: t */
    private final Handler f20075t = new Handler();

    /* renamed from: u */
    private final Runnable f20076u = new RunnableC5162a();

    /* renamed from: x */
    private final Runnable f20079x = new RunnableC5163b();

    /* renamed from: L */
    private ArrayList<C3124c> f20067L = new ArrayList<>();

    /* renamed from: M */
    private int f20068M = 0;

    /* renamed from: N */
    private int f20069N = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$a */
    /* loaded from: classes.dex */
    class RunnableC5162a implements Runnable {
        RunnableC5162a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3150b m14970a = C3150b.m14970a();
            PreviewActivity previewActivity = PreviewActivity.this;
            m14970a.m14959l(previewActivity, previewActivity.f20081z);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$b */
    /* loaded from: classes.dex */
    class RunnableC5163b implements Runnable {
        RunnableC5163b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewActivity.this.f20077v.setVisibility(0);
            PreviewActivity.this.f20078w.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC5164c implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC5164c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PreviewActivity.this.f20077v.setVisibility(8);
            PreviewActivity.this.f20078w.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$d */
    /* loaded from: classes.dex */
    public class C5165d extends RecyclerView.AbstractC0695t {
        C5165d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8020a(RecyclerView recyclerView, int i) {
            int m23605o0;
            super.mo8020a(recyclerView, i);
            View mo22777f = PreviewActivity.this.f20064I.mo22777f(PreviewActivity.this.f20065J);
            if (mo22777f == null || PreviewActivity.this.f20069N == (m23605o0 = PreviewActivity.this.f20065J.m23605o0(mo22777f))) {
                return;
            }
            PreviewActivity.this.f20069N = m23605o0;
            PreviewActivity.this.f20073R.m8018J(-1);
            TextView textView = PreviewActivity.this.f20059B;
            PreviewActivity previewActivity = PreviewActivity.this;
            textView.setText(previewActivity.getString(C3112j.f12981h, new Object[]{Integer.valueOf(previewActivity.f20069N + 1), Integer.valueOf(PreviewActivity.this.f20067L.size())}));
            PreviewActivity.this.m8025W0();
        }
    }

    public PreviewActivity() {
        boolean z = false;
        this.f20070O = C3132a.f13119d == 1;
        this.f20071P = C3131a.m15013c() == C3132a.f13119d ? true : z;
    }

    /* renamed from: H0 */
    private void m8040H0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int m24647b = C0464b.m24647b(this, C3105c.f12861e);
            this.f20074S = m24647b;
            if (!C3133a.m14995a(m24647b)) {
                return;
            }
            getWindow().addFlags(67108864);
        }
    }

    /* renamed from: I0 */
    private void m8039I0() {
        Intent intent = new Intent();
        intent.putExtra("keyOfPreviewClickDone", false);
        setResult(this.f20068M, intent);
        finish();
    }

    /* renamed from: J0 */
    private void m8038J0() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5164c());
        alphaAnimation.setDuration(300L);
        this.f20077v.startAnimation(alphaAnimation);
        this.f20078w.startAnimation(alphaAnimation);
        this.f20080y = false;
        this.f20075t.removeCallbacks(this.f20079x);
        this.f20075t.postDelayed(this.f20076u, 300L);
    }

    /* renamed from: K0 */
    private void m8037K0() {
        AbstractC0061a m26448n0 = m26448n0();
        if (m26448n0 != null) {
            m26448n0.mo26245l();
        }
    }

    /* renamed from: L0 */
    private void m8036L0() {
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("keyOfPreviewAlbumItemIndex", 0);
        this.f20067L.clear();
        if (intExtra == -1) {
            this.f20067L.addAll(C3131a.f13114a);
        } else {
            this.f20067L.addAll(C3119a.f13080a.m15037d(intExtra));
        }
        int intExtra2 = intent.getIntExtra("keyOfPreviewPhotoIndex", 0);
        this.f20066K = intExtra2;
        this.f20069N = intExtra2;
        this.f20080y = true;
    }

    /* renamed from: M0 */
    private void m8035M0() {
        this.f20062G = (RecyclerView) findViewById(C3108f.f12909b0);
        this.f20063H = new C5190c(this, this.f20067L, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20065J = linearLayoutManager;
        this.f20062G.setLayoutManager(linearLayoutManager);
        this.f20062G.setAdapter(this.f20063H);
        this.f20062G.m23719l1(this.f20066K);
        m8025W0();
        C0767p c0767p = new C0767p();
        this.f20064I = c0767p;
        c0767p.m23091b(this.f20062G);
        this.f20062G.m23721l(new C5165d());
        this.f20059B.setText(getString(C3112j.f12981h, new Object[]{Integer.valueOf(this.f20066K + 1), Integer.valueOf(this.f20067L.size())}));
    }

    /* renamed from: N0 */
    private void m8034N0() {
        m8032P0(C3108f.f12926k, C3108f.f12927k0, C3108f.f12941r0);
        this.f20078w = (FrameLayout) findViewById(C3108f.f12899T);
        if (!C3150b.m14970a().m14967d(this)) {
            ((FrameLayout) findViewById(C3108f.f12893N)).setFitsSystemWindows(true);
            this.f20078w.setPadding(0, C3150b.m14970a().m14969b(this), 0, 0);
            if (C3133a.m14995a(this.f20074S)) {
                C3150b.m14970a().m14963h(this, true);
            }
        }
        this.f20077v = (RelativeLayout) findViewById(C3108f.f12891L);
        this.f20061D = (ImageView) findViewById(C3108f.f12887H);
        this.f20059B = (TextView) findViewById(C3108f.f12929l0);
        this.f20060C = (PressedTextView) findViewById(C3108f.f12925j0);
        this.f20058A = (TextView) findViewById(C3108f.f12931m0);
        this.f20072Q = (FrameLayout) findViewById(C3108f.f12918g);
        this.f20073R = (PreviewFragment) m24335c0().m24188X(C3108f.f12920h);
        if (C3132a.f13127l) {
            m8033O0();
        } else {
            this.f20058A.setVisibility(8);
        }
        m8031Q0(this.f20058A, this.f20060C, this.f20061D);
        m8035M0();
        m8030R0();
    }

    /* renamed from: O0 */
    private void m8033O0() {
        TextView textView;
        int i;
        if (C3132a.f13130o) {
            textView = this.f20058A;
            i = C3105c.f12858b;
        } else if (C3132a.f13128m) {
            textView = this.f20058A;
            i = C3105c.f12859c;
        } else {
            textView = this.f20058A;
            i = C3105c.f12860d;
        }
        textView.setTextColor(C0464b.m24647b(this, i));
    }

    /* renamed from: P0 */
    private void m8032P0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: Q0 */
    private void m8031Q0(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: R0 */
    private void m8030R0() {
        if (C3131a.m15006j()) {
            if (this.f20060C.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20060C.startAnimation(scaleAnimation);
            }
            this.f20060C.setVisibility(8);
            this.f20072Q.setVisibility(8);
            return;
        }
        if (8 == this.f20060C.getVisibility()) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
            scaleAnimation2.setDuration(200L);
            this.f20060C.startAnimation(scaleAnimation2);
        }
        this.f20072Q.setVisibility(0);
        this.f20060C.setVisibility(0);
        this.f20060C.setText(getString(C3112j.f12982i, new Object[]{Integer.valueOf(C3131a.m15013c()), Integer.valueOf(C3132a.f13119d)}));
    }

    /* renamed from: S0 */
    private void m8029S0() {
        if (Build.VERSION.SDK_INT >= 16) {
            C3150b.m14970a().m14957n(this, this.f20081z);
        }
        this.f20080y = true;
        this.f20075t.removeCallbacks(this.f20076u);
        this.f20075t.post(this.f20079x);
    }

    /* renamed from: T0 */
    private void m8028T0(C3124c c3124c) {
        if (!C3131a.m15006j()) {
            if (C3131a.m15011e(0).equals(c3124c.f13095c)) {
                C3131a.m15002n(c3124c);
                m8025W0();
            }
            C3131a.m15003m(0);
        }
        C3131a.m15015a(c3124c);
        m8025W0();
    }

    /* renamed from: U0 */
    public static void m8027U0(Activity activity, int i, int i2) {
        Intent intent = new Intent(activity, PreviewActivity.class);
        intent.putExtra("keyOfPreviewAlbumItemIndex", i);
        intent.putExtra("keyOfPreviewPhotoIndex", i2);
        activity.startActivityForResult(intent, 13);
    }

    /* renamed from: V0 */
    private void m8026V0() {
        if (this.f20080y) {
            m8038J0();
        } else {
            m8029S0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m8025W0() {
        if (this.f20067L.get(this.f20069N).f13102j) {
            this.f20061D.setImageResource(C3107e.f12879g);
            if (!C3131a.m15006j()) {
                int i = 0;
                while (true) {
                    if (i >= C3131a.m15013c()) {
                        break;
                    } else if (this.f20067L.get(this.f20069N).f13095c.equals(C3131a.m15011e(i))) {
                        this.f20073R.m8018J(i);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            this.f20061D.setImageResource(C3107e.f12878f);
        }
        this.f20073R.m8019I();
        m8030R0();
    }

    /* renamed from: X0 */
    private void m8024X0() {
        String string;
        this.f20068M = -1;
        C3124c c3124c = this.f20067L.get(this.f20069N);
        if (this.f20070O) {
            m8028T0(c3124c);
        } else if (this.f20071P) {
            if (!c3124c.f13102j) {
                Toast.makeText(this, C3132a.m14996f() ? getString(C3112j.f12988o, new Object[]{Integer.valueOf(C3132a.f13119d)}) : C3132a.f13138w ? getString(C3112j.f12986m, new Object[]{Integer.valueOf(C3132a.f13119d)}) : getString(C3112j.f12987n, new Object[]{Integer.valueOf(C3132a.f13119d)}), 0).show();
                return;
            }
            C3131a.m15002n(c3124c);
            if (this.f20071P) {
                this.f20071P = false;
            }
            m8025W0();
        } else {
            boolean z = !c3124c.f13102j;
            c3124c.f13102j = z;
            if (z) {
                int m15015a = C3131a.m15015a(c3124c);
                if (m15015a != 0) {
                    c3124c.f13102j = false;
                    if (m15015a == -2) {
                        string = getString(C3112j.f12988o, new Object[]{Integer.valueOf(C3132a.f13121f)});
                    } else if (m15015a != -1) {
                        return;
                    } else {
                        string = getString(C3112j.f12987n, new Object[]{Integer.valueOf(C3132a.f13120e)});
                    }
                    Toast.makeText(this, string, 0).show();
                    return;
                } else if (C3131a.m15013c() == C3132a.f13119d) {
                    this.f20071P = true;
                }
            } else {
                C3131a.m15002n(c3124c);
                this.f20073R.m8018J(-1);
                if (this.f20071P) {
                    this.f20071P = false;
                }
            }
            m8025W0();
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5190c.AbstractC5196f
    /* renamed from: B */
    public void mo7941B() {
        if (this.f20080y) {
            m8038J0();
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5190c.AbstractC5196f
    /* renamed from: i */
    public void mo7940i() {
        m8026V0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m8039I0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (C3108f.f12926k == id) {
            m8039I0();
        } else if (C3108f.f12941r0 == id || C3108f.f12887H == id) {
            m8024X0();
        } else if (C3108f.f12931m0 == id) {
            if (!C3132a.f13128m) {
                Toast.makeText(this, C3132a.f13129n, 0).show();
                return;
            }
            C3132a.f13130o = !C3132a.f13130o;
            m8033O0();
        } else if (C3108f.f12925j0 != id) {
        } else {
            Intent intent = new Intent();
            intent.putExtra("keyOfPreviewClickDone", true);
            setResult(-1, intent);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f20081z = getWindow().getDecorView();
        C3150b.m14970a().m14958m(this, this.f20081z);
        setContentView(C3110h.f12957b);
        m8037K0();
        m8040H0();
        if (C3119a.f13080a == null) {
            finish();
            return;
        }
        m8036L0();
        m8034N0();
    }

    @Override // com.huantansheng.easyphotos.p331ui.PreviewFragment.AbstractC5166a
    /* renamed from: x */
    public void mo8017x(int i) {
        String m15011e = C3131a.m15011e(i);
        for (int i2 = 0; i2 < this.f20067L.size(); i2++) {
            if (TextUtils.equals(m15011e, this.f20067L.get(i2).f13095c)) {
                this.f20062G.m23719l1(i2);
                this.f20069N = i2;
                this.f20059B.setText(getString(C3112j.f12981h, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(this.f20067L.size())}));
                this.f20073R.m8018J(i);
                m8025W0();
                return;
            }
        }
    }
}
