package d.e.d.x0;

import android.media.MediaPlayer;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.data.model.l;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.d.o;
import java.io.IOException;
import java.util.List;

/* compiled from: BeatRhythmFragment.java */
/* loaded from: classes.dex */
public class a extends d.e.d.h1.e implements View.OnClickListener, AdapterView.OnItemClickListener {
    private static final String N0 = "BeatRhythmFragment";
    private static final String O0 = "[00:13.998]纯电音，敬请欣赏";
    private ListView B0;
    private e C0;
    private int D0;
    private String E0;
    private MediaPlayer F0;
    private TextView G0;
    private TextView H0;
    private TextView I0;
    private ImageView J0;
    private ImageView K0;
    private ProgressBar L0;
    private View.OnClickListener M0 = new View$OnClickListenerC0264a();

    /* compiled from: BeatRhythmFragment.java */
    /* renamed from: d.e.d.x0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0264a implements View.OnClickListener {
        View$OnClickListenerC0264a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i2;
            int id = view.getId();
            switch (id) {
                case R.id.btn_ff_1 /* 2131296417 */:
                    i2 = 10;
                    break;
                case R.id.btn_ff_2 /* 2131296418 */:
                    i2 = 30;
                    break;
                case R.id.btn_ff_3 /* 2131296419 */:
                    i2 = 60;
                    break;
                default:
                    switch (id) {
                        case R.id.btn_rw_1 /* 2131296442 */:
                            i2 = -10;
                            break;
                        case R.id.btn_rw_2 /* 2131296443 */:
                            i2 = -30;
                            break;
                        case R.id.btn_rw_3 /* 2131296444 */:
                            i2 = -60;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
            }
            if (i2 != 0) {
                a.this.F0.seekTo(a.this.F0.getCurrentPosition() + (i2 * 1000));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BeatRhythmFragment.java */
    /* loaded from: classes.dex */
    public class b implements MediaPlayer.OnPreparedListener {
        b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            a.this.L0.setMax(mediaPlayer.getDuration());
            a.this.I0.setText(r.a(mediaPlayer.getDuration() / 1000));
            if (d.e.b.a.Project.f9234g > 0 && a.this.F0 != null) {
                int i2 = d.e.b.a.Project.f9234g;
                if (i2 > 5) {
                    i2 -= 5;
                }
                a.this.F0.seekTo(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BeatRhythmFragment.java */
    /* loaded from: classes.dex */
    public class c implements MediaPlayer.OnSeekCompleteListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            int h2 = a.this.h(mediaPlayer.getCurrentPosition());
            if (d.e.b.a.Project.f9232e.size() > h2 && h2 > 0) {
                a.this.a(h2, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BeatRhythmFragment.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* compiled from: BeatRhythmFragment.java */
        /* renamed from: d.e.d.x0.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0265a extends c.d {
            C0265a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                if (a.this.F0 != null) {
                    int currentPosition = a.this.F0.getCurrentPosition();
                    a.this.L0.setProgress(currentPosition);
                    a.this.H0.setText(r.a(currentPosition / 1000));
                    a.this.F0();
                }
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (a.this.F0 != null) {
                d.e.a.a.c.b().a(new C0265a());
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BeatRhythmFragment.java */
    /* loaded from: classes.dex */
    public class e extends d.e.d.h1.b<l> {

        /* renamed from: e  reason: collision with root package name */
        private int f9221e = -16711936;

        /* renamed from: f  reason: collision with root package name */
        private int f9222f = j.a.e.a.d.e().a(R.color.mine_list_item_title_playing);

        /* renamed from: g  reason: collision with root package name */
        private int f9223g = j.a.e.a.d.e().a(R.color.mine_list_item_title);

        /* compiled from: BeatRhythmFragment.java */
        /* renamed from: d.e.d.x0.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private class C0266a {

            /* renamed from: a  reason: collision with root package name */
            TextView f9225a;

            private C0266a() {
            }

            /* synthetic */ C0266a(e eVar, View$OnClickListenerC0264a aVar) {
                this();
            }
        }

        e(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            C0266a aVar;
            l item = getItem(i2);
            if (view == null) {
                view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_lyric_sentence, viewGroup, false);
                aVar = new C0266a(this, null);
                aVar.f9225a = (TextView) view.findViewById(R.id.list_lyric_sentence);
                view.setTag(aVar);
            } else {
                aVar = (C0266a) view.getTag();
            }
            if (item.f3655c) {
                aVar.f9225a.setTextColor(this.f9222f);
            } else if (item.f3654b > 0) {
                aVar.f9225a.setTextColor(this.f9221e);
            } else {
                aVar.f9225a.setTextColor(this.f9223g);
            }
            if (item.f3655c) {
                aVar.f9225a.setBackgroundColor(j.a.e.a.d.e().a(R.color.lrc_make_cur_bg_color));
            } else {
                aVar.f9225a.setBackgroundColor(0);
            }
            aVar.f9225a.setText(item.f3653a);
            return view;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public a() {
        this.f0 = App.d().getString(R.string.lyric_beat_rhythm);
        int i2 = d.e.b.a.Project.f9233f;
        if (i2 == -1) {
            this.D0 = 3;
        } else {
            this.D0 = i2;
        }
    }

    private void E0() {
        try {
            if (com.duoduo.media.e.x().q()) {
                com.duoduo.media.e.x().v();
            }
            this.F0.setDataSource(this.E0);
            this.F0.prepare();
            this.F0.setOnPreparedListener(new b());
            int i2 = d.e.b.a.Project.f9233f;
            this.F0.setOnSeekCompleteListener(new c());
            w.a(w.b.NORMAL, new d());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        MediaPlayer mediaPlayer = this.F0;
        if (mediaPlayer == null || this.K0 == null || !mediaPlayer.isPlaying()) {
            this.K0.setImageResource(R.drawable.player_start_selector);
        } else {
            this.K0.setImageResource(R.drawable.player_pause_selector);
        }
    }

    private void G0() {
        d.e.d.x0.c cVar = d.e.b.a.Project;
        if (cVar.f9230c == 0) {
            cVar.f9230c = this.F0.getDuration() / 1000;
        }
        d.e.b.a.Project.l();
        d.e.b.a.Project.k();
        n0.a(k0.b((int) R.string.lyric_save_suc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h(int i2) {
        List<l> list = d.e.b.a.Project.f9232e;
        if (list == null || list.size() == 0) {
            return 0;
        }
        int i3 = -1;
        for (int i4 = 0; i4 < d.e.b.a.Project.f9232e.size(); i4++) {
            if (d.e.b.a.Project.f9232e.get(i4).f3654b > 0 && d.e.b.a.Project.f9232e.get(i4).f3654b < i2) {
                i3 = i4;
            }
        }
        return i3;
    }

    public void a0() {
        a.super.a0();
        MediaPlayer mediaPlayer = this.F0;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            this.F0 = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_back_to_edit /* 2131296407 */:
                G0();
                o.b(b());
                return;
            case R.id.btn_finish_upload /* 2131296420 */:
                G0();
                if (d.e.b.a.Project.g()) {
                    this.F0.pause();
                    o.x(b());
                    return;
                }
                n0.a(k0.b((int) R.string.lyric_timer_shaft));
                return;
            case R.id.btn_start /* 2131296448 */:
                if (this.F0.isPlaying()) {
                    d.e.b.a.Project.f9237j = true;
                    a(this.D0 + 1, true);
                    return;
                }
                this.F0.start();
                return;
            case R.id.lyric_play_pause /* 2131296919 */:
                if (this.F0.isPlaying()) {
                    this.F0.pause();
                } else {
                    this.F0.start();
                }
                F0();
                return;
            default:
                return;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (d.e.b.a.Project.f9232e.size() > this.D0 && d.e.b.a.Project.f9232e.size() > i2) {
            d.e.b.a.Project.f9232e.get(this.D0).f3655c = false;
            this.D0 = i2;
            d.e.b.a.Project.f9232e.get(this.D0).f3655c = true;
            d.e.b.a.Project.f9233f = i2;
            this.C0.d();
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_lyric_beat_rhythm;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.F0 = new MediaPlayer();
        this.E0 = d.e.b.a.Project.d();
        this.C0 = new e(b());
        this.C0.c(d.e.b.a.Project.f9232e);
        this.B0 = (ListView) view.findViewById(R.id.lyric_show);
        this.B0.setAdapter((ListAdapter) this.C0);
        this.B0.setOnItemClickListener(this);
        this.G0 = (TextView) view.findViewById(R.id.lyric_song_name);
        this.H0 = (TextView) view.findViewById(R.id.lyric_tv_start_time);
        this.I0 = (TextView) view.findViewById(R.id.lyric_tv_end_time);
        this.J0 = (ImageView) view.findViewById(R.id.lyric_song_cover);
        this.K0 = (ImageView) view.findViewById(R.id.lyric_play_pause);
        this.G0.setText(d.e.b.a.Project.f9229b);
        this.L0 = (ProgressBar) view.findViewById(R.id.lyric_play_progress);
        view.findViewById(R.id.btn_back_to_edit).setOnClickListener(this);
        view.findViewById(R.id.btn_start).setOnClickListener(this);
        view.findViewById(R.id.btn_finish_upload).setOnClickListener(this);
        view.findViewById(R.id.lyric_play_pause).setOnClickListener(this);
        view.findViewById(R.id.btn_rw_1).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_rw_2).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_rw_3).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_ff_1).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_ff_2).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_ff_3).setOnClickListener(this.M0);
        E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, boolean z) {
        if (z && i2 >= 0 && i2 < d.e.b.a.Project.f9232e.size()) {
            int currentPosition = this.F0.getCurrentPosition() - 300;
            d.e.b.a.Project.f9232e.get(i2).f3654b = currentPosition;
            d.e.d.x0.c cVar = d.e.b.a.Project;
            cVar.f9234g = currentPosition;
            cVar.f9233f = i2;
        }
        int i3 = this.D0;
        if (i3 >= 0 && i3 < d.e.b.a.Project.f9232e.size() && i2 >= 0 && i2 < d.e.b.a.Project.f9232e.size()) {
            d.e.b.a.Project.f9232e.get(this.D0).f3655c = false;
            this.D0 = i2;
            d.e.b.a.Project.f9232e.get(this.D0).f3655c = true;
            this.C0.d();
            this.B0.setSelection(this.D0 - 4);
        }
    }
}
