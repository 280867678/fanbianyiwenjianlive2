package com.bytedance.sdk.openadsdk.downloadnew.a;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a.b.b;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.c.d;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DMLibWebManager.java */
/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f3023a;

    /* renamed from: b  reason: collision with root package name */
    private String f3024b;

    /* renamed from: c  reason: collision with root package name */
    private String f3025c;

    /* renamed from: d  reason: collision with root package name */
    private AtomicBoolean f3026d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private d f3027e;

    public c(Context context, String str, String str2) {
        this.f3023a = new WeakReference<>(context);
        this.f3024b = str;
        this.f3025c = str2;
        this.f3027e = b.a(str, str2).a();
        a();
    }

    private Context l() {
        WeakReference<Context> weakReference = this.f3023a;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f3023a.get();
    }

    private synchronized void m() {
        if (this.f3026d.get()) {
            this.f3026d.set(false);
            d.c().a(this.f3024b, hashCode());
        }
    }

    private synchronized void n() {
        this.f3026d.get();
        this.f3026d.set(true);
        d.c().a(l(), hashCode(), null, this.f3027e);
    }

    /* renamed from: ًًًًٌٌٍََُِِِّْْْٕٕٕٜٕٟٟٖٜٜ٘ٝٓٔٝٓٚٙٔٚٔٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2025(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24130));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36076));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11863));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَُُُّّّّْْٕٟٕٖٜٜٖٜ٘ٗٝٓٔٔٛٚٔٝٓٗٙٔٓٙٙ  reason: not valid java name and contains not printable characters */
    private static int m2026(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1137829687;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a() {
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(int i2, a.AbstractC0070a aVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(Activity activity) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean a(boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void b() {
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean b(boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void c() {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void d() {
        m();
        WeakReference<Context> weakReference = this.f3023a;
        if (weakReference != null) {
            weakReference.clear();
            this.f3023a = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void f() {
        TTCustomController c2 = h.b().c();
        if (c2 != null && !c2.isCanUseWriteExternal()) {
            try {
                String str = d.f3028a;
                String absolutePath = Environment.getDataDirectory().getAbsolutePath();
                if (str != null) {
                    if (!str.startsWith(absolutePath)) {
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        d.c().a(this.f3024b, this.f3027e.b(), 2);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void g() {
        a(0L);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void h() {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean i() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean j() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean k() {
        return false;
    }

    public void a(long j2) {
        d.c().a(this.f3024b, true);
    }
}
