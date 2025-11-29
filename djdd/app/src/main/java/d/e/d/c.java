package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;

/* compiled from: AlbumListAdapter.java */
/* loaded from: classes.dex */
public class c extends b<com.duoduo.data.model.a> {

    /* compiled from: AlbumListAdapter.java */
    /* loaded from: classes.dex */
    class a {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8290a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8291b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8292c;

        a() {
        }
    }

    public c(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        com.duoduo.data.model.a item = getItem(i2);
        if (view == null) {
            view = LayoutInflater.from(this.f8639c).inflate(R.layout.item_album_list_layout, viewGroup, false);
            aVar = new a();
            aVar.f8290a = (ImageView) view.findViewById(R.id.iv_cover);
            aVar.f8291b = (TextView) view.findViewById(R.id.tv_name);
            aVar.f8292c = (TextView) view.findViewById(R.id.tv_artist);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        if (item != null) {
            com.duoduo.util.u0.b.a(item.a(), aVar.f8290a);
            aVar.f8291b.setText(item.f3589b);
            aVar.f8292c.setText(item.f3596i);
        }
        return view;
    }
}
