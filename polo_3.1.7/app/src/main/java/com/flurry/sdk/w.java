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

/* loaded from: classes.dex */
public final class w {

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f2356b = {'F', 'C', 'B', 'M'};

    /* renamed from: c  reason: collision with root package name */
    public static final String f2357c = new String(f2356b);

    /* renamed from: d  reason: collision with root package name */
    public static final int f2358d;

    /* renamed from: e  reason: collision with root package name */
    public static final int f2359e;

    /* renamed from: f  reason: collision with root package name */
    public static final int f2360f;

    /* renamed from: g  reason: collision with root package name */
    public static final int f2361g;

    /* renamed from: a  reason: collision with root package name */
    public ByteBuffer f2362a;

    /* renamed from: h  reason: collision with root package name */
    public short f2363h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2364i;

    static {
        char[] cArr = f2356b;
        f2358d = (cArr.length * 2) + 2 + 1 + 105984;
        int length = cArr.length * 2;
        f2359e = length;
        int i2 = length + 2;
        f2360f = i2;
        f2361g = i2 + 1;
    }

    public w() {
        this.f2362a = ByteBuffer.allocateDirect(f2358d);
        this.f2362a.asCharBuffer().put(f2356b);
    }

    private v a(int i2) {
        this.f2362a.position(f2361g + (i2 * 512));
        return new v(this.f2362a.asCharBuffer().limit(this.f2362a.getInt()).toString(), this.f2362a.getLong());
    }

    public static int b() {
        return 1;
    }

    public final synchronized String toString() {
        short s;
        StringBuilder sb;
        if (this.f2362a == null) {
            s = 0;
        } else {
            s = this.f2364i ? (short) 207 : this.f2363h;
        }
        sb = new StringBuilder();
        sb.append("Total number of breadcrumbs: " + ((int) s) + IOUtils.LINE_SEPARATOR_UNIX);
        for (v vVar : a()) {
            sb.append(vVar.toString());
        }
        return sb.toString();
    }

    public w(File file) {
        int i2;
        boolean z = true;
        cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs from %s", file.getAbsolutePath()));
        this.f2362a = ByteBuffer.allocate(f2358d);
        if (file.length() != this.f2362a.capacity()) {
            cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "Crash breadcrumbs invalid file length %s != %s", Long.valueOf(file.length()), Integer.valueOf(this.f2362a.capacity())));
            this.f2362a = null;
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            try {
                i2 = channel.read(this.f2362a);
            } catch (IOException unused) {
                cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs from file.");
                i2 = 0;
            }
            dz.a(channel);
            dz.a(fileInputStream);
            if (i2 != this.f2362a.capacity()) {
                cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs unexpected read size %s != %s", Integer.valueOf(i2), Integer.valueOf(this.f2362a.capacity())));
                this.f2362a = null;
                return;
            }
            this.f2362a.position(0);
            String obj = this.f2362a.asCharBuffer().limit(f2356b.length).toString();
            if (!obj.equals(f2357c)) {
                cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid magic string: '%s'", obj));
                this.f2362a = null;
                return;
            }
            this.f2363h = this.f2362a.getShort(f2359e);
            short s = this.f2363h;
            if (s < 0 || s >= 207) {
                cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid index: '%s'", Short.valueOf(this.f2363h)));
                this.f2362a = null;
                return;
            }
            this.f2364i = this.f2362a.get(f2360f) != 1 ? false : z;
        } catch (FileNotFoundException unused2) {
            cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs file.");
            this.f2362a = null;
        }
    }

    public final List<v> a() {
        ArrayList arrayList = new ArrayList();
        if (this.f2362a == null) {
            return arrayList;
        }
        if (this.f2364i) {
            for (int i2 = this.f2363h; i2 < 207; i2++) {
                arrayList.add(a(i2));
            }
        }
        for (int i3 = 0; i3 < this.f2363h; i3++) {
            arrayList.add(a(i3));
        }
        return arrayList;
    }

    public final synchronized void a(v vVar) {
        String str = vVar.f2354a;
        if (TextUtils.isEmpty(str)) {
            cy.a(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Breadcrumb may not be null or empty.");
            return;
        }
        long j = vVar.f2355b;
        int min = Math.min(str.length(), 250);
        this.f2362a.position((this.f2363h * 512) + f2361g);
        this.f2362a.putLong(j);
        this.f2362a.putInt(min);
        this.f2362a.asCharBuffer().put(str, 0, min);
        byte b2 = 1;
        this.f2363h = (short) (this.f2363h + 1);
        if (this.f2363h >= 207) {
            this.f2363h = (short) 0;
            this.f2364i = true;
        }
        this.f2362a.putShort(f2359e, this.f2363h);
        ByteBuffer byteBuffer = this.f2362a;
        int i2 = f2360f;
        if (!this.f2364i) {
            b2 = 0;
        }
        byteBuffer.put(i2, b2);
    }
}
