package com.slzhibo.library.utils.transformations.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.renderscript.Allocation;
import android.renderscript.Allocation.MipmapControl;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.RenderScript.RSMessageHandler;
import android.renderscript.ScriptIntrinsicBlur;

public class SupportRSBlur {
    @TargetApi(18)
    public static Bitmap blur(Context context, Bitmap bitmap, int i) throws RSRuntimeException {
        Allocation createFromBitmap;
        Allocation allocation = null;
        try {
            context = RenderScript.create(context);
            try {
                context.setMessageHandler(new RSMessageHandler());
                createFromBitmap = Allocation.createFromBitmap(context, bitmap, MipmapControl.MIPMAP_NONE, 1);
            } catch (Throwable th) {
                bitmap = th;
                i = 0;
                createFromBitmap = i;
                if (context != null) {
                    if (VERSION.SDK_INT < 23) {
                        context.destroy();
                    } else {
                        RenderScript.releaseAllContexts();
                    }
                }
                if (createFromBitmap != null) {
                    createFromBitmap.destroy();
                }
                if (allocation != null) {
                    allocation.destroy();
                }
                if (i != 0) {
                    i.destroy();
                }
                throw bitmap;
            }
            try {
                Allocation createTyped = Allocation.createTyped(context, createFromBitmap.getType());
                try {
                    allocation = ScriptIntrinsicBlur.create(context, Element.U8_4(context));
                    allocation.setInput(createFromBitmap);
                    allocation.setRadius((float) i);
                    allocation.forEach(createTyped);
                    createTyped.copyTo(bitmap);
                    if (context != null) {
                        if (VERSION.SDK_INT >= 23) {
                            RenderScript.releaseAllContexts();
                        } else {
                            context.destroy();
                        }
                    }
                    if (createFromBitmap != null) {
                        createFromBitmap.destroy();
                    }
                    if (createTyped != null) {
                        createTyped.destroy();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    return bitmap;
                } catch (Throwable th2) {
                    bitmap = th2;
                    i = allocation;
                    allocation = createTyped;
                    if (context != null) {
                        if (VERSION.SDK_INT < 23) {
                            context.destroy();
                        } else {
                            RenderScript.releaseAllContexts();
                        }
                    }
                    if (createFromBitmap != null) {
                        createFromBitmap.destroy();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (i != 0) {
                        i.destroy();
                    }
                    throw bitmap;
                }
            } catch (Throwable th3) {
                bitmap = th3;
                i = 0;
                if (context != null) {
                    if (VERSION.SDK_INT < 23) {
                        RenderScript.releaseAllContexts();
                    } else {
                        context.destroy();
                    }
                }
                if (createFromBitmap != null) {
                    createFromBitmap.destroy();
                }
                if (allocation != null) {
                    allocation.destroy();
                }
                if (i != 0) {
                    i.destroy();
                }
                throw bitmap;
            }
        } catch (Throwable th4) {
            bitmap = th4;
            context = null;
            i = context;
            createFromBitmap = i;
            if (context != null) {
                if (VERSION.SDK_INT < 23) {
                    RenderScript.releaseAllContexts();
                } else {
                    context.destroy();
                }
            }
            if (createFromBitmap != null) {
                createFromBitmap.destroy();
            }
            if (allocation != null) {
                allocation.destroy();
            }
            if (i != 0) {
                i.destroy();
            }
            throw bitmap;
        }
    }
}
