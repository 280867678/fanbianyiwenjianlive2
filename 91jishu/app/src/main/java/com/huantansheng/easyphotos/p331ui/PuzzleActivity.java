package com.huantansheng.easyphotos.p331ui;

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
import com.huantansheng.easyphotos.models.puzzle.AbstractC5112a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5116d;
import com.huantansheng.easyphotos.models.puzzle.C5118e;
import com.huantansheng.easyphotos.models.puzzle.C5121f;
import com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar;
import com.huantansheng.easyphotos.models.puzzle.PuzzleView;
import com.huantansheng.easyphotos.p331ui.p332a.C5202e;
import com.huantansheng.easyphotos.p331ui.p332a.C5214h;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3107e;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p223m.AbstractC3116a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p224n.p228c.C3126a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p236c.AbstractC3143b;
import p063c.p219j.p220a.p233q.p237d.C3144a;
import p063c.p219j.p220a.p233q.p238e.C3146a;
import p063c.p219j.p220a.p233q.p239f.C3148a;
import p063c.p219j.p220a.p233q.p241h.C3151a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity */
/* loaded from: classes.dex */
public class PuzzleActivity extends AppCompatActivity implements View.OnClickListener, C5202e.AbstractC5204b, C5214h.AbstractC5216b {

    /* renamed from: t */
    private static WeakReference<Class<? extends Activity>> f20089t;

    /* renamed from: A */
    private C5202e f20090A;

    /* renamed from: B */
    private ProgressBar f20091B;

    /* renamed from: D */
    private LinearLayout f20093D;

    /* renamed from: G */
    private DegreeSeekBar f20094G;

    /* renamed from: K */
    private int f20098K;

    /* renamed from: N */
    private TextView f20101N;

    /* renamed from: O */
    private TextView f20102O;

    /* renamed from: P */
    private RelativeLayout f20103P;

    /* renamed from: Q */
    private RelativeLayout f20104Q;

    /* renamed from: R */
    private C5214h f20105R;

    /* renamed from: S */
    private C3126a f20106S;

    /* renamed from: T */
    FloatingActionButton f20107T;

    /* renamed from: w */
    String f20110w;

    /* renamed from: x */
    String f20111x;

    /* renamed from: y */
    private PuzzleView f20112y;

    /* renamed from: z */
    private RecyclerView f20113z;

    /* renamed from: u */
    ArrayList<C3124c> f20108u = null;

    /* renamed from: v */
    ArrayList<Bitmap> f20109v = new ArrayList<>();

    /* renamed from: C */
    private int f20092C = 0;

    /* renamed from: H */
    private ArrayList<ImageView> f20095H = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<Integer> f20096I = new ArrayList<>();

    /* renamed from: J */
    private int f20097J = -1;

    /* renamed from: L */
    private int f20099L = 0;

