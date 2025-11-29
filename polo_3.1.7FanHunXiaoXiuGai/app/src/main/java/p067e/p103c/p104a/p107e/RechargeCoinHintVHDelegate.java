package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.RechargeCoinHintBean;
import com.tencent.qcloud.core.util.IOUtils;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.n1 */
/* loaded from: classes.dex */
public class RechargeCoinHintVHDelegate extends VHDelegateImpl<RechargeCoinHintBean> {

    /* renamed from: g */
    public TextView f12527g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_buy_coin_hint;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        try {
            this.f12527g = (TextView) view.findViewById(R.id.tv_content);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(RechargeCoinHintBean rechargeCoinHintBean, int i) {
        super.mo9233a((RechargeCoinHintVHDelegate) rechargeCoinHintBean, i);
        if (rechargeCoinHintBean != null) {
            try {
                if (!TextUtils.isEmpty(rechargeCoinHintBean.getContent())) {
                    this.f12527g.setText(rechargeCoinHintBean.getContent().replaceAll("##", IOUtils.LINE_SEPARATOR_UNIX));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
