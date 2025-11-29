package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.GameBean;
import e.c.a.k.b0;
import e.c.a.k.r;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.q0;
import e.f.a.d.v;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: MoreGameItemVHDelegate.java */
/* loaded from: classes.dex */
public class e1 extends d<GameBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8100g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8101h;

    public final void b(View view) {
        this.f8100g = (ImageView) view.findViewById(R.id.img_game);
        this.f8101h = (TextView) view.findViewById(R.id.tv_game);
        ViewGroup.LayoutParams layoutParams = this.f8100g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((e0.b(AppContext.a()) - (n.a(b(), 12) * 3)) / 2) * 10) / 16;
        this.f8100g.setLayoutParams(layoutParams);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_more_game;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(View view, GameBean gameBean, int i2) {
        super.a(view, (View) gameBean, i2);
        if (a0.a(gameBean)) {
            r.a(b(), gameBean.getId());
            a(gameBean);
        }
    }

    public final void a(GameBean gameBean) {
        try {
            String m = b0.D().m();
            List arrayList = new ArrayList();
            if (!TextUtils.isEmpty(m)) {
                arrayList = JSON.parseArray(m, GameBean.class);
            }
            if (v.b(arrayList)) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    GameBean gameBean2 = (GameBean) arrayList.get(size);
                    if (gameBean2 != null && gameBean2.getId() == gameBean.getId()) {
                        arrayList.remove(size);
                    }
                }
            }
            arrayList.add(0, gameBean);
            if (arrayList.size() > 2) {
                arrayList = arrayList.subList(0, 2);
            }
            b0.D().f(JSON.toJSONString(arrayList));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(GameBean gameBean, int i2) {
        super.a((e1) gameBean, i2);
        if (a0.a(gameBean)) {
            this.f8101h.setText(q0.a(gameBean.getName()));
            s.b(q0.a(gameBean.getIcons()), this.f8100g, (int) R.drawable.bg_cover_default_horizontal);
        }
    }
}
