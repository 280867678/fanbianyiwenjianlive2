package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.GameBean;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.GameJumpUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.WordUtil;

/* renamed from: e.c.a.e.e1 */
/* loaded from: classes.dex */
public class MoreGameItemVHDelegate extends VHDelegateImpl<GameBean> {

    /* renamed from: g */
    public ImageView f12379g;

    /* renamed from: h */
    public TextView f12380h;

    /* renamed from: b */
    public final void m10141b(View view) {
        this.f12379g = (ImageView) view.findViewById(R.id.img_game);
        this.f12380h = (TextView) view.findViewById(R.id.tv_game);
        ViewGroup.LayoutParams layoutParams = this.f12379g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((ScreenUtil.m9202b(AppContext.m21299a()) - (DpUtil.m9101a(m9232b(), 12) * 3)) / 2) * 10) / 16;
        this.f12379g.setLayoutParams(layoutParams);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_more_game;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10141b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, GameBean gameBean, int i) {
        super.mo9235a(view, (View) gameBean, i);
        if (ObjUtil.m9224a(gameBean)) {
            GameJumpUtil.m9432a(m9232b(), gameBean.getId());
            m10143a(gameBean);
        }
    }

    /* renamed from: a */
    public final void m10143a(GameBean gameBean) {
        try {
            String m = SpUtil.m9573D().m9527m();
            List arrayList = new ArrayList();
            if (!TextUtils.isEmpty(m)) {
                arrayList = JSON.parseArray(m, GameBean.class);
            }
            if (ListUtil.m9075b(arrayList)) {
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
            SpUtil.m9573D().m9541f(JSON.toJSONString(arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameBean gameBean, int i) {
        super.mo9233a((MoreGameItemVHDelegate) gameBean, i);
        if (ObjUtil.m9224a(gameBean)) {
            this.f12380h.setText(WordUtil.m9084a(gameBean.getName()));
            ImgLoader.m9424b(WordUtil.m9084a(gameBean.getIcons()), this.f12379g, (int) R.drawable.bg_cover_default_horizontal);
        }
    }
}
