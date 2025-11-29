package com.vivo.push;

import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: com.vivo.push.d */
/* loaded from: classes2.dex */
public final class BundleWapper {

    /* renamed from: a */
    private Bundle f19131a;

    /* renamed from: b */
    private String f19132b;

    /* renamed from: c */
    private String f19133c;

    public BundleWapper(String str, String str2, Bundle bundle) {
        this.f19132b = str;
        this.f19133c = str2;
        this.f19131a = bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
        if (android.text.TextUtils.isEmpty(r2) == false) goto L_0x001f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.vivo.push.BundleWapper m5326a(android.content.Intent r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x000b
            java.lang.String r5 = "BundleWapper"
            java.lang.String r1 = "create error : intent is null"
            com.vivo.push.p424g.C4598s.m5133a(r5, r1)
            return r0
        L_0x000b:
            android.os.Bundle r1 = r5.getExtras()
            if (r1 == 0) goto L_0x001e
            java.lang.String r2 = "client_pkgname"
            java.lang.String r2 = r1.getString(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r2 = r0
        L_0x001f:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L_0x002c
            java.lang.String r3 = "BundleWapper"
            java.lang.String r4 = "create warning: pkgName is null"
            com.vivo.push.p424g.C4598s.m5126b(r3, r4)
        L_0x002c:
            java.lang.String r3 = r5.getPackage()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L_0x0053
            android.content.ComponentName r3 = r5.getComponent()
            if (r3 != 0) goto L_0x003d
            goto L_0x0045
        L_0x003d:
            android.content.ComponentName r5 = r5.getComponent()
            java.lang.String r0 = r5.getPackageName()
        L_0x0045:
            r3 = r0
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 == 0) goto L_0x0053
            java.lang.String r5 = "BundleWapper"
            java.lang.String r0 = "create warning: targetPkgName is null"
            com.vivo.push.p424g.C4598s.m5126b(r5, r0)
        L_0x0053:
            com.vivo.push.d r5 = new com.vivo.push.d
            r5.<init>(r2, r3, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.BundleWapper.m5326a(android.content.Intent):com.vivo.push.d");
    }

    /* renamed from: a */
    public final void m5325a(String str, int i) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putInt(str, i);
    }

    /* renamed from: a */
    public final void m5324a(String str, long j) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putLong(str, j);
    }

    /* renamed from: a */
    public final void m5322a(String str, String str2) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putString(str, str2);
    }

    /* renamed from: a */
    public final void m5319a(String str, byte[] bArr) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putByteArray(str, bArr);
    }

    /* renamed from: a */
    public final void m5323a(String str, Serializable serializable) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putSerializable(str, serializable);
    }

    /* renamed from: a */
    public final void m5320a(String str, boolean z) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putBoolean(str, z);
    }

    /* renamed from: a */
    public final void m5321a(String str, ArrayList<String> arrayList) {
        if (this.f19131a == null) {
            this.f19131a = new Bundle();
        }
        this.f19131a.putStringArrayList(str, arrayList);
    }

    /* renamed from: a */
    public final Bundle m5327a() {
        return this.f19131a;
    }
}
