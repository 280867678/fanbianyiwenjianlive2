package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import java.util.List;

/* compiled from: LocalAdapter.java */
/* loaded from: classes.dex */
public class t extends d.e.d.h1.b<r> implements View.OnClickListener {

    /* renamed from: f  reason: collision with root package name */
    private static final int f9053f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final int f9054g = 1;

    /* renamed from: e  reason: collision with root package name */
    private boolean f9055e;

    /* compiled from: LocalAdapter.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f9056a;

        /* renamed from: b  reason: collision with root package name */
        TextView f9057b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9058c;

        /* renamed from: d  reason: collision with root package name */
        TextView f9059d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f9060e;

        /* renamed from: f  reason: collision with root package name */
        View f9061f;

        private b() {
        }
    }

    public t(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public void a(r rVar) {
        List<T> list = this.f8638b;
        if (list != 0 && list.contains(rVar)) {
            this.f8638b.remove(rVar);
            d();
        }
    }

    public boolean c(int i2) {
        List<T> list = this.f8638b;
        return list != 0 && i2 < list.size();
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public int getCount() {
        List<T> list = this.f8638b;
        if (list == 0) {
            return this.f9055e ? 1 : 0;
        }
        boolean z = this.f9055e;
        int size = list.size();
        return z ? size + 1 : size;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i2) {
        List<T> list = this.f8638b;
        return (list == 0 || list.size() <= 0 || i2 >= this.f8638b.size()) ? 1 : 0;
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        LayoutInflater layoutInflater = this.f8639c.getLayoutInflater();
        int itemViewType = getItemViewType(i2);
        b bVar = null;
        if (view == null) {
            if (itemViewType == 0) {
                view = layoutInflater.inflate(R.layout.list_item_local, viewGroup, false);
                b bVar2 = new b();
                bVar2.f9061f = view;
                bVar2.f9056a = (ImageView) view.findViewById(R.id.list_is_playing);
                bVar2.f9057b = (TextView) view.findViewById(R.id.list_song_index);
                bVar2.f9058c = (TextView) view.findViewById(R.id.list_song_name);
                bVar2.f9059d = (TextView) view.findViewById(R.id.list_song_info);
                bVar2.f9060e = (ImageView) view.findViewById(R.id.list_song_option);
                bVar2.f9056a.setOnClickListener(this);
                view.setTag(bVar2);
                bVar = bVar2;
            } else {
                view = layoutInflater.inflate(R.layout.item_sel_local_song_dir, viewGroup, false);
                view.findViewById(R.id.tv_sel_local_dir).setOnClickListener(this);
            }
        } else if (itemViewType == 0) {
            bVar = (b) view.getTag();
        }
        if (itemViewType == 0) {
            r item = getItem(i2);
            if (e.x().c(item.f3687a)) {
                bVar.f9057b.setVisibility(4);
                bVar.f9056a.setVisibility(0);
                if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                    i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel_classic);
                } else {
                    i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel);
                }
                bVar.f9061f.setBackgroundColor(i3);
                if (e.x().q()) {
                    bVar.f9056a.setImageResource(R.drawable.icon_song_list_play);
                } else {
                    bVar.f9056a.setImageResource(R.drawable.icon_song_list_stop);
                }
            } else {
                if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                    bVar.f9061f.setBackgroundResource(R.drawable.mine_item_bg_selector_classic);
                } else {
                    bVar.f9061f.setBackgroundResource(R.drawable.mine_item_bg_selector);
                }
                bVar.f9056a.setVisibility(4);
                bVar.f9057b.setVisibility(0);
            }
            TextView textView = bVar.f9057b;
            textView.setText("" + (i2 + 1));
            bVar.f9058c.setText(item.m());
            bVar.f9059d.setText(String.format(k0.b((int) R.string.ui_from), item.B));
            bVar.f9060e.setOnClickListener(this.f8637a);
            bVar.f9060e.setTag(Integer.valueOf(i2));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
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
        } else if (view.getId() == R.id.tv_sel_local_dir) {
            o.u(this.f8639c);
        }
    }

    public void a(boolean z) {
        this.f9055e = z;
        d();
    }
}
