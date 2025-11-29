package com.huantansheng.easyphotos.p332ui;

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
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5087a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5091d;
import com.huantansheng.easyphotos.models.puzzle.C5093e;
import com.huantansheng.easyphotos.models.puzzle.C5096f;
import com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar;
import com.huantansheng.easyphotos.models.puzzle.PuzzleView;
import com.huantansheng.easyphotos.p332ui.p333a.C5177e;
import com.huantansheng.easyphotos.p332ui.p333a.C5189h;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3089e;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p223m.AbstractC3098a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p224n.p228c.C3108a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p236c.AbstractC3125b;
import p063c.p219j.p220a.p233q.p237d.C3126a;
import p063c.p219j.p220a.p233q.p238e.C3128a;
import p063c.p219j.p220a.p233q.p239f.C3130a;
import p063c.p219j.p220a.p233q.p241h.C3133a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity */
/* loaded from: classes.dex */
public class PuzzleActivity extends AppCompatActivity implements View.OnClickListener, C5177e.AbstractC5179b, C5189h.AbstractC5191b {

    /* renamed from: t */
    private static WeakReference<Class<? extends Activity>> f20076t;

    /* renamed from: A */
    private C5177e f20077A;

    /* renamed from: B */
    private ProgressBar f20078B;

    /* renamed from: D */
    private LinearLayout f20080D;

    /* renamed from: G */
    private DegreeSeekBar f20081G;

    /* renamed from: K */
    private int f20085K;

    /* renamed from: N */
    private TextView f20088N;

    /* renamed from: O */
    private TextView f20089O;

    /* renamed from: P */
    private RelativeLayout f20090P;

    /* renamed from: Q */
    private RelativeLayout f20091Q;

    /* renamed from: R */
    private C5189h f20092R;

    /* renamed from: S */
    private C3108a f20093S;

    /* renamed from: T */
    FloatingActionButton f20094T;

    /* renamed from: w */
    String f20097w;

    /* renamed from: x */
    String f20098x;

    /* renamed from: y */
    private PuzzleView f20099y;

    /* renamed from: z */
    private RecyclerView f20100z;

    /* renamed from: u */
    ArrayList<C3106c> f20095u = null;

    /* renamed from: v */
    ArrayList<Bitmap> f20096v = new ArrayList<>();

    /* renamed from: C */
    private int f20079C = 0;

    /* renamed from: H */
    private ArrayList<ImageView> f20082H = new ArrayList<>();

    /* renamed from: I */
    private ArrayList<Integer> f20083I = new ArrayList<>();

    /* renamed from: J */
    private int f20084J = -1;

    /* renamed from: L */
    private int f20086L = 0;

