package d.e.d.z0;

import android.annotation.SuppressLint;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.p;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.u0.b;
import com.shoujiduoduo.dj.R;
import d.e.d.d0;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: MVAlbumListAdapter.java */
/* loaded from: classes.dex */
public class a extends d0 {

    /* compiled from: MVAlbumListAdapter.java */
    /* renamed from: d.e.d.z0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0273a {

        /* renamed from: a  reason: collision with root package name */
        TextView f9339a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f9340b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9341c;

        /* renamed from: d  reason: collision with root package name */
        TextView f9342d;

        C0273a() {
        }
    }

    public a(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String a(String str) {
        Date date = new Date();
        try {
            date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        long time = (new Date().getTime() - date.getTime()) / 1000;
        if (time > 2592000) {
            return "" + (time / 2592000) + k0.b((int) R.string.mv_month_update);
        } else if (time > 86400) {
            return "" + (time / 86400) + k0.b((int) R.string.mv_day_update);
        } else if (time > 3600) {
            return "" + (time / 3600) + k0.b((int) R.string.mv_hour_update);
        } else if (time <= 60) {
            return k0.b((int) R.string.mv_newly_update);
        } else {
            return "" + (time / 60) + k0.b((int) R.string.mv_minute_update);
        }
    }

    @Override // d.e.d.d0, d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        C0273a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_mvalbum, viewGroup, false);
            aVar = new C0273a();
            aVar.f9339a = (TextView) view.findViewById(R.id.tv_name);
            aVar.f9340b = (ImageView) view.findViewById(R.id.iv_cover);
            aVar.f9341c = (TextView) view.findViewById(R.id.tv_song1);
            aVar.f9342d = (TextView) view.findViewById(R.id.list_song_info);
            view.setTag(aVar);
        } else {
            aVar = (C0273a) view.getTag();
        }
        p item = getItem(i2);
        aVar.f9339a.setText(item.f3668b);
        String str = item.f3669c;
        if (!k0.e(item.f3670d)) {
            str = item.f3670d;
        }
        if (k0.e(str) || (!NetworkStateUtil.o() && (f0.b() || NetworkStateUtil.o()))) {
            aVar.f9340b.setImageResource(R.drawable.ic_mv_def);
        } else {
            b.c(str, aVar.f9340b, R.drawable.ic_mv_def);
        }
        aVar.f9342d.setText(item.a());
        aVar.f9341c.setText(a(item.f3671e));
        return view;
    }
}
