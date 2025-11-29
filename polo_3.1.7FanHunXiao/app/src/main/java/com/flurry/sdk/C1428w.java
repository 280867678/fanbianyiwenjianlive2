package com.flurry.sdk;

import android.text.TextUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.flurry.sdk.w */
/* loaded from: classes.dex */
public final class C1428w {

    /* renamed from: b */
    public static final char[] f3224b = {'F', 'C', 'B', 'M'};

    /* renamed from: c */
    public static final String f3225c = new String(f3224b);

    /* renamed from: d */
    public static final int f3226d;

    /* renamed from: e */
    public static final int f3227e;

    /* renamed from: f */
    public static final int f3228f;

    /* renamed from: g */
    public static final int f3229g;

    /* renamed from: a */
    public ByteBuffer f3230a;

    /* renamed from: h */
    public short f3231h;

    /* renamed from: i */
    public boolean f3232i;

    static {
        char[] cArr = f3224b;
        f3226d = (cArr.length * 2) + 2 + 1 + 105984;
        int length = cArr.length * 2;
        f3227e = length;
        int i = length + 2;
        f3228f = i;
        f3229g = i + 1;
    }

    public C1428w() {
        this.f3230a = ByteBuffer.allocateDirect(f3226d);
        this.f3230a.asCharBuffer().put(f3224b);
    }

    /* renamed from: a */
    private C1427v m19289a(int i) {
        this.f3230a.position(f3229g + (i * 512));
        return new C1427v(this.f3230a.asCharBuffer().limit(this.f3230a.getInt()).toString(), this.f3230a.getLong());
    }

    /* renamed from: b */
    public static int m19287b() {
        return 1;
    }

    public final synchronized String toString() {
        short s;
        StringBuilder sb;
        if (this.f3230a == null) {
            s = 0;
        } else {
            s = this.f3232i ? (short) 207 : this.f3231h;
        }
        sb = new StringBuilder();
        sb.append("Total number of breadcrumbs: " + ((int) s) + IOUtils.LINE_SEPARATOR_UNIX);
        for (C1427v vVar : m19290a()) {
            sb.append(vVar.toString());
        }
        return sb.toString();
    }

    public C1428w(File file) {
        int i;
        boolean z = true;
        C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs from %s", file.getAbsolutePath()));
        this.f3230a = ByteBuffer.allocate(f3226d);
        if (file.length() != this.f3230a.capacity()) {
            C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "Crash breadcrumbs invalid file length %s != %s", Long.valueOf(file.length()), Integer.valueOf(this.f3230a.capacity())));
            this.f3230a = null;
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            try {
                i = channel.read(this.f3230a);
            } catch (IOException unused) {
                C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs from file.");
                i = 0;
            }
            C1200dz.m19510a(channel);
            C1200dz.m19510a(fileInputStream);
            if (i != this.f3230a.capacity()) {
                C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs unexpected read size %s != %s", Integer.valueOf(i), Integer.valueOf(this.f3230a.capacity())));
                this.f3230a = null;
                return;
            }
            this.f3230a.position(0);
            String obj = this.f3230a.asCharBuffer().limit(f3224b.length).toString();
            if (!obj.equals(f3225c)) {
                C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid magic string: '%s'", obj));
                this.f3230a = null;
                return;
            }
            this.f3231h = this.f3230a.getShort(f3227e);
            short s = this.f3231h;
            if (s < 0 || s >= 207) {
                C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid index: '%s'", Short.valueOf(this.f3231h)));
                this.f3230a = null;
                return;
            }
            this.f3232i = this.f3230a.get(f3228f) != 1 ? false : z;
        } catch (FileNotFoundException unused2) {
            C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs file.");
            this.f3230a = null;
        }
    }

    /* renamed from: a */
    public final List<C1427v> m19290a() {
        ArrayList arrayList = new ArrayList();
        if (this.f3230a == null) {
            return arrayList;
        }
        if (this.f3232i) {
            for (int i = this.f3231h; i < 207; i++) {
                arrayList.add(m19289a(i));
            }
        }
        for (int i2 = 0; i2 < this.f3231h; i2++) {
            arrayList.add(m19289a(i2));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final synchronized void m19288a(C1427v vVar) {
        String str = vVar.f3222a;
        if (TextUtils.isEmpty(str)) {
            C1150cy.m19609a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Breadcrumb may not be null or empty.");
            return;
        }
        long j = vVar.f3223b;
        int min = Math.min(str.length(), 250);
        this.f3230a.position((this.f3231h * 512) + f3229g);
        this.f3230a.putLong(j);
        this.f3230a.putInt(min);
        this.f3230a.asCharBuffer().put(str, 0, min);
        byte b = 1;
        this.f3231h = (short) (this.f3231h + 1);
        if (this.f3231h >= 207) {
            this.f3231h = (short) 0;
            this.f3232i = true;
        }
        this.f3230a.putShort(f3227e, this.f3231h);
        ByteBuffer byteBuffer = this.f3230a;
        int i = f3228f;
        if (!this.f3232i) {
            b = 0;
        }
        byteBuffer.put(i, b);
    }
}
