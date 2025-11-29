package d.e.d.b1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;
import java.util.List;

/* compiled from: SearchAdapter.java */
/* loaded from: classes.dex */
public class a extends b<String> {

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f8276e;

    /* compiled from: SearchAdapter.java */
    /* renamed from: d.e.d.b1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0213a {

        /* renamed from: a  reason: collision with root package name */
        TextView f8277a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8278b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8279c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8280d;

        /* renamed from: e  reason: collision with root package name */
        View f8281e;

        /* renamed from: f  reason: collision with root package name */
        View f8282f;

        C0213a() {
        }
    }

    public a(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public void b(View.OnClickListener onClickListener) {
        this.f8276e = onClickListener;
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public int getCount() {
        List<T> list = this.f8638b;
        if (list != 0) {
            return list.size() / 2;
        }
        return 0;
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        C0213a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_search_hotword, (ViewGroup) null);
            aVar = new C0213a();
            aVar.f8277a = (TextView) view.findViewById(R.id.list_item_hotword_a);
            aVar.f8278b = (TextView) view.findViewById(R.id.list_item_hotword_b);
            aVar.f8279c = (TextView) view.findViewById(R.id.list_item_hotword_index_a);
            aVar.f8280d = (TextView) view.findViewById(R.id.list_item_hotword_index_b);
            aVar.f8281e = view.findViewById(R.id.list_item_layout_a);
            aVar.f8282f = view.findViewById(R.id.list_item_layout_b);
            aVar.f8281e.setOnClickListener(this.f8276e);
            aVar.f8282f.setOnClickListener(this.f8276e);
            view.setTag(aVar);
        } else {
            aVar = (C0213a) view.getTag();
        }
        int i3 = i2 * 2;
        int i4 = i3 + 1;
        aVar.f8279c.setText(String.valueOf(i4));
        aVar.f8277a.setText((CharSequence) this.f8638b.get(i3));
        aVar.f8281e.setTag(this.f8638b.get(i3));
        aVar.f8280d.setText(String.valueOf(i3 + 2));
        aVar.f8278b.setText((CharSequence) this.f8638b.get(i4));
        aVar.f8282f.setTag(this.f8638b.get(i4));
        return view;
    }
}
