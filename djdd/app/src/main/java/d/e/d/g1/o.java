package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;

/* compiled from: USongAdapter.java */
/* loaded from: classes.dex */
public class o extends d.e.d.h1.b<r> {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: USongAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8567a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8568b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8569c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8570d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8571e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8572f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f8573g;

        /* renamed from: h  reason: collision with root package name */
        View f8574h;

        private b() {
        }
    }

    public o(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, r rVar) {
        if (e.x().c(rVar.f3687a)) {
            bVar.f8567a.setVisibility(0);
        } else {
            bVar.f8567a.setVisibility(8);
        }
        TextView textView = bVar.f8569c;
        textView.setText((i2 + 1) + " " + rVar.f3688b);
        int i3 = rVar.y;
        if (i3 > 1) {
            bVar.f8568b.setVisibility(0);
            bVar.f8568b.setBackgroundResource(R.drawable.ic_rcmd);
        } else if (i3 == 1) {
            bVar.f8568b.setVisibility(0);
            bVar.f8568b.setBackgroundResource(R.drawable.ic_new);
        } else {
            bVar.f8568b.setVisibility(8);
        }
        if (rVar.t == 5) {
            bVar.f8574h.setVisibility(0);
        } else {
            bVar.f8574h.setVisibility(8);
        }
        if (!k0.e(rVar.r)) {
            com.duoduo.util.u0.b.b(rVar.j(), bVar.f8573g, R.drawable.song_cover_loading, R.drawable.default_song_cover_m);
        } else {
            bVar.f8573g.setImageResource(R.drawable.default_song_cover_m);
        }
        bVar.f8570d.setText(rVar.f3691e);
        bVar.f8571e.setText(rVar.f());
        bVar.f8572f.setText(rVar.d());
    }

    protected void a(int i2, View view) {
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        r item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_usong, viewGroup, false);
            bVar = new b();
            bVar.f8567a = (ImageView) view.findViewById(R.id.list_is_playing);
            bVar.f8568b = (TextView) view.findViewById(R.id.list_song_rcmd);
            bVar.f8569c = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f8570d = (TextView) view.findViewById(R.id.list_song_user);
            bVar.f8571e = (TextView) view.findViewById(R.id.list_song_hot);
            bVar.f8572f = (TextView) view.findViewById(R.id.list_song_duration);
            bVar.f8573g = (ImageView) view.findViewById(R.id.list_song_cover);
            bVar.f8574h = view.findViewById(R.id.list_song_crtype);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        a(i2, view);
        return view;
    }
}
