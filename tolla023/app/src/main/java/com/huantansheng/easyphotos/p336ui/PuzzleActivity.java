package com.huantansheng.easyphotos.p336ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5185a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5189d;
import com.huantansheng.easyphotos.models.puzzle.C5191e;
import com.huantansheng.easyphotos.models.puzzle.C5194f;
import com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar;
import com.huantansheng.easyphotos.models.puzzle.PuzzleView;
import com.huantansheng.easyphotos.p336ui.p337a.C5275e;
import com.huantansheng.easyphotos.p336ui.p337a.C5287h;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3131e;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p225m.AbstractC3140a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p226n.p230c.C3150a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p238c.AbstractC3167b;
import p063c.p221k.p222a.p235q.p239d.C3168a;
import p063c.p221k.p222a.p235q.p240e.C3170a;
import p063c.p221k.p222a.p235q.p241f.C3172a;
import p063c.p221k.p222a.p235q.p243h.C3175a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity */
/* loaded from: classes.dex */
public class PuzzleActivity extends AppCompatActivity implements View.OnClickListener, C5275e.AbstractC5277b, C5287h.AbstractC5289b {

    /* renamed from: t */
    private static WeakReference<Class<? extends Activity>> f20262t;

    /* renamed from: A */
    private C5275e f20263A;

    /* renamed from: B */
    private ProgressBar f20264B;

    /* renamed from: D */
    private LinearLayout f20266D;

    /* renamed from: G */
    private DegreeSeekBar f20267G;

    /* renamed from: K */
    private int f20271K;

    /* renamed from: N */
    private TextView f20274N;

    /* renamed from: O */
    private TextView f20275O;

    /* renamed from: P */
    private RelativeLayout f20276P;

    /* renamed from: Q */
    private RelativeLayout f20277Q;

    /* renamed from: R */
    private C5287h f20278R;

    /* renamed from: S */
    private C3150a f20279S;

    /* renamed from: T */
    FloatingActionButton f20280T;

    /* renamed from: w */
    String f20283w;

    /* renamed from: x */
    String f20284x;

    /* renamed from: y */
    private PuzzleView f20285y;

    /* renamed from: z */
    private RecyclerView f20286z;

    /* renamed from: u */
    ArrayList<C3148c> f20281u = null;

    /* renamed from: v */
    ArrayList<Bitmap> f20282v = new ArrayList<>();

    /* renamed from: C */
    private int f20265C = 0;

    /* renamed from: H */
    private ArrayList<ImageView> f20268H = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<Integer> f20269I = new ArrayList<>();

    /* renamed from: J */
    private int f20270J = -1;

    /* renamed from: L */
    private int f20272L = 0;

