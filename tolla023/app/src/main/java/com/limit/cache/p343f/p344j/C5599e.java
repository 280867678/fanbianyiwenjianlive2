package com.limit.cache.p343f.p344j;

import android.widget.ImageView;
import android.widget.TextView;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p341d.C5479l;
import com.p490wr.p491xf0493707.R;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.C8162c;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.f.j.e */
/* loaded from: classes.dex */
public final class C5599e {

    /* renamed from: a */
    public static final C5599e f23422a = new C5599e();

    private C5599e() {
    }

    /* renamed from: a */
    public final int m7835a() {
        HashMap<Integer, ReceiptItemBean> m7809e = C5603h.f23433a.m7809e();
        int i = 0;
        if (m7809e != null) {
            for (Map.Entry<Integer, ReceiptItemBean> entry : m7809e.entrySet()) {
                i += entry.getValue().getNo_read();
            }
        }
        return i;
    }

    /* renamed from: b */
    public final void m7834b(int i) {
        C5603h c5603h = C5603h.f23433a;
        HashMap<Integer, ReceiptItemBean> m7809e = c5603h.m7809e();
        ReceiptItemBean receiptItemBean = m7809e == null ? null : m7809e.get(Integer.valueOf(i));
        if (receiptItemBean != null) {
            receiptItemBean.setNo_read(0);
        }
        C5479l.f23177a.m8271G(c5603h.m7809e());
    }

    /* renamed from: c */
    public final ReceiptItemBean m7833c(ReceiptItemBean receiptItemBean) {
        if (receiptItemBean != null) {
            C5603h c5603h = C5603h.f23433a;
            HashMap<Integer, ReceiptItemBean> m7809e = c5603h.m7809e();
            if (m7809e != null) {
                m7809e.put(Integer.valueOf(receiptItemBean.getFrom_id()), receiptItemBean);
            }
            C5479l.f23177a.m8271G(c5603h.m7809e());
            C8162c.m177c().m168l(new ChatMessageEvent(receiptItemBean));
        }
        return receiptItemBean;
    }

    /* renamed from: d */
    public final void m7832d(ImageView imageView, int i) {
        int i2;
        C7603l.m1980e(imageView, "ivSex");
        if (i == 1) {
            imageView.setImageResource(R.drawable.icon_sex_male);
            i2 = -16776961;
        } else if (i != 2) {
            imageView.setVisibility(8);
            return;
        } else {
            imageView.setImageResource(R.drawable.icon_sex_woman);
            i2 = -65536;
        }
        imageView.setColorFilter(i2);
        imageView.setVisibility(0);
    }

    /* renamed from: e */
    public final void m7831e(TextView textView, Integer num) {
        String num2 = num != null ? num.intValue() > 99 ? "99+" : num.toString() : "";
        if (textView != null) {
            textView.setText(num2);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility((num != null && num.intValue() == 0) ? 8 : 0);
    }
}