    /* renamed from: M */
    private int f20100M = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$a */
    /* loaded from: classes.dex */
    public class C5167a implements DegreeSeekBar.AbstractC5106a {
        C5167a() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5106a
        /* renamed from: a */
        public void mo7986a() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5106a
        /* renamed from: b */
        public void mo7985b() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5106a
        /* renamed from: c */
        public void mo7984c(int i) {
            int i2 = PuzzleActivity.this.f20098K;
            if (i2 == 0) {
                PuzzleActivity.this.f20112y.setPiecePadding(i);
            } else if (i2 == 1) {
                if (i < 0) {
                    i = 0;
                }
                PuzzleActivity.this.f20112y.setPieceRadian(i);
            } else if (i2 != 2) {
            } else {
                PuzzleActivity.this.f20112y.m8317B(i - ((Integer) PuzzleActivity.this.f20096I.get(PuzzleActivity.this.f20097J)).intValue());
                PuzzleActivity.this.f20096I.remove(PuzzleActivity.this.f20097J);
                PuzzleActivity.this.f20096I.add(PuzzleActivity.this.f20097J, Integer.valueOf(i));
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$b */
    /* loaded from: classes.dex */
    public class C5168b implements PuzzleView.AbstractC5111e {
        C5168b() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.PuzzleView.AbstractC5111e
        /* renamed from: a */
        public void mo7983a(C5118e c5118e, int i) {
            if (c5118e == null) {
                PuzzleActivity.this.m7990a1(C3108f.f12883D);
                PuzzleActivity.this.f20093D.setVisibility(8);
                PuzzleActivity.this.f20094G.setVisibility(8);
                PuzzleActivity.this.f20097J = -1;
                PuzzleActivity.this.f20098K = -1;
                return;
            }
            if (PuzzleActivity.this.f20097J != i) {
                PuzzleActivity.this.f20098K = -1;
                PuzzleActivity.this.m7990a1(C3108f.f12883D);
                PuzzleActivity.this.f20094G.setVisibility(8);
            }
            PuzzleActivity.this.f20093D.setVisibility(0);
            PuzzleActivity.this.f20097J = i;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c */
    /* loaded from: classes.dex */
    public class RunnableC5169c implements Runnable {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a */
        /* loaded from: classes.dex */
        public class RunnableC5170a implements Runnable {

            /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a$a */
            /* loaded from: classes.dex */
            class RunnableC5171a implements Runnable {
                RunnableC5171a() {
                    RunnableC5170a.this = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    PuzzleActivity.this.m7997T0();
                }
            }

            RunnableC5170a() {
                RunnableC5169c.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20112y.post(new RunnableC5171a());
            }
        }

        RunnableC5169c() {
            PuzzleActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < PuzzleActivity.this.f20092C; i++) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                PuzzleActivity.this.f20109v.add(puzzleActivity.m8004M0(puzzleActivity.f20108u.get(i).f13095c, PuzzleActivity.this.f20108u.get(i).f13093a));
                PuzzleActivity.this.f20096I.add(0);
            }
            PuzzleActivity.this.runOnUiThread(new RunnableC5170a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$d */
    /* loaded from: classes.dex */
    public class C5172d implements AbstractC3143b {
        C5172d() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: a */
        public void mo5658a(IOException iOException) {
            iOException.printStackTrace();
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: b */
        public void mo5657b(File file) {
            Intent intent = new Intent();
            intent.putExtra("keyOfEasyPhotosResult", new C3124c(file.getName(), C3151a.m14954c(PuzzleActivity.this, file), file.getAbsolutePath(), file.lastModified() / 1000, PuzzleActivity.this.f20112y.getWidth(), PuzzleActivity.this.f20112y.getHeight(), file.length(), C3144a.m14984b(file.getAbsolutePath()), "image/png"));
            PuzzleActivity.this.setResult(-1, intent);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: c */
        public void mo5656c() {
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e */
    /* loaded from: classes.dex */
    public class RunnableC5173e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f20120a;

        /* renamed from: b */
        final /* synthetic */ Uri f20121b;

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e$a */
        /* loaded from: classes.dex */
        class RunnableC5174a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Bitmap f20123a;

            RunnableC5174a(Bitmap bitmap) {
                RunnableC5173e.this = r1;
                this.f20123a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20112y.m8290y(this.f20123a);
            }
        }

        RunnableC5173e(String str, Uri uri) {
            PuzzleActivity.this = r1;
            this.f20120a = str;
            this.f20121b = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleActivity.this.runOnUiThread(new RunnableC5174a(PuzzleActivity.this.m8004M0(this.f20120a, this.f20121b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f */
    /* loaded from: classes.dex */
    public class C5175f implements C3146a.AbstractC3147a {

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5176a implements View.OnClickListener {
            View$OnClickListenerC5176a() {
                C5175f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                if (C3146a.m14981a(puzzleActivity, puzzleActivity.m8005L0())) {
                    PuzzleActivity.this.m7994W0();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5177b implements View.OnClickListener {
            View$OnClickListenerC5177b() {
                C5175f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                C3148a.m14977a(puzzleActivity, puzzleActivity.getPackageName());
            }
        }

        C5175f() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: a */
        public void mo7982a() {
            PuzzleActivity.this.m7994W0();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: b */
        public void mo7981b() {
            Snackbar.m8980a0(PuzzleActivity.this.f20113z, C3112j.f12980g, -2).m8977d0("go", new View$OnClickListenerC5177b()).mo8983Q();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: c */
        public void mo7980c() {
            Snackbar.m8980a0(PuzzleActivity.this.f20113z, C3112j.f12979f, -2).m8977d0("go", new View$OnClickListenerC5176a()).mo8983Q();
        }
    }

    /* renamed from: M0 */
    public Bitmap m8004M0(String str, Uri uri) {
        try {
            Bitmap mo15044a = C3132a.f13115A.mo15044a(this, uri, this.f20099L / 2, this.f20100M / 2);
            return mo15044a == null ? Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20099L / 2, this.f20100M / 2, true) : mo15044a;
        } catch (Exception unused) {
            return Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20099L / 2, this.f20100M / 2, true);
        }
    }

    /* renamed from: N0 */
    private void m8003N0(int i, int i2, int i3, float f) {
        this.f20098K = i;
        this.f20094G.setVisibility(0);
        this.f20094G.m8319d(i2, i3);
        this.f20094G.setCurrentDegrees((int) f);
    }

    /* renamed from: O0 */
    private void m8002O0() {
        this.f20106S = new C3126a();
        this.f20099L = getResources().getDisplayMetrics().widthPixels;
        this.f20100M = getResources().getDisplayMetrics().heightPixels;
        Intent intent = getIntent();
        this.f20110w = intent.getStringExtra("keyOfPuzzleSaveDir");
        this.f20111x = intent.getStringExtra("keyOfPuzzleSaveNamePrefix");
        ArrayList<C3124c> parcelableArrayListExtra = intent.getParcelableArrayListExtra("keyOfPuzzleFiles");
        this.f20108u = parcelableArrayListExtra;
        int i = 9;
        if (parcelableArrayListExtra.size() <= 9) {
            i = this.f20108u.size();
        }
        this.f20092C = i;
        new Thread(new RunnableC5169c()).start();
    }

    /* renamed from: P0 */
    private void m8001P0() {
        this.f20107T = (FloatingActionButton) findViewById(C3108f.f12912d);
        this.f20101N = (TextView) findViewById(C3108f.f12943s0);
        this.f20102O = (TextView) findViewById(C3108f.f12945t0);
        this.f20103P = (RelativeLayout) findViewById(C3108f.f12893N);
        this.f20104Q = (RelativeLayout) findViewById(C3108f.f12892M);
        this.f20093D = (LinearLayout) findViewById(C3108f.f12890K);
        ImageView imageView = (ImageView) findViewById(C3108f.f12884E);
        ImageView imageView2 = (ImageView) findViewById(C3108f.f12934o);
        ImageView imageView3 = (ImageView) findViewById(C3108f.f12952x);
        m7993X0(C3108f.f12883D, C3108f.f12948v, C3108f.f12940r);
        m7992Y0(imageView, imageView2, imageView3, this.f20107T, this.f20102O, this.f20101N);
        this.f20095H.add(imageView);
        this.f20095H.add(imageView2);
        this.f20095H.add(imageView3);
        DegreeSeekBar degreeSeekBar = (DegreeSeekBar) findViewById(C3108f.f12908b);
        this.f20094G = degreeSeekBar;
        degreeSeekBar.setScrollingListener(new C5167a());
    }

    /* renamed from: Q0 */
    private void m8000Q0() {
        int i = this.f20092C > 3 ? 1 : 0;
        PuzzleView puzzleView = (PuzzleView) findViewById(C3108f.f12903X);
        this.f20112y = puzzleView;
        puzzleView.setPuzzleLayout(C5121f.m8240a(i, this.f20092C, 0));
        this.f20112y.setOnPieceSelectedListener(new C5168b());
    }

    /* renamed from: R0 */
    private void m7999R0() {
        this.f20113z = (RecyclerView) findViewById(C3108f.f12913d0);
        C5202e c5202e = new C5202e();
        this.f20090A = c5202e;
        c5202e.m7928g(this);
        this.f20113z.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f20113z.setAdapter(this.f20090A);
        this.f20090A.m7929f(C5121f.m8239b(this.f20092C));
        this.f20105R = new C5214h(this, this);
    }

    /* renamed from: S0 */
    private void m7998S0() {
        m8001P0();
        m8000Q0();
        m7999R0();
        this.f20091B = (ProgressBar) findViewById(C3108f.f12900U);
        m7993X0(C3108f.f12921h0, C3108f.f12925j0);
    }

    /* renamed from: T0 */
    public void m7997T0() {
        this.f20112y.m8310e(this.f20109v);
    }

    /* renamed from: U0 */
    private void m7996U0() {
        FloatingActionButton floatingActionButton;
        int i;
        if (this.f20104Q.getVisibility() == 0) {
            this.f20104Q.setVisibility(8);
            floatingActionButton = this.f20107T;
            i = C3107e.f12877e;
        } else {
            this.f20104Q.setVisibility(0);
            floatingActionButton = this.f20107T;
            i = C3107e.f12876d;
        }
        floatingActionButton.setImageResource(i);
    }

    /* renamed from: V0 */
    private void m7995V0() {
        this.f20097J = -1;
        this.f20093D.setVisibility(8);
        this.f20094G.setVisibility(8);
        for (int i = 0; i < this.f20096I.size(); i++) {
            this.f20096I.remove(i);
            this.f20096I.add(i, 0);
        }
    }

    /* renamed from: W0 */
    public void m7994W0() {
        this.f20104Q.setVisibility(8);
        this.f20107T.setVisibility(8);
        this.f20091B.setVisibility(0);
        findViewById(C3108f.f12925j0).setVisibility(4);
        findViewById(C3108f.f12901V).setVisibility(0);
        this.f20112y.m8307h();
        this.f20112y.invalidate();
        C3126a c3126a = this.f20106S;
        RelativeLayout relativeLayout = this.f20103P;
        PuzzleView puzzleView = this.f20112y;
        c3126a.m15021b(this, relativeLayout, puzzleView, puzzleView.getWidth(), this.f20112y.getHeight(), this.f20110w, this.f20111x, true, new C5172d());
    }

    /* renamed from: X0 */
    private void m7993X0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: Y0 */
    private void m7992Y0(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: Z0 */
    public static void m7991Z0(Activity activity, ArrayList<C3124c> arrayList, String str, String str2, int i, boolean z, AbstractC3116a abstractC3116a) {
        WeakReference<Class<? extends Activity>> weakReference = f20089t;
        if (weakReference != null) {
            weakReference.clear();
            f20089t = null;
        }
        if (C3132a.f13115A != abstractC3116a) {
            C3132a.f13115A = abstractC3116a;
        }
        Intent intent = new Intent(activity, PuzzleActivity.class);
        intent.putExtra("keyOfPuzzleFilesTypeIsPhoto", true);
        intent.putParcelableArrayListExtra("keyOfPuzzleFiles", arrayList);
        intent.putExtra("keyOfPuzzleSaveDir", str);
        intent.putExtra("keyOfPuzzleSaveNamePrefix", str2);
        if (z) {
            f20089t = new WeakReference<>(activity.getClass());
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: a1 */
    public void m7990a1(int i) {
        Iterator<ImageView> it = this.f20095H.iterator();
        while (it.hasNext()) {
            ImageView next = it.next();
            if (next.getId() == i) {
                next.setColorFilter(C0464b.m24647b(this, C3105c.f12858b));
            } else {
                next.clearColorFilter();
            }
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5214h.AbstractC5216b
    /* renamed from: E */
    public void mo7919E(String str) {
        if (!str.equals("-1")) {
            this.f20106S.m15022a(this, m24335c0(), str, this.f20103P);
            return;
        }
        AbstractC5116d puzzleLayout = this.f20112y.getPuzzleLayout();
        for (int i = 0; i < puzzleLayout.mo8160i(); i++) {
            this.f20106S.m15022a(this, m24335c0(), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(this.f20108u.get(i).f13101i)), this.f20103P);
            this.f20106S.f13108e.f19997a = true;
            AbstractC5112a mo8161h = puzzleLayout.mo8161h(i);
            this.f20106S.f13108e.m8120B(mo8161h.mo8193n(), mo8161h.mo8197j());
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5202e.AbstractC5204b
    /* renamed from: K */
    public void mo7927K(int i, int i2) {
        this.f20112y.setPuzzleLayout(C5121f.m8240a(i, this.f20092C, i2));
        m7997T0();
        m7995V0();
    }

    /* renamed from: L0 */
    protected String[] m8005L0() {
        return Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 14) {
            if (!C3146a.m14981a(this, m8005L0())) {
                return;
            }
            m7994W0();
        } else if (i2 != -1) {
        } else {
            this.f20096I.remove(this.f20097J);
            this.f20096I.add(this.f20097J, 0);
            C3124c c3124c = (C3124c) intent.getParcelableArrayListExtra("keyOfEasyPhotosResult").get(0);
            new Thread(new RunnableC5173e(c3124c.f13095c, c3124c.f13093a)).start();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f20104Q.getVisibility() == 0) {
            m7996U0();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RecyclerView recyclerView;
        RecyclerView.AbstractC0679h abstractC0679h;
        int id = view.getId();
        if (C3108f.f12921h0 == id) {
            finish();
        } else if (C3108f.f12925j0 == id) {
            if (!C3146a.m14981a(this, m8005L0())) {
                return;
            }
            m7994W0();
        } else {
            int i = C3108f.f12883D;
            if (i == id) {
                this.f20098K = -1;
                this.f20094G.setVisibility(8);
                m7990a1(i);
                if (f20089t == null) {
                    C3104b.m15051a(this, true, C3132a.f13115A).m15059g(1).m15054l(91);
                    return;
                } else {
                    startActivityForResult(new Intent(this, f20089t.get()), 91);
                    return;
                }
            }
            int i2 = C3108f.f12884E;
            int i3 = 0;
            if (i2 != id) {
                int i4 = C3108f.f12948v;
                if (i4 == id) {
                    this.f20094G.setVisibility(8);
                    this.f20098K = -1;
                    m7990a1(i4);
                    this.f20112y.m8296s();
                    return;
                }
                int i5 = C3108f.f12940r;
                if (i5 == id) {
                    this.f20098K = -1;
                    this.f20094G.setVisibility(8);
                    m7990a1(i5);
                    this.f20112y.m8295t();
                    return;
                }
                i2 = C3108f.f12934o;
                if (i2 == id) {
                    m8003N0(1, 0, IjkMediaCodecInfo.RANK_MAX, this.f20112y.getPieceRadian());
                } else {
                    i2 = C3108f.f12952x;
                    if (i2 != id) {
                        if (C3108f.f12943s0 == id) {
                            this.f20101N.setTextColor(C0464b.m24647b(this, C3105c.f12858b));
                            this.f20102O.setTextColor(C0464b.m24647b(this, C3105c.f12859c));
                            recyclerView = this.f20113z;
                            abstractC0679h = this.f20090A;
                        } else if (C3108f.f12945t0 != id) {
                            if (C3108f.f12912d != id) {
                                return;
                            }
                            m7996U0();
                            return;
                        } else {
                            this.f20102O.setTextColor(C0464b.m24647b(this, C3105c.f12858b));
                            this.f20101N.setTextColor(C0464b.m24647b(this, C3105c.f12859c));
                            recyclerView = this.f20113z;
                            abstractC0679h = this.f20105R;
                        }
                        recyclerView.setAdapter(abstractC0679h);
                        return;
                    }
                    m8003N0(0, 0, 100, this.f20112y.getPiecePadding());
                }
            } else if (this.f20098K == 2) {
                if (this.f20096I.get(this.f20097J).intValue() % 90 != 0) {
                    this.f20112y.m8317B(-this.f20096I.get(this.f20097J).intValue());
                    this.f20096I.remove(this.f20097J);
                    this.f20096I.add(this.f20097J, 0);
                    this.f20094G.setCurrentDegrees(0);
                    return;
                }
                this.f20112y.m8317B(90.0f);
                int intValue = this.f20096I.get(this.f20097J).intValue() + 90;
                if (intValue != 360 && intValue != -360) {
                    i3 = intValue;
                }
                this.f20096I.remove(this.f20097J);
                this.f20096I.add(this.f20097J, Integer.valueOf(i3));
                this.f20094G.setCurrentDegrees(this.f20096I.get(this.f20097J).intValue());
                return;
            } else {
                m8003N0(2, -360, 360, this.f20096I.get(this.f20097J).intValue());
            }
            m7990a1(i2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags |= 1024;
        getWindow().setAttributes(attributes);
        setContentView(C3110h.f12958c);
        AbstractC0061a m26448n0 = m26448n0();
        if (m26448n0 != null) {
            m26448n0.mo26245l();
        }
        if (C3132a.f13115A == null) {
            finish();
            return;
        }
        m8002O0();
        m7998S0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WeakReference<Class<? extends Activity>> weakReference = f20089t;
        if (weakReference != null) {
            weakReference.clear();
            f20089t = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3146a.m14980b(this, strArr, iArr, new C5175f());
    }
}
