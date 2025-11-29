package cn.jiguang.p105bk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p111bq.C1149c;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p115e.C1177a;
import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bk.a */
/* loaded from: classes.dex */
public class C1119a {
    /* renamed from: a */
    public static Pair<C1121c, ByteBuffer> m19857a(Context context, byte[] bArr, String str) {
        ByteBuffer wrap;
        if (bArr.length < 20) {
            C1037c.m20336h("JCommands", "Error: received body-length short than common head-length, return null");
            return null;
        }
        byte[] bArr2 = new byte[20];
        System.arraycopy(bArr, 0, bArr2, 0, 20);
        C1121c cVar = new C1121c(false, bArr2);
        C1037c.m20344c("JCommands", "parsed head - " + cVar.toString());
        int i = cVar.f5890a - 20;
        if (i < 0) {
            C1037c.m20336h("JCommands", "Error: totalBytes length error with no encrypted, return null");
            return null;
        }
        C1037c.m20348a("JCommands", "body size:" + i);
        if (TextUtils.isEmpty(str)) {
            str = C1120b.m19850a(context);
        }
        byte[] bArr3 = new byte[i];
        System.arraycopy(bArr, 20, bArr3, 0, i);
        C1037c.m20344c("JCommands", "decode algorithm:" + ((int) cVar.f5893d) + ", pwd:" + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                wrap = ByteBuffer.wrap(cVar.f5893d == 2 ? new C1149c().m19743b(bArr3, str) : C1150d.m19729a(bArr3, str, str.substring(0, 16), false));
            } catch (Exception e) {
                C1037c.m20344c("JCommands", "decryptBytes error:" + e.getMessage());
                return null;
            }
        } else {
            System.arraycopy(bArr, 20, bArr3, 0, i);
            wrap = ByteBuffer.wrap(bArr3);
        }
        return new Pair<>(cVar, wrap);
    }

    /* renamed from: a */
    public static boolean m19858a(Context context, byte[] bArr) {
        try {
            Pair<C1121c, ByteBuffer> a = m19857a(context, bArr, "");
            if (a == null) {
                return false;
            }
            long f = C1170a.m19587f(context);
            long j = ((C1121c) a.first).f5896g;
            C1037c.m20344c("JCommands", "uid:" + f + ",msgUid:" + j + ",cmd:" + ((C1121c) a.first).f5892c);
            if (f == 0 || j == 0 || f == j) {
                C1099b.m19994a().m19990a(context, (C1121c) a.first, (ByteBuffer) a.second);
                return true;
            }
            C1037c.m20344c("JCommands", "recv other app msg");
            C1177a.m19532b().m19541a(context, j, bArr);
            return true;
        } catch (Throwable th) {
            C1037c.m20336h("JCommands", "dispatchMessage error:" + th.getMessage());
            return false;
        }
    }
}
