package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import com.blmvl.blvl.bean.GameBean;
import e.c.a.k.r;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: HotGameItemVHDelegate.java */
/* loaded from: classes.dex */
public class p0 extends d<GameBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8201g;

    public final void b(View view) {
        this.f8201g = (ImageView) view.findViewById(R.id.img_game);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_hot_game;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(View view, GameBean gameBean, int i2) {
        super.a(view, (View) gameBean, i2);
        r.a(b(), gameBean.getId());
    }

    public void a(GameBean gameBean, int i2) {
        super.a((p0) gameBean, i2);
        if (a0.a(gameBean)) {
            s.b(q0.a(gameBean.getIcons()), this.f8201g, (int) R.drawable.bg_cover_default);
        }
    }
}
