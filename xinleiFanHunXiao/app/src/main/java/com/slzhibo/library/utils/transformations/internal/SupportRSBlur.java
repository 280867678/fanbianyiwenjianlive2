package com.slzhibo.library.utils.transformations.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* loaded from: classes12.dex */
public class SupportRSBlur {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    @TargetApi(18)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap blur(Context context, Bitmap bitmap, int i) throws RSRuntimeException {
        Throwable th;
        RenderScript renderScript;
        Allocation allocation;
        Allocation allocation2 = null;
        ScriptIntrinsicBlur scriptIntrinsicBlur = null;
        allocation2 = null;
        try {
            renderScript = RenderScript.create(context);
            try {
                renderScript.setMessageHandler(new RenderScript.RSMessageHandler());
                allocation = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                try {
                    Allocation createTyped = Allocation.createTyped(renderScript, allocation.getType());
                    try {
                        scriptIntrinsicBlur = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                        scriptIntrinsicBlur.setInput(allocation);
                        scriptIntrinsicBlur.setRadius(i);
                        scriptIntrinsicBlur.forEach(createTyped);
                        createTyped.copyTo(bitmap);
                        if (renderScript != null) {
                            if (Build.VERSION.SDK_INT >= 23) {
                                RenderScript.releaseAllContexts();
                            } else {
                                renderScript.destroy();
                            }
                        }
                        if (allocation != null) {
                            allocation.destroy();
                        }
                        if (createTyped != null) {
                            createTyped.destroy();
                        }
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                        }
                        return bitmap;
                    } catch (Throwable th2) {
                        th = th2;
                        allocation2 = createTyped;
                        if (renderScript != null) {
                            if (Build.VERSION.SDK_INT >= 23) {
                                RenderScript.releaseAllContexts();
                            } else {
                                renderScript.destroy();
                            }
                        }
                        if (allocation != null) {
                            allocation.destroy();
                        }
                        if (allocation2 != null) {
                            allocation2.destroy();
                        }
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    scriptIntrinsicBlur = null;
                }
            } catch (Throwable th4) {
                th = th4;
                scriptIntrinsicBlur = null;
                allocation = scriptIntrinsicBlur;
                if (renderScript != null) {
                }
                if (allocation != null) {
                }
                if (allocation2 != null) {
                }
                if (scriptIntrinsicBlur != null) {
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            renderScript = null;
            scriptIntrinsicBlur = null;
        }
    }
}
