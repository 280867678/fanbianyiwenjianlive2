package e.c.a.e;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blmvl.blvl.bean.TagInfoBean;
import com.blmvl.blvl.event.SearchKeyWordEvent;
import com.comod.baselib.view.flow.AutoFlowLayout;
import e.c.a.k.n;
import e.f.a.b.d;
import e.f.a.d.a0;
import h.a.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: SearchNormalTagInfoVHDelegate.java */
/* loaded from: classes.dex */
public class r1 extends d<TagInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8222g;

    /* renamed from: h  reason: collision with root package name */
    public AutoFlowLayout f8223h;

    /* compiled from: SearchNormalTagInfoVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f8224b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, List list2) {
            super(list);
            this.f8224b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                if (!TextUtils.isEmpty(((String) this.f8224b.get(i2)).trim())) {
                    View inflate = LayoutInflater.from(r1.this.b()).inflate(R.layout.item_bg_search_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f8224b.get(i2)).trim()));
                    return inflate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public final void b(View view) {
        this.f8222g = (TextView) view.findViewById(R.id.tv_name_tags);
        this.f8223h = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_search_normal_tag_info;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(TagInfoBean tagInfoBean, int i2) {
        super.a((r1) tagInfoBean, i2);
        if (a0.a(tagInfoBean)) {
            this.f8222g.setText(n.a(tagInfoBean.getName()));
            a(tagInfoBean.getData());
        }
    }

    public final void a(final List<String> list) {
        try {
            this.f8223h.a();
            this.f8223h.setAdapter(new a(list, list));
            this.f8223h.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.e.h
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                public final void a(int i2, View view) {
                    r1.a(list, i2, view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                c.d().a(new SearchKeyWordEvent((String) list.get(i2)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
