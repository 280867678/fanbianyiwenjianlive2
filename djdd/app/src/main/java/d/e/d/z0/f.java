package d.e.d.z0;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.m;
import com.duoduo.media.e;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.shoujiduoduo.dj.R;
import java.util.List;

/* compiled from: MVListAdapter.java */
/* loaded from: classes.dex */
public class f extends d.e.d.h1.b<m> implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    private int f9356e = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9357f;

    /* renamed from: g  reason: collision with root package name */
    private int f9358g;

    /* compiled from: MVListAdapter.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9359a;

        a(int i2) {
            this.f9359a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9359a == 1) {
                o0.d(d.e.b.g.a.GDT_VIDEO_FEED_EVENT, "AdClick_MVList");
            } else {
                o0.d(d.e.b.g.a.TT_VIDEO_FEED_EVENT, "AdClick_MVList");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MVListAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f9361a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f9362b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9363c;

        /* renamed from: d  reason: collision with root package name */
        TextView f9364d;

        /* renamed from: e  reason: collision with root package name */
        View f9365e;

        /* renamed from: f  reason: collision with root package name */
        View f9366f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f9367g;

        /* renamed from: h  reason: collision with root package name */
        NativeAdContainer f9368h;

        /* renamed from: i  reason: collision with root package name */
        ImageView f9369i;

        /* renamed from: j  reason: collision with root package name */
        TextView f9370j;

        /* renamed from: k  reason: collision with root package name */
        FrameLayout f9371k;
        ImageView l;
        TextView m;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public f(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, m mVar) {
        bVar.f9371k.setVisibility(8);
        bVar.m.setVisibility(8);
        bVar.f9362b.setVisibility(8);
        bVar.f9368h.setVisibility(8);
        bVar.f9363c.setVisibility(0);
        bVar.f9370j.setVisibility(8);
        bVar.f9361a.setVisibility(0);
        bVar.f9367g.setVisibility(8);
        bVar.f9365e.setBackgroundColor(0);
        if (this.f9356e == i2) {
            this.f9356e = -1;
        }
        String str = mVar.N;
        if (!k0.e(mVar.O)) {
            str = mVar.O;
        }
        com.duoduo.util.u0.b.a(str, bVar.f9361a);
        int i3 = mVar.Q;
        if (i3 == 1) {
            bVar.f9362b.setVisibility(0);
            bVar.f9362b.setImageResource(R.drawable.ic_iqiyi);
        } else if (i3 == 2) {
            bVar.f9362b.setVisibility(0);
            bVar.f9362b.setImageResource(R.drawable.ic_youku);
        } else {
            bVar.f9362b.setVisibility(8);
        }
        TextView textView = bVar.f9363c;
        textView.setText((i2 + 1) + ". " + mVar.f3688b);
        bVar.f9364d.setText(mVar.f());
    }

    private int h() {
        List<T> list = this.f8638b;
        if (list == 0 || list.size() <= 0) {
            return 0;
        }
        int size = this.f8638b.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == d.e.b.g.a.L().X || (i3 - d.e.b.g.a.L().X) % (d.e.b.g.a.L().Y - 1) == 0) {
                int i4 = i3 + i2;
                if (i4 >= this.f8638b.size()) {
                    break;
                }
                m item = getItem(i4);
                if (item != null) {
                    if (item.D != 2) {
                        m mVar = new m();
                        mVar.D = 2;
                        com.duoduo.data.model.y.f k2 = d.e.b.g.a.L().k();
                        if (k2 == null || k0.e(k2.c())) {
                            com.duoduo.util.v0.a.b(d.e.b.g.a.GDT_VIDEO_FEED_EVENT, "NoShow");
                        } else {
                            mVar.B = k2;
                            this.f8638b.add(i4, mVar);
                        }
                    }
                    i2++;
                }
            }
        }
        return i2;
    }

    @Override // d.e.d.h1.b
    public void c(List<m> list) {
        super.c(list);
        if (this.f9357f) {
            if (d.e.b.g.a.L().t()) {
                this.f9358g = h();
            }
            notifyDataSetChanged();
        }
    }

    public void e() {
        List<T> list;
        if (this.f9358g != 0 && !d.e.b.g.a.L().t() && (list = this.f8638b) != 0 && list.size() > 0) {
            int i2 = 0;
            while (i2 < this.f8638b.size()) {
                m mVar = (m) this.f8638b.get(i2);
                if (mVar.D == 2) {
                    this.f8638b.remove(mVar);
                    i2--;
                }
                i2++;
            }
            this.f9358g = 0;
            d();
        }
    }

    public void f() {
        if (d.e.b.g.a.L().t()) {
            g();
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        List<T> list = this.f8638b;
        if (list != 0 && list.size() > 0 && this.f9358g == 0) {
            this.f9358g = h();
            if (this.f9358g > 0) {
                d();
            }
        }
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        com.duoduo.data.model.y.f fVar;
        com.duoduo.data.model.y.f k2;
        m item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_mv, viewGroup, false);
            bVar = new b(null);
            bVar.f9361a = (ImageView) view.findViewById(R.id.list_cover);
            bVar.f9362b = (ImageView) view.findViewById(R.id.list_src);
            bVar.f9363c = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f9364d = (TextView) view.findViewById(R.id.list_song_info);
            bVar.f9366f = view.findViewById(R.id.frame_info);
            bVar.f9367g = (ImageView) view.findViewById(R.id.iv_ad_src);
            bVar.f9368h = view.findViewById(R.id.gdt_ad_container);
            bVar.f9369i = (ImageView) view.findViewById(R.id.iv_gdt_cover);
            bVar.f9370j = (TextView) view.findViewById(R.id.tv_ad_title);
            bVar.f9371k = (FrameLayout) view.findViewById(R.id.tt_ad_container);
            bVar.l = (ImageView) view.findViewById(R.id.iv_tt_cover);
            bVar.m = (TextView) view.findViewById(R.id.tv_tt_ad_title);
            bVar.f9365e = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        if (item.D != 2) {
            a(i2, bVar, item);
        } else {
            bVar.f9363c.setVisibility(8);
            bVar.f9361a.setVisibility(8);
            bVar.f9366f.setVisibility(8);
            bVar.f9367g.setVisibility(0);
            com.duoduo.data.model.y.f fVar2 = (com.duoduo.data.model.y.f) item.B;
            if (!fVar2.k() || (k2 = d.e.b.g.a.L().k()) == null) {
                fVar = fVar2;
            } else {
                fVar2.l();
                item.B = k2;
                fVar = k2;
            }
            int g2 = fVar.g();
            if (g2 == 1) {
                bVar.f9370j.setVisibility(0);
                bVar.f9368h.setVisibility(0);
                bVar.f9371k.setVisibility(8);
                bVar.m.setVisibility(8);
                bVar.f9362b.setVisibility(8);
                com.duoduo.util.u0.b.a(fVar.c(), bVar.f9369i);
                TextView textView = bVar.f9370j;
                textView.setText(fVar.h() + "\n" + fVar.a());
            } else {
                bVar.f9371k.setVisibility(0);
                bVar.m.setVisibility(0);
                bVar.f9370j.setVisibility(8);
                bVar.f9368h.setVisibility(8);
                bVar.f9362b.setVisibility(0);
                com.duoduo.util.u0.b.a(fVar.c(), bVar.l);
                TextView textView2 = bVar.m;
                textView2.setText(fVar.h() + "\n" + fVar.a());
                fVar.a(bVar.f9367g);
            }
            fVar.a(new a(g2));
            if (g2 == 1) {
                fVar.a(this.f8639c, bVar.f9368h, bVar.f9369i, d.e.b.g.a.GDT_VIDEO_FEED_EVENT, "AdShow_MVList");
            } else {
                fVar.a(bVar.f9371k, d.e.b.g.a.TT_VIDEO_FEED_EVENT, "AdShow_MVList");
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        if (i2 == this.f9356e) {
            return false;
        }
        return super.isEnabled(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_is_playing) {
            ImageView imageView = (ImageView) view;
            e.x().v();
            if (e.x().q()) {
                imageView.setImageResource(R.drawable.download_pause_selector);
            } else {
                imageView.setImageResource(R.drawable.download_start_selector);
            }
        }
    }

    public void a(boolean z) {
        this.f9357f = z;
    }

    @Override // d.e.d.h1.b
    public void a(List<m> list) {
        super.a(list);
        if (this.f9357f) {
            if (d.e.b.g.a.L().t()) {
                this.f9358g = h();
            }
            notifyDataSetChanged();
        }
    }
}
