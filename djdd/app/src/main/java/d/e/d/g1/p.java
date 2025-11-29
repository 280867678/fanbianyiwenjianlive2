package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.media.e;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.s;

/* compiled from: USongGvAdapter.java */
/* loaded from: classes.dex */
public class p extends d.e.d.h1.b<r> {

    /* renamed from: e  reason: collision with root package name */
    private static int f8575e = s.a(App.d(), ((h.DP_WIDTH - 45) - 32) / 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: USongGvAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8576a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8577b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8578c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8579d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8580e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8581f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f8582g;

        private b() {
        }
    }

    public p(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, r rVar) {
        if (e.x().c(rVar.f3687a)) {
            bVar.f8576a.setVisibility(0);
        } else {
            bVar.f8576a.setVisibility(8);
        }
        bVar.f8578c.setText(rVar.f3688b);
        int i3 = rVar.y;
        if (i3 > 1) {
            bVar.f8577b.setVisibility(0);
            bVar.f8577b.setBackgroundResource(R.drawable.ic_rcmd);
        } else if (i3 == 1) {
            bVar.f8577b.setVisibility(0);
            bVar.f8577b.setBackgroundResource(R.drawable.ic_new);
        } else {
            bVar.f8577b.setVisibility(8);
        }
        if (!k0.e(rVar.r)) {
            com.duoduo.util.u0.b.b(rVar.h(), bVar.f8582g, R.drawable.song_cover_loading, R.drawable.default_song_cover_m);
        } else {
            bVar.f8582g.setImageResource(R.drawable.default_song_cover_m);
        }
        bVar.f8579d.setText(rVar.f3691e);
        bVar.f8580e.setText(rVar.f());
        bVar.f8581f.setText(rVar.d());
    }

    protected void a(int i2, View view) {
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        r item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_usong, viewGroup, false);
            bVar = new b();
            bVar.f8576a = (ImageView) view.findViewById(R.id.list_is_playing);
            bVar.f8577b = (TextView) view.findViewById(R.id.list_song_rcmd);
            bVar.f8578c = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f8579d = (TextView) view.findViewById(R.id.list_song_user);
            bVar.f8580e = (TextView) view.findViewById(R.id.list_song_hot);
            bVar.f8581f = (TextView) view.findViewById(R.id.list_song_duration);
            bVar.f8582g = (ImageView) view.findViewById(R.id.list_song_cover);
            int i3 = f8575e;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
            int a2 = s.a(App.d(), 8.0f);
            layoutParams.setMargins(a2, a2, a2, 0);
            bVar.f8582g.setLayoutParams(layoutParams);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        a(i2, view);
        return view;
    }
}
