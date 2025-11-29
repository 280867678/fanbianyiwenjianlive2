package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.bh */
/* loaded from: classes6.dex */
public final class C1249bh {
    public static final int OooO;
    public static final int OooO0o;
    public static final int OooO0oO;
    public static final int OooO0oo;
    public short OooO00o;
    public boolean OooO0O0;
    public ByteBuffer OooO0OO;
    public static final char[] OooO0Oo = {'F', 'C', 'B', 'M'};
    public static final String OooO0o0 = new String(OooO0Oo);

    static {
        char[] cArr = OooO0Oo;
        OooO0o = (cArr.length * 2) + 2 + 1 + 105984;
        int length = cArr.length * 2;
        OooO0oO = length;
        int i = length + 2;
        OooO0oo = i;
        OooO = i + 1;
    }

    public C1249bh() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(OooO0o);
        this.OooO0OO = allocateDirect;
        allocateDirect.asCharBuffer().put(OooO0Oo);
    }

    public static int OooO0OO() {
        return 1;
    }

    public final C1213ah OooO00o(int i) {
        this.OooO0OO.position(OooO + (i * 512));
        return new C1213ah(this.OooO0OO.asCharBuffer().limit(this.OooO0OO.getInt()).toString(), this.OooO0OO.getLong());
    }

    public final List<C1213ah> OooO0O0() {
        ArrayList arrayList = new ArrayList();
        if (this.OooO0OO == null) {
            return arrayList;
        }
        if (this.OooO0O0) {
            for (int i = this.OooO00o; i < 207; i++) {
                arrayList.add(OooO00o(i));
            }
        }
        for (int i2 = 0; i2 < this.OooO00o; i2++) {
            arrayList.add(OooO00o(i2));
        }
        return arrayList;
    }

    public final synchronized String toString() {
        short s;
        StringBuilder sb;
        if (this.OooO0OO == null) {
            s = 0;
        } else {
            s = this.OooO0O0 ? (short) 207 : this.OooO00o;
        }
        sb = new StringBuilder();
        sb.append("Total number of breadcrumbs: " + ((int) s) + "\n");
        for (C1213ah ahVar : OooO0O0()) {
            sb.append(ahVar.toString());
        }
        return sb.toString();
    }

    public C1249bh(File file) {
        int i;
        boolean z = true;
        C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs from %s", file.getAbsolutePath()));
        this.OooO0OO = ByteBuffer.allocate(OooO0o);
        if (file.length() != this.OooO0OO.capacity()) {
            C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "Crash breadcrumbs invalid file length %s != %s", Long.valueOf(file.length()), Integer.valueOf(this.OooO0OO.capacity())));
            this.OooO0OO = null;
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            try {
                i = channel.read(this.OooO0OO);
            } catch (IOException unused) {
                C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs from file.");
                i = 0;
            }
            C1780qb.OooO0o(channel);
            C1780qb.OooO0o(fileInputStream);
            if (i != this.OooO0OO.capacity()) {
                C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs unexpected read size %s != %s", Integer.valueOf(i), Integer.valueOf(this.OooO0OO.capacity())));
                this.OooO0OO = null;
                return;
            }
            this.OooO0OO.position(0);
            String obj = this.OooO0OO.asCharBuffer().limit(OooO0Oo.length).toString();
            if (!obj.equals(OooO0o0)) {
                C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid magic string: '%s'", obj));
                this.OooO0OO = null;
                return;
            }
            short s = this.OooO0OO.getShort(OooO0oO);
            this.OooO00o = s;
            if (s < 0 || s >= 207) {
                C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid index: '%s'", Short.valueOf(this.OooO00o)));
                this.OooO0OO = null;
                return;
            }
            this.OooO0O0 = this.OooO0OO.get(OooO0oo) != 1 ? false : z;
        } catch (FileNotFoundException unused2) {
            C1779qa.OooO0OO(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs file.");
            this.OooO0OO = null;
        }
    }
}
