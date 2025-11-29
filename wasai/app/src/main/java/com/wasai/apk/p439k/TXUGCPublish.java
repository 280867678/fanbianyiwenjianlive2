package com.wasai.apk.p439k;

import android.content.Context;
import android.os.Handler;
import com.wasai.apk.p439k.TXUGCPublishTypeDef;
import com.wasai.apk.p439k.p440a.TVCClient;

/* renamed from: com.wasai.apk.k.a */
/* loaded from: classes2.dex */
public class TXUGCPublish {

    /* renamed from: a */
    private Context f23079a;

    /* renamed from: b */
    private Handler f23080b;

    /* renamed from: c */
    private TXUGCPublishTypeDef.AbstractC6075a f23081c;

    /* renamed from: d */
    private boolean f23082d;

    /* renamed from: e */
    private TVCClient f23083e = null;

    /* renamed from: f */
    private String f23084f;

    public TXUGCPublish(Context context, String str) {
        this.f23084f = "";
        this.f23084f = str;
        if (context != null) {
            this.f23079a = context;
            this.f23080b = new Handler(this.f23079a.getMainLooper());
        }
    }

    /* renamed from: a */
    public void m3788a(TXUGCPublishTypeDef.AbstractC6075a aVar) {
        this.f23081c = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m3787a(com.wasai.apk.p439k.TXUGCPublishTypeDef.C6076b r15) {
        /*
            r14 = this;
            boolean r0 = r14.f23082d
            if (r0 == 0) goto L_0x000e
            java.lang.String r15 = "TXVideoPublish"
            java.lang.String r0 = "there is existing publish task"
            android.util.Log.e(r15, r0)
            r15 = 1009(0x3f1, float:1.414E-42)
            return r15
        L_0x000e:
            if (r15 != 0) goto L_0x001a
            java.lang.String r15 = "TXVideoPublish"
            java.lang.String r0 = "publishVideo invalid param"
            android.util.Log.e(r15, r0)
            r15 = 1010(0x3f2, float:1.415E-42)
            return r15
        L_0x001a:
            java.lang.String r0 = r15.f23216a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x002c
            java.lang.String r15 = "TXVideoPublish"
            java.lang.String r0 = "publishVideo invalid UGCSignature"
            android.util.Log.e(r15, r0)
            r15 = 1012(0x3f4, float:1.418E-42)
            return r15
        L_0x002c:
            java.lang.String r0 = r15.f23217b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x003e
            java.lang.String r15 = "TXVideoPublish"
            java.lang.String r0 = "publishVideo invalid videoPath"
            android.util.Log.e(r15, r0)
            r15 = 1013(0x3f5, float:1.42E-42)
            return r15
        L_0x003e:
            r0 = 1
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: Exception -> 0x0057
            java.lang.String r3 = r15.f23217b     // Catch: Exception -> 0x0057
            r2.<init>(r3)     // Catch: Exception -> 0x0057
            boolean r3 = r2.isFile()     // Catch: Exception -> 0x0057
            if (r3 == 0) goto L_0x0055
            boolean r2 = r2.exists()     // Catch: Exception -> 0x0057
            if (r2 == 0) goto L_0x0055
            r2 = 1
            goto L_0x005c
        L_0x0055:
            r2 = 0
            goto L_0x005c
        L_0x0057:
            r2 = move-exception
            r2.printStackTrace()
            r2 = 0
        L_0x005c:
            if (r2 != 0) goto L_0x0061
            r15 = 1014(0x3f6, float:1.421E-42)
            return r15
        L_0x0061:
            java.lang.String r2 = ""
            java.lang.String r3 = r15.f23218c
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x007d
            java.lang.String r2 = r15.f23218c
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            boolean r3 = r3.exists()
            if (r3 != 0) goto L_0x007b
            r15 = 1016(0x3f8, float:1.424E-42)
            return r15
        L_0x007b:
            r6 = r2
            goto L_0x007e
        L_0x007d:
            r6 = r2
        L_0x007e:
            com.wasai.apk.k.a.b r2 = r14.f23083e
            if (r2 != 0) goto L_0x0097
            com.wasai.apk.k.a.b r2 = new com.wasai.apk.k.a.b
            android.content.Context r8 = r14.f23079a
            java.lang.String r9 = r14.f23084f
            java.lang.String r10 = r15.f23216a
            boolean r11 = r15.f23219d
            boolean r12 = r15.f23220e
            r13 = 30
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r14.f23083e = r2
            goto L_0x009c
        L_0x0097:
            java.lang.String r3 = r15.f23216a
            r2.m3762a(r3)
        L_0x009c:
            com.wasai.apk.k.a.e r8 = new com.wasai.apk.k.a.e
            java.lang.String r2 = r15.f23217b
            java.lang.String r3 = r14.m3786a(r2)
            java.lang.String r4 = r15.f23217b
            java.lang.String r5 = r14.m3786a(r6)
            java.lang.String r7 = r15.f23221f
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            com.wasai.apk.k.a.b r15 = r14.f23083e
            com.wasai.apk.k.a$1 r2 = new com.wasai.apk.k.a$1
            r2.<init>()
            int r15 = r15.m3764a(r8, r2)
            if (r15 != 0) goto L_0x00c0
            r14.f23082d = r0
            goto L_0x00c2
        L_0x00c0:
            r14.f23082d = r1
        L_0x00c2:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.p439k.TXUGCPublish.m3787a(com.wasai.apk.k.b$b):int");
    }

    /* renamed from: a */
    private String m3786a(String str) {
        int lastIndexOf;
        if (str == null || str.length() == 0 || (lastIndexOf = str.lastIndexOf(".")) == -1) {
            return "";
        }
        return str.substring(lastIndexOf + 1);
    }
}
