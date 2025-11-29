package com.huantansheng.easyphotos.p336ui;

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
import androidx.recyclerview.widget.C0774p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.PreviewFragment;
import com.huantansheng.easyphotos.p336ui.p337a.C5263c;
import com.huantansheng.easyphotos.p336ui.widget.PressedTextView;
import java.util.ArrayList;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3131e;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p228b.C3143a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p236a.C3157a;
import p063c.p221k.p222a.p235q.p242g.C3174b;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity */
/* loaded from: classes.dex */
public class PreviewActivity extends AppCompatActivity implements C5263c.AbstractC5269f, View.OnClickListener, PreviewFragment.AbstractC5239a {

    /* renamed from: A */
    private TextView f20231A;

    /* renamed from: B */
    private TextView f20232B;

    /* renamed from: C */
    private PressedTextView f20233C;

    /* renamed from: D */
    private ImageView f20234D;

    /* renamed from: G */
    private RecyclerView f20235G;

    /* renamed from: H */
    private C5263c f20236H;

    /* renamed from: I */
    private C0774p f20237I;

    /* renamed from: J */
    private LinearLayoutManager f20238J;

    /* renamed from: K */
    private int f20239K;

    /* renamed from: O */
    private boolean f20243O;

    /* renamed from: P */
    private boolean f20244P;

    /* renamed from: Q */
    private FrameLayout f20245Q;

    /* renamed from: R */
    private PreviewFragment f20246R;

    /* renamed from: S */
    private int f20247S;

    /* renamed from: v */
    private RelativeLayout f20250v;

    /* renamed from: w */
    private FrameLayout f20251w;

    /* renamed from: y */
    private boolean f20253y;

    /* renamed from: z */
    View f20254z;

    /* renamed from: t */
    private final Handler f20248t = new Handler();

    /* renamed from: u */
    private final Runnable f20249u = new RunnableC5235a();

    /* renamed from: x */
    private final Runnable f20252x = new RunnableC5236b();

    /* renamed from: L */
    private ArrayList<C3148c> f20240L = new ArrayList<>();

    /* renamed from: M */
    private int f20241M = 0;

    /* renamed from: N */
    private int f20242N = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$a */
    /* loaded from: classes.dex */
    class RunnableC5235a implements Runnable {
        RunnableC5235a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3174b m15971a = C3174b.m15971a();
            PreviewActivity previewActivity = PreviewActivity.this;
            m15971a.m15960l(previewActivity, previewActivity.f20254z);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$b */
    /* loaded from: classes.dex */
    class RunnableC5236b implements Runnable {
        RunnableC5236b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewActivity.this.f20250v.setVisibility(0);
            PreviewActivity.this.f20251w.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PreviewActivity$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC5237c implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC5237c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PreviewActivity.this.f20250v.setVisibility(8);
            PreviewActivity.this.f20251w.setVisibility(8);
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
    public class C5238d extends RecyclerView.AbstractC0695t {
        C5238d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8930a(RecyclerView recyclerView, int i) {
            int m24639o0;
            super.mo8930a(recyclerView, i);
            View mo23822f = PreviewActivity.this.f20237I.mo23822f(PreviewActivity.this.f20238J);
            if (mo23822f == null || PreviewActivity.this.f20242N == (m24639o0 = PreviewActivity.this.f20238J.m24639o0(mo23822f))) {
                return;
            }
            PreviewActivity.this.f20242N = m24639o0;
            PreviewActivity.this.f20246R.m8928M(-1);
            TextView textView = PreviewActivity.this.f20232B;
            PreviewActivity previewActivity = PreviewActivity.this;
            textView.setText(previewActivity.getString(C3136j.f13009h, new Object[]{Integer.valueOf(previewActivity.f20242N + 1), Integer.valueOf(PreviewActivity.this.f20240L.size())}));
            PreviewActivity.this.m8932g1();
        }
    }

    public PreviewActivity() {
        boolean z = false;
        this.f20243O = C3156a.f13147d == 1;
        this.f20244P = C3155a.m16014c() == C3156a.f13147d ? true : z;
    }

    /* renamed from: R0 */
    private void m8947R0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int m25682b = C0464b.m25682b(this, C3129c.f12889e);
            this.f20247S = m25682b;
            if (!C3157a.m15996a(m25682b)) {
                return;
            }
            getWindow().addFlags(67108864);
        }
    }

    /* renamed from: S0 */
    private void m8946S0() {
        Intent intent = new Intent();
        intent.putExtra("keyOfPreviewClickDone", false);
        setResult(this.f20241M, intent);
        finish();
    }

