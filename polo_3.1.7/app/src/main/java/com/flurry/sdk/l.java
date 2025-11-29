package com.flurry.sdk;

import java.io.File;

/* loaded from: classes.dex */
public final class l<T> {

    /* renamed from: a  reason: collision with root package name */
    public final File f2312a;

    /* renamed from: b  reason: collision with root package name */
    public final ds<T> f2313b;

    public l(File file, String str, int i2, dv<T> dvVar) {
        this.f2312a = file;
        this.f2313b = new dq(new du(str, i2, dvVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T a() {
        /*
            r7 = this;
            java.io.File r0 = r7.f2312a
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r0.exists()
            java.lang.String r2 = "VersionedDataFile"
            if (r0 != 0) goto L_0x0027
            r0 = 5
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "No data to read for file:"
            r3.<init>(r4)
            java.io.File r4 = r7.f2312a
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.flurry.sdk.cy.a(r0, r2, r3)
            return r1
        L_0x0027:
            r0 = 0
            r3 = 3
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x003c, Exception -> 0x003f
            java.io.File r5 = r7.f2312a     // Catch: all -> 0x003c, Exception -> 0x003f
            r4.<init>(r5)     // Catch: all -> 0x003c, Exception -> 0x003f
            com.flurry.sdk.ds<T> r5 = r7.f2313b     // Catch: Exception -> 0x003a, all -> 0x0079
            java.lang.Object r1 = r5.a(r4)     // Catch: Exception -> 0x003a, all -> 0x0079
        L_0x0036:
            com.flurry.sdk.dz.a(r4)
            goto L_0x005a
        L_0x003a:
            r0 = move-exception
            goto L_0x0041
        L_0x003c:
            r0 = move-exception
            r4 = r1
            goto L_0x007a
        L_0x003f:
            r0 = move-exception
            r4 = r1
        L_0x0041:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0079
            java.lang.String r6 = "Error reading data file:"
            r5.<init>(r6)     // Catch: all -> 0x0079
            java.io.File r6 = r7.f2312a     // Catch: all -> 0x0079
            java.lang.String r6 = r6.getName()     // Catch: all -> 0x0079
            r5.append(r6)     // Catch: all -> 0x0079
            java.lang.String r5 = r5.toString()     // Catch: all -> 0x0079
            com.flurry.sdk.cy.a(r3, r2, r5, r0)     // Catch: all -> 0x0079
            r0 = 1
            goto L_0x0036
        L_0x005a:
            if (r0 == 0) goto L_0x0078
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Deleting data file:"
            r0.<init>(r4)
            java.io.File r4 = r7.f2312a
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.flurry.sdk.cy.a(r3, r2, r0)
            java.io.File r0 = r7.f2312a
            r0.delete()
        L_0x0078:
            return r1
        L_0x0079:
            r0 = move-exception
        L_0x007a:
            com.flurry.sdk.dz.a(r4)
            goto L_0x007f
        L_0x007e:
            throw r0
        L_0x007f:
            goto L_0x007e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.l.a():java.lang.Object");
    }

    public final boolean b() {
        File file = this.f2312a;
        if (file == null) {
            return false;
        }
        return file.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r6) {
        /*
            r5 = this;
            java.lang.String r0 = "VersionedDataFile"
            r1 = 3
            r2 = 0
            java.io.File r3 = r5.f2312a     // Catch: all -> 0x002b, Exception -> 0x002d
            boolean r3 = com.flurry.sdk.dy.a(r3)     // Catch: all -> 0x002b, Exception -> 0x002d
            if (r3 == 0) goto L_0x0023
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: all -> 0x002b, Exception -> 0x002d
            java.io.File r4 = r5.f2312a     // Catch: all -> 0x002b, Exception -> 0x002d
            r3.<init>(r4)     // Catch: all -> 0x002b, Exception -> 0x002d
            com.flurry.sdk.ds<T> r2 = r5.f2313b     // Catch: all -> 0x001d, Exception -> 0x0020
            r2.a(r3, r6)     // Catch: all -> 0x001d, Exception -> 0x0020
            com.flurry.sdk.dz.a(r3)
            r6 = 0
            goto L_0x0049
        L_0x001d:
            r6 = move-exception
            r2 = r3
            goto L_0x0068
        L_0x0020:
            r6 = move-exception
            r2 = r3
            goto L_0x002e
        L_0x0023:
            java.io.IOException r6 = new java.io.IOException     // Catch: all -> 0x002b, Exception -> 0x002d
            java.lang.String r3 = "Cannot create parent directory!"
            r6.<init>(r3)     // Catch: all -> 0x002b, Exception -> 0x002d
            throw r6     // Catch: all -> 0x002b, Exception -> 0x002d
        L_0x002b:
            r6 = move-exception
            goto L_0x0068
        L_0x002d:
            r6 = move-exception
        L_0x002e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x002b
            java.lang.String r4 = "Error writing data file:"
            r3.<init>(r4)     // Catch: all -> 0x002b
            java.io.File r4 = r5.f2312a     // Catch: all -> 0x002b
            java.lang.String r4 = r4.getName()     // Catch: all -> 0x002b
            r3.append(r4)     // Catch: all -> 0x002b
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x002b
            com.flurry.sdk.cy.a(r1, r0, r3, r6)     // Catch: all -> 0x002b
            r6 = 1
            com.flurry.sdk.dz.a(r2)
        L_0x0049:
            if (r6 == 0) goto L_0x0067
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Deleting data file:"
            r6.<init>(r2)
            java.io.File r2 = r5.f2312a
            java.lang.String r2 = r2.getName()
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            com.flurry.sdk.cy.a(r1, r0, r6)
            java.io.File r6 = r5.f2312a
            r6.delete()
        L_0x0067:
            return
        L_0x0068:
            com.flurry.sdk.dz.a(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.l.a(java.lang.Object):void");
    }
}
