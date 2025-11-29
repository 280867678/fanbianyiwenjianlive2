package d.l.c;

import android.text.TextUtils;
import com.bytedance.embedapplog.GameReportHelper;

/* loaded from: classes.dex */
public enum g4 {
    COMMAND_REGISTER(GameReportHelper.REGISTER),
    COMMAND_UNREGISTER("unregister"),
    COMMAND_SET_ALIAS("set-alias"),
    COMMAND_UNSET_ALIAS("unset-alias"),
    COMMAND_SET_ACCOUNT("set-account"),
    COMMAND_UNSET_ACCOUNT("unset-account"),
    COMMAND_SUBSCRIBE_TOPIC("subscribe-topic"),
    COMMAND_UNSUBSCRIBE_TOPIC("unsubscibe-topic"),
    COMMAND_SET_ACCEPT_TIME("accept-time"),
    COMMAND_CHK_VDEVID("check-vdeviceid");
    

    /* renamed from: k  reason: collision with root package name */
    public final String f10245k;

    g4(String str) {
        this.f10245k = str;
    }

    public static int a(String str) {
        g4[] values;
        int i2 = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (g4 g4Var : values()) {
            if (g4Var.f10245k.equals(str)) {
                i2 = z3.a(g4Var);
            }
        }
        return i2;
    }
}
