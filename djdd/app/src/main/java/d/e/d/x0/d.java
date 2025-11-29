package d.e.d.x0;

import android.media.MediaPlayer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.lrcview.LrcView;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.p;
import com.duoduo.util.q;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.a.a.c;
import d.e.b.g.f;
import d.e.d.o;
import g.s;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* compiled from: PreviewSubmitFragment.java */
/* loaded from: classes.dex */
public class d extends d.e.d.h1.e implements View.OnClickListener {
    private static final String N0 = "PreviewSubmitFragment";
    private EditText B0;
    private LrcView C0;
    private View D0;
    private TextView E0;
    private TextView F0;
    private ProgressBar G0;
    private int I0;
    private MediaPlayer K0;
    private Timer L0;
    private TimerTask M0;
    private boolean H0 = false;
    private String J0 = d.e.b.a.Project.d();

    /* compiled from: PreviewSubmitFragment.java */
    /* loaded from: classes.dex */
    class a implements MediaPlayer.OnPreparedListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            d.this.K0.start();
        }
    }

    /* compiled from: PreviewSubmitFragment.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.K0.isPlaying()) {
                d dVar = d.this;
                dVar.I0 = dVar.K0.getCurrentPosition();
                d.this.K0.pause();
                d.this.E0.setBackgroundResource(R.drawable.player_start_selector);
                return;
            }
            d.this.K0.seekTo(d.this.I0);
            d.this.K0.start();
            d.this.E0.setBackgroundResource(R.drawable.player_pause_selector);
        }
    }

    /* compiled from: PreviewSubmitFragment.java */
    /* loaded from: classes.dex */
    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            d.e.b.a.Project.f9236i = d.this.B0.getText().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewSubmitFragment.java */
    /* renamed from: d.e.d.x0.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0267d extends TimerTask {

        /* compiled from: PreviewSubmitFragment.java */
        /* renamed from: d.e.d.x0.d$d$a */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                if (d.this.C0 != null && d.this.C0.a() && d.this.K0 != null) {
                    d.this.C0.b(d.this.K0.getCurrentPosition());
                }
            }
        }

        C0267d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public d() {
        this.f0 = App.d().getString(R.string.lyric_preview_post);
    }

    private void E0() {
        String a2 = d.e.d.x0.c.a(d.e.b.a.Project.f9228a);
        if (p.p(a2)) {
            c(a2);
        }
        this.L0 = new Timer();
        this.M0 = new C0267d();
        this.L0.schedule(this.M0, 1000L, 400L);
    }

    public void a0() {
        d.super.a0();
        if (this.K0 != null) {
            this.L0.cancel();
            this.K0.pause();
            this.K0 = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_back_to_edit) {
            o.b(b());
        } else if (id == R.id.btn_submit_lyric) {
            a((SHARE_MEDIA) null);
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_lyric_preview_submit;
    }

    private void c(String str) {
        this.C0.a(new File(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.K0 = new MediaPlayer();
        try {
            this.K0.setDataSource(this.J0);
            this.K0.prepare();
            this.K0.setOnPreparedListener(new a());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.D0 = view.findViewById(R.id.state_loading);
        this.F0 = (TextView) view.findViewById(R.id.tv_progress);
        this.G0 = (ProgressBar) view.findViewById(R.id.pb_progress);
        this.C0 = (LrcView) view.findViewById(R.id.lrc_view_full);
        this.E0 = (TextView) view.findViewById(R.id.tv_btn_play_pause);
        this.E0.setOnClickListener(new b());
        this.B0 = (EditText) view.findViewById(R.id.et_upload_info);
        String b2 = f.b().b("Lyric", "UploadClaimInfo", k0.b((int) R.string.lyric_edit_lyr_mes));
        if (b2 != null) {
            this.B0.setHint(b2);
        }
        if (!k0.e(d.e.b.a.Project.f9236i)) {
            this.B0.setText(d.e.b.a.Project.f9236i);
        }
        this.B0.addTextChangedListener(new c());
        view.findViewById(R.id.btn_back_to_edit).setOnClickListener(this);
        view.findViewById(R.id.btn_submit_lyric).setOnClickListener(this);
        E0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewSubmitFragment.java */
    /* loaded from: classes.dex */
    public class e implements com.duoduo.util.w0.o {
        e() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(d.N0, iOException.getMessage());
            d.this.D0.setVisibility(8);
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.lyric_post_fail_tips), iOException.getMessage()));
            d.this.H0 = false;
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            com.duoduo.util.v0.a.a(d.N0, str);
            String e2 = com.duoduo.util.s0.c.e(str);
            d.this.H0 = false;
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.b(n0.e.Success, k0.b((int) R.string.lyric_post_suc));
                    System.out.println(e2);
                    d.e.b.a.Project.h();
                    o.a(d.this.b(), d.e.b.a.CurTabIdx, 3);
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.lyric_post_fail) + e2);
                } else {
                    q.a(a2.f5080b, (int) R.string.lyric_post_fail);
                }
            } else {
                n0.e eVar = n0.e.Error;
                n0.b(eVar, k0.b((int) R.string.unknown_err) + str);
            }
            d.this.D0.setVisibility(8);
        }
    }

    private void a(SHARE_MEDIA share_media) {
        if (d.e.b.g.q.k().f8059c.f3725i < 5) {
            n0.a(n0.e.Warning, g.TIP_NO_UPLOAD_ACCESS);
        } else if (d.e.b.g.q.k().f8059c.f3727k < 1) {
            n0.a(g.TIP_HAS_NO_UPLOAD_LEFT);
        } else if (!d.e.b.a.Project.f9235h) {
            n0.a(g.TIP_LYRIC_NOT_FINISHED);
        } else {
            String obj = this.B0.getText().toString();
            s.a aVar = new s.a();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("SongId", d.e.b.a.Project.f9228a);
                jSONObject.put(d.e.b.e.c.NAME, d.e.b.a.Project.f9229b);
                jSONObject.put("Duration", d.e.b.a.Project.f9230c);
                jSONObject.put("Desc", obj);
                jSONObject.put("UserId", d.e.b.g.q.k().f8059c.f3717a);
                jSONObject.put("User", d.e.b.g.q.k().f8059c.f3720d);
                jSONObject.put("UserIcon", d.e.b.g.q.k().f8059c.f3723g);
                jSONObject.put("Lyric", d.e.b.a.Project.b());
            } catch (Exception unused) {
            }
            aVar.a("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
            aVar.a("act", "submit_lyric");
            this.H0 = true;
            q.a(d.e.b.c.o(), aVar, new e());
            this.D0.setVisibility(0);
        }
    }
}
