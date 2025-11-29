package d.e.d;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.widgets.FileDialog.a;
import com.duoduo.util.c;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.e;
import java.io.File;
import java.util.ArrayList;

/* compiled from: SelDownloadPathFragment.java */
/* loaded from: classes.dex */
public class f0 extends e implements View.OnClickListener {
    private static final String L0 = "SelDownloadPathFragment";
    private TextView B0;
    private TextView C0;
    private ProgressBar D0;
    private RadioButton E0;
    private View F0;
    private TextView G0;
    private TextView H0;
    private ProgressBar I0;
    private RadioButton J0;
    private TextView K0;

    public f0() {
        this.f0 = k0.b((int) R.string.sel_download_path);
    }

    private void E0() {
        new a.C0099a(b()).a(4).a(true).b(false).b(c((int) R.string.sel_download_file)).a(new a()).a((Activity) b()).show();
    }

    private void h(int i2) {
        a(i2, null);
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
        f0.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.B0 = (TextView) view.findViewById(R.id.tv_inside_info);
        this.C0 = (TextView) view.findViewById(R.id.tv_inside_path);
        this.D0 = (ProgressBar) view.findViewById(R.id.pb_inside);
        this.E0 = (RadioButton) view.findViewById(R.id.rb_inside);
        this.F0 = view.findViewById(R.id.layout_outside);
        this.G0 = (TextView) view.findViewById(R.id.tv_outside_info);
        this.H0 = (TextView) view.findViewById(R.id.tv_outside_path);
        this.I0 = (ProgressBar) view.findViewById(R.id.pb_outside);
        this.J0 = (RadioButton) view.findViewById(R.id.rb_outside);
        this.K0 = (TextView) view.findViewById(R.id.tv_dl_path);
        c.a d2 = c.d();
        Resources resources = b().getResources();
        this.B0.setText(resources.getString(R.string.settings_dl_info, Float.valueOf(((float) ((d2.f4788a / 1024) / 1024)) / 1024.0f), Float.valueOf(((float) ((d2.f4789b / 1024) / 1024)) / 1024.0f)));
        long j2 = d2.f4788a;
        if (j2 == 0) {
            this.D0.setProgress(100);
        } else {
            this.D0.setProgress((int) ((d2.f4790c * 100) / j2));
        }
        this.C0.setText(i.a(2));
        String b2 = c.b();
        if (b2 != null) {
            c.a a2 = c.a(b2);
            if (a2 != null) {
                long j3 = a2.f4788a;
                if (j3 != 0) {
                    this.G0.setText(resources.getString(R.string.settings_dl_info, Float.valueOf(((float) ((j3 / 1024) / 1024)) / 1024.0f), Float.valueOf(((float) ((a2.f4789b / 1024) / 1024)) / 1024.0f)));
                    this.I0.setProgress((int) ((a2.f4790c * 100) / a2.f4788a));
                    this.H0.setText(i.a(15));
                }
            }
            n0.a(b2);
            this.F0.setVisibility(8);
        } else {
            this.F0.setVisibility(8);
        }
        int c2 = d.e.c.c.c();
        if (c2 == 0) {
            this.E0.setChecked(true);
        } else if (c2 == 1) {
            this.J0.setChecked(true);
        } else {
            this.K0.setVisibility(0);
            this.K0.setText(d.e.c.c.f());
        }
        view.findViewById(R.id.layout_inside).setOnClickListener(this);
        view.findViewById(R.id.tv_inside_name).setOnClickListener(this);
        view.findViewById(R.id.tv_inside_info).setOnClickListener(this);
        view.findViewById(R.id.tv_inside_path).setOnClickListener(this);
        view.findViewById(R.id.rb_inside).setOnClickListener(this);
        view.findViewById(R.id.layout_outside).setOnClickListener(this);
        view.findViewById(R.id.tv_outside_name).setOnClickListener(this);
        view.findViewById(R.id.tv_outside_info).setOnClickListener(this);
        view.findViewById(R.id.tv_outside_path).setOnClickListener(this);
        view.findViewById(R.id.rb_outside).setOnClickListener(this);
        view.findViewById(R.id.layout_sel_path).setOnClickListener(this);
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.layout_inside /* 2131296782 */:
            case R.id.rb_inside /* 2131297030 */:
            case R.id.tv_inside_info /* 2131297414 */:
            case R.id.tv_inside_name /* 2131297415 */:
            case R.id.tv_inside_path /* 2131297416 */:
                h(0);
                return;
            case R.id.layout_outside /* 2131296787 */:
            case R.id.rb_outside /* 2131297031 */:
            case R.id.tv_outside_info /* 2131297432 */:
            case R.id.tv_outside_name /* 2131297433 */:
            case R.id.tv_outside_path /* 2131297434 */:
                h(1);
                return;
            case R.id.layout_sel_path /* 2131296799 */:
                E0();
                return;
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_sel_dl_path;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelDownloadPathFragment.java */
    /* loaded from: classes.dex */
    public class a implements a.b {
        a() {
        }

        @Override // com.duoduo.ui.widgets.FileDialog.a.b
        public void a(ArrayList<File> arrayList) {
            if (arrayList.size() > 0) {
                f0.this.a(2, arrayList.get(0).getAbsolutePath());
            }
        }

        @Override // com.duoduo.ui.widgets.FileDialog.a.b
        public void a() {
            n0.a(f0.this.c((int) R.string.cancel_sel));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        if (i2 == 0) {
            d.e.c.c.e(i2);
            d.e.c.c.a(i.a(2));
            this.E0.setChecked(true);
            this.J0.setChecked(false);
            this.K0.setVisibility(8);
        } else if (i2 == 1) {
            d.e.c.c.e(i2);
            d.e.c.c.a(i.a(15));
            this.E0.setChecked(false);
            this.J0.setChecked(true);
            this.K0.setVisibility(8);
        } else {
            d.e.c.c.e(2);
            d.e.c.c.a(str);
            this.E0.setChecked(false);
            this.J0.setChecked(false);
            this.K0.setVisibility(0);
            this.K0.setText(str);
        }
    }
}
