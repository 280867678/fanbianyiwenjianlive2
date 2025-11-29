package p000a.p001a.p002a.p003a.p004a;

/* renamed from: a.a.a.a.a.b */
/* loaded from: classes.dex */
public class RSBlur {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    @android.annotation.TargetApi(18)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m26286a(android.content.Context r4, android.graphics.Bitmap r5, int r6) throws android.renderscript.RSRuntimeException {
        /*
            r0 = 0
            android.renderscript.RenderScript r4 = android.renderscript.RenderScript.create(r4)     // Catch: all -> 0x0050
            android.renderscript.RenderScript$RSMessageHandler r1 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: all -> 0x004d
            r1.<init>()     // Catch: all -> 0x004d
            r4.setMessageHandler(r1)     // Catch: all -> 0x004d
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: all -> 0x004d
            r2 = 1
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createFromBitmap(r4, r5, r1, r2)     // Catch: all -> 0x004d
            android.renderscript.Type r2 = r1.getType()     // Catch: all -> 0x004a
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createTyped(r4, r2)     // Catch: all -> 0x004a
            android.renderscript.Element r3 = android.renderscript.Element.U8_4(r4)     // Catch: all -> 0x0046
            android.renderscript.ScriptIntrinsicBlur r0 = android.renderscript.ScriptIntrinsicBlur.create(r4, r3)     // Catch: all -> 0x0046
            r0.setInput(r1)     // Catch: all -> 0x0046
            float r6 = (float) r6     // Catch: all -> 0x0046
            r0.setRadius(r6)     // Catch: all -> 0x0046
            r0.forEach(r2)     // Catch: all -> 0x0046
            r2.copyTo(r5)     // Catch: all -> 0x0046
            if (r4 == 0) goto L_0x0036
            r4.destroy()
        L_0x0036:
            if (r1 == 0) goto L_0x003b
            r1.destroy()
        L_0x003b:
            if (r2 == 0) goto L_0x0040
            r2.destroy()
        L_0x0040:
            if (r0 == 0) goto L_0x0045
            r0.destroy()
        L_0x0045:
            return r5
        L_0x0046:
            r5 = move-exception
            r6 = r0
            r0 = r2
            goto L_0x0054
        L_0x004a:
            r5 = move-exception
            r6 = r0
            goto L_0x0054
        L_0x004d:
            r5 = move-exception
            r6 = r0
            goto L_0x0053
        L_0x0050:
            r5 = move-exception
            r4 = r0
            r6 = r4
        L_0x0053:
            r1 = r6
        L_0x0054:
            if (r4 == 0) goto L_0x0059
            r4.destroy()
        L_0x0059:
            if (r1 == 0) goto L_0x005e
            r1.destroy()
        L_0x005e:
            if (r0 == 0) goto L_0x0063
            r0.destroy()
        L_0x0063:
            if (r6 == 0) goto L_0x0068
            r6.destroy()
        L_0x0068:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.p001a.p002a.p003a.p004a.RSBlur.m26286a(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }
}
