package e.c.a.e;

import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.list.BaseListViewAdapter;
import e.f.a.b.d;
import e.f.a.d.e0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: CreateVideoCollectAddVHDelegate.java */
/* loaded from: classes.dex */
public class a0 extends d {
    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            ViewGroup.LayoutParams layoutParams = f().getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = ((((e0.b(b()) - (n.a(b(), 12) * 3)) / 2) * 9) / 16) + n.a(b(), 20);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_create_video_collect_add;
    }

    @Override // e.f.a.b.d
    public void a(BaseListViewAdapter.c cVar, int i2) {
        super.a((a0) cVar, i2);
    }
}
