package d.e.d.g1;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.d;
import com.duoduo.data.model.g;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.m;
import d.e.d.o;
import d.e.d.u0.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UGCSelectCoverFragment.java */
/* loaded from: classes.dex */
public class l extends m implements AdapterView.OnItemClickListener, View.OnClickListener {
    private ImageView S0;
    private GridView T0;
    private c U0;
    private View V0;
    private TextView W0;

    /* compiled from: UGCSelectCoverFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            d item = l.this.U0.getItem(i2);
            if (item != null) {
                d.e.b.a.CurChnId = item.f3607a;
                d.e.b.a.CurChnName = item.f3608b;
                l.this.U0.d();
            }
        }
    }

    /* compiled from: UGCSelectCoverFragment.java */
    /* loaded from: classes.dex */
    class b implements b.AbstractC0255b {
        b() {
        }

        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 != 0 || bitmap == null) {
                n0.a(k0.b((int) R.string.ui_sel_pic_fail) + i2);
                return;
            }
            l.this.S0.setImageBitmap(bitmap);
            String str = i.a(11) + "SongCover.jpg";
            d.e.d.u0.b.a(str, bitmap);
            g gVar = new g();
            gVar.f3630d = bitmap;
            gVar.f3629c = str;
            d.e.b.a.CurSelCover = gVar;
            d.e.b.a.CurCoverType = 2;
            l.this.V0.setVisibility(0);
        }
    }

    /* compiled from: UGCSelectCoverFragment.java */
    /* loaded from: classes.dex */
    private static class c extends d.e.d.h1.b<d> {

        /* compiled from: UGCSelectCoverFragment.java */
        /* loaded from: classes.dex */
        class a {

            /* renamed from: a  reason: collision with root package name */
            TextView f8555a;

            /* renamed from: b  reason: collision with root package name */
            ImageView f8556b;

            a() {
            }
        }

        c(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        public void c(int i2) {
            if (this.f8638b != null) {
                int i3 = 0;
                while (i3 < this.f8638b.size()) {
                    ((d) this.f8638b.get(i3)).f3610d = i3 == i2;
                    i3++;
                }
                notifyDataSetChanged();
            }
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            int i3 = 0;
            if (view == null) {
                aVar = new a();
                view2 = LayoutInflater.from(this.f8639c).inflate(R.layout.list_item_selchannel, viewGroup, false);
                aVar.f8555a = (TextView) view2.findViewById(R.id.list_channel_name);
                aVar.f8556b = (ImageView) view2.findViewById(R.id.iv_channel_selected);
                view2.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
                view2 = view;
            }
            d item = getItem(i2);
            aVar.f8555a.setText(item.f3611e);
            item.f3610d = item.f3607a == d.e.b.a.CurChnId;
            aVar.f8555a.setSelected(item.f3610d);
            ImageView imageView = aVar.f8556b;
            if (!item.f3610d) {
                i3 = 4;
            }
            imageView.setVisibility(i3);
            return view2;
        }
    }

    public l() {
        this.f0 = k0.b((int) R.string.ugc_sel_cover);
        this.I0 = true;
    }

    private void I0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new q(q.b.Category);
            this.H0.f3681e = g2.getInt(com.duoduo.util.g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(com.duoduo.util.g.PARAM_KEY_TITLE);
            this.f0 = this.H0.f3682f;
        }
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return d.e.b.c.y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.F0.setVisibility(0);
        this.F0.setImageResource(R.drawable.ugc_next_selector);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
        int i2 = d.e.b.a.CurChnId;
        if (i2 == 0) {
            this.W0.setTextColor(x().getColor(R.color.red_color));
            this.W0.setTypeface(Typeface.DEFAULT, 1);
            n0.a("请先选择上传频道");
        } else if (i2 == 109 && d.e.b.a.CurSelUploadSong.f3695i > 120) {
            n0.a("铃声频道的歌曲不能超过120秒");
        } else if (d.e.b.a.CurSelCover != null) {
            o.y(b());
        } else {
            n0.a(k0.b((int) R.string.ugc_sel_cover_for_song));
        }
    }

    public void a0() {
        l.super.a0();
    }

    @Override // d.e.d.h1.m
    public void d(View view) {
        Bitmap bitmap;
        super.d(view);
        RootActivity.a(view);
        this.S0 = (ImageView) view.findViewById(R.id.iv_cur_cover);
        g gVar = d.e.b.a.CurSelCover;
        if (!(gVar == null || (bitmap = gVar.f3630d) == null)) {
            this.S0.setImageBitmap(bitmap);
        }
        this.W0 = (TextView) view.findViewById(R.id.list_channel_title);
        this.V0 = view.findViewById(R.id.tv_update_cover);
        this.V0.setVisibility(8);
        view.findViewById(R.id.iv_cur_cover).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.list_song_name);
        r rVar = d.e.b.a.CurSelUploadSong;
        if (rVar != null) {
            textView.setText(rVar.f3688b);
        } else {
            textView.setText("还未选择歌曲");
        }
        this.T0 = (GridView) view.findViewById(R.id.data_view);
        this.U0 = new c(b());
        this.T0.setAdapter((ListAdapter) this.U0);
        this.T0.setOnItemClickListener(new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_cur_cover) {
            d.e.d.u0.b.a().a(b(), 5, 5, 500, 500, new b());
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_ugc_selcover;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.duoduo.util.g.PARAM_KEY_ID, i2);
        bundle.putString(com.duoduo.util.g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        if (!m.b(jSONObject)) {
            List<d> a2 = d.a(jSONObject);
            if (a2 != null) {
                this.z0 = true;
                this.U0.c(a2);
                return;
            }
            i(0);
        }
    }

    public final void c(Bundle bundle) {
        l.super.c(bundle);
        I0();
    }
}
