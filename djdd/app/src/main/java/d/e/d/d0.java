package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.p;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;

/* compiled from: RankListAdapter.java */
/* loaded from: classes.dex */
public class d0 extends b<p> {

    /* compiled from: RankListAdapter.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        TextView f8303a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8304b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8305c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8306d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8307e;

        a() {
        }
    }

    public d0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_rank, viewGroup, false);
            aVar = new a();
            aVar.f8303a = (TextView) view.findViewById(R.id.tv_name);
            aVar.f8304b = (ImageView) view.findViewById(R.id.iv_cover);
            aVar.f8305c = (TextView) view.findViewById(R.id.tv_song1);
            aVar.f8306d = (TextView) view.findViewById(R.id.tv_song2);
            aVar.f8307e = (TextView) view.findViewById(R.id.tv_song3);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        p item = getItem(i2);
        aVar.f8303a.setText(item.f3668b);
        com.duoduo.util.u0.b.c(d.e.b.a.a() + "/dj/rank/" + item.f3669c, aVar.f8304b, R.drawable.rank_def);
        if (item.f3672f != null) {
            aVar.f8305c.setVisibility(0);
            aVar.f8306d.setVisibility(0);
            aVar.f8307e.setVisibility(0);
            if (item.f3672f.size() >= 3) {
                aVar.f8305c.setText(Html.fromHtml("<font color='#aa0000'><b>01</b></font>  " + item.f3672f.get(0).m()));
                aVar.f8306d.setText(Html.fromHtml("<font color='#cc0000'><b>02</b></font>  " + item.f3672f.get(1).m()));
                aVar.f8307e.setText(Html.fromHtml("<font color='#ff0000'><b>03</b></font>  " + item.f3672f.get(2).m()));
            } else if (item.f3672f.size() == 2) {
                aVar.f8305c.setText(Html.fromHtml("<font color='#aa0000'><b>01</b></font>  " + item.f3672f.get(0).m()));
                aVar.f8306d.setText(Html.fromHtml("<font color='#cc0000'><b>02</b></font>  " + item.f3672f.get(1).m()));
                aVar.f8307e.setVisibility(4);
            } else if (item.f3672f.size() == 1) {
                aVar.f8305c.setText(Html.fromHtml("<font color='#aa0000'><b>01</b></font>  " + item.f3672f.get(0).m()));
                aVar.f8306d.setVisibility(4);
                aVar.f8307e.setVisibility(4);
            } else {
                aVar.f8305c.setVisibility(4);
                aVar.f8306d.setVisibility(4);
                aVar.f8307e.setVisibility(4);
            }
        }
        return view;
    }
}
