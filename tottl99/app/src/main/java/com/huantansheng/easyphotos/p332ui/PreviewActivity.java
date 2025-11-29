package com.huantansheng.easyphotos.p332ui;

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
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.C0750p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.PreviewFragment;
import com.huantansheng.easyphotos.p332ui.p333a.C5165c;
import com.huantansheng.easyphotos.p332ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3089e;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p226b.C3101a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p234a.C3115a;
import p063c.p219j.p220a.p233q.p240g.C3132b;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity */
/* loaded from: classes.dex */
public class PreviewActivity extends AppCompatActivity implements C5165c.AbstractC5171f, View.OnClickListener, PreviewFragment.AbstractC5141a {

    /* renamed from: A */
    private TextView f20045A;

    /* renamed from: B */
    private TextView f20046B;

    /* renamed from: C */
    private PressedTextView f20047C;

    /* renamed from: D */
    private ImageView f20048D;

    /* renamed from: G */
    private RecyclerView f20049G;

    /* renamed from: H */
    private C5165c f20050H;

    /* renamed from: I */
    private C0750p f20051I;

    /* renamed from: J */
    private LinearLayoutManager f20052J;

    /* renamed from: K */
    private int f20053K;

    /* renamed from: O */
    private boolean f20057O;

    /* renamed from: P */
    private boolean f20058P;

    /* renamed from: Q */
    private FrameLayout f20059Q;

    /* renamed from: R */
    private PreviewFragment f20060R;

    /* renamed from: S */
    private int f20061S;

    /* renamed from: v */
    private RelativeLayout f20064v;

    /* renamed from: w */
    private FrameLayout f20065w;

    /* renamed from: y */
    private boolean f20067y;

    /* renamed from: z */
    View f20068z;

    /* renamed from: t */
    private final Handler f20062t = new Handler();

    /* renamed from: u */
    private final Runnable f20063u = new RunnableC5137a();

    /* renamed from: x */
    private final Runnable f20066x = new RunnableC5138b();

    /* renamed from: L */
    private ArrayList<C3106c> f20054L = new ArrayList<>();

    /* renamed from: M */
    private int f20055M = 0;

    /* renamed from: N */
    private int f20056N = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$a */
    /* loaded from: classes.dex */
    class RunnableC5137a implements Runnable {
        RunnableC5137a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3132b m14800a = C3132b.m14800a();
            PreviewActivity previewActivity = PreviewActivity.this;
            m14800a.mo10568l(previewActivity, previewActivity.f20068z);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$b */
    /* loaded from: classes.dex */
    class RunnableC5138b implements Runnable {
        RunnableC5138b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewActivity.this.f20064v.setVisibility(0);
            PreviewActivity.this.f20065w.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC5139c implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC5139c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PreviewActivity.this.f20064v.setVisibility(8);
            PreviewActivity.this.f20065w.setVisibility(8);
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
    public class C5140d extends RecyclerView.AbstractC0678t {
        C5140d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: a */
        public void mo4199a(RecyclerView recyclerView, int i) {
            int mo3994o0;
            super.mo4199a(recyclerView, i);
            View mo4550f = PreviewActivity.this.f20051I.mo4550f(PreviewActivity.this.f20052J);
            if (mo4550f == null || PreviewActivity.this.f20056N == (mo3994o0 = PreviewActivity.this.f20052J.mo3994o0(mo4550f))) {
                return;
            }
            PreviewActivity.this.f20056N = mo3994o0;
            PreviewActivity.this.f20060R.mo18708J(-1);
            TextView textView = PreviewActivity.this.f20046B;
            PreviewActivity previewActivity = PreviewActivity.this;
            textView.setText(previewActivity.getString(C3094j.f12975h, new Object[]{Integer.valueOf(previewActivity.f20056N + 1), Integer.valueOf(PreviewActivity.this.f20054L.size())}));
            PreviewActivity.this.m23199W0();
        }
    }

    public PreviewActivity() {
        boolean z = false;
        this.f20057O = C3114a.f13113d == 1;
        this.f20058P = C3113a.m14751c() == C3114a.f13113d ? true : z;
    }

    /* renamed from: H0 */
    private void m23184H0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int m2466b = C0453b.m2466b(this, C3087c.f12855e);
            this.f20061S = m2466b;
            if (!C3115a.m14769a(m2466b)) {
                return;
            }
            getWindow().addFlags(67108864);
        }
    }

    /* renamed from: I0 */
    private void m23185I0() {
        Intent intent = new Intent();
        intent.putExtra("keyOfPreviewClickDone", false);
        setResult(this.f20055M, intent);
        finish();
    }

