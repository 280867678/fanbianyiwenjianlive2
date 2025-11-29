package d.e.d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.support.v4.app.FragmentActivity;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.a0;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.g.p;
import d.e.b.g.q;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SongListAdapter.java */
/* loaded from: classes.dex */
public class l0 extends d.e.d.h1.b<r> implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    private final int f8891e = 0;

    /* renamed from: f  reason: collision with root package name */
    private final int f8892f = 1;

    /* renamed from: g  reason: collision with root package name */
    private final int f8893g = 2;

    /* renamed from: h  reason: collision with root package name */
    private final int f8894h = 3;

    /* renamed from: i  reason: collision with root package name */
    private final int f8895i = 4;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8896j = true;

    /* renamed from: k  reason: collision with root package name */
    private int f8897k = -1;
    private String l;
    private l m;
    private int n;
    private int o;
    private boolean p;

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.y.f f8898a;

        a(com.duoduo.data.model.y.f fVar) {
            this.f8898a = fVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f8898a.c(view);
            o0.d(l0.this.l, "AdClick");
            o0.d(d.e.b.g.a.FEED_AD_EVENT, "Click_" + this.f8898a.g());
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.y.f f8900a;

        b(com.duoduo.data.model.y.f fVar) {
            this.f8900a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.d(l0.this.l, "AdClick");
            o0.d(d.e.b.g.a.FEED_AD_EVENT, "Click_" + this.f8900a.g());
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.y.f f8902a;

        c(com.duoduo.data.model.y.f fVar) {
            this.f8902a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.d(l0.this.l, "AdClick");
            o0.d(d.e.b.g.a.FEED_AD_EVENT, "Click_" + this.f8902a.g());
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8904a;

        d(r rVar) {
            this.f8904a = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            l0Var.b(((d.e.d.h1.b) l0Var).f8639c, this.f8904a.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public class e implements d.e {

        /* compiled from: SongListAdapter.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.b(d.e.b.g.a.KEY_NO_AD_TIMESTAMP, System.currentTimeMillis());
                o0.d("CloseAd", "WatchRewardAd");
            }
        }

        e() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.c(((d.e.d.h1.b) l0.this).f8639c, d.e.b.g.a.FEED_AD_EVENT);
            o0.d("CloseAd", "ToBuyVip");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
            d.e.b.g.a.L().a((Activity) ((d.e.d.h1.b) l0.this).f8639c, "RemoveAd", (Runnable) new a());
            o0.a("2", "RemoveAd", "Open");
            o0.b("2", "RemoveAd", "WatchAd");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public class f implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f8908a;

        f(File file) {
            this.f8908a = file;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            l0.this.a(this.f8908a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public class g implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8910a;

        g(r rVar) {
            this.f8910a = rVar;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            if (l0.this.m != null) {
                l0.this.m.a(this.f8910a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f8912a;

        /* compiled from: SongListAdapter.java */
        /* loaded from: classes.dex */
        class a implements p.b {
            a() {
            }

            @Override // d.e.b.g.p.b
            public void a() {
                if (l0.this.m != null) {
                    l0.this.m.a();
                }
            }
        }

        h(File file) {
            this.f8912a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.d().a(false, this.f8912a, new a());
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    private static class i {

        /* renamed from: a  reason: collision with root package name */
        TextView f8915a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8916b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8917c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8918d;

        /* renamed from: e  reason: collision with root package name */
        View f8919e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f8920f;

        /* renamed from: g  reason: collision with root package name */
        View f8921g;

        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    private static class j {

        /* renamed from: a  reason: collision with root package name */
        TextView f8922a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8923b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8924c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8925d;

        /* renamed from: e  reason: collision with root package name */
        View f8926e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f8927f;

        /* renamed from: g  reason: collision with root package name */
        View f8928g;

        private j() {
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    private static class k {

        /* renamed from: a  reason: collision with root package name */
        TextView f8929a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8930b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8931c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8932d;

        /* renamed from: e  reason: collision with root package name */
        View f8933e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f8934f;

        /* renamed from: g  reason: collision with root package name */
        View f8935g;

        private k() {
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public interface l {
        void a();

        void a(r rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    public static class m {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8936a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8937b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8938c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8939d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8940e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8941f;

        /* renamed from: g  reason: collision with root package name */
        TextView f8942g;

        /* renamed from: h  reason: collision with root package name */
        TextView f8943h;

        /* renamed from: i  reason: collision with root package name */
        TextView f8944i;

        /* renamed from: j  reason: collision with root package name */
        TextView f8945j;

        /* renamed from: k  reason: collision with root package name */
        TextView f8946k;
        TextView l;
        TextView m;
        TextView n;
        TextView o;
        ImageView p;
        ImageView q;
        ImageView r;
        ImageView s;
        View t;
        View u;
        ViewStub v;

        protected m() {
        }
    }

    /* compiled from: SongListAdapter.java */
    /* loaded from: classes.dex */
    private static class n {

        /* renamed from: a  reason: collision with root package name */
        TextView f8947a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8948b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8949c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8950d;

        /* renamed from: e  reason: collision with root package name */
        View f8951e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f8952f;

        /* renamed from: g  reason: collision with root package name */
        View f8953g;

        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    public l0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private int i() {
        List<T> list;
        if (!d.e.b.g.a.L().q() || (list = this.f8638b) == 0 || list.size() <= 0) {
            return 0;
        }
        this.o = 0;
        int size = this.f8638b.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == d.e.b.g.a.L().V || (i3 - d.e.b.g.a.L().V) % (d.e.b.g.a.L().W - 1) == 0) {
                int i4 = i3 + i2;
                if (i4 >= this.f8638b.size()) {
                    break;
                }
                this.o++;
                r item = getItem(i4);
                if (item != null) {
                    if (item.D != 2) {
                        r rVar = new r();
                        rVar.D = 2;
                        com.duoduo.data.model.y.f e2 = d.e.b.g.a.L().e();
                        rVar.B = e2;
                        if (e2 != null) {
                            this.f8638b.add(i4, rVar);
                        }
                    }
                    i2++;
                }
            }
        }
        return i2;
    }

    private int j() {
        List<T> list;
        if (!d.e.b.g.a.L().q() || (list = this.f8638b) == 0 || list.size() <= 0) {
            return 0;
        }
        int size = this.f8638b.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == d.e.b.g.a.L().V || (i3 - d.e.b.g.a.L().V) % (d.e.b.g.a.L().W - 1) == 0) {
                int i4 = i3 + i2;
                if (i4 >= this.f8638b.size()) {
                    break;
                }
                r item = getItem(i4);
                if (item != null) {
                    if (item.D != 2) {
                        r rVar = new r();
                        rVar.D = 2;
                        this.f8638b.add(i4, rVar);
                    }
                    i2++;
                }
            }
        }
        return i2;
    }

    private void k() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("关闭广告");
        dVar.d("需付费开通会员，或观看短视频广告体验" + d.e.b.g.a.L().h0 + "分钟");
        dVar.e("开通会员");
        dVar.c("观看广告");
        dVar.g(this.f8639c.getResources().getColor(R.color.comment_click_menu_title));
        dVar.p(true);
        dVar.a(new e());
        dVar.a(this.f8639c.getSupportFragmentManager(), "closeAd");
        o0.d("CloseAd", "ShowDialog");
    }

    public void f() {
        if (d.e.b.g.a.L().q()) {
            h();
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List<r> g() {
        ArrayList arrayList = new ArrayList();
        List<T> list = this.f8638b;
        if (list != 0) {
            for (T t : list) {
                if (t.D != 2) {
                    arrayList.add(t);
                }
            }
        }
        return arrayList;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i2) {
        com.duoduo.data.model.y.f e2;
        r item = getItem(i2);
        if (item == null || item.D != 2) {
            return 0;
        }
        com.duoduo.data.model.y.f fVar = (com.duoduo.data.model.y.f) item.B;
        if (fVar == null) {
            fVar = d.e.b.g.a.L().e();
            if (fVar == null) {
                return 4;
            }
            item.B = fVar;
        }
        this.p = true;
        if (fVar.k() && (e2 = d.e.b.g.a.L().e()) != null) {
            fVar.l();
            item.B = e2;
            fVar = e2;
        }
        if (fVar.g() == 1) {
            return 2;
        }
        return fVar.g() == 0 ? 1 : 3;
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        char c2;
        View view2;
        j jVar;
        String str;
        k kVar;
        n nVar;
        i iVar;
        m mVar;
        r item = getItem(i2);
        if (item == null) {
            return view;
        }
        if (item.D == 2) {
            com.duoduo.data.model.y.f fVar = (com.duoduo.data.model.y.f) item.B;
            if (fVar == null) {
                item.C = d(i2);
                c2 = 4;
            } else if (fVar.g() == 1) {
                c2 = 2;
            } else {
                c2 = fVar.g() == 0 ? (char) 1 : (char) 3;
            }
        } else {
            c2 = 0;
        }
        if (c2 == 0) {
            if (view == null || !(view.getTag() instanceof m)) {
                View inflate = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_song, viewGroup, false);
                m mVar2 = new m();
                mVar2.f8936a = (ImageView) inflate.findViewById(R.id.list_is_playing);
                mVar2.f8937b = (TextView) inflate.findViewById(R.id.list_song_index);
                mVar2.f8938c = (TextView) inflate.findViewById(R.id.list_song_name);
                mVar2.f8939d = (TextView) inflate.findViewById(R.id.list_song_user_name);
                mVar2.f8940e = (TextView) inflate.findViewById(R.id.list_song_hot);
                mVar2.f8941f = (TextView) inflate.findViewById(R.id.list_song_duration);
                mVar2.q = (ImageView) inflate.findViewById(R.id.list_song_crtype);
                mVar2.r = (ImageView) inflate.findViewById(R.id.list_song_quality);
                mVar2.s = (ImageView) inflate.findViewById(R.id.list_song_cailing);
                mVar2.v = (ViewStub) inflate.findViewById(R.id.view_stub);
                mVar2.f8936a.setOnClickListener(this);
                mVar2.u = inflate;
                inflate.setTag(mVar2);
                view2 = inflate;
                mVar = mVar2;
            } else {
                mVar = (m) view.getTag();
                view2 = view;
            }
            a(i2, mVar, item);
        } else if (c2 == 1) {
            if (view == null || !(view.getTag() instanceof i)) {
                View inflate2 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_baidu_feed_ad, viewGroup, false);
                i iVar2 = new i(null);
                iVar2.f8921g = inflate2;
                iVar2.f8915a = (TextView) inflate2.findViewById(R.id.list_ad_index);
                iVar2.f8916b = (TextView) inflate2.findViewById(R.id.native_title);
                iVar2.f8917c = (TextView) inflate2.findViewById(R.id.native_text);
                iVar2.f8919e = inflate2.findViewById(R.id.iv_ad_close);
                iVar2.f8920f = (ImageView) inflate2.findViewById(R.id.iv_ad_src);
                iVar2.f8918d = (ImageView) inflate2.findViewById(R.id.native_icon_image);
                iVar2.f8919e.setOnClickListener(this);
                inflate2.setTag(iVar2);
                view2 = inflate2;
                iVar = iVar2;
            } else {
                iVar = (i) view.getTag();
                view2 = view;
            }
            com.duoduo.data.model.y.f fVar2 = (com.duoduo.data.model.y.f) item.B;
            iVar.f8915a.setText(String.valueOf(i2 + 1));
            iVar.f8916b.setText(fVar2.h());
            iVar.f8917c.setText(fVar2.a());
            com.duoduo.util.u0.b.a(fVar2.b(), iVar.f8918d);
            this.l = d.e.b.g.a.BD_FEED_EVENT;
            fVar2.a(iVar.f8920f);
            iVar.f8921g.setOnClickListener(new a(fVar2));
            fVar2.d(iVar.f8921g);
        } else if (c2 == 3) {
            if (view == null || !(view.getTag() instanceof n)) {
                View inflate3 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_baidu_feed_ad, viewGroup, false);
                n nVar2 = new n(null);
                nVar2.f8953g = inflate3;
                nVar2.f8947a = (TextView) inflate3.findViewById(R.id.list_ad_index);
                nVar2.f8948b = (TextView) inflate3.findViewById(R.id.native_title);
                nVar2.f8949c = (TextView) inflate3.findViewById(R.id.native_text);
                nVar2.f8951e = inflate3.findViewById(R.id.iv_ad_close);
                nVar2.f8952f = (ImageView) inflate3.findViewById(R.id.iv_ad_src);
                nVar2.f8950d = (ImageView) inflate3.findViewById(R.id.native_icon_image);
                nVar2.f8951e.setOnClickListener(this);
                inflate3.setTag(nVar2);
                view2 = inflate3;
                nVar = nVar2;
            } else {
                nVar = (n) view.getTag();
                view2 = view;
            }
            com.duoduo.data.model.y.f fVar3 = (com.duoduo.data.model.y.f) item.B;
            nVar.f8947a.setText(String.valueOf(i2 + 1));
            nVar.f8948b.setText(fVar3.h());
            nVar.f8949c.setText(fVar3.a());
            com.duoduo.util.u0.b.a(fVar3.b(), nVar.f8950d);
            this.l = d.e.b.g.a.TT_FEED_EVENT;
            fVar3.a(nVar.f8952f);
            fVar3.a(new b(fVar3));
            fVar3.d(nVar.f8953g);
        } else if (c2 == 2) {
            if (view == null || !(view.getTag() instanceof k)) {
                View inflate4 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_gdt_feed_ad, viewGroup, false);
                k kVar2 = new k(null);
                kVar2.f8935g = inflate4;
                kVar2.f8929a = (TextView) inflate4.findViewById(R.id.list_ad_index);
                kVar2.f8930b = (TextView) inflate4.findViewById(R.id.native_title);
                kVar2.f8931c = (TextView) inflate4.findViewById(R.id.native_text);
                kVar2.f8933e = inflate4.findViewById(R.id.iv_ad_close);
                kVar2.f8934f = (ImageView) inflate4.findViewById(R.id.iv_ad_src);
                kVar2.f8932d = (ImageView) inflate4.findViewById(R.id.native_icon_image);
                kVar2.f8933e.setOnClickListener(this);
                inflate4.setTag(kVar2);
                view2 = inflate4;
                kVar = kVar2;
            } else {
                kVar = (k) view.getTag();
                view2 = view;
            }
            com.duoduo.data.model.y.f fVar4 = (com.duoduo.data.model.y.f) item.B;
            kVar.f8929a.setText(String.valueOf(i2 + 1));
            kVar.f8930b.setText(fVar4.h());
            kVar.f8931c.setText(fVar4.a());
            com.duoduo.util.u0.b.a(fVar4.b(), kVar.f8932d);
            this.l = d.e.b.g.a.GDT_FEED_EVENT;
            fVar4.a(kVar.f8934f);
            fVar4.a(new c(fVar4));
            fVar4.d(kVar.f8935g);
        } else {
            if (view == null || !(view.getTag() instanceof j)) {
                View inflate5 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_baidu_feed_ad, viewGroup, false);
                j jVar2 = new j(null);
                jVar2.f8928g = inflate5;
                jVar2.f8922a = (TextView) inflate5.findViewById(R.id.list_ad_index);
                jVar2.f8923b = (TextView) inflate5.findViewById(R.id.native_title);
                jVar2.f8924c = (TextView) inflate5.findViewById(R.id.native_text);
                jVar2.f8926e = inflate5.findViewById(R.id.iv_ad_close);
                jVar2.f8927f = (ImageView) inflate5.findViewById(R.id.iv_ad_src);
                jVar2.f8927f.setVisibility(8);
                jVar2.f8925d = (ImageView) inflate5.findViewById(R.id.native_icon_image);
                jVar2.f8926e.setOnClickListener(this);
                inflate5.setTag(jVar2);
                view2 = inflate5;
                jVar = jVar2;
            } else {
                jVar = (j) view.getTag();
                view2 = view;
            }
            jVar.f8928g.setOnClickListener(new d(item));
            if (item.C == 0) {
                jVar.f8925d.setImageResource(R.drawable.ic_djhihi_logo);
                str = "DJ嗨嗨";
            } else {
                jVar.f8925d.setImageResource(R.drawable.ic_djfast_logo);
                str = "DJ多多极速版";
            }
            jVar.f8922a.setText(String.valueOf(i2 + 1));
            jVar.f8923b.setText(str);
            jVar.f8924c.setText(str);
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        List<T> list;
        if (!this.p && (list = this.f8638b) != 0 && list.size() > 0) {
            d();
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        return i2 != this.f8897k && super.isEnabled(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_is_playing) {
            ImageView imageView = (ImageView) view;
            com.duoduo.media.e.x().v();
            if (com.duoduo.media.e.x().q()) {
                imageView.setImageResource(R.drawable.icon_song_list_play);
            } else {
                imageView.setImageResource(R.drawable.icon_song_list_stop);
            }
        } else if (view.getId() == R.id.list_action_copy) {
            a(view);
        } else if (view.getId() == R.id.iv_ad_close) {
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity, int i2) {
        String str = i2 == 1 ? "com.djduoduo.fast" : "com.shoujiduoduo.hihi";
        if (com.duoduo.util.f.g(str)) {
            a(activity, str);
            return;
        }
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)));
        } catch (Exception e2) {
            e2.printStackTrace();
            a(activity, i2);
        }
    }

    private int d(int i2) {
        return i2 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d.e.d.h1.b
    public void c(List<r> list) {
        this.f8638b = list;
        b(list.size());
        this.n = j();
        d();
    }

    public void e() {
        List<T> list;
        if (this.n != 0 && !d.e.b.g.a.L().q() && (list = this.f8638b) != 0 && list.size() > 0) {
            int i2 = 0;
            while (i2 < this.f8638b.size()) {
                r rVar = (r) this.f8638b.get(i2);
                if (rVar.D == 2) {
                    this.f8638b.remove(rVar);
                    i2--;
                }
                i2++;
            }
            this.p = false;
            this.n = 0;
            this.o = 0;
            d();
        }
    }

    public void a(l lVar) {
        this.m = lVar;
    }

    @Override // d.e.d.h1.b
    public void a(List<r> list) {
        if (list != null) {
            if (this.f8638b == null) {
                this.f8638b = new ArrayList();
            }
            this.f8638b.addAll(list);
            this.n = j();
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int c(int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            r item = getItem(i4);
            if (!(item == null || item.D == 2)) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i2, m mVar, r rVar) {
        int i3;
        if (com.duoduo.media.e.x().c(rVar.f3687a)) {
            if (mVar.v.getParent() != null) {
                mVar.v.inflate();
                mVar.t = mVar.u.findViewById(R.id.frame_action);
                mVar.f8942g = (TextView) mVar.u.findViewById(R.id.list_action_user);
                mVar.f8943h = (TextView) mVar.u.findViewById(R.id.list_action_gift);
                mVar.f8944i = (TextView) mVar.u.findViewById(R.id.list_action_ring);
                mVar.f8945j = (TextView) mVar.u.findViewById(R.id.list_action_share);
                mVar.f8946k = (TextView) mVar.u.findViewById(R.id.list_action_favorite);
                mVar.l = (TextView) mVar.u.findViewById(R.id.list_action_copy);
                mVar.n = (TextView) mVar.u.findViewById(R.id.list_action_comment);
                mVar.o = (TextView) mVar.u.findViewById(R.id.list_action_download);
                mVar.p = (ImageView) mVar.u.findViewById(R.id.list_action_user_icon);
                mVar.m = (TextView) mVar.u.findViewById(R.id.list_action_cailing);
                mVar.p.setOnClickListener(this.f8637a);
                mVar.f8942g.setOnClickListener(this.f8637a);
                mVar.f8943h.setOnClickListener(this.f8637a);
                mVar.f8944i.setOnClickListener(this.f8637a);
                mVar.f8945j.setOnClickListener(this.f8637a);
                mVar.f8946k.setOnClickListener(this.f8637a);
                mVar.o.setOnClickListener(this.f8637a);
                mVar.n.setOnClickListener(this.f8637a);
                mVar.m.setOnClickListener(this.f8637a);
                mVar.l.setOnClickListener(this);
                mVar.f8942g.setTag(R.id.list_action_gift, mVar.f8943h);
            } else {
                mVar.v.setVisibility(0);
            }
            int a2 = f0.a(com.duoduo.util.g.SP_CUR_THEME_ID, 1);
            if (a2 == 2) {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel_black);
            } else if (a2 == 3) {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel_classic);
            } else {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel);
            }
            mVar.u.setBackgroundColor(i3);
            mVar.f8936a.setVisibility(0);
            this.f8897k = i2;
            if (com.duoduo.media.e.x().q()) {
                mVar.f8936a.setImageResource(R.drawable.icon_song_list_play);
            } else {
                mVar.f8936a.setImageResource(R.drawable.icon_song_list_stop);
            }
            mVar.f8937b.setVisibility(4);
            if (rVar.f3695i < 240 || !k0.e(rVar.G)) {
                mVar.f8944i.setVisibility(0);
            } else {
                mVar.f8944i.setVisibility(8);
            }
            if (p.f()) {
                mVar.l.setVisibility(0);
                mVar.l.setTag(R.id.tag, rVar);
            } else {
                mVar.l.setVisibility(8);
            }
            if (k0.e(rVar.G)) {
                mVar.m.setVisibility(8);
                mVar.l.setVisibility(0);
            } else {
                mVar.m.setVisibility(0);
                mVar.l.setVisibility(8);
            }
            if (!d.e.d.u0.c.e()) {
                mVar.f8945j.setVisibility(8);
            }
            if (rVar.n > 0) {
                mVar.n.setText(rVar.n + "");
            } else {
                mVar.n.setText(this.f8639c.getString(R.string.ui_comment));
            }
            if (rVar.f3690d > 0) {
                mVar.p.setVisibility(0);
                mVar.f8942g.setVisibility(0);
                mVar.f8943h.setVisibility(0);
                if (q.k().a(rVar.f3690d)) {
                    mVar.f8942g.setBackgroundColor(16777215);
                    mVar.f8942g.setText(rVar.f3691e);
                } else {
                    mVar.f8942g.setVisibility(0);
                    mVar.f8942g.setText("关注");
                    mVar.f8942g.setBackgroundResource(R.drawable.btn_round_normal_new);
                }
                com.duoduo.util.u0.b.c(rVar.l(), mVar.p, R.drawable.default_user);
            } else {
                mVar.p.setVisibility(4);
                mVar.f8942g.setVisibility(8);
                mVar.f8943h.setVisibility(8);
            }
            mVar.p.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.f8942g.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.f8943h.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.f8944i.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.f8945j.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.f8946k.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.n.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.o.setTag(R.id.tag, Integer.valueOf(i2));
            mVar.m.setTag(R.id.tag, Integer.valueOf(i2));
        } else {
            mVar.u.setBackgroundColor(0);
            mVar.f8936a.setVisibility(8);
            mVar.f8937b.setVisibility(0);
            mVar.v.setVisibility(8);
            if (this.f8897k == i2) {
                this.f8897k = -1;
            }
        }
        mVar.f8937b.setText("" + (i2 + 1));
        if (rVar.y > 0) {
            mVar.f8938c.setText(Html.fromHtml(rVar.f3688b + "  <font color='#FF4500'>new</font>"));
        } else {
            mVar.f8938c.setText(rVar.f3688b);
        }
        if (rVar.t == 5) {
            mVar.q.setVisibility(0);
        } else {
            mVar.q.setVisibility(8);
        }
        if (rVar.v == 3) {
            mVar.r.setVisibility(0);
            mVar.r.setImageResource(R.drawable.ic_quality_sq);
        } else {
            mVar.r.setVisibility(8);
        }
        if (k0.e(rVar.G)) {
            mVar.s.setVisibility(8);
        } else {
            mVar.s.setVisibility(0);
        }
        mVar.f8939d.setText(rVar.b());
        mVar.f8940e.setText(rVar.f());
        mVar.f8941f.setText(rVar.d());
    }

    private void a(View view) {
        if (p.d().c()) {
            r rVar = (r) view.getTag(R.id.tag);
            if (d.e.c.c.e().c(rVar.f3687a)) {
                com.duoduo.data.model.h a2 = d.e.c.c.e().a(rVar.f3687a);
                if (a2 == null || a2.f3641k != d.e.c.d.COMPLETED) {
                    n0.a(k0.b((int) R.string.copy_usb_dl_no_completed));
                    return;
                }
                File file = new File(a2.f3637g);
                if (!file.exists()) {
                    n0.a(k0.b((int) R.string.copy_usb_no_file_tips));
                    return;
                } else if (a2.n == 0) {
                    a0.a(this.f8639c, k0.b((int) R.string.copy_usb_not_mp3), "继续", new f(file), "取消", null, false);
                    return;
                } else {
                    a(file);
                }
            } else {
                a0.a(this.f8639c, k0.b((int) R.string.copy_usb_download_tips), o0.ACTION_DOWN, new g(rVar), "取消", null, true);
            }
            o0.d("CopyUSB", "isConnected");
        } else {
            if (com.duoduo.util.f.c()) {
                o.f(this.f8639c);
            } else {
                FragmentActivity fragmentActivity = this.f8639c;
                o.a(fragmentActivity, "拷贝U盘", d.e.b.a.d() + "/apppage/copy_usb.php?Did=" + com.duoduo.util.h.DEVICE_ID);
            }
            o0.d("CopyUSB", "toWeb");
        }
        o0.d("CopyUSB", "click");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        new Thread(new h(file)).start();
    }

    private void a(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        launchIntentForPackage.setFlags(268435456);
        context.startActivity(launchIntentForPackage);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [android.app.Application, com.duoduo.dj.App] */
    private void a(Activity activity, int i2) {
        String str;
        String str2;
        String str3;
        if (i2 == 1) {
            str = "DJ多多极速版";
            str3 = "/DJFast_V1100.apk";
            str2 = "http://txcdn.djduoduo.com/ad/bin/DJ_FAST_V1100.apk";
        } else {
            str = "DJ嗨嗨";
            str3 = "/DJHiHi_V1400.apk";
            str2 = "http://txcdn.djduoduo.com/ad/bin/DJHiHi_V1400.apk";
        }
        File file = new File(App.d().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), str3);
        boolean a2 = f0.a("downloaded_" + str3, false);
        if (!file.exists() || !a2) {
            new com.duoduo.util.a(activity).a(str2, str3, str, str);
            n0.a("开始下载");
            return;
        }
        com.duoduo.util.a.a(activity, file);
    }
}
