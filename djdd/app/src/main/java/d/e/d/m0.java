package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.media.j;
import com.duoduo.ui.video.f;
import com.duoduo.util.b0;
import com.duoduo.util.g;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.l0;
import d.e.d.u0.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SongListFragment.java */
/* loaded from: classes.dex */
public class m0 extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String f1 = "SongListFragment";
    private static final String g1 = "SongBtnClick";
    protected l0 c1;
    protected int d1 = -1;
    protected TextView e1;

    /* compiled from: SongListFragment.java */
    /* loaded from: classes.dex */
    class b implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8957a;

        b(r rVar) {
            this.f8957a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            m0.this.a(this.f8957a);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListFragment.java */
    /* loaded from: classes.dex */
    public class c implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8959a;

        c(r rVar) {
            this.f8959a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o h2 = m0.this.h();
            r rVar = this.f8959a;
            d.e.d.u0.c.a(h2, rVar.f3687a, rVar.f3690d, "SongId", (f.o) null);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* compiled from: SongListFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8964a = new int[j.values().length];

        static {
            try {
                f8964a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8964a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        return M0();
    }

    protected com.duoduo.util.w0.f M0() {
        com.duoduo.data.model.q qVar = this.H0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Special || cVar == q.c.HomeChn) {
            return d.e.b.c.e(this.H0, 0);
        }
        if (cVar == q.c.Category) {
            return d.e.b.c.h(qVar, 0);
        }
        return null;
    }

    public void g0() {
        m0.super.g0();
        i.b.a.c.e().e(this);
        this.c1.f();
    }

    public void h0() {
        m0.super.h0();
        i.b.a.c.e().g(this);
    }

    protected void k(int i2) {
        for (Integer num : a(this.c1.b(), this.d1)) {
            a((ListView) this.S0, num.intValue());
        }
        for (Integer num2 : a(this.c1.b(), i2)) {
            a((ListView) this.S0, num2.intValue());
        }
        this.d1 = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        if (this.h0 && z) {
            this.c1.f();
            if (b0.a("Notify_" + hashCode(), Constants.mBusyControlThreshold).booleanValue()) {
                this.c1.d();
            }
        }
        super.m(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        r item = this.c1.getItem(((Integer) view.getTag(R.id.tag)).intValue());
        int id = view.getId();
        if (id != R.id.list_song_option) {
            if (id != R.id.list_song_user_name) {
                switch (id) {
                    case R.id.list_action_cailing /* 2131296818 */:
                        d.e.d.u0.c.a((Activity) b(), item, h());
                        o0.d("Cailing", "点击入口");
                        return;
                    case R.id.list_action_comment /* 2131296819 */:
                        d.e.d.u0.c.a(b(), this.H0.f3680d, item);
                        o0.d(g1, "SongDetail");
                        return;
                    default:
                        switch (id) {
                            case R.id.list_action_download /* 2131296821 */:
                                q.c cVar = this.H0.f3678b;
                                if (cVar == q.c.Category) {
                                    d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, this.H0.f3682f);
                                } else if (cVar == q.c.Search) {
                                    d.e.d.u0.c.a(b(), item, String.valueOf(q.c.Search), "" + this.H0.f3678b, "" + this.H0.f3679c);
                                } else {
                                    d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                                }
                                o0.d(g1, g.UMENGEVENT_DOWNLOAD);
                                return;
                            case R.id.list_action_favorite /* 2131296822 */:
                                d.e.b.g.q.k().a((Activity) b(), (q.g) new b(item));
                                return;
                            case R.id.list_action_gift /* 2131296823 */:
                                c(item);
                                o0.d(g1, "Gift");
                                return;
                            case R.id.list_action_ring /* 2131296824 */:
                                d.e.d.u0.c.b(b(), item);
                                o0.d(g1, "Ring");
                                return;
                            case R.id.list_action_share /* 2131296825 */:
                                q.c cVar2 = this.H0.f3678b;
                                if (cVar2 == q.c.Category) {
                                    FragmentActivity b2 = b();
                                    d.e.d.u0.c.a((Activity) b2, item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, this.H0.f3682f);
                                } else if (cVar2 == q.c.Search) {
                                    FragmentActivity b3 = b();
                                    d.e.d.u0.c.a((Activity) b3, item, String.valueOf(q.c.Search), "" + this.H0.f3678b, "" + this.H0.f3679c);
                                } else {
                                    FragmentActivity b4 = b();
                                    d.e.d.u0.c.a((Activity) b4, item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                                }
                                o0.d(g1, "Share");
                                return;
                            case R.id.list_action_user /* 2131296826 */:
                                if (d.e.b.g.q.k().a(item.f3690d)) {
                                    d(item);
                                    o0.d(g1, "UserDetail");
                                    return;
                                }
                                b(item);
                                view.setBackgroundColor(16777215);
                                ((TextView) view).setText(item.f3691e);
                                o0.d(g1, "Follow");
                                return;
                            case R.id.list_action_user_icon /* 2131296827 */:
                                break;
                            default:
                                return;
                        }
                }
            }
            d(item);
            o0.d(g1, "UserDetailIcon");
        } else if (view.getTag(R.id.tag) != null) {
            view.showContextMenu();
        }
    }

    @i.b.a.j(sticky = true, threadMode = i.b.a.o.MAIN)
    public void onEventCopyUsb(d.e.b.f.e eVar) {
        if (eVar != null) {
            this.w0.setVisibility(8);
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCopyUsbProgress(d.e.b.f.f fVar) {
        if (fVar != null) {
            TextView textView = this.e1;
            textView.setText("正在拷贝,进度" + fVar.f7851a + "%,速度" + fVar.f7852b + "KB/S");
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventFeedAdLoaded(d.e.b.f.a aVar) {
        if (aVar.f7815a == 0) {
            this.c1.h();
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = e.f8964a[fVar.f7831b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            com.duoduo.util.v0.a.c(f1, "Play Event: PLAYING");
            k(com.duoduo.media.e.x().l());
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == h.UserLogin && this.i0) {
            if (xVar.f7871b == 1 && d.e.b.g.q.k().i()) {
                this.c1.e();
            } else if (xVar.f7871b == 2) {
                this.c1.h();
            }
        }
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item;
        if (i2 >= 0 && i2 < this.c1.getCount() && (item = this.c1.getItem(i2)) != null && item.D != 2) {
            q.c cVar = this.H0.f3678b;
            if (cVar == q.c.Category) {
                d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.g(), this.c1.c(i2), String.valueOf(this.H0.f3678b), this.H0.f3682f);
            } else if (cVar == q.c.Search) {
                d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.g(), this.c1.c(i2), String.valueOf(q.c.Search), String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
            } else {
                d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.g(), this.c1.c(i2), String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
            }
            this.c1.d();
            if (d.e.b.g.f.b().a("UGC", "ClickToDetail", 0) == 1) {
                d.e.d.u0.c.a(b(), this.H0.f3680d, item);
            }
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_song_list;
    }

    /* compiled from: SongListFragment.java */
    /* loaded from: classes.dex */
    class a implements l0.l {
        a() {
        }

        @Override // d.e.d.l0.l
        public void a() {
            ((m) m0.this).w0.setVisibility(0);
            ((m) m0.this).w0.setBackgroundColor(m0.this.x().getColor(R.color.copy_usb_progress_bg_color));
        }

        @Override // d.e.d.l0.l
        public void a(r rVar) {
            if (((m) m0.this).H0.f3678b == q.c.Category) {
                d.e.d.u0.c.a(m0.this.b(), rVar, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) m0.this).H0.f3678b, ((m) m0.this).H0.f3682f);
            } else if (((m) m0.this).H0.f3678b == q.c.Search) {
                d.e.d.u0.c.a(m0.this.b(), rVar, String.valueOf(q.c.Search), "" + ((m) m0.this).H0.f3678b, "" + ((m) m0.this).H0.f3679c);
            } else {
                d.e.d.u0.c.a(m0.this.b(), rVar, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) m0.this).H0.f3678b, "" + ((m) m0.this).H0.f3679c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(f1, "onLoadFinished, from " + i2);
        this.Z0.setRefreshing(false);
        d(jSONObject);
        if (!m.b(jSONObject)) {
            List<r> b2 = r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.c1.c(b2);
                this.d1 = com.duoduo.media.e.x().l();
                com.duoduo.util.v0.a.a(f1, "onRefreshFinished, from " + i2);
                return;
            }
            J0();
        }
    }

    public final void c(Bundle bundle) {
        m0.super.c(bundle);
        this.H0 = (com.duoduo.data.model.q) g().getSerializable("request");
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null && qVar.f3679c == q.c.ULatest) {
            this.Y0 = true;
        }
        this.c1 = new l0(b());
        this.c1.a(this);
        this.c1.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.e1 = (TextView) view.findViewById(R.id.loading_content);
        this.S0.setOnItemClickListener(this);
        L0().setAdapter((ListAdapter) this.c1);
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public com.duoduo.util.w0.f j(int i2) {
        com.duoduo.data.model.q qVar = this.H0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Special || cVar == q.c.HomeChn) {
            return d.e.b.c.e(this.H0, i2);
        }
        if (cVar == q.c.Category) {
            return d.e.b.c.h(qVar, i2);
        }
        return null;
    }

    public static m0 a(com.duoduo.data.model.q qVar) {
        m0 m0Var = new m0();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        m0Var.m(bundle);
        return m0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListFragment.java */
    /* loaded from: classes.dex */
    public class d implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8961a;

        /* compiled from: SongListFragment.java */
        /* loaded from: classes.dex */
        class a implements c.n0 {
            a() {
            }

            @Override // d.e.d.u0.c.n0
            public void a() {
            }

            @Override // d.e.d.u0.c.n0
            public void onSuccess() {
            }
        }

        d(r rVar) {
            this.f8961a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            v vVar = new v();
            r rVar = this.f8961a;
            vVar.f3717a = rVar.f3690d;
            vVar.f3720d = rVar.f3691e;
            vVar.f3723g = rVar.f3692f;
            d.e.d.u0.c.a(vVar, false, (View) null, (c.n0) new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application, com.duoduo.dj.App] */
    public void d(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optInt("RetCode") >= 400) {
            n0.c(App.d().getString(R.string.unknown_err) + jSONObject.toString());
        }
    }

    private static void a(ListView listView, int i2) {
        int headerViewsCount = listView.getHeaderViewsCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition() - headerViewsCount;
        int lastVisiblePosition = (listView.getLastVisiblePosition() - headerViewsCount) + 1;
        if (i2 >= firstVisiblePosition && i2 <= lastVisiblePosition) {
            try {
                View childAt = listView.getChildAt(i2 - firstVisiblePosition);
                if (childAt != null) {
                    listView.getAdapter().getView(i2 + headerViewsCount, childAt, listView);
                }
            } catch (Exception unused) {
                com.duoduo.util.v0.a.c(f1, "更新进度失败");
            }
        }
    }

    private void d(r rVar) {
        if (rVar != null && rVar.f3690d != 0) {
            v vVar = new v();
            vVar.f3717a = rVar.f3690d;
            vVar.f3720d = rVar.f3691e;
            o.b(b(), vVar);
        }
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> b2 = r.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.c1.a(b2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + b2.size());
        }
    }

    private void b(r rVar) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new d(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(r rVar) {
        d.e.d.e1.a aVar = new d.e.d.e1.a();
        Bundle bundle = new Bundle();
        bundle.putSerializable("Song", rVar);
        bundle.putSerializable("RequestItem", this.H0);
        aVar.m(bundle);
        aVar.a(h(), "addSongMenu");
    }

    private void c(r rVar) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new c(rVar));
    }

    private List<Integer> a(List<r> list, int i2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (list.get(i3).f3687a == i2) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
        }
        return arrayList;
    }
}
