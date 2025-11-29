package d.e.d.g1;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import d.e.b.g.f;
import d.e.b.g.k;
import d.e.b.g.n;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;
import java.util.List;

/* compiled from: SelLocalSongFragment.java */
/* loaded from: classes.dex */
public class g extends e implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String H0 = "SelLocalSongFragment";
    private i B0;
    private ListView C0;
    private View D0;
    private TextView E0;
    private TextView F0;
    private boolean G0;

    /* compiled from: SelLocalSongFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8470a;

        a(String str) {
            this.f8470a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(this.f8470a)) {
                o.a(g.this.b(), "公告", this.f8470a);
            }
        }
    }

    public g() {
        this.f0 = k0.b((int) R.string.ugc_ple_sel_song);
    }

    private void E0() {
        List<r> c2 = n.h().c();
        if (c2 == null || c2.size() == 0) {
            View view = this.D0;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.D0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.B0.c(c2);
        }
        this.F0.setText(String.format(k0.b((int) R.string.ugc_post_song_limit), Integer.valueOf(q.k().f8059c.f3726j)));
    }

    public static g a(com.duoduo.data.model.q qVar) {
        g gVar = new g();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        gVar.m(bundle);
        return gVar;
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void B0() {
        this.x0.setVisibility(0);
        this.x0.setImageResource(R.drawable.ugc_next_selector);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void D0() {
        if (d.e.b.a.CurSelUploadSong != null) {
            k a2 = k.a();
            if (a2.e("UGCSub" + q.k().f8059c.f3717a, d.e.b.a.CurSelUploadSong.F)) {
                n0.a("你已上传过该歌曲，请勿重复上传");
                return;
            }
            o.s(b());
            if (this.G0) {
                com.duoduo.media.e.x().u();
                return;
            }
            return;
        }
        n0.a(k0.b((int) R.string.ugc_sel_post_song));
    }

    public void a0() {
        g.super.a0();
        d.e.b.a.CurSelUploadSong = null;
        d.e.b.a.CurChnId = 0;
        d.e.b.a.CurChnName = null;
        d.e.b.a.CurSelCover = null;
    }

    public final void c(Bundle bundle) {
        g.super.c(bundle);
        this.z0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.B0 = new i(b());
        this.B0.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.C0 = (ListView) view.findViewById(R.id.data_view);
        this.C0.setAdapter((ListAdapter) this.B0);
        a(this.C0);
        this.C0.setOnItemClickListener(this);
        this.D0 = view.findViewById(R.id.state_no_content);
        this.E0 = (TextView) view.findViewById(R.id.tv_tips_nocontent);
        this.E0.setText(com.duoduo.util.g.TIP_SEL_LOCAL_NONE);
        this.F0 = (TextView) view.findViewById(R.id.tips_textView);
        this.F0.setVisibility(0);
        View findViewById = view.findViewById(R.id.layout_announcement);
        if (1 == f.b().a("UploadAnnouncement", "Enable", 0)) {
            findViewById.setVisibility(0);
            String b2 = f.b().b("UploadAnnouncement", "Title", "上传公告");
            String b3 = f.b().b("UploadAnnouncement", "Url", "");
            ((TextView) view.findViewById(R.id.tv_announcement)).setText(b2);
            findViewById.setOnClickListener(new a(b3));
        } else {
            findViewById.setVisibility(8);
        }
        this.h0 = true;
    }

    public void f0() {
        g.super.f0();
        E0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
        if (z && this.h0) {
            E0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_select && view.getTag() != null) {
            d.e.b.a.CurUploadType = 2;
            d.e.b.a.CurSelUploadSong = this.B0.getItem(((Integer) view.getTag()).intValue());
            k a2 = k.a();
            if (a2.e("UGCSub" + q.k().f8059c.f3717a, d.e.b.a.CurSelUploadSong.F)) {
                n0.a("你已上传过该歌曲，请勿重复上传");
                ((RadioButton) view).setChecked(false);
                return;
            }
            o.s(b());
            this.B0.d();
            if (this.G0) {
                com.duoduo.media.e.x().u();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item = this.B0.getItem(i2);
        if (item != null) {
            List<r> b2 = this.B0.b();
            if (b2 == null || b2.size() <= 0) {
                com.duoduo.util.v0.a.b(H0, "Empty list");
                return;
            }
            com.duoduo.media.e.x().a(b2, item.f3687a);
            this.B0.d();
            d.e.b.a.CurUploadType = 2;
            d.e.b.a.CurSelUploadSong = item;
            this.G0 = true;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_sel_local_song;
    }
}
