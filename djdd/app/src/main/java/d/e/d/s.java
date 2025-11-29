package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.duoduo.data.model.v;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;

/* compiled from: HotUserAdapter.java */
/* loaded from: classes.dex */
class s extends d.e.d.h1.b<v> implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    private static final String f9045e = "HotUserAdapter";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HotUserAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f9046a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f9047b;

        /* renamed from: c  reason: collision with root package name */
        View f9048c;

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, v vVar) {
        if (!k0.e(vVar.f3723g)) {
            com.duoduo.util.u0.b.c(vVar.b(), bVar.f9046a, R.drawable.default_user);
        } else {
            bVar.f9046a.setImageResource(R.drawable.default_user);
        }
        if (vVar.j()) {
            if (vVar.v == 5) {
                bVar.f9047b.setImageResource(R.drawable.icon_svip_crown);
            } else {
                bVar.f9047b.setImageResource(R.drawable.icon_vip_crown);
            }
            bVar.f9047b.setVisibility(0);
            return;
        }
        bVar.f9047b.setVisibility(8);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        v item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.grid_item_hot_user, viewGroup, false);
            bVar = new b();
            bVar.f9046a = (ImageView) view.findViewById(R.id.cmt_user_header);
            bVar.f9047b = (ImageView) view.findViewById(R.id.hot_user_vip_icon);
            bVar.f9046a.setOnClickListener(this);
            bVar.f9048c = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.cmt_user_header) {
            o.d(this.f8639c);
        }
    }
}