    /* renamed from: T0 */
    private void m8945T0() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5237c());
        alphaAnimation.setDuration(300L);
        this.f20250v.startAnimation(alphaAnimation);
        this.f20251w.startAnimation(alphaAnimation);
        this.f20253y = false;
        this.f20248t.removeCallbacks(this.f20252x);
        this.f20248t.postDelayed(this.f20249u, 300L);
    }

    /* renamed from: U0 */
    private void m8944U0() {
        AbstractC0061a m27476x0 = m27476x0();
        if (m27476x0 != null) {
            m27476x0.mo27280l();
        }
    }

    /* renamed from: V0 */
    private void m8943V0() {
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("keyOfPreviewAlbumItemIndex", 0);
        this.f20240L.clear();
        if (intExtra == -1) {
            this.f20240L.addAll(C3155a.f13142a);
        } else {
            this.f20240L.addAll(C3143a.f13108a.m16038d(intExtra));
        }
        int intExtra2 = intent.getIntExtra("keyOfPreviewPhotoIndex", 0);
        this.f20239K = intExtra2;
        this.f20242N = intExtra2;
        this.f20253y = true;
    }

    /* renamed from: W0 */
    private void m8942W0() {
        this.f20235G = (RecyclerView) findViewById(C3132f.f12937b0);
        this.f20236H = new C5263c(this, this.f20240L, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.f20238J = linearLayoutManager;
        this.f20235G.setLayoutManager(linearLayoutManager);
        this.f20235G.setAdapter(this.f20236H);
        this.f20235G.m24750m1(this.f20239K);
        m8932g1();
        C0774p c0774p = new C0774p();
        this.f20237I = c0774p;
        c0774p.m24093b(this.f20235G);
        this.f20235G.m24755l(new C5238d());
        this.f20232B.setText(getString(C3136j.f13009h, new Object[]{Integer.valueOf(this.f20239K + 1), Integer.valueOf(this.f20240L.size())}));
    }

    /* renamed from: X0 */
    private void m8941X0() {
        m8939Z0(C3132f.f12954k, C3132f.f12955k0, C3132f.f12969r0);
        this.f20251w = (FrameLayout) findViewById(C3132f.f12927T);
        if (!C3174b.m15971a().m15968d(this)) {
            ((FrameLayout) findViewById(C3132f.f12921N)).setFitsSystemWindows(true);
            this.f20251w.setPadding(0, C3174b.m15971a().m15970b(this), 0, 0);
            if (C3157a.m15996a(this.f20247S)) {
                C3174b.m15971a().m15964h(this, true);
            }
        }
        this.f20250v = (RelativeLayout) findViewById(C3132f.f12919L);
        this.f20234D = (ImageView) findViewById(C3132f.f12915H);
        this.f20232B = (TextView) findViewById(C3132f.f12957l0);
        this.f20233C = (PressedTextView) findViewById(C3132f.f12953j0);
        this.f20231A = (TextView) findViewById(C3132f.f12959m0);
        this.f20245Q = (FrameLayout) findViewById(C3132f.f12946g);
        this.f20246R = (PreviewFragment) m25370m0().m25223X(C3132f.f12948h);
        if (C3156a.f13155l) {
            m8940Y0();
        } else {
            this.f20231A.setVisibility(8);
        }
        m8938a1(this.f20231A, this.f20233C, this.f20234D);
        m8942W0();
        m8937b1();
    }

    /* renamed from: Y0 */
    private void m8940Y0() {
        TextView textView;
        int i;
        if (C3156a.f13158o) {
            textView = this.f20231A;
            i = C3129c.f12886b;
        } else if (C3156a.f13156m) {
            textView = this.f20231A;
            i = C3129c.f12887c;
        } else {
            textView = this.f20231A;
            i = C3129c.f12888d;
        }
        textView.setTextColor(C0464b.m25682b(this, i));
    }

    /* renamed from: Z0 */
    private void m8939Z0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: a1 */
    private void m8938a1(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: b1 */
    private void m8937b1() {
        if (C3155a.m16007j()) {
            if (this.f20233C.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20233C.startAnimation(scaleAnimation);
            }
            this.f20233C.setVisibility(8);
            this.f20245Q.setVisibility(8);
            return;
        }
        if (8 == this.f20233C.getVisibility()) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
            scaleAnimation2.setDuration(200L);
            this.f20233C.startAnimation(scaleAnimation2);
        }
        this.f20245Q.setVisibility(0);
        this.f20233C.setVisibility(0);
        this.f20233C.setText(getString(C3136j.f13010i, new Object[]{Integer.valueOf(C3155a.m16014c()), Integer.valueOf(C3156a.f13147d)}));
    }

    /* renamed from: c1 */
    private void m8936c1() {
        if (Build.VERSION.SDK_INT >= 16) {
            C3174b.m15971a().m15958n(this, this.f20254z);
        }
        this.f20253y = true;
        this.f20248t.removeCallbacks(this.f20249u);
        this.f20248t.post(this.f20252x);
    }

    /* renamed from: d1 */
    private void m8935d1(C3148c c3148c) {
        if (!C3155a.m16007j()) {
            if (C3155a.m16012e(0).equals(c3148c.f13123c)) {
                C3155a.m16003n(c3148c);
                m8932g1();
            }
            C3155a.m16004m(0);
        }
        C3155a.m16016a(c3148c);
        m8932g1();
    }

    /* renamed from: e1 */
    public static void m8934e1(Activity activity, int i, int i2) {
        Intent intent = new Intent(activity, PreviewActivity.class);
        intent.putExtra("keyOfPreviewAlbumItemIndex", i);
        intent.putExtra("keyOfPreviewPhotoIndex", i2);
        activity.startActivityForResult(intent, 13);
    }

    /* renamed from: f1 */
    private void m8933f1() {
        if (this.f20253y) {
            m8945T0();
        } else {
            m8936c1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g1 */
    public void m8932g1() {
        if (this.f20240L.get(this.f20242N).f13130j) {
            this.f20234D.setImageResource(C3131e.f12907g);
            if (!C3155a.m16007j()) {
                int i = 0;
                while (true) {
                    if (i >= C3155a.m16014c()) {
                        break;
                    } else if (this.f20240L.get(this.f20242N).f13123c.equals(C3155a.m16012e(i))) {
                        this.f20246R.m8928M(i);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            this.f20234D.setImageResource(C3131e.f12906f);
        }
        this.f20246R.m8929L();
        m8937b1();
    }

    /* renamed from: h1 */
    private void m8931h1() {
        String string;
        this.f20241M = -1;
        C3148c c3148c = this.f20240L.get(this.f20242N);
        if (this.f20243O) {
            m8935d1(c3148c);
        } else if (this.f20244P) {
            if (!c3148c.f13130j) {
                Toast.makeText(this, C3156a.m15997f() ? getString(C3136j.f13016o, new Object[]{Integer.valueOf(C3156a.f13147d)}) : C3156a.f13166w ? getString(C3136j.f13014m, new Object[]{Integer.valueOf(C3156a.f13147d)}) : getString(C3136j.f13015n, new Object[]{Integer.valueOf(C3156a.f13147d)}), 0).show();
                return;
            }
            C3155a.m16003n(c3148c);
            if (this.f20244P) {
                this.f20244P = false;
            }
            m8932g1();
        } else {
            boolean z = !c3148c.f13130j;
            c3148c.f13130j = z;
            if (z) {
                int m16016a = C3155a.m16016a(c3148c);
                if (m16016a != 0) {
                    c3148c.f13130j = false;
                    if (m16016a == -2) {
                        string = getString(C3136j.f13016o, new Object[]{Integer.valueOf(C3156a.f13149f)});
                    } else if (m16016a != -1) {
                        return;
                    } else {
                        string = getString(C3136j.f13015n, new Object[]{Integer.valueOf(C3156a.f13148e)});
                    }
                    Toast.makeText(this, string, 0).show();
                    return;
                } else if (C3155a.m16014c() == C3156a.f13147d) {
                    this.f20244P = true;
                }
            } else {
                C3155a.m16003n(c3148c);
                this.f20246R.m8928M(-1);
                if (this.f20244P) {
                    this.f20244P = false;
                }
            }
            m8932g1();
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.PreviewFragment.AbstractC5239a
    /* renamed from: D */
    public void mo8927D(int i) {
        String m16012e = C3155a.m16012e(i);
        for (int i2 = 0; i2 < this.f20240L.size(); i2++) {
            if (TextUtils.equals(m16012e, this.f20240L.get(i2).f13123c)) {
                this.f20235G.m24750m1(i2);
                this.f20242N = i2;
                this.f20232B.setText(getString(C3136j.f13009h, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(this.f20240L.size())}));
                this.f20246R.m8928M(i);
                m8932g1();
                return;
            }
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5263c.AbstractC5269f
    /* renamed from: I */
    public void mo8851I() {
        if (this.f20253y) {
            m8945T0();
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5263c.AbstractC5269f
    /* renamed from: j */
    public void mo8850j() {
        m8933f1();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m8946S0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (C3132f.f12954k == id) {
            m8946S0();
        } else if (C3132f.f12969r0 == id || C3132f.f12915H == id) {
            m8931h1();
        } else if (C3132f.f12959m0 == id) {
            if (!C3156a.f13156m) {
                Toast.makeText(this, C3156a.f13157n, 0).show();
                return;
            }
            C3156a.f13158o = !C3156a.f13158o;
            m8940Y0();
        } else if (C3132f.f12953j0 != id) {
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
        this.f20254z = getWindow().getDecorView();
        C3174b.m15971a().m15959m(this, this.f20254z);
        setContentView(C3134h.f12985b);
        m8944U0();
        m8947R0();
        if (C3143a.f13108a == null) {
            finish();
            return;
        }
        m8943V0();
        m8941X0();
    }
}
