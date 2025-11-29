package com.pili.pldroid.player.common;

/* renamed from: com.pili.pldroid.player.common.b */
/* loaded from: classes.dex */
public class ViewMeasurer {

    /* compiled from: ViewMeasurer.java */
    /* renamed from: com.pili.pldroid.player.common.b$a */
    /* loaded from: classes.dex */
    public static class C3717a {

        /* renamed from: a */
        public final int f17307a;

        /* renamed from: b */
        public final int f17308b;

        /* renamed from: c */
        public final int f17309c;

        /* renamed from: d */
        public final int f17310d;

        public C3717a(int i, int i2, int i3, int i4) {
            this.f17307a = i;
            this.f17308b = i2;
            this.f17309c = i3;
            this.f17310d = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
        if (r10 > r5) goto L_0x00a4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.pili.pldroid.player.common.ViewMeasurer.C3717a m6760a(int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            int r0 = android.view.View.getDefaultSize(r7, r5)
            int r1 = android.view.View.getDefaultSize(r8, r6)
            r2 = 5678(0x162e, float:7.957E-42)
            if (r9 == r2) goto L_0x0010
            r2 = 4567(0x11d7, float:6.4E-42)
            if (r9 != r2) goto L_0x001a
        L_0x0010:
            if (r10 <= 0) goto L_0x001a
            if (r11 <= 0) goto L_0x001a
            com.pili.pldroid.player.common.b$a r4 = new com.pili.pldroid.player.common.b$a
            r4.<init>(r10, r11, r7, r8)
            return r4
        L_0x001a:
            if (r4 != 0) goto L_0x002a
            if (r7 != 0) goto L_0x001f
            goto L_0x0020
        L_0x001f:
            r0 = r7
        L_0x0020:
            if (r8 != 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = r8
        L_0x0024:
            com.pili.pldroid.player.common.b$a r4 = new com.pili.pldroid.player.common.b$a
            r4.<init>(r0, r1, r7, r8)
            return r4
        L_0x002a:
            if (r7 <= 0) goto L_0x00aa
            if (r8 > 0) goto L_0x0030
            goto L_0x00aa
        L_0x0030:
            int r9 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r10 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            r11 = 1073741824(0x40000000, float:2.0)
            if (r9 != r11) goto L_0x0078
            if (r10 != r11) goto L_0x0078
            float r9 = (float) r5
            float r10 = (float) r6
            float r11 = r9 / r10
            switch(r4) {
                case 3: goto L_0x0055;
                case 4: goto L_0x0051;
                default: goto L_0x004d;
            }
        L_0x004d:
            float r2 = (float) r7
            float r3 = (float) r8
            float r2 = r2 / r3
            goto L_0x0058
        L_0x0051:
            r2 = 1068149419(0x3faaaaab, float:1.3333334)
            goto L_0x0058
        L_0x0055:
            r2 = 1071877689(0x3fe38e39, float:1.7777778)
        L_0x0058:
            switch(r4) {
                case 1: goto L_0x006b;
                case 2: goto L_0x005e;
                case 3: goto L_0x006b;
                case 4: goto L_0x006b;
                default: goto L_0x005b;
            }
        L_0x005b:
            r5 = r0
            r6 = r1
            goto L_0x00a4
        L_0x005e:
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 <= 0) goto L_0x0067
            float r10 = r10 * r2
            int r0 = (int) r10
            r5 = r0
            goto L_0x00a4
        L_0x0067:
            float r9 = r9 / r2
            int r1 = (int) r9
            r6 = r1
            goto L_0x00a4
        L_0x006b:
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 <= 0) goto L_0x0073
            float r9 = r9 / r2
            int r1 = (int) r9
            r6 = r1
            goto L_0x00a4
        L_0x0073:
            float r10 = r10 * r2
            int r0 = (int) r10
            r5 = r0
            goto L_0x00a4
        L_0x0078:
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 != r11) goto L_0x0086
            int r9 = r5 * r8
            int r9 = r9 / r7
            if (r10 != r4) goto L_0x0084
            if (r9 <= r6) goto L_0x0084
            goto L_0x00a4
        L_0x0084:
            r6 = r9
            goto L_0x00a4
        L_0x0086:
            if (r10 != r11) goto L_0x0092
            int r10 = r6 * r7
            int r10 = r10 / r8
            if (r9 != r4) goto L_0x0090
            if (r10 <= r5) goto L_0x0090
            goto L_0x00a4
        L_0x0090:
            r5 = r10
            goto L_0x00a4
        L_0x0092:
            if (r10 != r4) goto L_0x009a
            if (r8 <= r6) goto L_0x009a
            int r10 = r6 * r7
            int r10 = r10 / r8
            goto L_0x009c
        L_0x009a:
            r10 = r7
            r6 = r8
        L_0x009c:
            if (r9 != r4) goto L_0x0090
            if (r10 <= r5) goto L_0x0090
            int r4 = r5 * r8
            int r6 = r4 / r7
        L_0x00a4:
            com.pili.pldroid.player.common.b$a r4 = new com.pili.pldroid.player.common.b$a
            r4.<init>(r5, r6, r7, r8)
            return r4
        L_0x00aa:
            com.pili.pldroid.player.common.b$a r4 = new com.pili.pldroid.player.common.b$a
            r4.<init>(r0, r1, r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pili.pldroid.player.common.ViewMeasurer.m6760a(int, int, int, int, int, int, int, int):com.pili.pldroid.player.common.b$a");
    }
}
