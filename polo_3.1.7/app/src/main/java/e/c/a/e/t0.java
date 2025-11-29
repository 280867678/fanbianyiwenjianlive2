package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoIncomeDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: IncomeDetailVHDelegate.java */
/* loaded from: classes.dex */
public class t0 extends d<VideoIncomeDetailBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8241g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8242h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8243i;
    public CustomTextView j;

    public final void b(View view) {
        this.f8241g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8242h = (TextView) view.findViewById(R.id.tv_info);
        this.f8243i = (TextView) view.findViewById(R.id.tv_date);
        this.j = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_income_detail;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoIncomeDetailBean videoIncomeDetailBean, int i2) {
        super.a((t0) videoIncomeDetailBean, i2);
        if (videoIncomeDetailBean != null) {
            try {
                this.f8243i.setText(n.a(videoIncomeDetailBean.getAdd_time_str()));
                if (videoIncomeDetailBean.getWith_user() != null) {
                    s.b(b(), n.a(videoIncomeDetailBean.getWith_user().getAvatar_url()), this.f8241g);
                }
                this.j.setText(String.format("+%s%s", String.valueOf(videoIncomeDetailBean.getTotalcoin()), "菠蘿幣"));
                if (videoIncomeDetailBean.getWith_user() == null) {
                    this.f8242h.setText("");
                } else if (TextUtils.isEmpty(videoIncomeDetailBean.getAction()) || !videoIncomeDetailBean.getAction().equals("buymv")) {
                    this.f8242h.setText("");
                } else {
                    this.f8242h.setText(String.format("%s·購買了視頻", n.a(videoIncomeDetailBean.getWith_user().getNickname())));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
