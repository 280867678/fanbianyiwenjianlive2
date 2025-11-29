package d.e.d.g1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.video.f;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.duoduo.util.w0.d;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.b.g.q;
import d.e.d.h1.u;
import d.e.d.u0.b;
import d.e.d.u0.c;
import e.a.a.c.c;
import e.a.a.d.b.s.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import master.flame.danmaku.ui.widget.DanmakuView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SongDetailFragment.java */
/* loaded from: classes.dex */
public class j extends d.e.d.h1.n implements View.OnClickListener {
    private static final String b2 = "SongDetailFragment";
    private List<RadioButton> C1;
    private boolean D1;
    private com.duoduo.data.model.r F1;
    private d.e.d.g1.e G1;
    private DanmakuView H1;
    private e.a.a.d.b.s.d I1;
    private RoundImageView L1;
    private View M1;
    private TextView N1;
    private TextView O1;
    private ImageView P1;
    private Timer Q1;
    private RelativeLayout R1;
    private ImageView S1;
    private int T1;
    private View V1;
    private List<View> W1;
    private List<TextView> X1;
    private List<ImageView> Y1;
    private boolean Z1;
    private ExpandableListView c1;
    private TextView d1;
    private TextView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private ImageView j1;
    private TextView k1;
    private ImageView l1;
    private TextView m1;
    private String n1;
    private ImageView o1;
    private TextView p1;
    private NativeAdContainer q1;
    private TextView r1;
    private TextView s1;
    private ImageView t1;
    private View u1;
    private EditText v1;
    private TextView w1;
    private List<com.duoduo.data.model.v> A1 = null;
    private com.duoduo.data.model.f B1 = null;
    private int E1 = 0;
    private LinkedList<com.duoduo.data.model.f> J1 = new LinkedList<>();
    private e.a.a.d.c.a K1 = new k();
    CompoundButton.OnCheckedChangeListener U1 = new y();
    boolean a2 = false;
    private List<com.duoduo.data.model.c> y1 = new ArrayList();
    private SparseArray<List<com.duoduo.data.model.f>> z1 = new SparseArray<>();
    private List<com.duoduo.data.model.c> x1 = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8483a;

