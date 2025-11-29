package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.PromoteMethodItem;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: PromoteMethodVHDelegate.java */
/* loaded from: classes.dex */
public class m1 extends d<PromoteMethodItem> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8182g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8183h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8184i;
    public ImageView j;
    public ImageView k;
    public ImageView l;
    public ImageView m;
    public LinearLayout n;

    public final void b(View view) {
        this.f8182g = (TextView) view.findViewById(R.id.tv_no);
        this.f8183h = (TextView) view.findViewById(R.id.tv_title);
        this.f8184i = (TextView) view.findViewById(R.id.tv_desc);
        this.j = (ImageView) view.findViewById(R.id.img_app_icons_4);
        this.k = (ImageView) view.findViewById(R.id.img_app_icons_3);
        this.l = (ImageView) view.findViewById(R.id.img_app_icons_2);
        this.m = (ImageView) view.findViewById(R.id.img_app_icons_1);
        this.n = (LinearLayout) view.findViewById(R.id.layout_app_icons);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_promote_method;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(PromoteMethodItem promoteMethodItem, int i2) {
        super.a((m1) promoteMethodItem, i2);
        try {
            this.f8182g.setText(String.valueOf(i2 + 1));
            if (promoteMethodItem != null) {
                this.f8183h.setText(promoteMethodItem.getTitle());
                this.f8184i.setText(promoteMethodItem.getDesc());
                if (!promoteMethodItem.getIcons().isEmpty()) {
                    this.n.setVisibility(0);
                    if (promoteMethodItem.getIcons().size() > 0) {
                        this.m.setVisibility(0);
                        this.m.setImageResource(promoteMethodItem.getIcons().get(0).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 1) {
                        this.l.setVisibility(0);
                        this.l.setImageResource(promoteMethodItem.getIcons().get(1).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 2) {
                        this.k.setVisibility(0);
                        this.k.setImageResource(promoteMethodItem.getIcons().get(2).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 3) {
                        this.j.setVisibility(0);
                        this.j.setImageResource(promoteMethodItem.getIcons().get(3).intValue());
                        return;
                    }
                    return;
                }
                this.n.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
