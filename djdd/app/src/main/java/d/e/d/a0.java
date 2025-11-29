package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.shoujiduoduo.dj.R;

/* compiled from: PlaylistAdapter.java */
/* loaded from: classes.dex */
public class a0 extends d.e.d.h1.b<r> implements View.OnClickListener {

    /* compiled from: PlaylistAdapter.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8229a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8230b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8231c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8232d;

        /* renamed from: e  reason: collision with root package name */
        View f8233e;

        private b() {
        }
    }

    public a0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        int i3;
        r item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_playlist, viewGroup, false);
            bVar = new b();
            bVar.f8229a = (ImageView) view.findViewById(R.id.list_is_playing);
            bVar.f8230b = (TextView) view.findViewById(R.id.list_song_index);
            bVar.f8231c = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f8232d = (ImageView) view.findViewById(R.id.list_song_option);
            bVar.f8229a.setOnClickListener(this);
            bVar.f8233e = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        if (e.x().c(item.f3687a)) {
            bVar.f8230b.setVisibility(4);
            bVar.f8229a.setVisibility(0);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel_classic);
            } else {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel);
            }
            bVar.f8233e.setBackgroundColor(i3);
            if (e.x().q()) {
                bVar.f8229a.setImageResource(R.drawable.icon_song_list_play);
            } else {
                bVar.f8229a.setImageResource(R.drawable.icon_song_list_stop);
            }
        } else {
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                bVar.f8233e.setBackgroundResource(R.drawable.mine_item_bg_selector_classic);
            } else {
                bVar.f8233e.setBackgroundResource(R.drawable.mine_item_bg_selector);
            }
            bVar.f8229a.setVisibility(4);
            bVar.f8230b.setVisibility(0);
        }
        TextView textView = bVar.f8230b;
        textView.setText("" + (i2 + 1));
        bVar.f8231c.setText(item.m());
        bVar.f8232d.setOnClickListener(this.f8637a);
        bVar.f8232d.setTag(Integer.valueOf(i2));
        return view;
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
}
