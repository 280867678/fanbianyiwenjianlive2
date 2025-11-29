package com.jg.ids.meizu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f5486b = new a();

    /* renamed from: a  reason: collision with root package name */
    private BroadcastReceiver f5487a = null;

    /* renamed from: c  reason: collision with root package name */
    private b f5488c = null;

    /* renamed from: ًٌٌٍٍََََُُُُِّْٜٕٖٖٟٗٓٝٚٝٛٝٙٝٙٚٝٛٝ٘ٚٗٞٙ  reason: not valid java name and contains not printable characters */
    private static String m4525(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4304));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39430));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9625));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍََُُِّّّٜٜٕٟٟٖٟٗٗٞ٘ٞٝٚٞٛ٘ٙٔٚٛٔٗ٘  reason: not valid java name and contains not printable characters */
    private static int m4526(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1339224881);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a() {
        return f5486b;
    }

    private a() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:21:0x0072
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final boolean a(android.content.Context r10) {
        /*
            r9 = this;
            r7 = 0
            r6 = 0
            android.content.pm.PackageManager r0 = r10.getPackageManager()     // Catch: Throwable -> 0x006a
            java.lang.String r1 = "Ⴓ驩◴\uffd1Ⴝ驣◰ﾅႥ騨◿ﾓႩ驫◼\uffd1Ⴟ驶◼ﾑႹ驢◪ﾛႻ"
            java.lang.String r1 = m4525(r1)     // Catch: Throwable -> 0x006a
            java.lang.String r1 = r1.intern()     // Catch: Throwable -> 0x006a
            r2 = 0
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r1, r2)     // Catch: Throwable -> 0x006a
            if (r0 != 0) goto L_0x0019
            r0 = r6
        L_0x0018:
            return r0
        L_0x0019:
            java.lang.String r0 = "Ⴓ驩◷ﾋႵ驨◭ￅჿ騩◺ﾐႽ騨◴ﾚႹ驼◬\uffd1Ⴖ驪◠ﾒႵ騨◶ﾏႵ驨◰ﾛႣ驢◲\uffd0"
            java.lang.String r0 = m4525(r0)     // Catch: Throwable -> 0x006a
            java.lang.String r0 = r0.intern()     // Catch: Throwable -> 0x006a
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: Throwable -> 0x006a
            android.content.ContentResolver r0 = r10.getContentResolver()     // Catch: Throwable -> 0x006a
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: Throwable -> 0x006a
            r5 = 0
            java.lang.String r8 = "Ⴃ驳◩ﾏႿ驴◭ﾚႴ"
            java.lang.String r8 = m4525(r8)     // Catch: Throwable -> 0x006a
            java.lang.String r8 = r8.intern()     // Catch: Throwable -> 0x006a
            r4[r5] = r8     // Catch: Throwable -> 0x006a
            r5 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x006a
            if (r1 == 0) goto L_0x0063
            r1.moveToFirst()     // Catch: Throwable -> 0x007c
            com.jg.ids.meizu.d r0 = a(r1)     // Catch: Throwable -> 0x007c
            if (r0 == 0) goto L_0x0063
            java.lang.String r2 = "რ"
            java.lang.String r2 = m4525(r2)     // Catch: Throwable -> 0x007c
            java.lang.String r2 = r2.intern()     // Catch: Throwable -> 0x007c
            java.lang.String r0 = r0.f5489a     // Catch: Throwable -> 0x007c
            boolean r0 = r2.equals(r0)     // Catch: Throwable -> 0x007c
            if (r1 == 0) goto L_0x0018
            r1.close()
            goto L_0x0018
        L_0x0063:
            if (r1 == 0) goto L_0x0068
            r1.close()
        L_0x0068:
            r0 = r6
            goto L_0x0018
        L_0x006a:
            r0 = move-exception
            r0 = r7
        L_0x006c:
            if (r0 == 0) goto L_0x0068
            r0.close()
            goto L_0x0068
        L_0x0072:
            r0 = move-exception
        L_0x0073:
            if (r7 == 0) goto L_0x0078
            r7.close()
        L_0x0078:
            throw r0
        L_0x0079:
            r0 = move-exception
            r7 = r1
            goto L_0x0073
        L_0x007c:
            r0 = move-exception
            r0 = r1
            goto L_0x006c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.ids.meizu.a.a(android.content.Context):boolean");
    }

    private static d a(Cursor cursor) {
        d dVar = null;
        d dVar2 = new d(null, 0);
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.moveToFirst();
                    int columnIndex = cursor.getColumnIndex(m4525("Ⴆ驧◵ﾊႵ").intern());
                    if (columnIndex >= 0) {
                        dVar2.f5489a = cursor.getString(columnIndex);
                    }
                    int columnIndex2 = cursor.getColumnIndex(m4525("Ⴓ驩◽ﾚ").intern());
                    if (columnIndex2 >= 0) {
                        dVar2.f5490b = cursor.getInt(columnIndex2);
                    }
                    int columnIndex3 = cursor.getColumnIndex(m4525("Ⴕ驾◩ﾖႢ驣◽").intern());
                    if (columnIndex3 >= 0) {
                        dVar2.f5491c = cursor.getLong(columnIndex3);
                        return dVar2;
                    }
                }
            } catch (Throwable th) {
            }
        }
        dVar = dVar2;
        return dVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:21:0x0054
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final java.lang.String b(android.content.Context r10) {
        /*
            r9 = this;
            r7 = 0
            java.lang.String r6 = ""
            java.lang.String r0 = "Ⴓ驩◷ﾋႵ驨◭ￅჿ騩◺ﾐႽ騨◴ﾚႹ驼◬\uffd1Ⴖ驪◠ﾒႵ騨◶ﾏႵ驨◰ﾛႣ驢◲\uffd0"
            java.lang.String r0 = m4525(r0)
            java.lang.String r0 = r0.intern()
            android.net.Uri r1 = android.net.Uri.parse(r0)
            android.content.ContentResolver r0 = r10.getContentResolver()     // Catch: Throwable -> 0x004c
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: Throwable -> 0x004c
            r5 = 0
            java.lang.String r8 = "Ⴑ驧◰ﾛ"
            java.lang.String r8 = m4525(r8)     // Catch: Throwable -> 0x004c
            java.lang.String r8 = r8.intern()     // Catch: Throwable -> 0x004c
            r4[r5] = r8     // Catch: Throwable -> 0x004c
            r5 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x004c
            if (r1 == 0) goto L_0x0045
            com.jg.ids.meizu.d r0 = a(r1)     // Catch: Throwable -> 0x005e
            if (r0 == 0) goto L_0x0045
            int r2 = r0.f5490b     // Catch: Throwable -> 0x005e
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r2 == r3) goto L_0x003d
            r9.e(r10)     // Catch: Throwable -> 0x005e
        L_0x003d:
            java.lang.String r0 = r0.f5489a     // Catch: Throwable -> 0x005e
            if (r1 == 0) goto L_0x0044
            r1.close()
        L_0x0044:
            return r0
        L_0x0045:
            if (r1 == 0) goto L_0x004a
            r1.close()
        L_0x004a:
            r0 = r6
            goto L_0x0044
        L_0x004c:
            r0 = move-exception
            r0 = r7
        L_0x004e:
            if (r0 == 0) goto L_0x004a
            r0.close()
            goto L_0x004a
        L_0x0054:
            r0 = move-exception
        L_0x0055:
            if (r7 == 0) goto L_0x005a
            r7.close()
        L_0x005a:
            throw r0
        L_0x005b:
            r0 = move-exception
            r7 = r1
            goto L_0x0055
        L_0x005e:
            r0 = move-exception
            r0 = r1
            goto L_0x004e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.ids.meizu.a.b(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:21:0x0053
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final java.lang.String c(android.content.Context r9) {
        /*
            r8 = this;
            r6 = 0
            java.lang.String r0 = "Ⴓ驩◷ﾋႵ驨◭ￅჿ騩◺ﾐႽ騨◴ﾚႹ驼◬\uffd1Ⴖ驪◠ﾒႵ騨◶ﾏႵ驨◰ﾛႣ驢◲\uffd0"
            java.lang.String r0 = m4525(r0)
            java.lang.String r0 = r0.intern()
            android.net.Uri r1 = android.net.Uri.parse(r0)
            android.content.ContentResolver r0 = r9.getContentResolver()     // Catch: Throwable -> 0x004b
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: Throwable -> 0x004b
            r5 = 0
            java.lang.String r7 = "Ⴟ驧◰ﾛ"
            java.lang.String r7 = m4525(r7)     // Catch: Throwable -> 0x004b
            java.lang.String r7 = r7.intern()     // Catch: Throwable -> 0x004b
            r4[r5] = r7     // Catch: Throwable -> 0x004b
            r5 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x004b
            if (r1 == 0) goto L_0x0043
            com.jg.ids.meizu.d r0 = a(r1)     // Catch: Throwable -> 0x005d
            if (r0 == 0) goto L_0x0043
            int r2 = r0.f5490b     // Catch: Throwable -> 0x005d
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r2 == r3) goto L_0x003b
            r8.e(r9)     // Catch: Throwable -> 0x005d
        L_0x003b:
            java.lang.String r0 = r0.f5489a     // Catch: Throwable -> 0x005d
            if (r1 == 0) goto L_0x0042
            r1.close()
        L_0x0042:
            return r0
        L_0x0043:
            if (r1 == 0) goto L_0x0048
            r1.close()
        L_0x0048:
            java.lang.String r0 = ""
            goto L_0x0042
        L_0x004b:
            r0 = move-exception
            r0 = r6
        L_0x004d:
            if (r0 == 0) goto L_0x0048
            r0.close()
            goto L_0x0048
        L_0x0053:
            r0 = move-exception
        L_0x0054:
            if (r6 == 0) goto L_0x0059
            r6.close()
        L_0x0059:
            throw r0
        L_0x005a:
            r0 = move-exception
            r6 = r1
            goto L_0x0054
        L_0x005d:
            r0 = move-exception
            r0 = r1
            goto L_0x004d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.ids.meizu.a.c(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:21:0x0053
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final java.lang.String d(android.content.Context r9) {
        /*
            r8 = this;
            r6 = 0
            java.lang.String r0 = "Ⴓ驩◷ﾋႵ驨◭ￅჿ騩◺ﾐႽ騨◴ﾚႹ驼◬\uffd1Ⴖ驪◠ﾒႵ騨◶ﾏႵ驨◰ﾛႣ驢◲\uffd0"
            java.lang.String r0 = m4525(r0)
            java.lang.String r0 = r0.intern()
            android.net.Uri r1 = android.net.Uri.parse(r0)
            android.content.ContentResolver r0 = r9.getContentResolver()     // Catch: Throwable -> 0x004b
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: Throwable -> 0x004b
            r5 = 0
            java.lang.String r7 = "Ⴆ驧◰ﾛ"
            java.lang.String r7 = m4525(r7)     // Catch: Throwable -> 0x004b
            java.lang.String r7 = r7.intern()     // Catch: Throwable -> 0x004b
            r4[r5] = r7     // Catch: Throwable -> 0x004b
            r5 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x004b
            if (r1 == 0) goto L_0x0043
            com.jg.ids.meizu.d r0 = a(r1)     // Catch: Throwable -> 0x005d
            if (r0 == 0) goto L_0x0043
            int r2 = r0.f5490b     // Catch: Throwable -> 0x005d
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r2 == r3) goto L_0x003b
            r8.e(r9)     // Catch: Throwable -> 0x005d
        L_0x003b:
            java.lang.String r0 = r0.f5489a     // Catch: Throwable -> 0x005d
            if (r1 == 0) goto L_0x0042
            r1.close()
        L_0x0042:
            return r0
        L_0x0043:
            if (r1 == 0) goto L_0x0048
            r1.close()
        L_0x0048:
            java.lang.String r0 = ""
            goto L_0x0042
        L_0x004b:
            r0 = move-exception
            r0 = r6
        L_0x004d:
            if (r0 == 0) goto L_0x0048
            r0.close()
            goto L_0x0048
        L_0x0053:
            r0 = move-exception
        L_0x0054:
            if (r6 == 0) goto L_0x0059
            r6.close()
        L_0x0059:
            throw r0
        L_0x005a:
            r0 = move-exception
            r6 = r1
            goto L_0x0054
        L_0x005d:
            r0 = move-exception
            r0 = r1
            goto L_0x004d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.ids.meizu.a.d(android.content.Context):java.lang.String");
    }

    public final void a(b bVar) {
        this.f5488c = bVar;
    }

    public final void a(int i2) {
        if (this.f5488c != null) {
            this.f5488c.a(i2);
        }
    }

    private synchronized void e(Context context) {
        try {
            if (this.f5487a == null) {
                this.f5487a = new MeiZuReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(m4525("Ⴓ驩◴\uffd1Ⴝ驣◰ﾅႥ騨◿ﾓႩ驫◼\uffd1Ⴟ驶◼ﾑႹ驢▷ﾾ႓驒◐ﾰ႞驙◖ﾯ႕驈◆ﾶ႔驙◚ﾷ႑驈◞ﾺ").intern());
                context.registerReceiver(this.f5487a, intentFilter, m4525("Ⴓ驩◴\uffd1Ⴝ驣◰ﾅႥ騨◿ﾓႩ驫◼\uffd1Ⴟ驶◼ﾑႹ驢▷ﾏႵ驴◴ﾖႣ驵◰ﾐႾ騨◖ﾯ႕驈◆ﾶ႔驙◚ﾷ႑驈◞ﾺ").intern(), null);
            }
        } catch (Throwable th) {
        }
    }
}
