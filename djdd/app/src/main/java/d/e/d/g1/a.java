package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.d;
import com.duoduo.dj.App;
import com.duoduo.util.h;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;
import d.e.d.h1.s;

/* compiled from: ChannelAdapter.java */
/* loaded from: classes.dex */
public class a extends b<d> {

    /* renamed from: e  reason: collision with root package name */
    private static int f8438e = s.a(App.d(), (h.DP_WIDTH - 45) / 2);

    /* compiled from: ChannelAdapter.java */
    /* renamed from: d.e.d.g1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0231a {

        /* renamed from: a  reason: collision with root package name */
        TextView f8439a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8440b;

        C0231a() {
        }
    }

    public a(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        C0231a aVar;
        d item;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_channel, viewGroup, false);
            aVar = new C0231a();
            aVar.f8439a = (TextView) view.findViewById(R.id.tv_name);
            aVar.f8440b = (ImageView) view.findViewById(R.id.iv_cover);
            int i3 = f8438e;
            double d2 = i3;
            Double.isNaN(d2);
            aVar.f8440b.setLayoutParams(new RelativeLayout.LayoutParams(i3, (int) (d2 * 0.667d)));
            view.setTag(aVar);
        } else {
            aVar = (C0231a) view.getTag();
        }
        aVar.f8439a.setText(getItem(i2).f3608b);
        com.duoduo.util.u0.b.c(d.e.b.a.a() + item.f3609c, aVar.f8440b, R.drawable.ic_chn_def);
        return view;
    }
}
