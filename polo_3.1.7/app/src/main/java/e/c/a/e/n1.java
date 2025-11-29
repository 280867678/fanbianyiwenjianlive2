package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.RechargeCoinHintBean;
import com.tencent.qcloud.core.util.IOUtils;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: RechargeCoinHintVHDelegate.java */
/* loaded from: classes.dex */
public class n1 extends d<RechargeCoinHintBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8189g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_buy_coin_hint;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            this.f8189g = (TextView) view.findViewById(R.id.tv_content);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(RechargeCoinHintBean rechargeCoinHintBean, int i2) {
        super.a((n1) rechargeCoinHintBean, i2);
        if (rechargeCoinHintBean != null) {
            try {
                if (!TextUtils.isEmpty(rechargeCoinHintBean.getContent())) {
                    this.f8189g.setText(rechargeCoinHintBean.getContent().replaceAll("##", IOUtils.LINE_SEPARATOR_UNIX));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
