package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsReaderView;
import com.xiaomi.p445b.p446a.C16666b;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p446a.C16668d;
import com.xiaomi.p445b.p447b.C16670a;

/* renamed from: com.xiaomi.push.dr */
/* loaded from: classes2.dex */
public class C16905dr {

    /* renamed from: a */
    private static volatile C16905dr f53089a;

    /* renamed from: b */
    private Context f53090b;

    private C16905dr(Context context) {
        this.f53090b = context;
    }

    /* renamed from: a */
    public static C16905dr m20798a(Context context) {
        if (f53089a == null) {
            synchronized (C16905dr.class) {
                if (f53089a == null) {
                    f53089a = new C16905dr(context);
                }
            }
        }
        return f53089a;
    }

    /* renamed from: a */
    private void m20797a(C16668d dVar) {
        if (dVar instanceof C16667c) {
            C16670a.m21975a(this.f53090b, (C16667c) dVar);
        } else if (dVar instanceof C16666b) {
            C16670a.m21976a(this.f53090b, (C16666b) dVar);
        }
    }

    /* renamed from: a */
    public void m20796a(String str, int i, long j, long j2) {
        if (i >= 0 && j2 >= 0 && j > 0) {
            C16667c a = C16903dq.m20812a(this.f53090b, i, j, j2);
            a.m21984a(str);
            a.m21982b("3_8_5");
            m20797a(a);
        }
    }

    /* renamed from: a */
    public void m20795a(String str, Intent intent, int i, String str2) {
        if (intent != null) {
            m20793a(str, C16903dq.m20814a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), i, System.currentTimeMillis(), str2);
        }
    }

    /* renamed from: a */
    public void m20794a(String str, Intent intent, String str2) {
        if (intent != null) {
            m20793a(str, C16903dq.m20814a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), TbsReaderView.ReaderCallback.HIDDEN_BAR, System.currentTimeMillis(), str2);
        }
    }

    /* renamed from: a */
    public void m20793a(String str, String str2, String str3, int i, long j, String str4) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            C16666b a = C16903dq.m20808a(this.f53090b, str2, str3, i, j, str4);
            a.m21984a(str);
            a.m21982b("3_8_5");
            m20797a(a);
        }
    }

    /* renamed from: a */
    public void m20792a(String str, String str2, String str3, int i, String str4) {
        m20793a(str, str2, str3, i, System.currentTimeMillis(), str4);
    }

    /* renamed from: a */
    public void m20791a(String str, String str2, String str3, String str4) {
        m20793a(str, str2, str3, TbsReaderView.ReaderCallback.SHOW_BAR, System.currentTimeMillis(), str4);
    }

    /* renamed from: b */
    public void m20790b(String str, String str2, String str3, String str4) {
        m20793a(str, str2, str3, TbsReaderView.ReaderCallback.HIDDEN_BAR, System.currentTimeMillis(), str4);
    }

    /* renamed from: c */
    public void m20789c(String str, String str2, String str3, String str4) {
        m20793a(str, str2, str3, 4002, System.currentTimeMillis(), str4);
    }
}
