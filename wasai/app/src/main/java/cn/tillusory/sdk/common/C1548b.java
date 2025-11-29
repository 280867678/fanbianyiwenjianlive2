package cn.tillusory.sdk.common;

import android.content.Context;
import cn.tillusory.sdk.C1544a;

/* renamed from: cn.tillusory.sdk.common.b */
/* loaded from: classes.dex */
public class C1548b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.common.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1549a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f7360a;

        RunnableC1549a(Context context) {
            this.f7360a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f7360a;
            C1548b.m17462b(context, "sticker", C1544a.m17474l(context));
            Context context2 = this.f7360a;
            C1548b.m17462b(context2, "gift", C1544a.m17482d(context2));
            Context context3 = this.f7360a;
            C1548b.m17462b(context3, "interaction", C1544a.m17480f(context3));
            Context context4 = this.f7360a;
            C1548b.m17462b(context4, "mask", C1544a.m17478h(context4));
            Context context5 = this.f7360a;
            C1548b.m17462b(context5, "filter", C1544a.m17484b(context5));
            Context context6 = this.f7360a;
            C1548b.m17462b(context6, "greenscreen", C1544a.m17481e(context6));
            Context context7 = this.f7360a;
            C1548b.m17462b(context7, "watermark", C1544a.m17472n(context7));
            Context context8 = this.f7360a;
            C1548b.m17462b(context8, "makeup", C1544a.m17479g(context8));
            Context context9 = this.f7360a;
            C1548b.m17462b(context9, "portrait", C1544a.m17476j(context9));
            Context context10 = this.f7360a;
            C1548b.m17462b(context10, "gesture", C1544a.m17483c(context10));
            Context context11 = this.f7360a;
            C1548b.m17462b(context11, "ultra_beauty", C1544a.m17473m(context11));
        }
    }

    /* renamed from: a */
    public static void m17464a(Context context) {
        m17462b(context, "model", C1544a.m17477i(context));
        m17462b(context, "beauty", C1544a.m17485a(context));
        new Thread(new RunnableC1549a(context)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m17462b(android.content.Context r7, java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.tillusory.sdk.common.C1548b.m17462b(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
