package com.jg.ids.g;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.jg.ids.IdsHelper;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a extends com.jg.ids.a {

    /* renamed from: b  reason: collision with root package name */
    private String f5459b;

    /* renamed from: c  reason: collision with root package name */
    private ContentObserver f5460c;

    /* renamed from: d  reason: collision with root package name */
    private ContentObserver f5461d;

    /* renamed from: e  reason: collision with root package name */
    private ContentObserver f5462e;

    /* renamed from: ًًًٍٍَُُُْْْٜٕٖٟٖٕٟٖٖٟٗ٘ٛٙ٘٘ٞٝٔٔٙٗٔٚٞ٘ٔٞ  reason: not valid java name and contains not printable characters */
    private static String m4509(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30528));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5862));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53251));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌَُُُِّّّْْٕٜٜٖٕٟٕٙٓٞٓٝٓٛٗٚٙٛٓٙٞٙ٘ٝٛٞ  reason: not valid java name and contains not printable characters */
    private static int m4510(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1732565936;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a(Context context, String str) {
        super(context, m4509("眶ᚏ큵ﾐ真ᚒ큫ﾍ眥ᚇ큧").intern());
        this.f5460c = null;
        this.f5461d = null;
        this.f5462e = null;
        this.f5459b = str;
        try {
            this.f5460c = new b(this, null, str, 0);
            this.f5461d = new b(this, null, str, 1);
            this.f5462e = new b(this, null, str, 2);
            context.getContentResolver().registerContentObserver(Uri.parse(m4509("眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾰ省ᚯ큇").intern()), true, this.f5460c);
            context.getContentResolver().registerContentObserver(Uri.parse(m4509("眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾩ省ᚯ큇ﾠ").intern() + str), true, this.f5461d);
            context.getContentResolver().registerContentObserver(Uri.parse(m4509("眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾾ省ᚯ큇ﾠ").intern() + str), true, this.f5462e);
        } catch (Throwable th) {
        }
    }

    @Override // com.jg.ids.f, com.jg.ids.k
    public final String a(Context context) {
        String a2 = super.a(context);
        if (TextUtils.isEmpty(a2)) {
            b(1, this.f5459b);
        }
        return a2;
    }

    @Override // com.jg.ids.f, com.jg.ids.k
    public final String b(Context context) {
        String b2 = super.b(context);
        if (TextUtils.isEmpty(b2)) {
            b(0, this.f5459b);
        }
        return b2;
    }

    @Override // com.jg.ids.f, com.jg.ids.k
    public final String c(Context context) {
        String c2 = super.c(context);
        if (TextUtils.isEmpty(c2)) {
            b(2, this.f5459b);
        }
        return c2;
    }

    @Override // com.jg.ids.a
    protected final void b() {
        b(1, this.f5459b);
        b(2, this.f5459b);
        b(0, this.f5459b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.a
    public final void a(Message message) {
        if (message != null) {
            try {
                if (message.what == 0) {
                    int i2 = message.getData().getInt(m4509("眴\u169f큳ﾚ").intern(), -1);
                    a(i2, a(IdsHelper.CONTEXT, i2, message.getData().getString(m4509("眡ᚖ큳ﾖ眤").intern(), "")));
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, String str) {
        try {
            Message a2 = a();
            a2.what = 0;
            Bundle bundle = new Bundle();
            bundle.putInt(m4509("眴\u169f큳ﾚ").intern(), i2);
            bundle.putString(m4509("眡ᚖ큳ﾖ眤").intern(), str);
            a2.setData(bundle);
            b(a2);
        } catch (Throwable th) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:23:0x0089
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private static java.lang.String a(android.content.Context r8, int r9, java.lang.String r10) {
        /*
            r7 = 0
            java.lang.String r6 = ""
            switch(r9) {
                case 0: goto L_0x000c;
                case 1: goto L_0x001b;
                case 2: goto L_0x0037;
                default: goto L_0x0006;
            }
        L_0x0006:
            r1 = r7
        L_0x0007:
            if (r1 != 0) goto L_0x0053
            java.lang.String r0 = ""
        L_0x000b:
            return r0
        L_0x000c:
            java.lang.String r0 = "眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾰ省ᚯ큇"
            java.lang.String r0 = m4509(r0)     // Catch: Throwable -> 0x0080
            java.lang.String r0 = r0.intern()     // Catch: Throwable -> 0x0080
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: Throwable -> 0x0080
            goto L_0x0007
        L_0x001b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0080
            java.lang.String r1 = "眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾩ省ᚯ큇ﾠ"
            java.lang.String r1 = m4509(r1)     // Catch: Throwable -> 0x0080
            java.lang.String r1 = r1.intern()     // Catch: Throwable -> 0x0080
            r0.<init>(r1)     // Catch: Throwable -> 0x0080
            java.lang.StringBuilder r0 = r0.append(r10)     // Catch: Throwable -> 0x0080
            java.lang.String r0 = r0.toString()     // Catch: Throwable -> 0x0080
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: Throwable -> 0x0080
            goto L_0x0007
        L_0x0037:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0080
            java.lang.String r1 = "眣ᚉ큭ﾋ眥ᚈ큷ￅ睯ᛉ큠ﾐ眭ᛈ큵ﾖ眶ᚉ퀭ﾉ眭ᚕ퀭ﾶ眤ᚶ큱ﾐ眶ᚏ큧ﾚ眲ᛉ큊ﾛ眥ᚈ큷ﾖ眦ᚏ큦ﾍ眉ᚂ퀬ﾾ省ᚯ큇ﾠ"
            java.lang.String r1 = m4509(r1)     // Catch: Throwable -> 0x0080
            java.lang.String r1 = r1.intern()     // Catch: Throwable -> 0x0080
            r0.<init>(r1)     // Catch: Throwable -> 0x0080
            java.lang.StringBuilder r0 = r0.append(r10)     // Catch: Throwable -> 0x0080
            java.lang.String r0 = r0.toString()     // Catch: Throwable -> 0x0080
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: Throwable -> 0x0080
            goto L_0x0007
        L_0x0053:
            android.content.ContentResolver r0 = r8.getContentResolver()     // Catch: Throwable -> 0x0080
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x0080
            if (r1 == 0) goto L_0x0099
            boolean r0 = r1.moveToNext()     // Catch: Throwable -> 0x0093
            if (r0 == 0) goto L_0x0099
            java.lang.String r0 = "眶ᚇ큯ﾊ眥"
            java.lang.String r0 = m4509(r0)     // Catch: Throwable -> 0x0093
            java.lang.String r0 = r0.intern()     // Catch: Throwable -> 0x0093
            int r0 = r1.getColumnIndex(r0)     // Catch: Throwable -> 0x0093
            java.lang.String r6 = r1.getString(r0)     // Catch: Throwable -> 0x0093
            r0 = r6
        L_0x007a:
            if (r1 == 0) goto L_0x000b
            r1.close()
            goto L_0x000b
        L_0x0080:
            r0 = move-exception
            r0 = r7
        L_0x0082:
            if (r0 == 0) goto L_0x0096
            r0.close()
            r0 = r6
            goto L_0x000b
        L_0x0089:
            r0 = move-exception
        L_0x008a:
            if (r7 == 0) goto L_0x008f
            r7.close()
        L_0x008f:
            throw r0
        L_0x0090:
            r0 = move-exception
            r7 = r1
            goto L_0x008a
        L_0x0093:
            r0 = move-exception
            r0 = r1
            goto L_0x0082
        L_0x0096:
            r0 = r6
            goto L_0x000b
        L_0x0099:
            r0 = r6
            goto L_0x007a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.ids.g.a.a(android.content.Context, int, java.lang.String):java.lang.String");
    }
}
