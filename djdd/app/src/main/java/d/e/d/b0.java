package d.e.d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.b0.f;
import i.b.a.o;
import java.util.List;

/* compiled from: PlaylistWnd.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class b0 extends com.duoduo.ui.widgets.a implements AdapterView.OnItemClickListener {
    private static final String r = "PlayingWnd";
    private static final int s = 3;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8270k = false;
    private ListView l;
    private w m;
    private TextView n;
    private Button o;
    private boolean p;
    private FragmentActivity q;

    /* compiled from: PlaylistWnd.java */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            b0.this.e();
        }
    }

    /* compiled from: PlaylistWnd.java */
    /* loaded from: classes.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlaylistWnd.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b0.this.dismiss();
        }
    }

    /* compiled from: PlaylistWnd.java */
    /* loaded from: classes.dex */
    class d extends c.d {
        d() {
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            int f2 = com.duoduo.media.e.x().f();
            if (f2 >= 3) {
                f2 -= 3;
            }
            b0.this.l.setSelection(f2);
        }
    }

    /* compiled from: PlaylistWnd.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8275a = new int[j.values().length];

        static {
            try {
                f8275a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8275a[j.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8275a[j.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8275a[j.PREPARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8275a[j.SEEKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8275a[j.BUFFERING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8275a[j.COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private b0(FragmentActivity fragmentActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_playlist, (ViewGroup) null), -1, -1);
        this.q = fragmentActivity;
        this.m = new w(this.q);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new a());
        setTouchInterceptor(new b());
        c(getContentView());
    }

    private void c(View view) {
        a(view);
        this.l = (ListView) view.findViewById(R.id.lv_playlist);
        this.l.setAdapter((ListAdapter) this.m);
        this.l.setOnItemClickListener(this);
        this.n = (TextView) view.findViewById(R.id.player_play_mode);
        this.o = (Button) view.findViewById(R.id.player_play_close);
        this.o.setOnClickListener(new c());
    }

    private void d() {
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.p) {
            i.b.a.c.e().g(this);
            this.p = false;
        }
        this.f8270k = false;
    }

    private void f() {
        c();
        List<r> i2 = com.duoduo.media.e.x().i();
        if (i2 != null) {
            this.m.c(i2);
            int f2 = com.duoduo.media.e.x().f();
            if (f2 >= 3) {
                f2 -= 3;
            }
            this.l.setSelection(f2);
        }
        this.f8270k = true;
        if (!this.p) {
            i.b.a.c.e().e(this);
            this.p = true;
        }
    }

    private void g() {
        int h2 = com.duoduo.media.e.x().h();
        if (h2 == e.d.Queue.ordinal()) {
            this.n.setText(R.string.ui_order);
        } else if (h2 == e.d.Single.ordinal()) {
            this.n.setText(R.string.ui_single);
        } else if (h2 == e.d.Random.ordinal()) {
            this.n.setText(R.string.ui_random);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        if (this.f8270k) {
            switch (e.f8275a[fVar.f7831b.ordinal()]) {
                case 1:
                    com.duoduo.util.v0.a.c(r, "Play Event: PLAYING");
                    com.duoduo.util.v0.a.a(r, "停止刷新");
                    this.m.d();
                    d.e.a.a.c.b().a(new d());
                    return;
                case 2:
                    com.duoduo.util.v0.a.c(r, "Play Event: STOPPED");
                    return;
                case 3:
                    com.duoduo.util.v0.a.c(r, "Play Event: PAUSED");
                    return;
                case 4:
                    d();
                    com.duoduo.util.v0.a.c(r, "Play Event: PREPARING");
                    return;
                case 5:
                    com.duoduo.util.v0.a.c(r, "Play Event: SEEKING");
                    break;
                case 6:
                    break;
                case 7:
                    com.duoduo.util.v0.a.c(r, "Play Event: COMPLETED");
                    return;
                default:
                    return;
            }
            com.duoduo.util.v0.a.c(r, "Play Event: BUFFERING");
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (this.m.getItem(i2) != null) {
            d.e.d.u0.c.a((Activity) this.q, "Playing", this.m.b(), i2, "Playing", "Playing", "Playing");
            this.m.d();
        }
    }

    public static b0 a(FragmentActivity fragmentActivity) {
        return new b0(fragmentActivity);
    }

    public void b(View view) {
        showAtLocation(view, 81, 0, 0);
        d();
        f();
    }
}
