package cn.jiguang.p112c;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p096bb.C1027b;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p103bi.C1114k;
import cn.jiguang.p115e.C1177a;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: cn.jiguang.c.a */
/* loaded from: classes.dex */
public class C1151a extends JDispatchAction {
    /* renamed from: a */
    private static JSONObject m19722a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            ByteBuffer wrap = ByteBuffer.wrap(byteBuffer.array());
            wrap.getLong();
            byte[] bArr = new byte[wrap.getShort()];
            wrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            C1037c.m20344c("JCoreDispatchAction", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            C1037c.m20337g("JCoreDispatchAction", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private void m19724a(Context context, long j, int i, ByteBuffer byteBuffer) {
        if (i == 19) {
            C1106h.m19962a().m19959a(context, "tcp_a18", null);
        } else if (i == 30 || i == 32) {
            C1177a.m19532b().m19543a(context, 0, i);
        } else {
            switch (i) {
                case 25:
                    m19723a(context, byteBuffer);
                    return;
                case 26:
                    if (byteBuffer != null) {
                        short s = byteBuffer.getShort();
                        if (s == 0) {
                            C1114k.m19883a().m19881a(context, j);
                            return;
                        } else {
                            C1114k.m19883a().m19880a(context, j, s);
                            return;
                        }
                    } else {
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    private void m19723a(Context context, ByteBuffer byteBuffer) {
        JSONObject a = m19722a(byteBuffer);
        if (a != null) {
            try {
                int optInt = a.optInt("cmd");
                JSONObject optJSONObject = a.optJSONObject("content");
                String jSONObject = optJSONObject != null ? optJSONObject.toString() : "";
                C1037c.m20344c("JCoreDispatchAction", "deal command, cmd: " + optInt + ", content: " + jSONObject);
                if (optInt == 75) {
                    C1106h.m19962a().m19953a(optJSONObject);
                } else if (optInt == 80) {
                    C1027b.m20406a(context, optJSONObject);
                }
                Bundle bundle = new Bundle();
                bundle.putByteArray("RESPONSE_BODY", byteBuffer.array());
                C1102e.m19972a(context, "cmd", bundle);
            } catch (Throwable th) {
                C1037c.m20337g("JCoreDispatchAction", "deal command failed, " + th.getMessage());
            }
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void dispatchMessage(Context context, String str, int i, int i2, long j, long j2, ByteBuffer byteBuffer) {
        try {
            m19724a(context, j2, i, byteBuffer);
        } catch (Throwable th) {
            C1037c.m20337g("JCoreDispatchAction", "dispatchMessage failed:" + th.getMessage());
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLogPriority(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLoginFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegPriority(String str) {
        return (short) 3;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getReportVersionKey(String str) {
        return "core_sdk_ver";
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getSdkVersion(String str) {
        return C0909a.f5192b;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getUserCtrlProperty(String str) {
        return (short) 6;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void handleMessage(Context context, String str, Object obj) {
    }

    @Override // cn.jiguang.api.JDispatchAction
    public boolean isSupportedCMD(String str, int i) {
        return i == 0 || i == 1 || i == 19 || i == 25 || i == 26 || i == 30 || i == 32;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void onActionRun(Context context, String str, String str2, Bundle bundle) {
        if (bundle != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                if (str2.equals("asm")) {
                    C1177a.m19532b().m19539a(context, bundle);
                } else if (str2.equals("asmr")) {
                    C1177a.m19532b().m19530b(context, bundle);
                } else if (str2.equals("lbsenable")) {
                    C1102e.m19972a(context, str2, bundle);
                    if (bundle != null) {
                        C1193b.m19321a(context, C1192a.m19388C().m19365a((C1192a<Boolean>) Boolean.valueOf(bundle.getBoolean("enable"))));
                    }
                } else if (str2.equals("lbsforenry")) {
                    long j = bundle.getLong("forenry");
                    C1037c.m20344c("JCoreDispatchAction", "setLbsPermissionDialogShieldDelay=" + j);
                    if (((Long) C1193b.m19325a(context, C1192a.m19390A())).longValue() <= 0) {
                        C1193b.m19321a(context, C1192a.m19390A().m19365a((C1192a<Long>) Long.valueOf(System.currentTimeMillis())));
                    }
                    C1192a[] aVarArr = new C1192a[1];
                    aVarArr[0] = C1192a.m19389B().m19365a((C1192a<Long>) (j > 0 ? Long.valueOf(j) : null));
                    C1193b.m19321a(context, aVarArr);
                } else {
                    if (!str2.equals("notification_state") && !str2.equals("old_cmd") && !str2.equals("user_present") && !str2.equals("set_wake_enable")) {
                        return;
                    }
                    C1102e.m19972a(context, str2, bundle);
                }
            } catch (Throwable th) {
                C1037c.m20337g("JCoreDispatchAction", "onActionRun failed:" + th.getMessage());
            }
        }
    }
}