        a(com.duoduo.ui.widgets.g gVar) {
            this.f8483a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8483a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.b(j.this.B1, j.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class a0 implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8485a;

        a0(com.duoduo.ui.widgets.g gVar) {
            this.f8485a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8485a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a(j.this.B1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8487a;

        b(com.duoduo.ui.widgets.g gVar) {
            this.f8487a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8487a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a(j.this.B1, j.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class b0 implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8489a;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager = (InputMethodManager) j.this.b().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(j.this.v1, 0);
                }
            }
        }

        b0(com.duoduo.ui.widgets.g gVar) {
            this.f8489a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8489a;
            if (gVar != null) {
                gVar.dismiss();
            }
            j.this.u1.setVisibility(0);
            EditText editText = j.this.v1;
            editText.setHint(k0.b((int) R.string.ugc_replay) + j.this.B1.f3625j);
            j.this.v1.requestFocus();
            j.this.v1.post(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8492a;

        c(com.duoduo.ui.widgets.g gVar) {
            this.f8492a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8492a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.b(j.this.B1, j.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class c0 implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f8494a;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements c.o0 {
            a() {
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                j jVar = j.this;
                jVar.a(jVar.B1, i2);
            }
        }

        c0(com.duoduo.ui.widgets.g gVar) {
            this.f8494a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f8494a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a((Activity) j.this.b(), (c.o0) new a());
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class d implements q.g {
        d() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            j.this.T0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
            o0.b("登陆", "失败");
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class e implements q.g {
        e() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (!d.e.b.g.d.c().c(j.this.F1.f3687a)) {
                if (((d.e.d.h1.m) j.this).H0.f3680d == null) {
                    d.e.d.u0.c.a(j.this.F1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.m) j.this).H0.f3678b, "" + ((d.e.d.h1.m) j.this).H0.f3679c);
                } else {
                    d.e.d.u0.c.a(j.this.F1, String.valueOf(((d.e.d.h1.m) j.this).H0.f3680d), "" + ((d.e.d.h1.m) j.this).H0.f3678b, "" + ((d.e.d.h1.m) j.this).H0.f3679c);
                }
                j.this.h1.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_btn_fav_pressed, 0, 0);
                j.this.h1.setText(String.format(k0.b((int) R.string.ugc_fav), k0.a(j.this.F1.m + 1)));
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class f implements q.g {

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements f.o {
            a() {
            }

            @Override // com.duoduo.ui.video.f.o
            public void a(int i2, int i3, int i4) {
                if (i2 == 0) {
                    j.this.H0();
                }
            }
        }

        f() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.u0.c.a(j.this.h(), j.this.F1.f3687a, j.this.F1.f3690d, "SongId", new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class g implements c.n0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8502a;

        g(String str) {
            this.f8502a = str;
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            j.this.v1.setText("");
            j.this.B1 = null;
            j.this.v1.setHint("");
            d.e.b.a.CommentSet.add(this.f8502a);
            j.this.H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class h implements c.n0 {
        h() {
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            j.this.B1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class i implements c.n0 {
        i() {
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class k extends e.a.a.d.c.a {
        k() {
        }

        @Override // e.a.a.d.c.a
        protected e.a.a.d.b.m e() {
            return new e.a.a.d.b.s.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class l implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8511a;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements c.o0 {
            a() {
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                j jVar = j.this;
                jVar.a(jVar.F1, i2);
            }
        }

        l(Dialog dialog) {
            this.f8511a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8511a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.c.a((Activity) j.this.b(), (c.o0) new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class m implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8514a;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f8516a;

            a(View view) {
                this.f8516a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    j.this.a(this.f8516a.getContext(), com.duoduo.util.e.b(j.this.F1.c()));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }

        m(Dialog dialog) {
            this.f8514a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8514a;
            if (dialog != null) {
                dialog.dismiss();
            }
            com.duoduo.util.w.a(w.b.NORMAL, new a(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class n implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8518a;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements b.AbstractC0255b {
            a() {
            }

            @Override // d.e.d.u0.b.AbstractC0255b
            public void a(int i2, Bitmap bitmap) {
                if (i2 != 0 || bitmap == null) {
                    n0.a("自定义封面失败");
                    return;
                }
                j.this.j1.setImageBitmap(null);
                j.this.j1.setImageBitmap(bitmap);
                String a2 = com.duoduo.util.i.a(23);
                File file = new File(a2);
                if (file.exists() || file.mkdirs()) {
                    f0.b("" + j.this.F1.f3687a, true);
                    d.e.d.u0.b.a(a2 + d.e.b.g.q.k().c() + LoginConstants.UNDER_LINE + j.this.F1.f3687a + ".jpg", bitmap);
                    return;
                }
                n0.a("自定义封面失败, MKDIR ERROR");
            }
        }

        n(Dialog dialog) {
            this.f8518a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8518a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.b.a().a(j.this.b(), 5, 5, 500, 500, new a());
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class o extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Timer f8521a;

        o(Timer timer) {
            this.f8521a = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (j.this.H1 != null && j.this.H1.f()) {
                if (j.this.J1.isEmpty()) {
                    this.f8521a.cancel();
                    return;
                }
                com.duoduo.data.model.f fVar = (com.duoduo.data.model.f) j.this.J1.pop();
                if (fVar.f3617b.length() > 15) {
                    j.this.d(fVar.f3617b.substring(0, 15).trim());
                    com.duoduo.data.model.f fVar2 = new com.duoduo.data.model.f();
                    fVar2.f3617b = fVar.f3617b.substring(15).trim();
                    j.this.J1.push(fVar2);
                    return;
                }
                j.this.d(fVar.f3617b.trim());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class p implements c.d {
        p() {
        }

        @Override // e.a.a.c.c.d
        public void a(e.a.a.d.b.f fVar) {
        }

        @Override // e.a.a.c.c.d
        public void b(e.a.a.d.b.d dVar) {
        }

        @Override // e.a.a.c.c.d
        public void m() {
        }

        @Override // e.a.a.c.c.d
        public void n() {
            j.this.H1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class q implements d.a<JSONObject> {
        q() {
        }

        public void a(JSONObject jSONObject) {
            j jVar = j.this;
            if (!jVar.a2) {
                jVar.a2 = jVar.d(jSONObject);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class r implements d.c<JSONObject> {
        r() {
        }

        public void a(JSONObject jSONObject) {
            j jVar = j.this;
            if (!jVar.a2) {
                jVar.a2 = jVar.d(jSONObject);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class s implements d.b {
        s() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class t implements Animation.AnimationListener {

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context i2 = j.this.i();
                if (i2 != null) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(i2, 17432577);
                    j.this.N1.setAnimation(loadAnimation);
                    j.this.M1.setAnimation(loadAnimation);
                    j.this.N1.setVisibility(8);
                    j.this.M1.setVisibility(8);
                }
            }
        }

        t() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j.this.M1.postDelayed(new a(), 1500L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class u extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LinkedList f8529a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f8530b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f8531c;

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.duoduo.data.model.v f8533a;

            a(com.duoduo.data.model.v vVar) {
                this.f8533a = vVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.N1.setText("X" + this.f8533a.y);
                j.this.O1.setText(this.f8533a.f3720d.trim());
                com.duoduo.util.u0.b.a(this.f8533a.b(), j.this.L1);
                com.duoduo.util.u0.b.a(com.duoduo.data.model.i.a(this.f8533a.s, 50), j.this.P1);
                j.this.M1.setVisibility(0);
                j.this.M1.startAnimation(u.this.f8530b);
            }
        }

        /* compiled from: SongDetailFragment.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.N1.setVisibility(0);
                j.this.N1.startAnimation(u.this.f8531c);
            }
        }

        u(LinkedList linkedList, ScaleAnimation scaleAnimation, ScaleAnimation scaleAnimation2) {
            this.f8529a = linkedList;
            this.f8530b = scaleAnimation;
            this.f8531c = scaleAnimation2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.f8529a.isEmpty()) {
                j.this.Q1.cancel();
                return;
            }
            j.this.M1.post(new a((com.duoduo.data.model.v) this.f8529a.pop()));
            j.this.M1.postDelayed(new b(), 200L);
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class v implements TextWatcher {
        v() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (i4 > 0) {
                j.this.w1.setText("发送");
            } else {
                j.this.w1.setText("取消");
            }
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class w implements u.b {
        w() {
        }

        @Override // d.e.d.h1.u.b
        public void a(View view) {
            j.this.u1.setVisibility(0);
            j.this.v1.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) j.this.b().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(j.this.v1, 0);
            }
        }

        @Override // d.e.d.h1.u.b
        public void b(View view) {
            j.this.N0();
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class x implements ExpandableListView.OnChildClickListener {
        x() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView expandableListView, View view, int i2, int i3, long j2) {
            j jVar = j.this;
            jVar.B1 = jVar.G1.getChild(i2, i3);
            j.this.W0();
            return false;
        }
    }

    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    class y implements CompoundButton.OnCheckedChangeListener {
        y() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z && !j.this.D1) {
                d.e.d.u0.c.a(j.this.F1.f3691e, j.this.F1.f3687a, j.this.F1.f3690d, d.e.b.a.SongChnMap.get(compoundButton.getText().toString()).intValue());
                for (int i2 = 0; i2 < j.this.C1.size(); i2++) {
                    ((RadioButton) j.this.C1.get(i2)).setChecked(false);
                }
                compoundButton.setChecked(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public class z implements Runnable {
        z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.d(d.e.b.g.a.SONG_DETAIL_FEED_EVENT, "AdClick");
        }
    }

    public j() {
        this.I0 = true;
        this.f0 = k0.b((int) R.string.app_name);
        this.g0 = k0.b((int) R.string.ugc_song_detail);
        this.x1.add(new com.duoduo.data.model.c(1, k0.b((int) R.string.ugc_none_comment_tips)));
    }

    private void M0() {
        int i2;
        if (this.Z1) {
            i2 = com.duoduo.util.j.a(240.0f);
            this.S1.setImageResource(R.drawable.ic_full_screen);
        } else {
            i2 = com.duoduo.util.j.a(400.0f);
            this.S1.setImageResource(R.drawable.ic_exit_full_screen);
        }
        ViewGroup.LayoutParams layoutParams = this.R1.getLayoutParams();
        layoutParams.height = i2;
        this.R1.setLayoutParams(layoutParams);
        this.Z1 = !this.Z1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new f());
    }

    private void O0() {
        List<com.duoduo.data.model.v> list;
        if (!this.a2 && this.F1 != null && (list = this.A1) != null && list.size() != 0 && this.A1.get(0).x > 0) {
            com.duoduo.util.w0.k.c().a(d.e.b.c.c(this.F1.f3687a, 1), (d.a<JSONObject>) new q(), true, true, (d.c<JSONObject>) new r(), (d.b) new s());
        }
    }

    private void P0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (com.duoduo.data.model.q) g2.getSerializable("request");
            this.n1 = g2.getString("from");
            if ("Share".equals(this.n1)) {
                this.T1 = this.H0.f3681e;
            } else {
                this.F1 = (com.duoduo.data.model.r) d.e.b.a.IntMap.get(this.H0.f3681e);
            }
        }
    }

    private void Q0() {
        if (this.E1 != this.F1.f3687a) {
            if (d.e.b.g.a.L().q()) {
                com.duoduo.data.model.y.f h2 = d.e.b.g.a.L().h();
                if (h2 != null) {
                    this.q1.setVisibility(0);
                    this.r1.setText(h2.h());
                    this.s1.setText(h2.a());
                    com.duoduo.util.u0.b.a(h2.c(), this.t1);
                    h2.a(new z());
                    h2.a(i(), this.q1, this.t1, d.e.b.g.a.SONG_DETAIL_FEED_EVENT, "AdShow");
                    this.E1 = this.F1.f3687a;
                    return;
                }
                this.q1.setVisibility(8);
                return;
            }
            this.q1.setVisibility(8);
        }
    }

    private void R0() {
        if (!"UserDetail".equals(this.n1) && this.F1.f3690d != 0) {
            com.duoduo.data.model.v vVar = new com.duoduo.data.model.v();
            com.duoduo.data.model.r rVar = this.F1;
            vVar.f3717a = rVar.f3690d;
            vVar.f3720d = rVar.f3691e;
            d.e.d.o.b(b(), vVar);
        }
    }

    private void S0() {
        if ("Share".equals(this.n1)) {
            com.duoduo.data.model.r m2 = com.duoduo.media.e.x().m();
            if (m2 == null || this.F1.f3687a != m2.f3687a) {
                List<com.duoduo.data.model.r> i2 = com.duoduo.media.e.x().i();
                if (i2 == null) {
                    i2 = new ArrayList<>();
                }
                i2.add(this.F1);
                d.e.d.u0.c.a((Activity) b(), "Share", i2, i2.size() - 1, "Share", "Share", "Share");
            }
            this.n1 = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        this.v1.clearFocus();
        String trim = this.v1.getText().toString().trim();
        FragmentActivity b3 = b();
        com.duoduo.data.model.f fVar = this.B1;
        com.duoduo.data.model.r rVar = this.F1;
        d.e.d.u0.c.a(b3, fVar, 1, rVar.f3687a, rVar.f3688b, rVar.f3690d, trim, this.w0, new g(trim));
    }

    private void U0() {
        if (i() != null) {
            List<com.duoduo.data.model.v> list = this.A1;
            if (list == null || list.size() == 0) {
                this.V1.setVisibility(8);
                return;
            }
            this.V1.setVisibility(0);
            for (View view : this.W1) {
                view.setVisibility(8);
            }
            for (int i2 = 0; i2 < this.A1.size(); i2++) {
                com.duoduo.data.model.v vVar = this.A1.get(i2);
                if (vVar.x > 0) {
                    this.X1.get(i2).setText(vVar.x + "");
                    this.X1.get(i2).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, x().getDrawable(R.drawable.icon_coin), (Drawable) null);
                } else {
                    this.X1.get(i2).setText(vVar.y + "");
                    this.X1.get(i2).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, x().getDrawable(R.drawable.icon_flower), (Drawable) null);
                }
                if (!k0.e(vVar.f3723g)) {
                    com.duoduo.util.u0.b.c(vVar.b(), this.Y1.get(i2), R.drawable.default_user);
                } else {
                    this.Y1.get(i2).setImageResource(R.drawable.default_user);
                }
                this.W1.get(i2).setVisibility(0);
            }
        }
    }

    private void V0() {
        View view;
        this.p1.setVisibility(8);
        this.v0.setVisibility(0);
        com.duoduo.data.model.r rVar = this.F1;
        if (rVar != null) {
            if (rVar.f3687a < 0 && (view = this.V1) != null) {
                view.setVisibility(8);
            }
            this.k1.setText(this.F1.f3688b);
            if (!k0.e(this.F1.s)) {
                this.e1.setText(this.F1.s);
            } else {
                this.e1.setText(R.string.ugc_none_desc);
            }
            Uri b3 = com.duoduo.util.f.b(this.F1.f3687a);
            if (b3 != null) {
                this.j1.setImageURI(b3);
            } else if (!k0.e(this.F1.r)) {
                com.duoduo.util.u0.b.a(this.F1.c(), this.j1, (int) R.drawable.default_song_cover);
            } else {
                this.j1.setImageResource(R.drawable.default_song_cover);
            }
            if (!k0.e(this.F1.f3692f)) {
                com.duoduo.util.u0.b.c(this.F1.l(), this.l1, R.drawable.ic_user);
            } else {
                this.l1.setImageResource(R.drawable.ic_user);
            }
            this.d1.setText(this.F1.f3691e);
            if (!k0.e(this.F1.s)) {
                this.e1.setText(this.F1.s);
            }
            if (this.F1.w > 0) {
                TextView textView = this.f1;
                textView.setText("粉丝:" + this.F1.w);
            } else {
                this.f1.setText("粉丝:--");
            }
            this.g1.setText(String.format(k0.b((int) R.string.ugc_cache), k0.a(this.F1.l)));
            int i2 = this.F1.m;
            if (d.e.b.g.d.c().c(this.F1.f3687a)) {
                i2++;
            }
            this.h1.setText(String.format(k0.b((int) R.string.ugc_fav), k0.a(i2)));
            this.i1.setText(String.format(k0.b((int) R.string.ugc_share), k0.a(this.F1.o)));
            if (d.e.b.g.d.c().c(this.F1.f3687a)) {
                this.h1.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_btn_fav_pressed, 0, 0);
            } else {
                this.h1.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_btn_fav, 0, 0);
            }
            this.B1 = null;
            if (this.F1.f3690d < 1000) {
                this.m1.setVisibility(8);
            } else if (d.e.b.g.q.k().a(this.F1.f3690d)) {
                this.m1.setVisibility(0);
                this.m1.setBackgroundResource(R.drawable.btn_followed_shape);
                this.m1.setText("取消关注");
            } else {
                this.m1.setVisibility(0);
                this.m1.setBackgroundResource(R.drawable.btn_follow_selector);
                this.m1.setText("关注");
            }
            if (!(this.C1 == null || this.F1.f3693g == 0)) {
                for (int i3 = 0; i3 < this.C1.size(); i3++) {
                    RadioButton radioButton = this.C1.get(i3);
                    if (this.F1.f3693g == d.e.b.a.SongChnMap.get(radioButton.getText().toString()).intValue()) {
                        this.D1 = true;
                        radioButton.setChecked(true);
                    } else {
                        radioButton.setChecked(false);
                    }
                }
                this.D1 = false;
            }
            Q0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void W0() {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) this.c1, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_1);
        if (d.e.b.g.q.k().f8060d) {
            textView.setVisibility(0);
            textView.setText(k0.b((int) R.string.blacklist));
        } else {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new a0(a2));
        inflate.findViewById(R.id.tv_action_more_0).setOnClickListener(new b0(a2));
        inflate.findViewById(R.id.tv_action_more_2).setOnClickListener(new c0(a2));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_3);
        textView2.setText(k0.b((int) R.string.del_user_comment));
        if (d.e.b.g.q.k().e()) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        textView2.setOnClickListener(new a(a2));
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_action_more_4);
        textView3.setText(k0.b((int) R.string.delete_user_all_comment));
        if (d.e.b.g.q.k().g()) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        textView3.setOnClickListener(new b(a2));
        TextView textView4 = (TextView) inflate.findViewById(R.id.tv_action_more_5);
        textView4.setText("删除该评论");
        if (this.F1.f3690d == d.e.b.g.q.k().c() || this.B1.f3623h == d.e.b.g.q.k().c()) {
            textView4.setVisibility(0);
        } else {
            textView4.setVisibility(8);
        }
        textView4.setOnClickListener(new c(a2));
        a2.show();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void X0() {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.CONTEXT_MENU_REPORT_COMMENT);
        textView.setOnClickListener(new l(a2));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_2);
        textView2.setVisibility(0);
        textView2.setText(k0.b((int) R.string.save_cover));
        textView2.setOnClickListener(new m(a2));
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_action_more_3);
        textView3.setVisibility(0);
        textView3.setText("自定义封面");
        textView3.setOnClickListener(new n(a2));
        a2.show();
    }

    private void Y0() {
        if (!f0.a("showedDM" + this.F1.f3687a, false)) {
            Timer timer = new Timer();
            timer.schedule(new o(timer), 500L, 1500L);
            f0.b("showedDM" + this.F1.f3687a, true);
        }
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        com.duoduo.data.model.r rVar;
        int i2;
        int i3;
        if ("Share".equals(this.n1) && (i3 = this.T1) > 0) {
            return d.e.b.c.i(i3);
        }
        if (this.H0 == null || (rVar = this.F1) == null || (i2 = rVar.f3687a) <= 0) {
            return null;
        }
        return d.e.b.c.i(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.F0.setVisibility(0);
        this.F0.setSelected(false);
        this.F0.setImageDrawable(x().getDrawable(R.drawable.btn_lyric_selector));
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        d.e.d.o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
        ImageView imageView = this.F0;
        imageView.setSelected(!imageView.isSelected());
        RelativeLayout relativeLayout = this.R1;
        relativeLayout.setVisibility(relativeLayout.getVisibility() == 0 ? 8 : 0);
    }

    @Override // d.e.d.h1.m
    public void c0() {
        super.c0();
        DanmakuView danmakuView = this.H1;
        if (danmakuView != null) {
            danmakuView.a();
            this.H1 = null;
        }
    }

    public void e0() {
        j.super.e0();
        DanmakuView danmakuView = this.H1;
        if (danmakuView != null && danmakuView.f()) {
            this.H1.pause();
        }
        o0.b(b2);
    }

    public void f0() {
        j.super.f0();
        DanmakuView danmakuView = this.H1;
        if (danmakuView != null && danmakuView.f() && this.H1.c()) {
            this.H1.resume();
        }
        o0.c(b2);
    }

    public void g0() {
        j.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        j.super.h0();
        i.b.a.c.e().g(this);
        Timer timer = this.Q1;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.duoduo.data.model.r rVar = this.F1;
        if (rVar == null) {
            n0.a("暂无歌曲~~");
        } else if (rVar.f3687a < 0) {
            n0.a("本地歌曲不支持该功能~~");
        } else {
            switch (view.getId()) {
                case R.id.bt_offline /* 2131296404 */:
                    d.e.d.u0.c.b(this.F1, h());
                    return;
                case R.id.gift_click /* 2131296610 */:
                case R.id.tv_cnt_gift /* 2131297385 */:
                    N0();
                    return;
                case R.id.gift_layout /* 2131296619 */:
                case R.id.gift_more /* 2131296625 */:
                    q.b bVar = q.b.Gift;
                    q.c cVar = q.c.SongGift;
                    com.duoduo.data.model.r rVar2 = this.F1;
                    d.e.d.o.a(b(), new com.duoduo.data.model.q(bVar, cVar, cVar, rVar2.f3687a, rVar2.f3688b));
                    return;
                case R.id.header_action_user_icon /* 2131296648 */:
                case R.id.tv_user_name /* 2131297490 */:
                    if (this.F1.f3690d >= 1000) {
                        R0();
                        return;
                    }
                    return;
                case R.id.iv_full_screen /* 2131296712 */:
                    M0();
                    i.b.a.c.e().c(new d.e.b.f.q());
                    return;
                case R.id.iv_right_btn_2 /* 2131296732 */:
                    X0();
                    return;
                case R.id.title_action_follow /* 2131297206 */:
                    if (this.F1.f3690d >= 1000) {
                        if (d.e.b.g.q.k().f8059c != null) {
                            if (d.e.b.g.k.a().e("FLW" + d.e.b.g.q.k().f8059c.f3717a, "" + this.F1.f3690d)) {
                                a(this.F1, true);
                                return;
                            }
                        }
                        a(this.F1, false);
                        return;
                    }
                    return;
                case R.id.tv_cnt_download /* 2131297381 */:
                    if (this.H0.f3680d == null) {
                        d.e.d.u0.c.a(b(), this.F1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                        return;
                    }
                    d.e.d.u0.c.a(b(), this.F1, String.valueOf(this.H0.f3680d), "" + this.H0.f3678b, "" + this.H0.f3679c);
                    return;
                case R.id.tv_cnt_favorite /* 2131297383 */:
                    d.e.b.g.q.k().a((Activity) b(), (q.g) new e());
                    return;
                case R.id.tv_cnt_share /* 2131297387 */:
                    if (this.H0.f3680d == null) {
                        d.e.d.u0.c.b(b(), this.F1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                        return;
                    }
                    d.e.d.u0.c.b(b(), this.F1, String.valueOf(this.H0.f3680d), "" + this.H0.f3678b, "" + this.H0.f3679c);
                    return;
                case R.id.tv_send_comment /* 2131297456 */:
                    this.u1.setVisibility(8);
                    if ("取消".equals(this.w1.getText().toString())) {
                        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(this.v1.getWindowToken(), 0);
                            return;
                        }
                        return;
                    }
                    d.e.b.g.q.k().a((Activity) b(), (q.g) new d());
                    return;
                default:
                    return;
            }
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventAdLoaded(d.e.b.f.a aVar) {
        if (aVar.f7815a == 4) {
            Q0();
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayItemChanged(d.e.b.f.b0.d dVar) {
        this.F1 = com.duoduo.media.e.x().m();
        d.e.d.g1.e eVar = this.G1;
        if (eVar != null) {
            eVar.a();
        }
        com.duoduo.data.model.r rVar = this.F1;
        if (rVar == null || rVar.f3687a <= 0) {
            V0();
        } else {
            H0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_song;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SongDetailFragment.java */
    /* loaded from: classes.dex */
    public static class d0 extends e.a.a.d.b.s.k {

        /* renamed from: c  reason: collision with root package name */
        final Paint f8498c;

        private d0() {
            this.f8498c = new Paint();
        }

        @Override // e.a.a.d.b.s.k, e.a.a.d.b.s.j, e.a.a.d.b.s.b
        public void a(e.a.a.d.b.d dVar, TextPaint textPaint, boolean z) {
            dVar.n = 30;
            super.a(dVar, textPaint, z);
        }

        @Override // e.a.a.d.b.s.k, e.a.a.d.b.s.j
        public void a(e.a.a.d.b.d dVar, String str, Canvas canvas, float f2, float f3, Paint paint) {
        }

        /* synthetic */ d0(k kVar) {
            this();
        }

        @Override // e.a.a.d.b.s.j
        public void a(e.a.a.d.b.d dVar, Canvas canvas, float f2, float f3) {
            this.f8498c.setColor(Integer.MIN_VALUE);
            this.f8498c.setAntiAlias(true);
            if (Build.VERSION.SDK_INT >= 21) {
                float f4 = dVar.q;
                canvas.drawRoundRect(f2, f3 + 15.0f, f2 + dVar.p, (f3 + f4) - 15.0f, f4 / 2.0f, f4 / 2.0f, this.f8498c);
                return;
            }
            canvas.drawRect(f2, f3 + 15.0f, f2 + dVar.p, (dVar.q + f3) - 15.0f, this.f8498c);
        }
    }

    public static j b(com.duoduo.data.model.q qVar, String str) {
        j jVar = new j();
        jVar.m(a(qVar, str));
        return jVar;
    }

    private void f(View view) {
        HashMap hashMap = new HashMap();
        hashMap.put(1, 3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1, true);
        this.H1 = (DanmakuView) view.findViewById(R.id.danmaku_view);
        this.I1 = e.a.a.d.b.s.d.q();
        this.I1.c(1.2f).b(hashMap).a(new d0(null), (b.a) null).a(hashMap2);
        this.H1.c(true);
        this.H1.setCallback(new p());
        this.H1.a(this.K1, this.I1);
    }

    private void g(View view) {
        this.V1 = view.findViewById(R.id.gift_layout);
        this.W1 = new ArrayList();
        this.W1.add(view.findViewById(R.id.gift_layout_1));
        this.W1.add(view.findViewById(R.id.gift_layout_2));
        this.W1.add(view.findViewById(R.id.gift_layout_3));
        this.W1.add(view.findViewById(R.id.gift_layout_4));
        this.W1.add(view.findViewById(R.id.gift_layout_5));
        this.X1 = new ArrayList();
        this.X1.add((TextView) view.findViewById(R.id.gift_cnt_1));
        this.X1.add((TextView) view.findViewById(R.id.gift_cnt_2));
        this.X1.add((TextView) view.findViewById(R.id.gift_cnt_3));
        this.X1.add((TextView) view.findViewById(R.id.gift_cnt_4));
        this.X1.add((TextView) view.findViewById(R.id.gift_cnt_5));
        this.Y1 = new ArrayList();
        this.Y1.add((ImageView) view.findViewById(R.id.gift_user_1));
        this.Y1.add((ImageView) view.findViewById(R.id.gift_user_2));
        this.Y1.add((ImageView) view.findViewById(R.id.gift_user_3));
        this.Y1.add((ImageView) view.findViewById(R.id.gift_user_4));
        this.Y1.add((ImageView) view.findViewById(R.id.gift_user_5));
        view.findViewById(R.id.gift_more).setOnClickListener(this);
        this.V1.setOnClickListener(this);
        List<com.duoduo.data.model.v> list = this.A1;
        if (list == null || list.size() <= 0) {
            this.V1.setVisibility(8);
        } else {
            this.V1.setVisibility(0);
        }
    }

    private int k(int i2) {
        for (int i3 = 0; i3 < this.y1.size(); i3++) {
            if (this.y1.get(i3).f3605a == i2) {
                return i3;
            }
        }
        return -1;
    }

    public final void c(Bundle bundle) {
        j.super.c(bundle);
        P0();
        this.G1 = new d.e.d.g1.e(b());
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null) {
            o0.d("SongDetail", qVar.b());
        } else {
            o0.d("SongDetail", "UnknownSrc");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v97, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.p1 = (TextView) view.findViewById(R.id.tv_offline_tips);
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.sub_fragment_song_header, (ViewGroup) this.c1, false);
        this.j1 = (ImageView) inflate.findViewById(R.id.iv_song_cover);
        this.d1 = (TextView) inflate.findViewById(R.id.tv_user_name);
        this.d1.setOnClickListener(this);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_song_info);
        this.k1 = (TextView) inflate.findViewById(R.id.tv_song_name);
        f(inflate);
        this.f1 = (TextView) inflate.findViewById(R.id.tv_cnt_play);
        this.g1 = (TextView) inflate.findViewById(R.id.tv_cnt_download);
        this.h1 = (TextView) inflate.findViewById(R.id.tv_cnt_favorite);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_cnt_share);
        if (!d.e.d.u0.c.e()) {
            this.i1.setVisibility(8);
        }
        this.g1.setOnClickListener(this);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.u1 = view.findViewById(R.id.layout_send_comment);
        this.v1 = (EditText) view.findViewById(R.id.et_comment);
        this.w1 = (TextView) view.findViewById(R.id.tv_send_comment);
        this.v1.addTextChangedListener(new v());
        this.w1.setOnClickListener(this);
        inflate.findViewById(R.id.tv_cnt_gift).setOnClickListener(this);
        this.l1 = (ImageView) inflate.findViewById(R.id.header_action_user_icon);
        this.m1 = (TextView) inflate.findViewById(R.id.title_action_follow);
        this.l1.setOnClickListener(this);
        this.m1.setOnClickListener(this);
        this.q1 = inflate.findViewById(R.id.ad_layout);
        this.r1 = (TextView) inflate.findViewById(R.id.ad_title);
        this.s1 = (TextView) inflate.findViewById(R.id.ad_content);
        this.t1 = (ImageView) inflate.findViewById(R.id.ad_image);
        this.L1 = (RoundImageView) inflate.findViewById(R.id.gift_header_iv);
        this.M1 = inflate.findViewById(R.id.gift_info_layout);
        this.N1 = (TextView) inflate.findViewById(R.id.gift_num_tv);
        this.O1 = (TextView) inflate.findViewById(R.id.gift_name_tv);
        this.P1 = (ImageView) inflate.findViewById(R.id.gift_icon_iv);
        Button button = (Button) inflate.findViewById(R.id.bt_offline);
        View findViewById = inflate.findViewById(R.id.ll_song_classify);
        View findViewById2 = inflate.findViewById(R.id.ll_song_classify_2);
        if (d.e.b.g.q.k().g()) {
            this.C1 = new ArrayList();
            button.setVisibility(0);
            findViewById.setVisibility(0);
            findViewById2.setVisibility(0);
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_1));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_2));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_3));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_4));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_5));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_6));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_7));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_8));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_9));
            this.C1.add((RadioButton) inflate.findViewById(R.id.rb_vc_10));
            for (int i2 = 0; i2 < this.C1.size(); i2++) {
                this.C1.get(i2).setOnCheckedChangeListener(this.U1);
            }
            button.setOnClickListener(this);
        } else {
            button.setVisibility(8);
            findViewById.setVisibility(8);
            findViewById2.setVisibility(8);
        }
        com.duoduo.data.model.r rVar = this.F1;
        if (rVar == null || rVar.f3687a <= 0) {
            d.e.d.h1.u.a(h(), (int) R.id.layout_controller, (u.b) null);
        } else {
            d.e.d.h1.u.a(h(), (int) R.id.layout_controller, new w());
        }
        this.o1 = (ImageView) view.findViewById(R.id.iv_right_btn_2);
        this.o1.setImageResource(R.drawable.more_normal);
        this.o1.setOnClickListener(this);
        this.o1.setVisibility(0);
        this.S1 = (ImageView) view.findViewById(R.id.iv_full_screen);
        this.S1.setOnClickListener(this);
        this.R1 = (RelativeLayout) view.findViewById(R.id.layout_lyric_bg);
        d.e.d.h1.o.a(h(), (int) R.id.layout_lyric);
        V0();
        this.c1 = (ExpandableListView) this.v0;
        this.c1.addHeaderView(inflate);
        this.c1.addFooterView(LayoutInflater.from(App.d()).inflate(R.layout.list_item_more_comment, (ViewGroup) this.c1, false));
        this.c1.setAdapter(this.G1);
        this.c1.setOnChildClickListener(new x());
        g(inflate);
        U0();
        RootActivity.a(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public com.duoduo.util.w0.f j(int i2) {
        int i3;
        com.duoduo.data.model.r rVar = this.F1;
        if (rVar != null && (i3 = rVar.f3687a) >= 0) {
            return d.e.b.c.e(i3, i2);
        }
        this.V0 = true;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.data.model.r a2;
        int i3 = 0;
        if (jSONObject.optInt("RetCode") == 404) {
            this.p1.setVisibility(0);
            this.p1.setText(jSONObject.optString("Message"));
            this.v0.setVisibility(8);
        } else if (!d.e.d.h1.m.b(jSONObject) && (a2 = com.duoduo.data.model.r.a(jSONObject)) != null) {
            this.F1 = a2;
            S0();
            V0();
            JSONObject jSONObject2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("Item");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            List<com.duoduo.data.model.f> a3 = com.duoduo.data.model.f.a(jSONObject2);
            if (a3 != null && a3.size() > 0) {
                this.z0 = true;
                int k2 = k(0);
                if (k2 == -1) {
                    this.y1.add(0, new com.duoduo.data.model.c(0, k0.b((int) R.string.hot_comment)));
                } else {
                    i3 = k2;
                }
                this.z1.put(i3, a3);
                this.G1.a(this.y1, this.z1);
                this.c1.expandGroup(i3);
            }
            List<com.duoduo.data.model.f> a4 = com.duoduo.data.model.f.a(jSONObject, "List");
            if (a4 == null || a4.size() <= 0) {
                this.z0 = true;
                J0();
                this.G1.a(this.x1, new SparseArray());
            } else {
                this.z0 = true;
                int k3 = k(1);
                if (k3 == -1) {
                    k3 = this.y1.size();
                    this.y1.add(new com.duoduo.data.model.c(1, k0.b((int) R.string.ugc_new_comment)));
                }
                this.z1.put(k3, a4);
                this.G1.a(this.y1, this.z1);
                this.c1.expandGroup(k3);
            }
            this.A1 = com.duoduo.data.model.v.a(jSONObject2, "Gifts");
            O0();
            U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongDetailFragment.java */
    /* renamed from: d.e.d.g1.j$j  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0232j implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f8506a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f8507b;

        /* compiled from: SongDetailFragment.java */
        /* renamed from: d.e.d.g1.j$j$a */
        /* loaded from: classes.dex */
        class a implements c.n0 {
            a() {
            }

            @Override // d.e.d.u0.c.n0
            public void a() {
            }

            @Override // d.e.d.u0.c.n0
            public void onSuccess() {
                C0232j jVar = C0232j.this;
                if (jVar.f8507b) {
                    j.this.m1.setBackgroundResource(R.drawable.btn_follow_selector);
                    j.this.m1.setText("关注");
                    return;
                }
                j.this.m1.setBackgroundResource(R.drawable.btn_followed_shape);
                j.this.m1.setText("取消关注");
            }
        }

        C0232j(com.duoduo.data.model.r rVar, boolean z) {
            this.f8506a = rVar;
            this.f8507b = z;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            com.duoduo.data.model.v vVar = new com.duoduo.data.model.v();
            com.duoduo.data.model.r rVar = this.f8506a;
            vVar.f3717a = rVar.f3690d;
            vVar.f3720d = rVar.f3691e;
            vVar.f3723g = rVar.f3692f;
            d.e.d.u0.c.a(vVar, this.f8507b, (View) null, new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    protected static Bundle a(com.duoduo.data.model.q qVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        bundle.putString("from", str);
        return bundle;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        if (!d.e.d.h1.m.b(jSONObject)) {
            int k2 = k(1);
            List<com.duoduo.data.model.f> a2 = com.duoduo.data.model.f.a(jSONObject, "List");
            if (a2 != null) {
                this.z0 = true;
                if (k2 == -1) {
                    int size = this.y1.size();
                    int i2 = this.F1.n;
                    if (a2.size() > i2) {
                        i2 = a2.size();
                    }
                    this.y1.add(new com.duoduo.data.model.c(1, String.format(k0.b((int) R.string.ugc_new_comment_total), k0.a(i2))));
                    this.z1.put(size, a2);
                    this.G1.a(this.y1, this.z1);
                    this.c1.expandGroup(size);
                } else {
                    this.G1.a(k2, a2);
                }
                com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + a2.size());
                return;
            }
            if (this.G1.getChildrenCount(k2) == 0) {
                this.G1.a(this.x1, new SparseArray());
            }
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.f fVar, int i2) {
        if (fVar != null) {
            d.e.d.u0.c.a((Activity) b(), fVar.f3616a, o0.EVENT_COMMENT, i2, fVar.f3623h, (View) null, (c.n0) new h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.r rVar, int i2) {
        d.e.d.u0.c.a((Activity) b(), rVar.f3687a, "Songs", i2, rVar.f3690d, (View) null, (c.n0) new i());
    }

    private void a(com.duoduo.data.model.r rVar, boolean z2) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new C0232j(rVar, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, Bitmap bitmap) throws IOException {
        Throwable th;
        IOException e2;
        FileOutputStream fileOutputStream;
        if (bitmap == null) {
            n0.d(k0.b((int) R.string.save_fail));
            return;
        }
        File file = new File(com.duoduo.util.i.a(22));
        if (file.exists() || file.mkdir()) {
            String str = System.currentTimeMillis() + ".jpg";
            File file2 = new File(file, str);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (IOException e3) {
                    e2 = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                fileOutputStream.close();
                MediaScannerConnection.scanFile(context, new String[]{com.duoduo.util.i.a(22) + File.separator + str}, null, null);
                n0.d(k0.b((int) R.string.save_suc));
            } catch (IOException e4) {
                e2 = e4;
                fileOutputStream2 = fileOutputStream;
                e2.printStackTrace();
                n0.d(k0.b((int) R.string.save_fail));
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        } else {
            n0.d(k0.b((int) R.string.save_fail));
        }
    }

    private void a(LinkedList<com.duoduo.data.model.v> linkedList) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 2.2f, 1.0f, 2.2f, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f);
        scaleAnimation.setAnimationListener(new t());
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(1);
        scaleAnimation.setDuration(600L);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f);
        scaleAnimation2.setDuration(600L);
        this.Q1 = new Timer();
        this.Q1.schedule(new u(linkedList, scaleAnimation2, scaleAnimation), 500L, 3500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        e.a.a.d.b.d a2;
        if (!k0.e(str) && (a2 = this.I1.A.a(1)) != null) {
            a2.f11211c = str;
            a2.n = 5;
            a2.o = (byte) 1;
            a2.l = com.duoduo.util.j.a(16.0f, b());
            a2.f11215g = -1;
            a2.c(this.H1.getCurrentTime());
            this.H1.a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(JSONObject jSONObject) {
        if (jSONObject == null || d.e.d.h1.m.b(jSONObject)) {
            return false;
        }
        LinkedList<com.duoduo.data.model.v> linkedList = new LinkedList<>();
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("List");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    com.duoduo.data.model.v vVar = new com.duoduo.data.model.v();
                    vVar.f3720d = jSONObject2.optString("User");
                    vVar.f3717a = jSONObject2.optInt("Uid");
                    vVar.s = jSONObject2.optString("GiftCover");
                    vVar.f3723g = jSONObject2.optString("UserIcon");
                    vVar.y = jSONObject2.optInt("Cnt");
                    linkedList.add(vVar);
                }
                a(linkedList);
                return true;
            }
            return false;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
