package d.e.d.y0;

import a.b.a.g0;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.e;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import java.util.HashMap;

/* compiled from: ChatAdapter.java */
/* loaded from: classes.dex */
class b extends d.e.d.h1.b<e> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f9259f = "ChatAdapter";

    /* renamed from: e  reason: collision with root package name */
    private HashMap<Integer, String> f9260e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ChatAdapter.java */
    /* renamed from: d.e.d.y0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0271b {

        /* renamed from: a  reason: collision with root package name */
        int f9261a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f9262b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9263c;

        /* renamed from: d  reason: collision with root package name */
        TextView f9264d;

        private C0271b() {
        }
    }

    b(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f9260e = new HashMap<>();
    }

    @g0
    private View a(ViewGroup viewGroup, C0271b bVar, int i2) {
        View inflate = this.f8639c.getLayoutInflater().inflate(i2, viewGroup, false);
        bVar.f9262b = (ImageView) inflate.findViewById(R.id.chat_user_icon);
        bVar.f9263c = (TextView) inflate.findViewById(R.id.chat_content);
        bVar.f9264d = (TextView) inflate.findViewById(R.id.chat_time);
        inflate.setTag(bVar);
        return inflate;
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        C0271b bVar;
        e item = getItem(i2);
        int i3 = q.k().c() == item.f3612a ? R.layout.list_item_chat_send : R.layout.list_item_chat_receive;
        if (view == null) {
            bVar = new C0271b();
            bVar.f9261a = i3;
            view2 = a(viewGroup, bVar, i3);
        } else {
            C0271b bVar2 = (C0271b) view.getTag();
            if (bVar2.f9261a != i3) {
                bVar = new C0271b();
                bVar.f9261a = i3;
                view2 = a(viewGroup, bVar, i3);
            } else {
                view2 = view;
                bVar = bVar2;
            }
        }
        a(bVar, item);
        return view2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(FragmentActivity fragmentActivity, HashMap<Integer, String> hashMap) {
        super(fragmentActivity);
        this.f9260e = hashMap;
    }

    private void a(C0271b bVar, e eVar) {
        bVar.f9263c.setText(eVar.f3614c);
        if (!k0.e(this.f9260e.get(Integer.valueOf(eVar.f3612a)))) {
            com.duoduo.util.u0.b.c(this.f9260e.get(Integer.valueOf(eVar.f3612a)), bVar.f9262b, R.drawable.default_user);
        } else {
            bVar.f9262b.setImageResource(R.drawable.default_user);
        }
        bVar.f9262b.setTag(R.id.tag, eVar);
        if (eVar.f3615d) {
            bVar.f9264d.setVisibility(0);
            bVar.f9264d.setText(t.d(eVar.f3613b));
            return;
        }
        bVar.f9264d.setVisibility(8);
    }
}