    /* renamed from: J0 */
    private void m23186J0() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5139c());
        alphaAnimation.setDuration(300L);
        this.f20064v.startAnimation(alphaAnimation);
        this.f20065w.startAnimation(alphaAnimation);
        this.f20067y = false;
        this.f20062t.removeCallbacks(this.f20066x);
        this.f20062t.postDelayed(this.f20063u, 300L);
    }

    /* renamed from: K0 */
    private void m23187K0() {
        AbstractC0051a mo195n0 = mo195n0();
        if (mo195n0 != null) {
            mo195n0.mo230l();
        }
    }

    /* renamed from: L0 */
    private void m23188L0() {
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("keyOfPreviewAlbumItemIndex", 0);
        this.f20054L.clear();
        if (intExtra == -1) {
            this.f20054L.addAll(C3113a.f13108a);
        } else {
            this.f20054L.addAll(C3101a.f13074a.mo10520d(intExtra));
        }
        int intExtra2 = intent.getIntExtra("keyOfPreviewPhotoIndex", 0);
        this.f20053K = intExtra2;
        this.f20056N = intExtra2;
        this.f20067y = true;
    }

    /* renamed from: M0 */
    private void m23189M0() {
        this.f20049G = (RecyclerView) findViewById(C3090f.f12903b0);
        this.f20050H = new C5165c(this, this.f20054L, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20052J = linearLayoutManager;
        this.f20049G.setLayoutManager(linearLayoutManager);
        this.f20049G.setAdapter(this.f20050H);
        this.f20049G.mo3848l1(this.f20053K);
        m23199W0();
        C0750p c0750p = new C0750p();
        this.f20051I = c0750p;
        c0750p.mo4577b(this.f20049G);
        this.f20049G.mo3847l(new C5140d());
        this.f20046B.setText(getString(C3094j.f12975h, new Object[]{Integer.valueOf(this.f20053K + 1), Integer.valueOf(this.f20054L.size())}));
    }

    /* renamed from: N0 */
    private void m23190N0() {
        m23192P0(C3090f.f12920k, C3090f.f12921k0, C3090f.f12935r0);
        this.f20065w = (FrameLayout) findViewById(C3090f.f12893T);
        if (!C3132b.m14800a().mo10566d(this)) {
            ((FrameLayout) findViewById(C3090f.f12887N)).setFitsSystemWindows(true);
            this.f20065w.setPadding(0, C3132b.m14800a().mo10565b(this), 0, 0);
            if (C3115a.m14769a(this.f20061S)) {
                C3132b.m14800a().mo10567h(this, true);
            }
        }
        this.f20064v = (RelativeLayout) findViewById(C3090f.f12885L);
        this.f20048D = (ImageView) findViewById(C3090f.f12881H);
        this.f20046B = (TextView) findViewById(C3090f.f12923l0);
        this.f20047C = (PressedTextView) findViewById(C3090f.f12919j0);
        this.f20045A = (TextView) findViewById(C3090f.f12925m0);
        this.f20059Q = (FrameLayout) findViewById(C3090f.f12912g);
        this.f20060R = (PreviewFragment) mo3155c0().mo3343X(C3090f.f12914h);
        if (C3114a.f13121l) {
            m23191O0();
        } else {
            this.f20045A.setVisibility(8);
        }
        m23193Q0(this.f20045A, this.f20047C, this.f20048D);
        m23189M0();
        m23194R0();
    }

    /* renamed from: O0 */
    private void m23191O0() {
        TextView textView;
        int i;
        if (C3114a.f13124o) {
            textView = this.f20045A;
            i = C3087c.f12852b;
        } else if (C3114a.f13122m) {
            textView = this.f20045A;
            i = C3087c.f12853c;
        } else {
            textView = this.f20045A;
            i = C3087c.f12854d;
        }
        textView.setTextColor(C0453b.m2466b(this, i));
    }

    /* renamed from: P0 */
    private void m23192P0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: Q0 */
    private void m23193Q0(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: R0 */
    private void m23194R0() {
        if (C3113a.m14758j()) {
            if (this.f20047C.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20047C.startAnimation(scaleAnimation);
            }
            this.f20047C.setVisibility(8);
            this.f20059Q.setVisibility(8);
            return;
        }
        if (8 == this.f20047C.getVisibility()) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
            scaleAnimation2.setDuration(200L);
            this.f20047C.startAnimation(scaleAnimation2);
        }
        this.f20059Q.setVisibility(0);
        this.f20047C.setVisibility(0);
        this.f20047C.setText(getString(C3094j.f12976i, new Object[]{Integer.valueOf(C3113a.m14751c()), Integer.valueOf(C3114a.f13113d)}));
    }

    /* renamed from: S0 */
    private void m23195S0() {
        if (Build.VERSION.SDK_INT >= 16) {
            C3132b.m14800a().mo10570n(this, this.f20068z);
        }
        this.f20067y = true;
        this.f20062t.removeCallbacks(this.f20063u);
        this.f20062t.post(this.f20066x);
    }

    /* renamed from: T0 */
    private void m23196T0(C3106c c3106c) {
        if (!C3113a.m14758j()) {
            if (C3113a.m14753e(0).equals(c3106c.f13089c)) {
                C3113a.m14762n(c3106c);
                m23199W0();
            }
            C3113a.m14761m(0);
        }
        C3113a.m14749a(c3106c);
        m23199W0();
    }

    /* renamed from: U0 */
    public static void m23197U0(Activity activity, int i, int i2) {
        Intent intent = new Intent(activity, PreviewActivity.class);
        intent.putExtra("keyOfPreviewAlbumItemIndex", i);
        intent.putExtra("keyOfPreviewPhotoIndex", i2);
        activity.startActivityForResult(intent, 13);
    }

    /* renamed from: V0 */
    private void m23198V0() {
        if (this.f20067y) {
            m23186J0();
        } else {
            m23195S0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m23199W0() {
        if (this.f20054L.get(this.f20056N).f13096j) {
            this.f20048D.setImageResource(C3089e.f12873g);
            if (!C3113a.m14758j()) {
                int i = 0;
                while (true) {
                    if (i >= C3113a.m14751c()) {
                        break;
                    } else if (this.f20054L.get(this.f20056N).f13089c.equals(C3113a.m14753e(i))) {
                        this.f20060R.mo18708J(i);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            this.f20048D.setImageResource(C3089e.f12872f);
        }
        this.f20060R.mo18707I();
        m23194R0();
    }

    /* renamed from: X0 */
    private void m23200X0() {
        String string;
        this.f20055M = -1;
        C3106c c3106c = this.f20054L.get(this.f20056N);
        if (this.f20057O) {
            m23196T0(c3106c);
        } else if (this.f20058P) {
            if (!c3106c.f13096j) {
                Toast.makeText(this, C3114a.m14768f() ? getString(C3094j.f12982o, new Object[]{Integer.valueOf(C3114a.f13113d)}) : C3114a.f13132w ? getString(C3094j.f12980m, new Object[]{Integer.valueOf(C3114a.f13113d)}) : getString(C3094j.f12981n, new Object[]{Integer.valueOf(C3114a.f13113d)}), 0).show();
                return;
            }
            C3113a.m14762n(c3106c);
            if (this.f20058P) {
                this.f20058P = false;
            }
            m23199W0();
        } else {
            boolean z = !c3106c.f13096j;
            c3106c.f13096j = z;
            if (z) {
                int m14749a = C3113a.m14749a(c3106c);
                if (m14749a != 0) {
                    c3106c.f13096j = false;
                    if (m14749a == -2) {
                        string = getString(C3094j.f12982o, new Object[]{Integer.valueOf(C3114a.f13115f)});
                    } else if (m14749a != -1) {
                        return;
                    } else {
                        string = getString(C3094j.f12981n, new Object[]{Integer.valueOf(C3114a.f13114e)});
                    }
                    Toast.makeText(this, string, 0).show();
                    return;
                } else if (C3113a.m14751c() == C3114a.f13113d) {
                    this.f20058P = true;
                }
            } else {
                C3113a.m14762n(c3106c);
                this.f20060R.mo18708J(-1);
                if (this.f20058P) {
                    this.f20058P = false;
                }
            }
            m23199W0();
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5165c.AbstractC5171f
    /* renamed from: B */
    public void mo18698B() {
        if (this.f20067y) {
            m23186J0();
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5165c.AbstractC5171f
    /* renamed from: i */
    public void mo18699i() {
        m23198V0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m23185I0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (C3090f.f12920k == id) {
            m23185I0();
        } else if (C3090f.f12935r0 == id || C3090f.f12881H == id) {
            m23200X0();
        } else if (C3090f.f12925m0 == id) {
            if (!C3114a.f13122m) {
                Toast.makeText(this, C3114a.f13123n, 0).show();
                return;
            }
            C3114a.f13124o = !C3114a.f13124o;
            m23191O0();
        } else if (C3090f.f12919j0 != id) {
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
        this.f20068z = getWindow().getDecorView();
        C3132b.m14800a().mo10569m(this, this.f20068z);
        setContentView(C3092h.f12951b);
        m23187K0();
        m23184H0();
        if (C3101a.f13074a == null) {
            finish();
            return;
        }
        m23188L0();
        m23190N0();
    }

    @Override // com.huantansheng.easyphotos.p332ui.PreviewFragment.AbstractC5141a
    /* renamed from: x */
    public void mo18701x(int i) {
        String m14753e = C3113a.m14753e(i);
        for (int i2 = 0; i2 < this.f20054L.size(); i2++) {
            if (TextUtils.equals(m14753e, this.f20054L.get(i2).f13089c)) {
                this.f20049G.mo3848l1(i2);
                this.f20056N = i2;
                this.f20046B.setText(getString(C3094j.f12975h, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(this.f20054L.size())}));
                this.f20060R.mo18708J(i);
                m23199W0();
                return;
            }
        }
    }
}
