package d.e.d.h1;

import a.b.a.g0;
import a.b.a.h0;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.support.v4.app.t;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.b0.f;
import d.e.d.b0;
import i.b.a.c;

/* compiled from: SongControllerFragment.java */
/* loaded from: classes.dex */
public class u extends Fragment implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    private SeekBar d0;
    private TextView e0;
    private TextView f0;
    private boolean g0;
    private int h0;
    private ImageView i0;
    private ImageView j0;
    private b k0;

    /* compiled from: SongControllerFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8728a = new int[j.values().length];

        static {
            try {
                f8728a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8728a[j.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8728a[j.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8728a[j.PREPARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SongControllerFragment.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(View view);

        void b(View view);
    }

    private void A0() {
        e.x().w();
    }

    private void B0() {
        e.x().a();
        int h2 = e.x().h();
        if (h2 == e.d.Queue.ordinal()) {
            n0.a(k0.b((int) R.string.ui_order_play));
        } else if (h2 == e.d.Single.ordinal()) {
            n0.a(k0.b((int) R.string.ui_single_play));
        } else if (h2 == e.d.Random.ordinal()) {
            n0.a(k0.b((int) R.string.ui_random_play));
        }
        this.i0.setImageLevel(h2);
    }

    public static void a(o oVar, int i2, b bVar) {
        u uVar = new u();
        uVar.a(bVar);
        t a2 = oVar.a();
        a2.a(i2, uVar);
        a2.f();
    }

    private void d(View view) {
        this.d0 = (SeekBar) view.findViewById(R.id.sb_progress);
        this.e0 = (TextView) view.findViewById(R.id.tv_current_time);
        this.f0 = (TextView) view.findViewById(R.id.tv_total_time);
        this.d0.setOnSeekBarChangeListener(this);
        this.j0 = (ImageView) view.findViewById(R.id.iv_play);
        this.i0 = (ImageView) view.findViewById(R.id.iv_mode);
        this.j0.setOnClickListener(this);
        this.i0.setOnClickListener(this);
        View findViewById = view.findViewById(R.id.song_btn_gift);
        View findViewById2 = view.findViewById(R.id.iv_comment);
        if (this.k0 == null) {
            findViewById.setVisibility(8);
            findViewById2.setVisibility(8);
        } else {
            findViewById.setOnClickListener(this);
            findViewById2.setOnClickListener(this);
        }
        view.findViewById(R.id.iv_prev).setOnClickListener(this);
        view.findViewById(R.id.iv_next).setOnClickListener(this);
        view.findViewById(R.id.iv_playlist).setOnClickListener(this);
    }

    private void x0() {
        this.i0.setImageLevel(e.x().h());
    }

    private void y0() {
        e.x().s();
    }

    private void z0() {
        e.x().v();
    }

    public void g0() {
        u.super.g0();
        c.e().e(this);
    }

    public void h0() {
        u.super.h0();
        c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_comment /* 2131296705 */:
                b bVar = this.k0;
                if (bVar != null) {
                    bVar.a(view);
                    return;
                }
                return;
            case R.id.iv_mode /* 2131296719 */:
                B0();
                return;
            case R.id.iv_next /* 2131296722 */:
                y0();
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c("ControlBar", "ControlBar", "ControlBar");
                    return;
                }
                return;
            case R.id.iv_play /* 2131296725 */:
                z0();
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c("ControlBar", "ControlBar", "ControlBar");
                    return;
                }
                return;
            case R.id.iv_playlist /* 2131296727 */:
                View H = H();
                FragmentActivity b2 = b();
                if (H != null && b2 != null) {
                    b0.a(b2).b(H);
                    return;
                }
                return;
            case R.id.iv_prev /* 2131296728 */:
                A0();
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c("ControlBar", "ControlBar", "ControlBar");
                    return;
                }
                return;
            case R.id.song_btn_gift /* 2131297126 */:
                b bVar2 = this.k0;
                if (bVar2 != null) {
                    bVar2.b(view);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCacheProgressChanged(d.e.b.f.b0.a aVar) {
        float f2 = ((float) aVar.f7824b) / ((float) aVar.f7823a);
        SeekBar seekBar = this.d0;
        seekBar.setSecondaryProgress((int) (seekBar.getMax() * f2));
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayError(d.e.b.f.b0.b bVar) {
        this.j0.setImageResource(R.drawable.player_start_selector);
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayProgressChanged(d.e.b.f.b0.e eVar) {
        if (!this.g0) {
            this.d0.setMax((int) eVar.f7828a);
            this.d0.setProgress((int) eVar.f7829b);
            this.f0.setText(r.a(eVar.f7828a / 1000));
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        int i2 = a.f8728a[fVar.f7831b.ordinal()];
        if (i2 == 1) {
            this.j0.setImageResource(R.drawable.player_pause_selector);
        } else if (i2 == 2 || i2 == 3 || i2 == 4) {
            this.j0.setImageResource(R.drawable.player_start_selector);
            this.d0.setProgress(e.x().k());
            SeekBar seekBar = this.d0;
            seekBar.setSecondaryProgress((int) (seekBar.getMax() * e.x().c()));
            this.d0.setMax(e.x().e());
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        this.e0.setText(com.duoduo.util.c.a("mm:ss", i2));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.g0 = true;
        this.h0 = seekBar.getProgress();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.g0 = false;
        int progress = seekBar.getProgress();
        if (e.x().q() || e.x().p() || e.x().b(progress)) {
            e.x().d(progress);
        } else {
            seekBar.setProgress(this.h0);
        }
    }

    public void a(b bVar) {
        this.k0 = bVar;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_song_control, viewGroup, false);
        d(inflate);
        return inflate;
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        u.super.a(view, bundle);
        x0();
        if (e.x().q()) {
            this.j0.setImageResource(R.drawable.player_pause_selector);
        } else {
            this.j0.setImageResource(R.drawable.player_start_selector);
        }
        this.d0.setMax(e.x().e());
        this.d0.setProgress(e.x().k());
        SeekBar seekBar = this.d0;
        seekBar.setSecondaryProgress((int) (seekBar.getMax() * e.x().c()));
    }
}
