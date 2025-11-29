package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;

public class b {
    private Context a;
    private ResolveInfo b;
    private Drawable c;
    private String d;
    private String e;
    private String f;
    private boolean g = false;
    private boolean h = false;
    private String i;

    b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r2.<init>();
        r0 = "";
        r2.d = r0;
        r2.e = r0;
        r1 = 0;
        r2.g = r1;
        r2.h = r1;
        r2.i = r0;
        r0 = 0;
        r1 = -1;
        if (r4 == r1) goto L_0x001d;
    L_0x0014:
        r1 = r3.getResources();	 Catch:{ Exception -> 0x001d }
        r4 = r1.getDrawable(r4);	 Catch:{ Exception -> 0x001d }
        goto L_0x001e;
    L_0x001d:
        r4 = r0;
    L_0x001e:
        if (r4 != 0) goto L_0x0026;
    L_0x0020:
        r4 = "application_icon";
        r4 = com.tencent.smtt.sdk.ui.dialog.e.a(r4);
    L_0x0026:
        r3 = r3.getApplicationContext();
        r2.a = r3;
        r2.b = r0;
        r2.f = r0;
        r2.c = r4;
        r2.d = r6;
        r3 = 1;
        r2.g = r3;
        r2.i = r5;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ui.dialog.b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    b(Context context, ResolveInfo resolveInfo) {
        String str = "";
        this.d = str;
        this.e = str;
        this.i = str;
        this.a = context.getApplicationContext();
        this.b = resolveInfo;
        this.c = null;
        this.d = null;
        this.f = null;
    }

    b(Context context, Drawable drawable, String str, String str2, String str3) {
        String str4 = "";
        this.d = str4;
        this.e = str4;
        this.i = str4;
        this.a = context.getApplicationContext();
        this.b = null;
        this.c = drawable;
        this.d = str;
        this.f = str2;
        this.h = true;
        this.e = str3;
    }

    public static android.graphics.drawable.Drawable a(android.content.Context r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "com.tencent.mtt";
        r0 = r0.equals(r5);
        r1 = 0;
        if (r0 == 0) goto L_0x002c;
    L_0x0009:
        r4 = "application_icon";	 Catch:{ all -> 0x0010 }
        r4 = com.tencent.smtt.sdk.ui.dialog.e.a(r4);	 Catch:{ all -> 0x0010 }
        return r4;
    L_0x0010:
        r4 = move-exception;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r0 = "getApkIcon Error:";
        r5.append(r0);
        r4 = android.util.Log.getStackTraceString(r4);
        r5.append(r4);
        r4 = r5.toString();
        r5 = "error";
        android.util.Log.e(r5, r4);
        return r1;
    L_0x002c:
        r4 = r4.getApplicationContext();
        r4 = r4.getPackageManager();
        r0 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r5 = r4.getApplicationInfo(r5, r0);	 Catch:{ Exception -> 0x006b }
        if (r5 != 0) goto L_0x003d;	 Catch:{ Exception -> 0x006b }
    L_0x003c:
        return r1;	 Catch:{ Exception -> 0x006b }
    L_0x003d:
        r4 = r4.getResourcesForApplication(r5);	 Catch:{ Exception -> 0x006b }
        r0 = new android.util.TypedValue;	 Catch:{ Exception -> 0x006b }
        r0.<init>();	 Catch:{ Exception -> 0x006b }
        r5 = r5.icon;	 Catch:{ Exception -> 0x006b }
        r2 = 1;	 Catch:{ Exception -> 0x006b }
        r4.getValue(r5, r0, r2);	 Catch:{ Exception -> 0x006b }
        r5 = r0.string;	 Catch:{ Exception -> 0x006b }
        r5 = r5.toString();	 Catch:{ Exception -> 0x006b }
        r2 = r4.getAssets();	 Catch:{ Exception -> 0x0082 }
        r3 = r0.assetCookie;	 Catch:{ Exception -> 0x0082 }
        r5 = r2.openNonAssetFd(r3, r5);	 Catch:{ Exception -> 0x0082 }
        r2 = new java.io.BufferedInputStream;	 Catch:{ Exception -> 0x0082 }
        r5 = r5.createInputStream();	 Catch:{ Exception -> 0x0082 }
        r2.<init>(r5);	 Catch:{ Exception -> 0x0082 }
        r4 = android.graphics.drawable.Drawable.createFromResourceStream(r4, r0, r2, r1);	 Catch:{ Exception -> 0x0082 }
        r1 = r4;
        goto L_0x0082;
    L_0x006b:
        r4 = move-exception;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r0 = "e = ";
        r5.append(r0);
        r5.append(r4);
        r4 = r5.toString();
        r5 = "sdk";
        android.util.Log.e(r5, r4);
    L_0x0082:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ui.dialog.b.a(android.content.Context, java.lang.String):android.graphics.drawable.Drawable");
    }

    public Drawable a() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable;
        }
        drawable = a(this.a, d());
        if (drawable == null) {
            ResolveInfo resolveInfo = this.b;
            drawable = resolveInfo != null ? resolveInfo.loadIcon(this.a.getPackageManager()) : this.c;
        }
        return drawable;
    }

    public void a(ResolveInfo resolveInfo) {
        this.b = resolveInfo;
    }

    public void a(Drawable drawable) {
        this.c = drawable;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public String b() {
        ResolveInfo resolveInfo = this.b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.a.getPackageManager()).toString() : this.d;
    }

    public ResolveInfo c() {
        return this.b;
    }

    public String d() {
        ResolveInfo resolveInfo = this.b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f;
        if (str == null) {
            str = "";
        }
        return str;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public String g() {
        return this.i;
    }

    public String h() {
        return this.e;
    }
}