    /* renamed from: M */
    private int f20273M = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$a */
    /* loaded from: classes.dex */
    public class C5240a implements DegreeSeekBar.AbstractC5179a {
        C5240a() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5179a
        /* renamed from: a */
        public void mo8896a() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5179a
        /* renamed from: b */
        public void mo8895b() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5179a
        /* renamed from: c */
        public void mo8894c(int i) {
            int i2 = PuzzleActivity.this.f20271K;
            if (i2 == 0) {
                PuzzleActivity.this.f20285y.setPiecePadding(i);
            } else if (i2 == 1) {
                if (i < 0) {
                    i = 0;
                }
                PuzzleActivity.this.f20285y.setPieceRadian(i);
            } else if (i2 != 2) {
            } else {
                PuzzleActivity.this.f20285y.m9227B(i - ((Integer) PuzzleActivity.this.f20269I.get(PuzzleActivity.this.f20270J)).intValue());
                PuzzleActivity.this.f20269I.remove(PuzzleActivity.this.f20270J);
                PuzzleActivity.this.f20269I.add(PuzzleActivity.this.f20270J, Integer.valueOf(i));
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$b */
    /* loaded from: classes.dex */
    public class C5241b implements PuzzleView.AbstractC5184e {
        C5241b() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.PuzzleView.AbstractC5184e
        /* renamed from: a */
        public void mo8893a(C5191e c5191e, int i) {
            if (c5191e == null) {
                PuzzleActivity.this.m8897k1(C3132f.f12911D);
                PuzzleActivity.this.f20266D.setVisibility(8);
                PuzzleActivity.this.f20267G.setVisibility(8);
                PuzzleActivity.this.f20270J = -1;
                PuzzleActivity.this.f20271K = -1;
                return;
            }
            if (PuzzleActivity.this.f20270J != i) {
                PuzzleActivity.this.f20271K = -1;
                PuzzleActivity.this.m8897k1(C3132f.f12911D);
                PuzzleActivity.this.f20267G.setVisibility(8);
            }
            PuzzleActivity.this.f20266D.setVisibility(0);
            PuzzleActivity.this.f20270J = i;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c */
    /* loaded from: classes.dex */
    public class RunnableC5242c implements Runnable {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a */
        /* loaded from: classes.dex */
        public class RunnableC5243a implements Runnable {

            /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a$a */
            /* loaded from: classes.dex */
            class RunnableC5244a implements Runnable {
                RunnableC5244a() {
                    RunnableC5243a.this = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    PuzzleActivity.this.m8904d1();
                }
            }

            RunnableC5243a() {
                RunnableC5242c.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20285y.post(new RunnableC5244a());
            }
        }

        RunnableC5242c() {
            PuzzleActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < PuzzleActivity.this.f20265C; i++) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                PuzzleActivity.this.f20282v.add(puzzleActivity.m8911W0(puzzleActivity.f20281u.get(i).f13123c, PuzzleActivity.this.f20281u.get(i).f13121a));
                PuzzleActivity.this.f20269I.add(0);
            }
            PuzzleActivity.this.runOnUiThread(new RunnableC5243a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$d */
    /* loaded from: classes.dex */
    public class C5245d implements AbstractC3167b {
        C5245d() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: c */
        public void mo5924c(File file) {
            Intent intent = new Intent();
            intent.putExtra("keyOfEasyPhotosResult", new C3148c(file.getName(), C3175a.m15955c(PuzzleActivity.this, file), file.getAbsolutePath(), file.lastModified() / 1000, PuzzleActivity.this.f20285y.getWidth(), PuzzleActivity.this.f20285y.getHeight(), file.length(), C3168a.m15985b(file.getAbsolutePath()), "image/png"));
            PuzzleActivity.this.setResult(-1, intent);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: d */
        public void mo5923d(IOException iOException) {
            iOException.printStackTrace();
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: e */
        public void mo5922e() {
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e */
    /* loaded from: classes.dex */
    public class RunnableC5246e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f20293a;

        /* renamed from: b */
        final /* synthetic */ Uri f20294b;

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e$a */
        /* loaded from: classes.dex */
        class RunnableC5247a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Bitmap f20296a;

            RunnableC5247a(Bitmap bitmap) {
                RunnableC5246e.this = r1;
                this.f20296a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20285y.m9200y(this.f20296a);
            }
        }

        RunnableC5246e(String str, Uri uri) {
            PuzzleActivity.this = r1;
            this.f20293a = str;
            this.f20294b = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleActivity.this.runOnUiThread(new RunnableC5247a(PuzzleActivity.this.m8911W0(this.f20293a, this.f20294b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f */
    /* loaded from: classes.dex */
    public class C5248f implements C3170a.AbstractC3171a {

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5249a implements View.OnClickListener {
            View$OnClickListenerC5249a() {
                C5248f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                if (C3170a.m15982a(puzzleActivity, puzzleActivity.m8912V0())) {
                    PuzzleActivity.this.m8901g1();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5250b implements View.OnClickListener {
            View$OnClickListenerC5250b() {
                C5248f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                C3172a.m15978a(puzzleActivity, puzzleActivity.getPackageName());
            }
        }

        C5248f() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: a */
        public void mo8892a() {
            PuzzleActivity.this.m8901g1();
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: b */
        public void mo8891b() {
            Snackbar.m9890a0(PuzzleActivity.this.f20286z, C3136j.f13008g, -2).m9887d0("go", new View$OnClickListenerC5250b()).mo9893Q();
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: c */
        public void mo8890c() {
            Snackbar.m9890a0(PuzzleActivity.this.f20286z, C3136j.f13007f, -2).m9887d0("go", new View$OnClickListenerC5249a()).mo9893Q();
        }
    }

    /* renamed from: W0 */
    public Bitmap m8911W0(String str, Uri uri) {
        try {
            Bitmap mo16045a = C3156a.f13143A.mo16045a(this, uri, this.f20272L / 2, this.f20273M / 2);
            return mo16045a == null ? Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20272L / 2, this.f20273M / 2, true) : mo16045a;
        } catch (Exception unused) {
            return Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20272L / 2, this.f20273M / 2, true);
        }
    }

    /* renamed from: X0 */
    private void m8910X0(int i, int i2, int i3, float f) {
        this.f20271K = i;
        this.f20267G.setVisibility(0);
        this.f20267G.m9229d(i2, i3);
        this.f20267G.setCurrentDegrees((int) f);
    }

    /* renamed from: Y0 */
    private void m8909Y0() {
        this.f20279S = new C3150a();
        this.f20272L = getResources().getDisplayMetrics().widthPixels;
        this.f20273M = getResources().getDisplayMetrics().heightPixels;
        Intent intent = getIntent();
        this.f20283w = intent.getStringExtra("keyOfPuzzleSaveDir");
        this.f20284x = intent.getStringExtra("keyOfPuzzleSaveNamePrefix");
        ArrayList<C3148c> parcelableArrayListExtra = intent.getParcelableArrayListExtra("keyOfPuzzleFiles");
        this.f20281u = parcelableArrayListExtra;
        int i = 9;
        if (parcelableArrayListExtra.size() <= 9) {
            i = this.f20281u.size();
        }
        this.f20265C = i;
        new Thread(new RunnableC5242c()).start();
    }

    /* renamed from: Z0 */
    private void m8908Z0() {
        this.f20280T = (FloatingActionButton) findViewById(C3132f.f12940d);
        this.f20274N = (TextView) findViewById(C3132f.f12971s0);
        this.f20275O = (TextView) findViewById(C3132f.f12973t0);
        this.f20276P = (RelativeLayout) findViewById(C3132f.f12921N);
        this.f20277Q = (RelativeLayout) findViewById(C3132f.f12920M);
        this.f20266D = (LinearLayout) findViewById(C3132f.f12918K);
        ImageView imageView = (ImageView) findViewById(C3132f.f12912E);
        ImageView imageView2 = (ImageView) findViewById(C3132f.f12962o);
        ImageView imageView3 = (ImageView) findViewById(C3132f.f12980x);
        m8900h1(C3132f.f12911D, C3132f.f12976v, C3132f.f12968r);
        m8899i1(imageView, imageView2, imageView3, this.f20280T, this.f20275O, this.f20274N);
        this.f20268H.add(imageView);
        this.f20268H.add(imageView2);
        this.f20268H.add(imageView3);
        DegreeSeekBar degreeSeekBar = (DegreeSeekBar) findViewById(C3132f.f12936b);
        this.f20267G = degreeSeekBar;
        degreeSeekBar.setScrollingListener(new C5240a());
    }

    /* renamed from: a1 */
    private void m8907a1() {
        int i = this.f20265C > 3 ? 1 : 0;
        PuzzleView puzzleView = (PuzzleView) findViewById(C3132f.f12931X);
        this.f20285y = puzzleView;
        puzzleView.setPuzzleLayout(C5194f.m9150a(i, this.f20265C, 0));
        this.f20285y.setOnPieceSelectedListener(new C5241b());
    }

    /* renamed from: b1 */
    private void m8906b1() {
        this.f20286z = (RecyclerView) findViewById(C3132f.f12941d0);
        C5275e c5275e = new C5275e();
        this.f20263A = c5275e;
        c5275e.m8838g(this);
        this.f20286z.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f20286z.setAdapter(this.f20263A);
        this.f20263A.m8839f(C5194f.m9149b(this.f20265C));
        this.f20278R = new C5287h(this, this);
    }

    /* renamed from: c1 */
    private void m8905c1() {
        m8908Z0();
        m8907a1();
        m8906b1();
        this.f20264B = (ProgressBar) findViewById(C3132f.f12928U);
        m8900h1(C3132f.f12949h0, C3132f.f12953j0);
    }

    /* renamed from: d1 */
    public void m8904d1() {
        this.f20285y.m9220e(this.f20282v);
    }

    /* renamed from: e1 */
    private void m8903e1() {
        FloatingActionButton floatingActionButton;
        int i;
        if (this.f20277Q.getVisibility() == 0) {
            this.f20277Q.setVisibility(8);
            floatingActionButton = this.f20280T;
            i = C3131e.f12905e;
        } else {
            this.f20277Q.setVisibility(0);
            floatingActionButton = this.f20280T;
            i = C3131e.f12904d;
        }
        floatingActionButton.setImageResource(i);
    }

    /* renamed from: f1 */
    private void m8902f1() {
        this.f20270J = -1;
        this.f20266D.setVisibility(8);
        this.f20267G.setVisibility(8);
        for (int i = 0; i < this.f20269I.size(); i++) {
            this.f20269I.remove(i);
            this.f20269I.add(i, 0);
        }
    }

    /* renamed from: g1 */
    public void m8901g1() {
        this.f20277Q.setVisibility(8);
        this.f20280T.setVisibility(8);
        this.f20264B.setVisibility(0);
        findViewById(C3132f.f12953j0).setVisibility(4);
        findViewById(C3132f.f12929V).setVisibility(0);
        this.f20285y.m9217h();
        this.f20285y.invalidate();
        C3150a c3150a = this.f20279S;
        RelativeLayout relativeLayout = this.f20276P;
        PuzzleView puzzleView = this.f20285y;
        c3150a.m16022b(this, relativeLayout, puzzleView, puzzleView.getWidth(), this.f20285y.getHeight(), this.f20283w, this.f20284x, true, new C5245d());
    }

    /* renamed from: h1 */
    private void m8900h1(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: i1 */
    private void m8899i1(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: j1 */
    public static void m8898j1(Activity activity, ArrayList<C3148c> arrayList, String str, String str2, int i, boolean z, AbstractC3140a abstractC3140a) {
        WeakReference<Class<? extends Activity>> weakReference = f20262t;
        if (weakReference != null) {
            weakReference.clear();
            f20262t = null;
        }
        if (C3156a.f13143A != abstractC3140a) {
            C3156a.f13143A = abstractC3140a;
        }
        Intent intent = new Intent(activity, PuzzleActivity.class);
        intent.putExtra("keyOfPuzzleFilesTypeIsPhoto", true);
        intent.putParcelableArrayListExtra("keyOfPuzzleFiles", arrayList);
        intent.putExtra("keyOfPuzzleSaveDir", str);
        intent.putExtra("keyOfPuzzleSaveNamePrefix", str2);
        if (z) {
            f20262t = new WeakReference<>(activity.getClass());
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: k1 */
    public void m8897k1(int i) {
        Iterator<ImageView> it = this.f20268H.iterator();
        while (it.hasNext()) {
            ImageView next = it.next();
            if (next.getId() == i) {
                next.setColorFilter(C0464b.m25682b(this, C3129c.f12886b));
            } else {
                next.clearColorFilter();
            }
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5287h.AbstractC5289b
    /* renamed from: L */
    public void mo8829L(String str) {
        if (!str.equals("-1")) {
            this.f20279S.m16023a(this, m25370m0(), str, this.f20276P);
            return;
        }
        AbstractC5189d puzzleLayout = this.f20285y.getPuzzleLayout();
        for (int i = 0; i < puzzleLayout.mo9070i(); i++) {
            this.f20279S.m16023a(this, m25370m0(), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(this.f20281u.get(i).f13129i)), this.f20276P);
            this.f20279S.f13136e.f20170a = true;
            AbstractC5185a mo9071h = puzzleLayout.mo9071h(i);
            this.f20279S.f13136e.m9030B(mo9071h.mo9103n(), mo9071h.mo9107j());
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5275e.AbstractC5277b
    /* renamed from: U */
    public void mo8837U(int i, int i2) {
        this.f20285y.setPuzzleLayout(C5194f.m9150a(i, this.f20265C, i2));
        m8904d1();
        m8902f1();
    }

    /* renamed from: V0 */
    protected String[] m8912V0() {
        return Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 14) {
            if (!C3170a.m15982a(this, m8912V0())) {
                return;
            }
            m8901g1();
        } else if (i2 != -1) {
        } else {
            this.f20269I.remove(this.f20270J);
            this.f20269I.add(this.f20270J, 0);
            C3148c c3148c = (C3148c) intent.getParcelableArrayListExtra("keyOfEasyPhotosResult").get(0);
            new Thread(new RunnableC5246e(c3148c.f13123c, c3148c.f13121a)).start();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f20277Q.getVisibility() == 0) {
            m8903e1();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RecyclerView recyclerView;
        RecyclerView.AbstractC0679h abstractC0679h;
        int id = view.getId();
        if (C3132f.f12949h0 == id) {
            finish();
        } else if (C3132f.f12953j0 == id) {
            if (!C3170a.m15982a(this, m8912V0())) {
                return;
            }
            m8901g1();
        } else {
            int i = C3132f.f12911D;
            if (i == id) {
                this.f20271K = -1;
                this.f20267G.setVisibility(8);
                m8897k1(i);
                if (f20262t == null) {
                    C3128b.m16052b(this, true, C3156a.f13143A).m16063j(1).m16057p(91);
                    return;
                } else {
                    startActivityForResult(new Intent(this, f20262t.get()), 91);
                    return;
                }
            }
            int i2 = C3132f.f12912E;
            int i3 = 0;
            if (i2 != id) {
                int i4 = C3132f.f12976v;
                if (i4 == id) {
                    this.f20267G.setVisibility(8);
                    this.f20271K = -1;
                    m8897k1(i4);
                    this.f20285y.m9206s();
                    return;
                }
                int i5 = C3132f.f12968r;
                if (i5 == id) {
                    this.f20271K = -1;
                    this.f20267G.setVisibility(8);
                    m8897k1(i5);
                    this.f20285y.m9205t();
                    return;
                }
                i2 = C3132f.f12962o;
                if (i2 == id) {
                    m8910X0(1, 0, IjkMediaCodecInfo.RANK_MAX, this.f20285y.getPieceRadian());
                } else {
                    i2 = C3132f.f12980x;
                    if (i2 != id) {
                        if (C3132f.f12971s0 == id) {
                            this.f20274N.setTextColor(C0464b.m25682b(this, C3129c.f12886b));
                            this.f20275O.setTextColor(C0464b.m25682b(this, C3129c.f12887c));
                            recyclerView = this.f20286z;
                            abstractC0679h = this.f20263A;
                        } else if (C3132f.f12973t0 != id) {
                            if (C3132f.f12940d != id) {
                                return;
                            }
                            m8903e1();
                            return;
                        } else {
                            this.f20275O.setTextColor(C0464b.m25682b(this, C3129c.f12886b));
                            this.f20274N.setTextColor(C0464b.m25682b(this, C3129c.f12887c));
                            recyclerView = this.f20286z;
                            abstractC0679h = this.f20278R;
                        }
                        recyclerView.setAdapter(abstractC0679h);
                        return;
                    }
                    m8910X0(0, 0, 100, this.f20285y.getPiecePadding());
                }
            } else if (this.f20271K == 2) {
                if (this.f20269I.get(this.f20270J).intValue() % 90 != 0) {
                    this.f20285y.m9227B(-this.f20269I.get(this.f20270J).intValue());
                    this.f20269I.remove(this.f20270J);
                    this.f20269I.add(this.f20270J, 0);
                    this.f20267G.setCurrentDegrees(0);
                    return;
                }
                this.f20285y.m9227B(90.0f);
                int intValue = this.f20269I.get(this.f20270J).intValue() + 90;
                if (intValue != 360 && intValue != -360) {
                    i3 = intValue;
                }
                this.f20269I.remove(this.f20270J);
                this.f20269I.add(this.f20270J, Integer.valueOf(i3));
                this.f20267G.setCurrentDegrees(this.f20269I.get(this.f20270J).intValue());
                return;
            } else {
                m8910X0(2, -360, 360, this.f20269I.get(this.f20270J).intValue());
            }
            m8897k1(i2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags |= 1024;
        getWindow().setAttributes(attributes);
        setContentView(C3134h.f12986c);
        AbstractC0061a m27476x0 = m27476x0();
        if (m27476x0 != null) {
            m27476x0.mo27280l();
        }
        if (C3156a.f13143A == null) {
            finish();
            return;
        }
        m8909Y0();
        m8905c1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WeakReference<Class<? extends Activity>> weakReference = f20262t;
        if (weakReference != null) {
            weakReference.clear();
            f20262t = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3170a.m15981b(this, strArr, iArr, new C5248f());
    }
}
