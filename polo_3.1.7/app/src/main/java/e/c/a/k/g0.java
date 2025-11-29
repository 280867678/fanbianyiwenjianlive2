package e.c.a.k;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import java.util.List;

/* compiled from: VideoUtil.java */
/* loaded from: classes.dex */
public class g0 {
    public static List<VideoBean> a() {
        try {
            String s = b0.D().s();
            if (!TextUtils.isEmpty(s)) {
                return JSON.parseArray(s, VideoBean.class);
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
