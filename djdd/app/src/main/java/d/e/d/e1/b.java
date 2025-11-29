package d.e.d.e1;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.data.model.s;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.m;
import d.e.d.h1.e;
import d.e.d.o;
import i.b.a.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: BatchEditSongMenuFragment.java */
/* loaded from: classes.dex */
public class b extends e {
    private static final String H0 = "KeySongList";
    private static final String I0 = "KeySongMenu";
    private RecyclerView B0;
    private List<r> C0;
    private c D0;
    private android.support.v7.widget.k1.a E0;
    private s F0;
    private boolean G0;

    /* compiled from: BatchEditSongMenuFragment.java */
    /* loaded from: classes.dex */
    class a implements d {
        a() {
        }

        @Override // d.e.d.e1.b.d
        public void a(RecyclerView.d0 d0Var) {
            b.this.E0.b(d0Var);
        }
    }

    /* compiled from: BatchEditSongMenuFragment.java */
    /* renamed from: d.e.d.e1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0221b implements View.OnClickListener {
        View$OnClickListenerC0221b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            List f2 = b.this.D0.f();
            if (f2.size() == 0) {
                n0.a("您还没有选择歌曲");
                return;
            }
            b.this.G0 = true;
            d.e.d.u0.c.a(b.this.F0.f3707j, (Integer[]) f2.toArray(new Integer[f2.size()]));
            o.b(b.this.b());
        }
    }

    /* compiled from: BatchEditSongMenuFragment.java */
    /* loaded from: classes.dex */
    public static class c extends RecyclerView.g<C0223c> {

        /* renamed from: c  reason: collision with root package name */
        private Context f8329c;

        /* renamed from: d  reason: collision with root package name */
        private List<r> f8330d;

        /* renamed from: e  reason: collision with root package name */
        private d f8331e;

        /* renamed from: f  reason: collision with root package name */
        private List<Integer> f8332f = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BatchEditSongMenuFragment.java */
        /* loaded from: classes.dex */
        public class a implements View.OnTouchListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ C0223c f8333a;

            a(C0223c cVar) {
                this.f8333a = cVar;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0 || c.this.f8331e == null) {
                    return false;
                }
                c.this.f8331e.a(this.f8333a);
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BatchEditSongMenuFragment.java */
        /* renamed from: d.e.d.e1.b$c$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0222b implements CompoundButton.OnCheckedChangeListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ r f8335a;

            C0222b(r rVar) {
                this.f8335a = rVar;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    c.this.f8332f.add(Integer.valueOf(this.f8335a.f3687a));
                } else {
                    c.this.f8332f.remove(Integer.valueOf(this.f8335a.f3687a));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: BatchEditSongMenuFragment.java */
        /* renamed from: d.e.d.e1.b$c$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0223c extends RecyclerView.d0 {
            ImageView I;
            TextView J;
            TextView K;
            CheckBox L;

            C0223c(@g0 View view) {
                super(view);
                this.I = (ImageView) view.findViewById(R.id.iv_option);
                this.J = (TextView) view.findViewById(R.id.tv_title);
                this.K = (TextView) view.findViewById(R.id.tv_subtitle);
                this.L = (CheckBox) view.findViewById(R.id.cb_selected);
            }
        }

        c(Context context, List<r> list, d dVar) {
            this.f8329c = context;
            this.f8330d = list;
            this.f8331e = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<r> e() {
            return this.f8330d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<Integer> f() {
            return this.f8332f;
        }

        @SuppressLint({"RestrictedApi", "ClickableViewAccessibility"})
        /* renamed from: a */
        public void b(@g0 C0223c cVar, int i2) {
            r rVar = this.f8330d.get(i2);
            cVar.J.setText(rVar.f3688b);
            cVar.K.setText(rVar.f3691e);
            cVar.I.setOnTouchListener(new a(cVar));
            int a2 = f0.a(g.SP_CUR_THEME_ID, 1);
            if (Build.VERSION.SDK_INT >= 21) {
                int[][] iArr = {new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842909}, new int[0]};
                if (a2 == 3) {
                    cVar.L.setButtonTintList(new ColorStateList(iArr, new int[]{-10066330, -10066330, -10066330, -10066330}));
                } else {
                    cVar.L.setButtonTintList(new ColorStateList(iArr, new int[]{-1118482, -1118482, -1118482, -1118482}));
                }
            }
            cVar.L.setOnCheckedChangeListener(new C0222b(rVar));
        }

        public void e(int i2, int i3) {
            Collections.swap(this.f8330d, i2, i3);
            a(i2, i3);
        }

        @g0
        public C0223c b(@g0 ViewGroup viewGroup, int i2) {
            return new C0223c(LayoutInflater.from(this.f8329c).inflate(R.layout.list_item_batch_edit_songmenu, viewGroup, false));
        }

        public int a() {
            return this.f8330d.size();
        }
    }

    /* compiled from: BatchEditSongMenuFragment.java */
    /* loaded from: classes.dex */
    private interface d {
        void a(RecyclerView.d0 d0Var);
    }

    public b() {
        this.f0 = "批量操作";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void B0() {
        super.B0();
        this.y0.setText("完成");
        this.y0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void D0() {
        super.D0();
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.B0 = view.findViewById(R.id.data_view);
        this.D0 = new c(b(), this.C0, new a());
        this.B0.setAdapter(this.D0);
        this.B0.setLayoutManager(new LinearLayoutManager(i()));
        this.E0 = new android.support.v7.widget.k1.a(new k());
        this.E0.a(this.B0);
        view.findViewById(R.id.btn_delete).setOnClickListener(new View$OnClickListenerC0221b());
    }

    public void g0() {
        b.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        b.super.h0();
        i.b.a.c.e().g(this);
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventBackPressed(m mVar) {
        if (!this.G0) {
            List<r> e2 = this.D0.e();
            ArrayList arrayList = new ArrayList();
            for (r rVar : e2) {
                arrayList.add(Integer.valueOf(rVar.f3687a));
            }
            s sVar = this.F0;
            d.e.d.u0.c.a(sVar.f3701d, sVar.f3707j, arrayList);
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_batch_edit_song_menu;
    }

    public void c(@h0 Bundle bundle) {
        b.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.C0 = (List) g2.getSerializable(H0);
            this.F0 = (s) g2.getSerializable(I0);
        }
    }

    public static b a(s sVar, ArrayList<r> arrayList) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putSerializable(I0, sVar);
        bundle.putSerializable(H0, arrayList);
        bVar.m(bundle);
        return bVar;
    }
}
