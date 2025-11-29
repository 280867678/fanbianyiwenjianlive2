package d.e.d.y0;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.n;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.b;

/* compiled from: NotificationAdapter.java */
/* loaded from: classes.dex */
public class h extends b<n> {

    /* compiled from: NotificationAdapter.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        TextView f9282a;

        /* renamed from: b  reason: collision with root package name */
        TextView f9283b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9284c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f9285d;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_notification, viewGroup, false);
            aVar = new a();
            aVar.f9282a = (TextView) view.findViewById(R.id.list_msg_user_name);
            aVar.f9283b = (TextView) view.findViewById(R.id.list_msg_content);
            aVar.f9284c = (TextView) view.findViewById(R.id.list_msg_time);
            aVar.f9285d = (ImageView) view.findViewById(R.id.msg_user_header);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        n item = getItem(i2);
        aVar.f9283b.setText(item.f3657b);
        aVar.f9282a.setText(item.a(q.k().c()));
        aVar.f9284c.setText(item.f3658c);
        com.duoduo.util.u0.b.a(item.b(q.k().c()), aVar.f9285d);
        return view;
    }
}
