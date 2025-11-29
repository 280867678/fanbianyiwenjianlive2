package e.c.a.k;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.CoinRechargeActivity;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.activity.UploadRuleAnswerActivity;
import com.blmvl.blvl.activity.VideoDetailInfoActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.event.CurSelectVideoIdEvent;
import e.f.a.d.m0;
import e.f.a.d.p0;
import e.f.a.d.s;
import h.a.a.c;
import me.pzyhe.gdlrup.R;

/* compiled from: JumpUtil.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    public static u f8596a;

    public static u a() {
        if (f8596a == null) {
            synchronized (u.class) {
                if (f8596a == null) {
                    f8596a = new u();
                }
            }
        }
        return f8596a;
    }

    public void a(Context context, int i2, String str) {
        try {
            if (i2 == 1 || i2 == 5) {
                if (!TextUtils.isEmpty(str)) {
                    p0.a(context, str);
                }
            } else if (i2 == 3 || i2 == 0) {
                if (!TextUtils.isEmpty(str)) {
                    WebViewActivity.a(context, str);
                }
            } else if (i2 == 4) {
                a(context, str);
            } else if (i2 == 6) {
                BuyMemberActivity.a(context);
            } else if (i2 == 7) {
                CoinRechargeActivity.a(context);
            } else if (i2 == 8) {
                r.a(context, Integer.parseInt(str));
            } else {
                m0.c(context, context.getString(R.string.lower_version_tips));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(Context context, String str) {
        a().a(context, Integer.parseInt(str));
    }

    public void a(Context context) {
        if (b0.D().B()) {
            PostVideoActivity.a(context);
        } else {
            s.a(context, UploadRuleAnswerActivity.class);
        }
    }

    public void a(Context context, final int i2) {
        try {
            VideoDetailInfoActivity.a(context);
            new Handler().postDelayed(new Runnable() { // from class: e.c.a.k.e
                @Override // java.lang.Runnable
                public final void run() {
                    c.d().a(new CurSelectVideoIdEvent(i2));
                }
            }, 400L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
