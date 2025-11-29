package d.e.d.f1;

import a.b.a.g0;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.widgets.DJFlowLayout;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import d.e.d.f1.a;
import d.e.d.f1.d;
import d.e.d.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EqualizerSettingFragment.java */
/* loaded from: classes.dex */
public class e extends d.e.d.h1.e {
    private static int O0 = 1000;
    private static int P0 = 2000;
    private static int Q0 = 3000;
    d.e.d.f1.a B0;
    RecyclerView C0;
    DJFlowLayout D0;
    Button E0;
    Switch F0;
    int G0;
    boolean H0;
    int I0;
    String J0;
    d.e.d.f1.b K0;
    List<d.e.d.f1.b> L0;
    List<String> M0 = new ArrayList();
    List<View> N0 = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.i(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* loaded from: classes.dex */
    public class b implements a.c {

        /* compiled from: EqualizerSettingFragment.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.this.F0.setChecked(true);
                e.this.G0 = e.Q0;
                e.this.j(view);
                e eVar = e.this;
                eVar.B0.b(eVar.K0.a());
                e.this.E0.setEnabled(true);
            }
        }

        b() {
        }

        @Override // d.e.d.f1.a.c
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            e.this.F0.setChecked(true);
            if (e.this.G0 == e.O0) {
                e eVar = e.this;
                if (!eVar.H0) {
                    eVar.H0 = true;
                    View c2 = eVar.c(k0.b((int) R.string.equalizer_custom));
                    c2.setOnClickListener(new a());
                    e.this.j(c2);
                    e.this.N0.add(c2);
                    e.this.D0.addView(c2);
                } else {
                    eVar.G0 = e.Q0;
                    e eVar2 = e.this;
                    List<View> list = eVar2.N0;
                    eVar2.j(list.get(list.size() - 1));
                }
                e eVar3 = e.this;
                d.e.d.f1.b bVar = eVar3.K0;
                if (bVar == null) {
                    eVar3.K0 = new d.e.d.f1.b("", d.e.d.f1.c.j().b());
                } else {
                    bVar.a(d.e.d.f1.c.j().b());
                }
                e.this.E0.setEnabled(true);
            } else if (e.this.G0 == e.P0) {
                d.e.d.f1.b bVar2 = new d.e.d.f1.b(e.this.J0, d.e.d.f1.c.j().b());
                e.this.L0 = d.e.d.f1.c.j().a(e.this.I0, bVar2);
            } else if (e.this.G0 == e.Q0) {
                e.this.K0.a(d.e.d.f1.c.j().b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e.d.f1.d f8422a;

        c(d.e.d.f1.d dVar) {
            this.f8422a = dVar;
        }

        @Override // d.e.d.f1.d.e
        public void a(String str) {
            if (e.this.M0.contains(str)) {
                n0.a(k0.b((int) R.string.equalizer_name_cant_same));
                return;
            }
            e.this.K0.a(str);
            d.e.d.f1.c.j().a(e.this.K0);
            d.e.d.f1.c.j().a(str);
            this.f8422a.E0();
            o.b(e.this.b());
            n0.a(str + k0.b((int) R.string.equalizer_save_suc));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e.d.f1.d f8424a;

        d(d.e.d.f1.d dVar) {
            this.f8424a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f8424a.a(e.this.n(), d.class.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* renamed from: d.e.d.f1.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0230e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8426a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d.e.d.f1.b f8427b;

        View$OnClickListenerC0230e(int i2, d.e.d.f1.b bVar) {
            this.f8426a = i2;
            this.f8427b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.G0 = e.P0;
            e eVar = e.this;
            eVar.I0 = this.f8426a;
            eVar.J0 = this.f8427b.b();
            e.this.F0.setChecked(true);
            e.this.j(view);
            e eVar2 = e.this;
            eVar2.B0.b(eVar2.L0.get(this.f8426a).a());
            d.e.d.f1.c.j().a(this.f8427b.b());
            e.this.E0.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqualizerSettingFragment.java */
    /* loaded from: classes.dex */
    public class f implements CompoundButton.OnCheckedChangeListener {
        f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                d.e.d.f1.c.j().b(com.duoduo.media.e.x().b());
                if (!d.e.d.f1.c.k()) {
                    e eVar = e.this;
                    eVar.i(eVar.N0.get(0));
                }
                d.e.d.f1.c.a(true);
                return;
            }
            e.this.B0.b(d.e.d.f1.c.j().a());
            e.this.E0.setEnabled(false);
            e.this.H0();
        }
    }

