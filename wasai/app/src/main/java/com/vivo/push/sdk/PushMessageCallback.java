package com.vivo.push.sdk;

import android.content.Context;
import com.vivo.push.p423f.UPSNotificationMessage;
import com.vivo.push.p423f.UnvarnishedMessage;
import java.util.List;

/* renamed from: com.vivo.push.sdk.a */
/* loaded from: classes2.dex */
public interface PushMessageCallback {
    /* renamed from: a */
    void m5055a(Context context, int i, String str);

    /* renamed from: a */
    void m5054a(Context context, int i, List<String> list, String str);

    /* renamed from: a */
    void m5053a(Context context, int i, List<String> list, List<String> list2, String str);

    /* renamed from: a */
    void m5051a(Context context, UnvarnishedMessage cVar);

    /* renamed from: a */
    void m5050a(Context context, String str);

    /* renamed from: a */
    void m5049a(Context context, String str, int i, boolean z);

    /* renamed from: a */
    boolean m5056a(Context context);

    /* renamed from: a */
    boolean m5052a(Context context, UPSNotificationMessage bVar);

    /* renamed from: b */
    void m5048b(Context context, int i, String str);

    /* renamed from: b */
    void m5047b(Context context, int i, List<String> list, List<String> list2, String str);

    /* renamed from: c */
    void m5046c(Context context, int i, String str);

    /* renamed from: c */
    void m5045c(Context context, int i, List<String> list, List<String> list2, String str);

    /* renamed from: d */
    void m5044d(Context context, int i, List<String> list, List<String> list2, String str);
}
