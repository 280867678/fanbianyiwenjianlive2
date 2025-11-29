package d.e.d;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.c;
import com.duoduo.dj.App;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;

/* compiled from: CategoryListAdapter.java */
/* loaded from: classes.dex */
public class f extends b<c> {

    /* renamed from: e  reason: collision with root package name */
    private static int f8399e = android.support.v4.content.c.a((Context) App.d(), (int) R.color.category_item_bg_light);

    /* renamed from: f  reason: collision with root package name */
    private static int f8400f = android.support.v4.content.c.a((Context) App.d(), (int) R.color.category_item_bg_dark);

    /* compiled from: CategoryListAdapter.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        TextView f8401a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8402b;

        a() {
        }
    }

    public f(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_category, viewGroup, false);
            aVar = new a();
            aVar.f8401a = (TextView) view.findViewById(R.id.tv_name);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.f8401a.setText(getItem(i2).f3606b);
        if ((i2 + 1) % 4 < 2) {
            view.setBackgroundColor(f8399e);
        } else {
            view.setBackgroundColor(f8400f);
        }
        return view;
    }
}
