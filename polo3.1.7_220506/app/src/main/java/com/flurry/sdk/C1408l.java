package com.flurry.sdk;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.flurry.sdk.l */
/* loaded from: classes.dex */
public final class C1408l<T> {

    /* renamed from: a */
    public final File f3172a;

    /* renamed from: b */
    public final AbstractC1190ds<T> f3173b;

    public C1408l(File file, String str, int i, AbstractC1195dv<T> dvVar) {
        this.f3172a = file;
        this.f3173b = new C1186dq(new C1192du(str, i, dvVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T m19303a() {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e;
        File file = this.f3172a;
        T t = null;
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            C1150cy.m19609a(5, "VersionedDataFile", "No data to read for file:" + this.f3172a.getName());
            return null;
        }
        boolean z = false;
        try {
            fileInputStream = new FileInputStream(this.f3172a);
            try {
                try {
                    t = this.f3173b.mo19525a(fileInputStream);
                } catch (Exception e2) {
                    e = e2;
                    C1150cy.m19608a(3, "VersionedDataFile", "Error reading data file:" + this.f3172a.getName(), e);
                    z = true;
                    C1200dz.m19510a(fileInputStream);
                    if (z) {
                    }
                    return t;
                }
            } catch (Throwable th2) {
                th = th2;
                C1200dz.m19510a(fileInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            C1200dz.m19510a(fileInputStream);
            throw th;
        }
        C1200dz.m19510a(fileInputStream);
        if (z) {
            C1150cy.m19609a(3, "VersionedDataFile", "Deleting data file:" + this.f3172a.getName());
            this.f3172a.delete();
        }
        return t;
    }

    /* renamed from: b */
    public final boolean m19301b() {
        File file = this.f3172a;
        if (file == null) {
            return false;
        }
        return file.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19302a(T t) {
        boolean z;
        Exception e;
        FileOutputStream fileOutputStream = null;
        try {
            try {
            } catch (Exception e2) {
                e = e2;
            }
            if (C1198dy.m19519a(this.f3172a)) {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f3172a);
                try {
                    this.f3173b.mo19524a(fileOutputStream2, t);
                    C1200dz.m19510a(fileOutputStream2);
                    z = false;
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    C1150cy.m19608a(3, "VersionedDataFile", "Error writing data file:" + this.f3172a.getName(), e);
                    z = true;
                    C1200dz.m19510a(fileOutputStream);
                    if (!z) {
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C1200dz.m19510a(fileOutputStream);
                    throw th;
                }
                if (!z) {
                    C1150cy.m19609a(3, "VersionedDataFile", "Deleting data file:" + this.f3172a.getName());
                    this.f3172a.delete();
                    return;
                }
                return;
            }
            throw new IOException("Cannot create parent directory!");
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