    /* renamed from: M */
    private int f20087M = 0;

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$a */
    /* loaded from: classes.dex */
    public class C5142a implements DegreeSeekBar.AbstractC5081a {
        C5142a() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5081a
        /* renamed from: a */
        public void mo18499a() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5081a
        /* renamed from: b */
        public void mo18500b() {
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.DegreeSeekBar.AbstractC5081a
        /* renamed from: c */
        public void mo18501c(int i) {
            int i2 = PuzzleActivity.this.f20085K;
            if (i2 == 0) {
                PuzzleActivity.this.f20099y.setPiecePadding(i);
            } else if (i2 == 1) {
                if (i < 0) {
                    i = 0;
                }
                PuzzleActivity.this.f20099y.setPieceRadian(i);
            } else if (i2 != 2) {
            } else {
                PuzzleActivity.this.f20099y.mo18502B(i - ((Integer) PuzzleActivity.this.f20083I.get(PuzzleActivity.this.f20084J)).intValue());
                PuzzleActivity.this.f20083I.remove(PuzzleActivity.this.f20084J);
                PuzzleActivity.this.f20083I.add(PuzzleActivity.this.f20084J, Integer.valueOf(i));
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$b */
    /* loaded from: classes.dex */
    public class C5143b implements PuzzleView.AbstractC5086e {
        C5143b() {
            PuzzleActivity.this = r1;
        }

        @Override // com.huantansheng.easyphotos.models.puzzle.PuzzleView.AbstractC5086e
        /* renamed from: a */
        public void mo18538a(C5093e c5093e, int i) {
            if (c5093e == null) {
                PuzzleActivity.this.m23237a1(C3090f.f12877D);
                PuzzleActivity.this.f20080D.setVisibility(8);
                PuzzleActivity.this.f20081G.setVisibility(8);
                PuzzleActivity.this.f20084J = -1;
                PuzzleActivity.this.f20085K = -1;
                return;
            }
            if (PuzzleActivity.this.f20084J != i) {
                PuzzleActivity.this.f20085K = -1;
                PuzzleActivity.this.m23237a1(C3090f.f12877D);
                PuzzleActivity.this.f20081G.setVisibility(8);
            }
            PuzzleActivity.this.f20080D.setVisibility(0);
            PuzzleActivity.this.f20084J = i;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c */
    /* loaded from: classes.dex */
    public class RunnableC5144c implements Runnable {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a */
        /* loaded from: classes.dex */
        public class RunnableC5145a implements Runnable {

            /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$c$a$a */
            /* loaded from: classes.dex */
            class RunnableC5146a implements Runnable {
                RunnableC5146a() {
                    RunnableC5145a.this = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    PuzzleActivity.this.m23230T0();
                }
            }

            RunnableC5145a() {
                RunnableC5144c.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20099y.post(new RunnableC5146a());
            }
        }

        RunnableC5144c() {
            PuzzleActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < PuzzleActivity.this.f20079C; i++) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                PuzzleActivity.this.f20096v.add(puzzleActivity.m23223M0(puzzleActivity.f20095u.get(i).f13089c, PuzzleActivity.this.f20095u.get(i).f13087a));
                PuzzleActivity.this.f20083I.add(0);
            }
            PuzzleActivity.this.runOnUiThread(new RunnableC5145a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$d */
    /* loaded from: classes.dex */
    public class C5147d implements AbstractC3125b {
        C5147d() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: a */
        public void mo10559a(IOException iOException) {
            iOException.printStackTrace();
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: b */
        public void mo10560b(File file) {
            Intent intent = new Intent();
            intent.putExtra("keyOfEasyPhotosResult", new C3106c(file.getName(), C3133a.m14816c(PuzzleActivity.this, file), file.getAbsolutePath(), file.lastModified() / 1000, PuzzleActivity.this.f20099y.getWidth(), PuzzleActivity.this.f20099y.getHeight(), file.length(), C3126a.m14783b(file.getAbsolutePath()), "image/png"));
            PuzzleActivity.this.setResult(-1, intent);
            PuzzleActivity.this.finish();
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: c */
        public void mo10561c() {
            PuzzleActivity.this.setResult(-1);
            PuzzleActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e */
    /* loaded from: classes.dex */
    public class RunnableC5148e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f20107a;

        /* renamed from: b */
        final /* synthetic */ Uri f20108b;

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$e$a */
        /* loaded from: classes.dex */
        class RunnableC5149a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Bitmap f20110a;

            RunnableC5149a(Bitmap bitmap) {
                RunnableC5148e.this = r1;
                this.f20110a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                PuzzleActivity.this.f20099y.mo18534y(this.f20110a);
            }
        }

        RunnableC5148e(String str, Uri uri) {
            PuzzleActivity.this = r1;
            this.f20107a = str;
            this.f20108b = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleActivity.this.runOnUiThread(new RunnableC5149a(PuzzleActivity.this.m23223M0(this.f20107a, this.f20108b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f */
    /* loaded from: classes.dex */
    public class C5150f implements C3128a.AbstractC3129a {

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5151a implements View.OnClickListener {
            View$OnClickListenerC5151a() {
                C5150f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                if (C3128a.m14786a(puzzleActivity, puzzleActivity.mo18712L0())) {
                    PuzzleActivity.this.m23233W0();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.PuzzleActivity$f$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5152b implements View.OnClickListener {
            View$OnClickListenerC5152b() {
                C5150f.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PuzzleActivity puzzleActivity = PuzzleActivity.this;
                C3130a.m14793a(puzzleActivity, puzzleActivity.getPackageName());
            }
        }

        C5150f() {
            PuzzleActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: a */
        public void mo10562a() {
            PuzzleActivity.this.m23233W0();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: b */
        public void mo10563b() {
            Snackbar.m22099a0(PuzzleActivity.this.f20100z, C3094j.f12974g, -2).mo17924d0("go", new View$OnClickListenerC5152b()).mo17877Q();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: c */
        public void mo10564c() {
            Snackbar.m22099a0(PuzzleActivity.this.f20100z, C3094j.f12973f, -2).mo17924d0("go", new View$OnClickListenerC5151a()).mo17877Q();
        }
    }

    /* renamed from: M0 */
    public Bitmap m23223M0(String str, Uri uri) {
        try {
            Bitmap mo6771a = C3114a.f13109A.mo6771a(this, uri, this.f20086L / 2, this.f20087M / 2);
            return mo6771a == null ? Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20086L / 2, this.f20087M / 2, true) : mo6771a;
        } catch (Exception unused) {
            return Bitmap.createScaledBitmap(BitmapFactory.decodeFile(str), this.f20086L / 2, this.f20087M / 2, true);
        }
    }

    /* renamed from: N0 */
    private void m23224N0(int i, int i2, int i3, float f) {
        this.f20085K = i;
        this.f20081G.setVisibility(0);
        this.f20081G.mo18484d(i2, i3);
        this.f20081G.setCurrentDegrees((int) f);
    }

    /* renamed from: O0 */
    private void m23225O0() {
        this.f20093S = new C3108a();
        this.f20086L = getResources().getDisplayMetrics().widthPixels;
        this.f20087M = getResources().getDisplayMetrics().heightPixels;
        Intent intent = getIntent();
        this.f20097w = intent.getStringExtra("keyOfPuzzleSaveDir");
        this.f20098x = intent.getStringExtra("keyOfPuzzleSaveNamePrefix");
        ArrayList<C3106c> parcelableArrayListExtra = intent.getParcelableArrayListExtra("keyOfPuzzleFiles");
        this.f20095u = parcelableArrayListExtra;
        int i = 9;
        if (parcelableArrayListExtra.size() <= 9) {
            i = this.f20095u.size();
        }
        this.f20079C = i;
        new Thread(new RunnableC5144c()).start();
    }

    /* renamed from: P0 */
    private void m23226P0() {
        this.f20094T = (FloatingActionButton) findViewById(C3090f.f12906d);
        this.f20088N = (TextView) findViewById(C3090f.f12937s0);
        this.f20089O = (TextView) findViewById(C3090f.f12939t0);
        this.f20090P = (RelativeLayout) findViewById(C3090f.f12887N);
        this.f20091Q = (RelativeLayout) findViewById(C3090f.f12886M);
        this.f20080D = (LinearLayout) findViewById(C3090f.f12884K);
        ImageView imageView = (ImageView) findViewById(C3090f.f12878E);
        ImageView imageView2 = (ImageView) findViewById(C3090f.f12928o);
        ImageView imageView3 = (ImageView) findViewById(C3090f.f12946x);
        m23234X0(C3090f.f12877D, C3090f.f12942v, C3090f.f12934r);
        m23235Y0(imageView, imageView2, imageView3, this.f20094T, this.f20089O, this.f20088N);
        this.f20082H.add(imageView);
        this.f20082H.add(imageView2);
        this.f20082H.add(imageView3);
        DegreeSeekBar degreeSeekBar = (DegreeSeekBar) findViewById(C3090f.f12902b);
        this.f20081G = degreeSeekBar;
        degreeSeekBar.setScrollingListener(new C5142a());
    }

    /* renamed from: Q0 */
    private void m23227Q0() {
        int i = this.f20079C > 3 ? 1 : 0;
        PuzzleView puzzleView = (PuzzleView) findViewById(C3090f.f12897X);
        this.f20099y = puzzleView;
        puzzleView.setPuzzleLayout(C5096f.m22912a(i, this.f20079C, 0));
        this.f20099y.setOnPieceSelectedListener(new C5143b());
    }

    /* renamed from: R0 */
    private void m23228R0() {
        this.f20100z = (RecyclerView) findViewById(C3090f.f12907d0);
        C5177e c5177e = new C5177e();
        this.f20077A = c5177e;
        c5177e.mo18745g(this);
        this.f20100z.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f20100z.setAdapter(this.f20077A);
        this.f20077A.mo18744f(C5096f.m22913b(this.f20079C));
        this.f20092R = new C5189h(this, this);
    }

    /* renamed from: S0 */
    private void m23229S0() {
        m23226P0();
        m23227Q0();
        m23228R0();
        this.f20078B = (ProgressBar) findViewById(C3090f.f12894U);
        m23234X0(C3090f.f12915h0, C3090f.f12919j0);
    }

    /* renamed from: T0 */
    public void m23230T0() {
        this.f20099y.mo18505e(this.f20096v);
    }

    /* renamed from: U0 */
    private void m23231U0() {
        FloatingActionButton floatingActionButton;
        int i;
        if (this.f20091Q.getVisibility() == 0) {
            this.f20091Q.setVisibility(8);
            floatingActionButton = this.f20094T;
            i = C3089e.f12871e;
        } else {
            this.f20091Q.setVisibility(0);
            floatingActionButton = this.f20094T;
            i = C3089e.f12870d;
        }
        floatingActionButton.setImageResource(i);
    }

    /* renamed from: V0 */
    private void m23232V0() {
        this.f20084J = -1;
        this.f20080D.setVisibility(8);
        this.f20081G.setVisibility(8);
        for (int i = 0; i < this.f20083I.size(); i++) {
            this.f20083I.remove(i);
            this.f20083I.add(i, 0);
        }
    }

    /* renamed from: W0 */
    public void m23233W0() {
        this.f20091Q.setVisibility(8);
        this.f20094T.setVisibility(8);
        this.f20078B.setVisibility(0);
        findViewById(C3090f.f12919j0).setVisibility(4);
        findViewById(C3090f.f12895V).setVisibility(0);
        this.f20099y.mo18513h();
        this.f20099y.invalidate();
        C3108a c3108a = this.f20093S;
        RelativeLayout relativeLayout = this.f20090P;
        PuzzleView puzzleView = this.f20099y;
        c3108a.mo10541b(this, relativeLayout, puzzleView, puzzleView.getWidth(), this.f20099y.getHeight(), this.f20097w, this.f20098x, true, new C5147d());
    }

    /* renamed from: X0 */
    private void m23234X0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: Y0 */
    private void m23235Y0(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: Z0 */
    public static void m23236Z0(Activity activity, ArrayList<C3106c> arrayList, String str, String str2, int i, boolean z, AbstractC3098a abstractC3098a) {
        WeakReference<Class<? extends Activity>> weakReference = f20076t;
        if (weakReference != null) {
            weakReference.clear();
            f20076t = null;
        }
        if (C3114a.f13109A != abstractC3098a) {
            C3114a.f13109A = abstractC3098a;
        }
        Intent intent = new Intent(activity, PuzzleActivity.class);
        intent.putExtra("keyOfPuzzleFilesTypeIsPhoto", true);
        intent.putParcelableArrayListExtra("keyOfPuzzleFiles", arrayList);
        intent.putExtra("keyOfPuzzleSaveDir", str);
        intent.putExtra("keyOfPuzzleSaveNamePrefix", str2);
        if (z) {
            f20076t = new WeakReference<>(activity.getClass());
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: a1 */
    public void m23237a1(int i) {
        Iterator<ImageView> it = this.f20082H.iterator();
        while (it.hasNext()) {
            ImageView next = it.next();
            if (next.getId() == i) {
                next.setColorFilter(C0453b.m2466b(this, C3087c.f12852b));
            } else {
                next.clearColorFilter();
            }
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5189h.AbstractC5191b
    /* renamed from: E */
    public void mo18710E(String str) {
        if (!str.equals("-1")) {
            this.f20093S.mo10540a(this, mo3155c0(), str, this.f20090P);
            return;
        }
        AbstractC5091d puzzleLayout = this.f20099y.getPuzzleLayout();
        for (int i = 0; i < puzzleLayout.mo18580i(); i++) {
            this.f20093S.mo10540a(this, mo3155c0(), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(this.f20095u.get(i).f13095i)), this.f20090P);
            this.f20093S.f13102e.f19984a = true;
            AbstractC5087a mo18579h = puzzleLayout.mo18579h(i);
            this.f20093S.f13102e.mo18665B(mo18579h.mo18553n(), mo18579h.mo18549j());
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5177e.AbstractC5179b
    /* renamed from: K */
    public void mo18711K(int i, int i2) {
        this.f20099y.setPuzzleLayout(C5096f.m22912a(i, this.f20079C, i2));
        m23230T0();
        m23232V0();
    }

    /* renamed from: L0 */
    protected String[] mo18712L0() {
        return Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 14) {
            if (!C3128a.m14786a(this, mo18712L0())) {
                return;
            }
            m23233W0();
        } else if (i2 != -1) {
        } else {
            this.f20083I.remove(this.f20084J);
            this.f20083I.add(this.f20084J, 0);
            C3106c c3106c = (C3106c) intent.getParcelableArrayListExtra("keyOfEasyPhotosResult").get(0);
            new Thread(new RunnableC5148e(c3106c.f13089c, c3106c.f13087a)).start();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f20091Q.getVisibility() == 0) {
            m23231U0();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RecyclerView recyclerView;
        RecyclerView.AbstractC0662h abstractC0662h;
        int id = view.getId();
        if (C3090f.f12915h0 == id) {
            finish();
        } else if (C3090f.f12919j0 == id) {
            if (!C3128a.m14786a(this, mo18712L0())) {
                return;
            }
            m23233W0();
        } else {
            int i = C3090f.f12877D;
            if (i == id) {
                this.f20085K = -1;
                this.f20081G.setVisibility(8);
                m23237a1(i);
                if (f20076t == null) {
                    C3086b.m14708a(this, true, C3114a.f13109A).mo10511g(1).mo10515l(91);
                    return;
                } else {
                    startActivityForResult(new Intent(this, f20076t.get()), 91);
                    return;
                }
            }
            int i2 = C3090f.f12878E;
            int i3 = 0;
            if (i2 != id) {
                int i4 = C3090f.f12942v;
                if (i4 == id) {
                    this.f20081G.setVisibility(8);
                    this.f20085K = -1;
                    m23237a1(i4);
                    this.f20099y.mo18518s();
                    return;
                }
                int i5 = C3090f.f12934r;
                if (i5 == id) {
                    this.f20085K = -1;
                    this.f20081G.setVisibility(8);
                    m23237a1(i5);
                    this.f20099y.mo18533t();
                    return;
                }
                i2 = C3090f.f12928o;
                if (i2 == id) {
                    m23224N0(1, 0, IjkMediaCodecInfo.RANK_MAX, this.f20099y.getPieceRadian());
                } else {
                    i2 = C3090f.f12946x;
                    if (i2 != id) {
                        if (C3090f.f12937s0 == id) {
                            this.f20088N.setTextColor(C0453b.m2466b(this, C3087c.f12852b));
                            this.f20089O.setTextColor(C0453b.m2466b(this, C3087c.f12853c));
                            recyclerView = this.f20100z;
                            abstractC0662h = this.f20077A;
                        } else if (C3090f.f12939t0 != id) {
                            if (C3090f.f12906d != id) {
                                return;
                            }
                            m23231U0();
                            return;
                        } else {
                            this.f20089O.setTextColor(C0453b.m2466b(this, C3087c.f12852b));
                            this.f20088N.setTextColor(C0453b.m2466b(this, C3087c.f12853c));
                            recyclerView = this.f20100z;
                            abstractC0662h = this.f20092R;
                        }
                        recyclerView.setAdapter(abstractC0662h);
                        return;
                    }
                    m23224N0(0, 0, 100, this.f20099y.getPiecePadding());
                }
            } else if (this.f20085K == 2) {
                if (this.f20083I.get(this.f20084J).intValue() % 90 != 0) {
                    this.f20099y.mo18502B(-this.f20083I.get(this.f20084J).intValue());
                    this.f20083I.remove(this.f20084J);
                    this.f20083I.add(this.f20084J, 0);
                    this.f20081G.setCurrentDegrees(0);
                    return;
                }
                this.f20099y.mo18502B(90.0f);
                int intValue = this.f20083I.get(this.f20084J).intValue() + 90;
                if (intValue != 360 && intValue != -360) {
                    i3 = intValue;
                }
                this.f20083I.remove(this.f20084J);
                this.f20083I.add(this.f20084J, Integer.valueOf(i3));
                this.f20081G.setCurrentDegrees(this.f20083I.get(this.f20084J).intValue());
                return;
            } else {
                m23224N0(2, -360, 360, this.f20083I.get(this.f20084J).intValue());
            }
            m23237a1(i2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags |= 1024;
        getWindow().setAttributes(attributes);
        setContentView(C3092h.f12952c);
        AbstractC0051a mo195n0 = mo195n0();
        if (mo195n0 != null) {
            mo195n0.mo230l();
        }
        if (C3114a.f13109A == null) {
            finish();
            return;
        }
        m23225O0();
        m23229S0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WeakReference<Class<? extends Activity>> weakReference = f20076t;
        if (weakReference != null) {
            weakReference.clear();
            f20076t = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0422a.AbstractC0425c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3128a.m14787b(this, strArr, iArr, new C5150f());
    }
}
