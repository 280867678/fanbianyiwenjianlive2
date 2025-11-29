package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

@TargetApi(17)
/* renamed from: com.google.android.exoplayer2.util.fh */
/* loaded from: classes6.dex */
public class C1396fh implements AbstractC1466hh {
    public static Boolean OooO0o0;
    public RenderScript OooO00o;
    public ScriptIntrinsicBlur OooO0O0;
    public Allocation OooO0OO;
    public Allocation OooO0Oo;

    public static boolean OooO0OO(Context context) {
        if (OooO0o0 == null && context != null) {
            OooO0o0 = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return OooO0o0 == Boolean.TRUE;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1466hh
    public void OooO00o(Bitmap bitmap, Bitmap bitmap2) {
        this.OooO0OO.copyFrom(bitmap);
        this.OooO0O0.setInput(this.OooO0OO);
        this.OooO0O0.forEach(this.OooO0Oo);
        this.OooO0Oo.copyTo(bitmap2);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1466hh
    public boolean OooO0O0(Context context, Bitmap bitmap, float f) {
        if (this.OooO00o == null) {
            try {
                RenderScript create = RenderScript.create(context);
                this.OooO00o = create;
                this.OooO0O0 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            } catch (RSRuntimeException e) {
                if (!OooO0OO(context)) {
                    release();
                    return false;
                }
                throw e;
            }
        }
        this.OooO0O0.setRadius(f);
        Allocation createFromBitmap = Allocation.createFromBitmap(this.OooO00o, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.OooO0OO = createFromBitmap;
        this.OooO0Oo = Allocation.createTyped(this.OooO00o, createFromBitmap.getType());
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1466hh
    public void release() {
        Allocation allocation = this.OooO0OO;
        if (allocation != null) {
            allocation.destroy();
            this.OooO0OO = null;
        }
        Allocation allocation2 = this.OooO0Oo;
        if (allocation2 != null) {
            allocation2.destroy();
            this.OooO0Oo = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.OooO0O0;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.OooO0O0 = null;
        }
        RenderScript renderScript = this.OooO00o;
        if (renderScript != null) {
            renderScript.destroy();
            this.OooO00o = null;
        }
    }
}