    public e() {
        this.f0 = k0.b((int) R.string.equalizer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        for (int i2 = 0; i2 < this.N0.size(); i2++) {
            this.N0.get(i2).setSelected(false);
        }
        d.e.d.f1.c.j().a(k0.b((int) R.string.equalizer_close));
    }

    private void I0() {
        this.L0 = d.e.d.f1.c.j().c();
        if (this.L0 != null) {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                d.e.d.f1.b bVar = this.L0.get(i2);
                View c2 = c(bVar.b());
                c2.setOnClickListener(new View$OnClickListenerC0230e(i2, bVar));
                if (d.e.d.f1.c.j().i().equals(bVar.b())) {
                    j(c2);
                    this.G0 = P0;
                    this.I0 = i2;
                    this.J0 = bVar.b();
                }
                this.N0.add(c2);
                this.D0.addView(c2);
            }
        }
    }

    private void J0() {
        List<String> h2 = d.e.d.f1.c.j().h();
        if (h2 != null) {
            for (short s = 0; s < h2.size(); s = (short) (s + 1)) {
                String b2 = d.e.d.f1.c.b(h2.get(s));
                View c2 = c(b2);
                c2.setTag(R.id.value_1, Short.valueOf(s));
                c2.setTag(R.id.value_2, b2);
                c2.setOnClickListener(new a());
                if (b2.equals(d.e.d.f1.c.j().i())) {
                    this.G0 = O0;
                    j(c2);
                    d.e.d.f1.c.j().a(s);
                    this.B0.b(d.e.d.f1.c.j().b());
                }
                this.N0.add(c2);
                this.D0.addView(c2);
            }
        }
    }

    public static e K0() {
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @g0
    public View c(String str) {
        this.M0.add(str);
        View inflate = LayoutInflater.from(b()).inflate(R.layout.equalizer_preset_item, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_name)).setText(str);
        return inflate;
    }

    private void e(View view) {
        ((TextView) view.findViewById(R.id.tv_max_level)).setText((d.e.d.f1.c.j().f() / 100) + "dp");
        ((TextView) view.findViewById(R.id.tv_min_level)).setText((d.e.d.f1.c.j().g() / 100) + "dp");
    }

    private void f(View view) {
        this.B0 = new d.e.d.f1.a(b());
        this.B0.a(d.e.d.f1.c.j().e());
        this.B0.a(new b());
        this.C0 = view.findViewById(R.id.eq_recyclerView);
        this.C0.setLayoutManager(new LinearLayoutManager(b(), 0, false));
        this.C0.setAdapter(this.B0);
    }

    private void h(View view) {
        this.F0 = (Switch) view.findViewById(R.id.eq_switch);
        if (d.e.d.f1.c.k()) {
            this.F0.setChecked(true);
        } else {
            this.F0.setChecked(false);
        }
        this.F0.setOnCheckedChangeListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(View view) {
        this.G0 = O0;
        this.F0.setChecked(true);
        j(view);
        d.e.d.f1.c.j().a(((Short) view.getTag(R.id.value_1)).shortValue());
        d.e.d.f1.c.j().a((String) view.getTag(R.id.value_2));
        this.B0.b(d.e.d.f1.c.j().b());
        this.E0.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(View view) {
        if (!view.isSelected()) {
            for (int i2 = 0; i2 < this.N0.size(); i2++) {
                this.N0.get(i2).setSelected(false);
            }
            view.setSelected(true);
        }
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        o.b(b());
    }

    public final void a0() {
        e.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        if (d.e.d.f1.c.j().d() == null) {
            d.e.d.f1.c.j().b(0);
        }
        this.D0 = (DJFlowLayout) view.findViewById(R.id.presetName_layout);
        e(view);
        f(view);
        g(view);
        J0();
        I0();
        h(view);
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_equlizer;
    }

    private void g(View view) {
        d.e.d.f1.d dVar = new d.e.d.f1.d();
        dVar.a(new c(dVar));
        this.E0 = (Button) view.findViewById(R.id.eq_save_bt);
        this.E0.setOnClickListener(new d(dVar));
    }
}
