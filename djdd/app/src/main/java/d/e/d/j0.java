package d.e.d;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.ui.widgets.BackgroundAnimationImageView;
import com.duoduo.ui.widgets.ScaleLayoutManager;
import com.duoduo.ui.widgets.p;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.d.i0;

/* compiled from: SelThemeFragment.java */
/* loaded from: classes.dex */
public class j0 extends d.e.d.h1.c implements View.OnClickListener {
    private ScaleLayoutManager A0;
    private ImageView B0;
    private ImageView C0;
    private BackgroundAnimationImageView D0;
    private Bitmap E0;
    private Bitmap F0;
    private RecyclerView v0;
    private TextView w0;
    private TextView x0;
    private View.OnClickListener y0;
    private int z0 = 1;

    /* compiled from: SelThemeFragment.java */
    /* loaded from: classes.dex */
    class a extends RecyclerView.s {
        a() {
        }

        public void a(@g0 RecyclerView recyclerView, int i2) {
            j0.super.a(recyclerView, i2);
            ScaleLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && i2 == 0) {
                if (layoutManager.i0() != 0) {
                    p.a(j0.this.v0, layoutManager, layoutManager.Z());
                }
                j0.this.a(layoutManager);
            }
        }

        public void a(@g0 RecyclerView recyclerView, int i2, int i3) {
        }
    }

    /* compiled from: SelThemeFragment.java */
    /* loaded from: classes.dex */
    class b implements i0.a {
        b() {
        }

        @Override // d.e.d.i0.a
        public void a(View view, int i2) {
            p.a(j0.this.v0, view);
            j0 j0Var = j0.this;
            j0Var.a(j0Var.A0);
        }
    }

    /* compiled from: SelThemeFragment.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f0.b(g.SP_CUR_THEME_ID, j0.this.z0);
            if (j0.this.z0 == 3) {
                f0.b(g.SP_CUR_SKIN, 31);
                f0.b(g.SP_CUR_ALPHA, 70);
                o0.d("SelTheme", "white");
            } else {
                f0.b(g.SP_CUR_SKIN, 0);
                f0.b(g.SP_CUR_ALPHA, 30);
                o0.d("SelTheme", "black");
            }
            if (j0.this.y0 != null) {
                j0.this.y0.onClick(view);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_theme_default_indicator /* 2131296737 */:
                p.a(this.v0, this.A0, 0);
                a(this.A0);
                return;
            case R.id.iv_theme_red_indicator /* 2131296738 */:
                p.a(this.v0, this.A0, 1);
                a(this.A0);
                return;
            default:
                return;
        }
    }

    public void a(View.OnClickListener onClickListener) {
        this.y0 = onClickListener;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_sel_theme, viewGroup, false);
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        j0.super.a(view, bundle);
        this.x0 = (TextView) view.findViewById(R.id.tv_title);
        this.D0 = (BackgroundAnimationImageView) view.findViewById(R.id.iv_bg);
        this.B0 = (ImageView) view.findViewById(R.id.iv_theme_default_indicator);
        this.B0.setSelected(true);
        this.C0 = (ImageView) view.findViewById(R.id.iv_theme_red_indicator);
        this.B0.setOnClickListener(this);
        this.C0.setOnClickListener(this);
        this.v0 = view.findViewById(R.id.recycler_view);
        this.v0.a(new a());
        this.A0 = new ScaleLayoutManager(i(), 0);
        this.A0.d(2.0f);
        i0 i0Var = new i0(i());
        i0Var.a(new b());
        this.v0.setLayoutManager(this.A0);
        this.v0.setAdapter(i0Var);
        this.w0 = (TextView) view.findViewById(R.id.tv_open_app);
        this.w0.setOnClickListener(new c());
        if (Build.VERSION.SDK_INT >= 21) {
            this.E0 = BitmapFactory.decodeResource(x(), R.drawable.theme_default_sel_bg);
            this.D0.setImageBitmap(this.E0);
            this.F0 = BitmapFactory.decodeResource(x(), R.drawable.theme_red_sel_bg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ScaleLayoutManager scaleLayoutManager) {
        if (scaleLayoutManager != null) {
            int Z = scaleLayoutManager.Z();
            com.duoduo.util.v0.a.b("recyclerView_log", "position=" + Z);
            if (Z == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    this.D0.setImageBitmap(this.E0);
                } else {
                    this.D0.setImageResource(R.drawable.theme_default_sel_bg);
                }
                this.z0 = 1;
                this.B0.setSelected(true);
                this.C0.setSelected(false);
                this.w0.setSelected(false);
                this.w0.setTextColor(-1);
                this.x0.setTextColor(-1);
                return;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                this.D0.setImageBitmap(this.F0);
            } else {
                this.D0.setImageResource(R.drawable.theme_red_sel_bg);
            }
            this.z0 = 3;
            this.B0.setSelected(false);
            this.C0.setSelected(true);
            this.w0.setSelected(true);
            this.w0.setTextColor(-2473929);
            this.x0.setTextColor(-8678757);
        }
    }
}
