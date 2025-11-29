package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import com.blmvl.blvl.bean.VideoDailyMoreInfoBean;
import com.comod.baselib.view.CustomTextView;
import e.f.a.b.d;
import java.text.SimpleDateFormat;
import java.util.Locale;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoDailyMoreTitleVHDelegate.java */
/* loaded from: classes.dex */
public class n2 extends d<VideoDailyMoreInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8190g;

    public final void b(View view) {
        this.f8190g = (CustomTextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_daily_more_title;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoDailyMoreInfoBean videoDailyMoreInfoBean, int i2) {
        super.a((n2) videoDailyMoreInfoBean, i2);
        if (videoDailyMoreInfoBean != null) {
            try {
                if (!TextUtils.isEmpty(videoDailyMoreInfoBean.getDay())) {
                    this.f8190g.setText(String.format("%s推薦", new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(videoDailyMoreInfoBean.getDay()))));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
