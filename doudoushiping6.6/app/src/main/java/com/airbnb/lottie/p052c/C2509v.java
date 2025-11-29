package com.airbnb.lottie.p052c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.v */
/* loaded from: classes2.dex */
public class C2509v {
    private C2509v() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
        if (r0.equals("a") != false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008e A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.airbnb.lottie.model.content.Mask m67584a(android.util.JsonReader r10, com.airbnb.lottie.C2535f r11) throws java.io.IOException {
        /*
            r10.beginObject()
            r0 = 0
            r1 = r0
            r2 = r1
        L6:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto Lbd
            java.lang.String r3 = r10.nextName()
            int r4 = r3.hashCode()
            r5 = 111(0x6f, float:1.56E-43)
            r6 = 0
            r7 = -1
            r8 = 2
            r9 = 1
            if (r4 == r5) goto L3a
            r5 = 3588(0xe04, float:5.028E-42)
            if (r4 == r5) goto L30
            r5 = 3357091(0x3339a3, float:4.704286E-39)
            if (r4 == r5) goto L26
            goto L44
        L26:
            java.lang.String r4 = "mode"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L44
            r4 = 0
            goto L45
        L30:
            java.lang.String r4 = "pt"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L44
            r4 = 1
            goto L45
        L3a:
            java.lang.String r4 = "o"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L44
            r4 = 2
            goto L45
        L44:
            r4 = -1
        L45:
            if (r4 == 0) goto L59
            if (r4 == r9) goto L54
            if (r4 == r8) goto L4f
            r10.skipValue()
            goto L6
        L4f:
            com.airbnb.lottie.model.a.d r2 = com.airbnb.lottie.p052c.C2490d.m67628b(r10, r11)
            goto L6
        L54:
            com.airbnb.lottie.model.a.h r1 = com.airbnb.lottie.p052c.C2490d.m67625e(r10, r11)
            goto L6
        L59:
            java.lang.String r0 = r10.nextString()
            int r4 = r0.hashCode()
            r5 = 97
            if (r4 == r5) goto L82
            r5 = 105(0x69, float:1.47E-43)
            if (r4 == r5) goto L78
            r5 = 115(0x73, float:1.61E-43)
            if (r4 == r5) goto L6e
            goto L8b
        L6e:
            java.lang.String r4 = "s"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L8b
            r6 = 1
            goto L8c
        L78:
            java.lang.String r4 = "i"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L8b
            r6 = 2
            goto L8c
        L82:
            java.lang.String r4 = "a"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L8b
            goto L8c
        L8b:
            r6 = -1
        L8c:
            if (r6 == 0) goto Lb9
            if (r6 == r9) goto Lb5
            if (r6 == r8) goto Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Unknown mask mode "
            r0.append(r4)
            r0.append(r3)
            java.lang.String r3 = ". Defaulting to Add."
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "LOTTIE"
            android.util.Log.w(r3, r0)
            com.airbnb.lottie.model.content.Mask$MaskMode r0 = com.airbnb.lottie.model.content.Mask.MaskMode.MaskModeAdd
            goto L6
        Lb1:
            com.airbnb.lottie.model.content.Mask$MaskMode r0 = com.airbnb.lottie.model.content.Mask.MaskMode.MaskModeIntersect
            goto L6
        Lb5:
            com.airbnb.lottie.model.content.Mask$MaskMode r0 = com.airbnb.lottie.model.content.Mask.MaskMode.MaskModeSubtract
            goto L6
        Lb9:
            com.airbnb.lottie.model.content.Mask$MaskMode r0 = com.airbnb.lottie.model.content.Mask.MaskMode.MaskModeAdd
            goto L6
        Lbd:
            r10.endObject()
            com.airbnb.lottie.model.content.Mask r10 = new com.airbnb.lottie.model.content.Mask
            r10.<init>(r0, r1, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.p052c.C2509v.m67584a(android.util.JsonReader, com.airbnb.lottie.f):com.airbnb.lottie.model.content.Mask");
    }
}
