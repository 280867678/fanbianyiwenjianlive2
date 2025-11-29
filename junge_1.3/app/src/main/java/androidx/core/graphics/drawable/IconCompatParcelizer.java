package androidx.core.graphics.drawable;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
        if (r8 != 5) goto L_0x0095;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.graphics.drawable.IconCompat read(a.v.a r8) {
        /*
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r0.<init>()
            int r1 = r0.f1718a
            r2 = 1
            int r1 = r8.k(r1, r2)
            r0.f1718a = r1
            byte[] r1 = r0.f1720c
            r3 = 2
            boolean r4 = r8.i(r3)
            if (r4 != 0) goto L_0x0018
            goto L_0x001c
        L_0x0018:
            byte[] r1 = r8.g()
        L_0x001c:
            r0.f1720c = r1
            android.os.Parcelable r1 = r0.f1721d
            r4 = 3
            android.os.Parcelable r1 = r8.m(r1, r4)
            r0.f1721d = r1
            int r1 = r0.f1722e
            r5 = 4
            int r1 = r8.k(r1, r5)
            r0.f1722e = r1
            int r1 = r0.f1723f
            r6 = 5
            int r1 = r8.k(r1, r6)
            r0.f1723f = r1
            android.content.res.ColorStateList r1 = r0.f1724g
            r7 = 6
            android.os.Parcelable r1 = r8.m(r1, r7)
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            r0.f1724g = r1
            java.lang.String r1 = r0.i
            r7 = 7
            boolean r7 = r8.i(r7)
            if (r7 != 0) goto L_0x004e
            goto L_0x0052
        L_0x004e:
            java.lang.String r1 = r8.n()
        L_0x0052:
            r0.i = r1
            android.graphics.PorterDuff$Mode r8 = android.graphics.PorterDuff.Mode.valueOf(r1)
            r0.h = r8
            int r8 = r0.f1718a
            r1 = -1
            if (r8 == r1) goto L_0x008f
            if (r8 == r2) goto L_0x007d
            if (r8 == r3) goto L_0x006f
            if (r8 == r4) goto L_0x006a
            if (r8 == r5) goto L_0x006f
            if (r8 == r6) goto L_0x007d
            goto L_0x0095
        L_0x006a:
            byte[] r8 = r0.f1720c
            r0.f1719b = r8
            goto L_0x0095
        L_0x006f:
            java.lang.String r8 = new java.lang.String
            byte[] r1 = r0.f1720c
            java.lang.String r2 = "UTF-16"
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            r8.<init>(r1, r2)
            goto L_0x0093
        L_0x007d:
            android.os.Parcelable r8 = r0.f1721d
            if (r8 == 0) goto L_0x0082
            goto L_0x0093
        L_0x0082:
            byte[] r8 = r0.f1720c
            r0.f1719b = r8
            r0.f1718a = r4
            r1 = 0
            r0.f1722e = r1
            int r8 = r8.length
            r0.f1723f = r8
            goto L_0x0095
        L_0x008f:
            android.os.Parcelable r8 = r0.f1721d
            if (r8 == 0) goto L_0x0096
        L_0x0093:
            r0.f1719b = r8
        L_0x0095:
            return r0
        L_0x0096:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid icon"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.read(a.v.a):androidx.core.graphics.drawable.IconCompat");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (r0 != 5) goto L_0x004f;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void write(androidx.core.graphics.drawable.IconCompat r8, a.v.a r9) {
        /*
            r9.getClass()
            android.graphics.PorterDuff$Mode r0 = r8.h
            java.lang.String r0 = r0.name()
            r8.i = r0
            int r0 = r8.f1718a
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = -1
            if (r0 == r6) goto L_0x0049
            if (r0 == r5) goto L_0x0049
            java.lang.String r7 = "UTF-16"
            if (r0 == r4) goto L_0x003a
            if (r0 == r3) goto L_0x0033
            if (r0 == r2) goto L_0x0022
            if (r0 == r1) goto L_0x0049
            goto L_0x004f
        L_0x0022:
            java.lang.Object r0 = r8.f1719b
            java.lang.String r0 = r0.toString()
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)
            byte[] r0 = r0.getBytes(r7)
            r8.f1720c = r0
            goto L_0x004f
        L_0x0033:
            java.lang.Object r0 = r8.f1719b
            byte[] r0 = (byte[]) r0
            r8.f1720c = r0
            goto L_0x004f
        L_0x003a:
            java.lang.Object r0 = r8.f1719b
            java.lang.String r0 = (java.lang.String) r0
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)
            byte[] r0 = r0.getBytes(r7)
            r8.f1720c = r0
            goto L_0x004f
        L_0x0049:
            java.lang.Object r0 = r8.f1719b
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            r8.f1721d = r0
        L_0x004f:
            int r0 = r8.f1718a
            if (r6 == r0) goto L_0x0059
            r9.p(r5)
            r9.t(r0)
        L_0x0059:
            byte[] r0 = r8.f1720c
            if (r0 == 0) goto L_0x0063
            r9.p(r4)
            r9.r(r0)
        L_0x0063:
            android.os.Parcelable r0 = r8.f1721d
            if (r0 == 0) goto L_0x006d
            r9.p(r3)
            r9.u(r0)
        L_0x006d:
            int r0 = r8.f1722e
            if (r0 == 0) goto L_0x0077
            r9.p(r2)
            r9.t(r0)
        L_0x0077:
            int r0 = r8.f1723f
            if (r0 == 0) goto L_0x0081
            r9.p(r1)
            r9.t(r0)
        L_0x0081:
            android.content.res.ColorStateList r0 = r8.f1724g
            if (r0 == 0) goto L_0x008c
            r1 = 6
            r9.p(r1)
            r9.u(r0)
        L_0x008c:
            java.lang.String r8 = r8.i
            if (r8 == 0) goto L_0x0097
            r0 = 7
            r9.p(r0)
            r9.v(r8)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.write(androidx.core.graphics.drawable.IconCompat, a.v.a):void");
    }
}
