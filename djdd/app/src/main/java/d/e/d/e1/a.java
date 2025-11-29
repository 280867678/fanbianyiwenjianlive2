package d.e.d.e1;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.k;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.s;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.j;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.f.t;
import i.b.a.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AddSongMenuDialog.java */
/* loaded from: classes.dex */
public class a extends k {
    private r s0;
    private q t0;
    private View u0;
    private ListView v0;
    private e w0;
    private int x0;
    private boolean y0;
    private int z0;

    /* compiled from: AddSongMenuDialog.java */
    /* renamed from: d.e.d.e1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0219a implements AdapterView.OnItemClickListener {
        C0219a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            s item = a.this.w0.getItem(i2);
            if (item != null) {
                if (item.f3698a) {
                    if (a.this.x0 >= 3) {
                        n0.a("每个用户最多只能创建3个歌单");
                    } else {
                        a.this.H0();
                    }
                } else if (item.f3699b) {
                    if (a.this.t0.f3678b == q.c.Category) {
                        d.e.d.u0.c.a(a.this.s0, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + a.this.t0.f3678b, "" + a.this.t0.f3682f);
                    } else if (a.this.t0.f3678b == q.c.Search) {
                        d.e.d.u0.c.a(a.this.s0, String.valueOf(q.c.Search), "" + a.this.t0.f3678b, "" + a.this.t0.f3679c);
                    } else {
                        d.e.d.u0.c.a(a.this.s0, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + a.this.t0.f3678b, "" + a.this.t0.f3679c);
                    }
                    a.this.y0();
                } else {
                    d.e.d.u0.c.a(item.f3707j, a.this.s0.f3687a);
                    a.this.y0();
                    o0.d(o0.EVENT_SONG_LIST, "AddSong");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddSongMenuDialog.java */
    /* loaded from: classes.dex */
    public class b implements d.a<JSONObject> {
        b() {
        }

        public void a(JSONObject jSONObject) {
            a.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddSongMenuDialog.java */
    /* loaded from: classes.dex */
    public class c implements d.c<JSONObject> {
        c() {
        }

        public void a(JSONObject jSONObject) {
            a.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddSongMenuDialog.java */
    /* loaded from: classes.dex */
    public class d implements d.b {
        d() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            a.this.u0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AddSongMenuDialog.java */
    /* loaded from: classes.dex */
    public class e extends d.e.d.h1.b<s> {

        /* compiled from: AddSongMenuDialog.java */
        /* renamed from: d.e.d.e1.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0220a {

            /* renamed from: a  reason: collision with root package name */
            RoundImageView f8323a;

            /* renamed from: b  reason: collision with root package name */
            TextView f8324b;

            /* renamed from: c  reason: collision with root package name */
            TextView f8325c;

            C0220a() {
            }
        }

        e(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            C0220a aVar;
            if (view == null) {
                aVar = new C0220a();
                view2 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_add_song_menu, viewGroup, false);
                aVar.f8323a = (RoundImageView) view2.findViewById(R.id.iv_cover);
                aVar.f8324b = (TextView) view2.findViewById(R.id.tv_title);
                aVar.f8325c = (TextView) view2.findViewById(R.id.tv_subtitle);
                view2.setTag(aVar);
            } else {
                aVar = (C0220a) view.getTag();
                view2 = view;
            }
            s item = getItem(i2);
            aVar.f8325c.setVisibility(8);
            if (item.f3698a) {
                aVar.f8324b.setText("新建歌单");
                aVar.f8323a.setImageResource(R.drawable.icon_create_song_menu);
            } else if (item.f3699b) {
                aVar.f8324b.setText("我喜欢的音乐");
                aVar.f8323a.setImageResource(R.drawable.icon_fav_song_menu);
            } else {
                aVar.f8324b.setText(item.f3701d);
                com.duoduo.util.u0.b.c(item.b(), aVar.f8323a, R.drawable.icon_default_song_menu);
                aVar.f8325c.setVisibility(0);
                TextView textView = aVar.f8325c;
                textView.setText(item.f3706i + "首");
            }
            return view2;
        }
    }

    private f D0() {
        return d.e.b.c.j(d.e.b.g.q.k().c());
    }

    private void E0() {
        ArrayList arrayList = new ArrayList();
        s sVar = new s();
        sVar.f3698a = true;
        arrayList.add(sVar);
        s sVar2 = new s();
        sVar2.f3699b = true;
        arrayList.add(sVar2);
        this.w0.c(arrayList);
    }

    private void F0() {
        f D0 = D0();
        this.u0.setVisibility(0);
        com.duoduo.util.w0.k.b().a(D0, (d.a<JSONObject>) new b(), true, true, (d.c<JSONObject>) new c(), (d.b) new d());
    }

    private void G0() {
        int count = this.w0.getCount();
        ViewGroup.LayoutParams layoutParams = this.v0.getLayoutParams();
        if (count <= 5) {
            layoutParams.height = -2;
        } else {
            layoutParams.height = j.a(300.0f);
        }
        this.v0.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        new d.e.d.e1.c().a(h(), "showCreateSongMenuDialog");
    }

    public void g0() {
        a.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        a.super.h0();
        i.b.a.c.e().g(this);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventSongMenu(t tVar) {
        if (tVar.f7866b == t.a.CreateMenu) {
            int i2 = tVar.f7865a;
            if (i2 != 0) {
                this.z0 = i2;
                this.y0 = true;
            }
            F0();
        }
    }

    public void c(@h0 Bundle bundle) {
        a.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.s0 = (r) g2.getSerializable("Song");
            this.t0 = (q) g2.getSerializable("RequestItem");
        }
    }

    @h0
    public View a(@g0 LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        a.super.a(layoutInflater, viewGroup, bundle);
        if (!(z0() == null || z0().getWindow() == null)) {
            z0().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return LayoutInflater.from(i()).inflate(R.layout.add_song_menu_dialog, viewGroup, false);
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        a.super.a(view, bundle);
        this.u0 = view.findViewById(R.id.state_loading);
        this.v0 = (ListView) view.findViewById(R.id.data_view);
        this.w0 = new e(b());
        E0();
        this.v0.setAdapter((ListAdapter) this.w0);
        this.v0.setOnItemClickListener(new C0219a());
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, JSONObject jSONObject) {
        this.u0.setVisibility(8);
        E0();
        List<s> b2 = s.b(jSONObject);
        if (b2 != null) {
            this.x0 = b2.size();
            this.w0.a(b2);
            G0();
        }
        if (this.y0) {
            d.e.d.u0.c.a(this.z0, this.s0.f3687a);
            this.y0 = false;
            this.z0 = 0;
            y0();
            o0.d(o0.EVENT_SONG_LIST, "AddSong");
        }
    }
}
