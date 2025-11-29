package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.PromoteMethodItem;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.m1 */
/* loaded from: classes.dex */
public class PromoteMethodVHDelegate extends VHDelegateImpl<PromoteMethodItem> {

    /* renamed from: g */
    public TextView f12515g;

    /* renamed from: h */
    public TextView f12516h;

    /* renamed from: i */
    public TextView f12517i;

    /* renamed from: j */
    public ImageView f12518j;

    /* renamed from: k */
    public ImageView f12519k;

    /* renamed from: l */
    public ImageView f12520l;

    /* renamed from: m */
    public ImageView f12521m;

    /* renamed from: n */
    public LinearLayout f12522n;

    /* renamed from: b */
    public final void m10070b(View view) {
        this.f12515g = (TextView) view.findViewById(R.id.tv_no);
        this.f12516h = (TextView) view.findViewById(R.id.tv_title);
        this.f12517i = (TextView) view.findViewById(R.id.tv_desc);
        this.f12518j = (ImageView) view.findViewById(R.id.img_app_icons_4);
        this.f12519k = (ImageView) view.findViewById(R.id.img_app_icons_3);
        this.f12520l = (ImageView) view.findViewById(R.id.img_app_icons_2);
        this.f12521m = (ImageView) view.findViewById(R.id.img_app_icons_1);
        this.f12522n = (LinearLayout) view.findViewById(R.id.layout_app_icons);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_promote_method;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10070b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(PromoteMethodItem promoteMethodItem, int i) {
        super.mo9233a((PromoteMethodVHDelegate) promoteMethodItem, i);
        try {
            this.f12515g.setText(String.valueOf(i + 1));
            if (promoteMethodItem != null) {
                this.f12516h.setText(promoteMethodItem.getTitle());
                this.f12517i.setText(promoteMethodItem.getDesc());
                if (!promoteMethodItem.getIcons().isEmpty()) {
                    this.f12522n.setVisibility(0);
                    if (promoteMethodItem.getIcons().size() > 0) {
                        this.f12521m.setVisibility(0);
                        this.f12521m.setImageResource(promoteMethodItem.getIcons().get(0).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 1) {
                        this.f12520l.setVisibility(0);
                        this.f12520l.setImageResource(promoteMethodItem.getIcons().get(1).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 2) {
                        this.f12519k.setVisibility(0);
                        this.f12519k.setImageResource(promoteMethodItem.getIcons().get(2).intValue());
                    }
                    if (promoteMethodItem.getIcons().size() > 3) {
                        this.f12518j.setVisibility(0);
                        this.f12518j.setImageResource(promoteMethodItem.getIcons().get(3).intValue());
                        return;
                    }
                    return;
                }
                this.f12522n.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
