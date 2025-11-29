package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import com.blmvl.blvl.bean.VideoDailyMoreInfoBean;
import com.comod.baselib.view.CustomTextView;
import java.text.SimpleDateFormat;
import java.util.Locale;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.n2 */
/* loaded from: classes.dex */
public class VideoDailyMoreTitleVHDelegate extends VHDelegateImpl<VideoDailyMoreInfoBean> {

    /* renamed from: g */
    public CustomTextView f12528g;

    /* renamed from: b */
    public final void m10065b(View view) {
        this.f12528g = (CustomTextView) view.findViewById(R.id.tv_title);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_daily_more_title;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10065b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoDailyMoreInfoBean videoDailyMoreInfoBean, int i) {
        super.mo9233a((VideoDailyMoreTitleVHDelegate) videoDailyMoreInfoBean, i);
        if (videoDailyMoreInfoBean != null) {
            try {
                if (!TextUtils.isEmpty(videoDailyMoreInfoBean.getDay())) {
                    this.f12528g.setText(String.format("%s推薦", new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(videoDailyMoreInfoBean.getDay()))));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
