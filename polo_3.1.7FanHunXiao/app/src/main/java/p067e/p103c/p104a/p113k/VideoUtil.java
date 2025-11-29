package p067e.p103c.p104a.p113k;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import java.util.List;

/* renamed from: e.c.a.k.g0 */
/* loaded from: classes.dex */
public class VideoUtil {
    /* renamed from: a */
    public static List<VideoBean> m9498a() {
        try {
            String s = SpUtil.m9573D().m9521s();
            if (!TextUtils.isEmpty(s)) {
                return JSON.parseArray(s, VideoBean.class);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
