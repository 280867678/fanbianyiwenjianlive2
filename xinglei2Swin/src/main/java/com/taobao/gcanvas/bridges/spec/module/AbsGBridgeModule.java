package com.taobao.gcanvas.bridges.spec.module;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.adapters.img.IGImageLoader;
import com.taobao.gcanvas.adapters.img.IGImageLoader.ImageCallback;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;
import com.taobao.gcanvas.util.GLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;
import org.json.JSONArray;

public abstract class AbsGBridgeModule<JSCallback> implements IGBridgeModule<JSCallback> {
    public static final String TAG = "AbsGBridgeModule";
    protected HashMap<String, ArrayList<JSCallback>> mCallbacks = new HashMap();
    protected HashMap<String, GImageLoadInfo> mImageIdCache = new HashMap();
    protected IGImageLoader mImageLoader;

    private static abstract class AbsImageCallback implements ImageCallback {
        final AtomicBoolean finished;
        private final Object sync;

        protected abstract void doSuccessAction(Bitmap bitmap);

        private AbsImageCallback() {
            this.sync = new Object();
            this.finished = new AtomicBoolean(false);
        }

        public void onSuccess(Bitmap bitmap) {
            doSuccessAction(bitmap);
            synchronized (this.sync) {
                this.sync.notifyAll();
                this.finished.set(true);
            }
        }

        public void onFail(Object obj) {
            synchronized (this.sync) {
                this.sync.notifyAll();
                this.finished.set(true);
            }
        }

        public void onCancel() {
            synchronized (this.sync) {
                this.sync.notifyAll();
                this.finished.set(true);
            }
        }

        protected void waitTillFinish() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r0 = r2.sync;
            monitor-enter(r0);
        L_0x0003:
            r1 = r2.finished;	 Catch:{ all -> 0x0013 }
            r1 = r1.get();	 Catch:{ all -> 0x0013 }
            if (r1 != 0) goto L_0x0011;
        L_0x000b:
            r1 = r2.sync;	 Catch:{ InterruptedException -> 0x0011 }
            r1.wait();	 Catch:{ InterruptedException -> 0x0011 }
            goto L_0x0003;
        L_0x0011:
            monitor-exit(r0);	 Catch:{ all -> 0x0013 }
            return;	 Catch:{ all -> 0x0013 }
        L_0x0013:
            r1 = move-exception;	 Catch:{ all -> 0x0013 }
            monitor-exit(r0);	 Catch:{ all -> 0x0013 }
            goto L_0x0017;
        L_0x0016:
            throw r1;
        L_0x0017:
            goto L_0x0016;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.AbsImageCallback.waitTillFinish():void");
        }
    }

    public abstract Context getContext();

    protected abstract IJSCallbackDataFactory getDataFactory();

    protected abstract void invokeCallback(JSCallback jSCallback, Object obj);

    public void setImageLoader(IGImageLoader iGImageLoader) {
        this.mImageLoader = iGImageLoader;
    }

    public void bindImageTexture(String str, String str2, int i, JSCallback jSCallback) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str2.startsWith("data:image")) {
                    Bitmap handleBase64Texture = handleBase64Texture(str2.substring(str2.indexOf("base64,") + 7));
                    if (handleBase64Texture != null) {
                        GCanvasJNI.bindTexture(str, handleBase64Texture, 0, 3553, 0, 6408, 6408, 5121);
                        return;
                    } else {
                        GLog.d("decode base64 texture failed,bitmap is null.");
                        return;
                    }
                }
                IJSCallbackMap createJSCallbackMap = getDataFactory().createJSCallbackMap();
                final String str3 = str;
                final int i2 = i;
                final JSCallback jSCallback2 = jSCallback;
                final IJSCallbackMap iJSCallbackMap = createJSCallbackMap;
                final String str4 = str2;
                AnonymousClass1 anonymousClass1 = new AbsImageCallback() {
                    protected void doSuccessAction(Bitmap bitmap) {
                        if (bitmap != null) {
                            GCanvasJNI.bindTexture(str3, bitmap, i2, 3553, 0, 6408, 6408, 5121);
                        } else {
                            GLog.d("bitmap is null in teximage2D.");
                        }
                        if (jSCallback2 != null && bitmap != null) {
                            iJSCallbackMap.putString("url", str4);
                            iJSCallbackMap.putInt("width", bitmap.getWidth());
                            iJSCallbackMap.putInt("height", bitmap.getHeight());
                        }
                    }
                };
                this.mImageLoader.load(getContext(), str2, anonymousClass1);
                anonymousClass1.waitTillFinish();
                invokeCallback(jSCallback, createJSCallbackMap);
            } catch (String str5) {
                GLog.e(TAG, str5.getMessage(), str5);
            }
        }
    }

    public void setLogLevel(int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "debug";
        if (r3 == 0) goto L_0x0016;
    L_0x0004:
        r1 = 1;
        if (r3 == r1) goto L_0x0014;
    L_0x0007:
        r1 = 2;
        if (r3 == r1) goto L_0x0011;
    L_0x000a:
        r1 = 3;
        if (r3 == r1) goto L_0x000e;
    L_0x000d:
        goto L_0x0016;
    L_0x000e:
        r0 = "error";	 Catch:{ NumberFormatException -> 0x0016 }
        goto L_0x0016;	 Catch:{ NumberFormatException -> 0x0016 }
    L_0x0011:
        r0 = "warn";	 Catch:{ NumberFormatException -> 0x0016 }
        goto L_0x0016;	 Catch:{ NumberFormatException -> 0x0016 }
    L_0x0014:
        r0 = "info";	 Catch:{ NumberFormatException -> 0x0016 }
    L_0x0016:
        com.taobao.gcanvas.GCanvasJNI.setLogLevel(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.setLogLevel(int):void");
    }

    public void texSubImage2D(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2) {
        AbsGBridgeModule absGBridgeModule = this;
        String str3 = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str3.startsWith("data:image")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("base64,");
                    stringBuilder.append(7);
                    Bitmap handleBase64Texture = handleBase64Texture(str3.substring(str3.indexOf(stringBuilder.toString())));
                    if (handleBase64Texture != null) {
                        GCanvasJNI.texSubImage2D(str, handleBase64Texture, 0, i, i2, i3, i4, i5, i6);
                        return;
                    } else {
                        GLog.d("[texSubImage2D] decode base64 texture failed,bitmap is null.");
                        return;
                    }
                }
                final String str4 = str;
                final int i7 = i;
                final int i8 = i2;
                final int i9 = i3;
                final int i10 = i4;
                final int i11 = i5;
                final int i12 = i6;
                AnonymousClass2 anonymousClass2 = new AbsImageCallback() {
                    protected void doSuccessAction(Bitmap bitmap) {
                        if (bitmap != null) {
                            GLog.d("[texSubImage2D] start to bindtexture in 3dmodule.");
                            GCanvasJNI.texSubImage2D(str4, bitmap, 0, i7, i8, i9, i10, i11, i12);
                            return;
                        }
                        GLog.d("[texSubImage2D] bitmap is null.");
                    }
                };
                absGBridgeModule.mImageLoader.load(getContext(), str3, anonymousClass2);
                anonymousClass2.waitTillFinish();
            } catch (Throwable th) {
                GLog.e(TAG, th.getMessage(), th);
            }
        }
    }

    public void texImage2D(String str, int i, int i2, int i3, int i4, int i5, String str2) {
        AbsGBridgeModule absGBridgeModule = this;
        String str3 = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str3.startsWith("data:image")) {
                    Bitmap handleBase64Texture = handleBase64Texture(str3.substring(str3.indexOf("base64,") + 7));
                    if (handleBase64Texture != null) {
                        GCanvasJNI.bindTexture(str, handleBase64Texture, 0, i, i2, i3, i4, i5);
                        return;
                    } else {
                        GLog.d("decode base64 texture failed,bitmap is null.");
                        return;
                    }
                }
                final String str4 = str;
                final int i6 = i;
                final int i7 = i2;
                final int i8 = i3;
                final int i9 = i4;
                final int i10 = i5;
                AnonymousClass3 anonymousClass3 = new AbsImageCallback() {
                    protected void doSuccessAction(Bitmap bitmap) {
                        if (bitmap != null) {
                            GCanvasJNI.bindTexture(str4, bitmap, 0, i6, i7, i8, i9, i10);
                            return;
                        }
                        GLog.d("bitmap is null in teximage2D.");
                    }
                };
                absGBridgeModule.mImageLoader.load(getContext(), str3, anonymousClass3);
                anonymousClass3.waitTillFinish();
            } catch (Throwable th) {
                GLog.e(TAG, th.getMessage(), th);
            }
        }
    }

    public void preLoadImage(JSONArray jSONArray, JSCallback jSCallback) {
        IJSCallbackMap createJSCallbackMap = getDataFactory().createJSCallbackMap();
        String str = "invalid input param. specify an json array which length is 2, and index 0 is url to load, index 1 is image id.";
        String str2 = "error";
        if (jSONArray != null) {
            if (jSONArray.length() == 2) {
                try {
                    String string = jSONArray.getString(0);
                    final int i = jSONArray.getInt(1);
                    if (TextUtils.isEmpty(string) != null) {
                        createJSCallbackMap.putString(str2, str);
                        return;
                    }
                    try {
                        final IJSCallbackMap createJSCallbackMap2 = getDataFactory().createJSCallbackMap();
                        String str3 = "height";
                        str = "width";
                        String str4 = "url";
                        String str5 = "id";
                        if (string.startsWith("data:image") != null) {
                            jSONArray = handleBase64Texture(string.substring(string.indexOf("base64,") + 7));
                            if (jSONArray != null) {
                                createJSCallbackMap2.putInt(str5, i);
                                createJSCallbackMap2.putString(str4, string);
                                createJSCallbackMap2.putInt(str, jSONArray.getWidth());
                                createJSCallbackMap2.putInt(str3, jSONArray.getHeight());
                            } else {
                                jSONArray = new StringBuilder();
                                jSONArray.append("process base64 failed,url=");
                                jSONArray.append(string);
                                createJSCallbackMap2.putString(str2, jSONArray.toString());
                            }
                            invokeCallback(jSCallback, createJSCallbackMap2);
                            return;
                        }
                        jSONArray = (GImageLoadInfo) this.mImageIdCache.get(string);
                        if (jSONArray == null) {
                            jSONArray = new GImageLoadInfo();
                            this.mImageIdCache.put(string, jSONArray);
                        }
                        if (jSONArray.status.get() == -1) {
                            jSONArray.status.set(256);
                            jSONArray.id = i;
                            jSONArray = (ArrayList) this.mCallbacks.get(string);
                            if (jSONArray == null) {
                                jSONArray = new ArrayList();
                                this.mCallbacks.put(string, jSONArray);
                            }
                            jSONArray.add(jSCallback);
                            final String str6 = string;
                            final JSCallback jSCallback2 = jSCallback;
                            this.mImageLoader.load(getContext(), string, new ImageCallback() {
                                public void onCancel() {
                                }

                                public void onSuccess(android.graphics.Bitmap r5) {
                                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                                    /*
                                    r4 = this;
                                    if (r5 == 0) goto L_0x0079;
                                L_0x0002:
                                    r0 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;
                                    r0 = r0.mImageIdCache;
                                    r1 = r6;
                                    r0 = r0.get(r1);
                                    r0 = (com.taobao.gcanvas.bridges.spec.module.GImageLoadInfo) r0;
                                    r1 = r5.getWidth();
                                    r0.width = r1;
                                    r5 = r5.getHeight();
                                    r0.height = r5;
                                    r5 = r7;
                                    r1 = r8;
                                    r2 = "id";
                                    r5.putInt(r2, r1);
                                    r5 = r7;
                                    r1 = r6;
                                    r2 = "url";
                                    r5.putString(r2, r1);
                                    r5 = r7;
                                    r1 = r0.width;
                                    r2 = "width";
                                    r5.putInt(r2, r1);
                                    r5 = r7;
                                    r1 = r0.height;
                                    r2 = "height";
                                    r5.putInt(r2, r1);
                                    r5 = r0.status;
                                    r1 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
                                    r5.set(r1);
                                    r5 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x0069 }
                                    r5 = r5.mCallbacks;	 Catch:{ all -> 0x0069 }
                                    r1 = r6;	 Catch:{ all -> 0x0069 }
                                    r5 = r5.remove(r1);	 Catch:{ all -> 0x0069 }
                                    r5 = (java.util.ArrayList) r5;	 Catch:{ all -> 0x0069 }
                                    if (r5 == 0) goto L_0x00af;	 Catch:{ all -> 0x0069 }
                                L_0x0053:
                                    r5 = r5.iterator();	 Catch:{ all -> 0x0069 }
                                L_0x0057:
                                    r1 = r5.hasNext();	 Catch:{ all -> 0x0069 }
                                    if (r1 == 0) goto L_0x00af;	 Catch:{ all -> 0x0069 }
                                L_0x005d:
                                    r1 = r5.next();	 Catch:{ all -> 0x0069 }
                                    r2 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x0069 }
                                    r3 = r7;	 Catch:{ all -> 0x0069 }
                                    r2.invokeCallback(r1, r3);	 Catch:{ all -> 0x0069 }
                                    goto L_0x0057;
                                L_0x0069:
                                    r5 = r0.status;
                                    r0 = -1;
                                    r5.set(r0);
                                    r5 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;
                                    r0 = r9;
                                    r1 = r7;
                                    r5.invokeCallback(r0, r1);
                                    goto L_0x00af;
                                L_0x0079:
                                    r5 = r7;
                                    r0 = "error";
                                    r1 = "bitmap load failed";
                                    r5.putString(r0, r1);
                                    r5 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x00a6 }
                                    r5 = r5.mCallbacks;	 Catch:{ all -> 0x00a6 }
                                    r0 = r6;	 Catch:{ all -> 0x00a6 }
                                    r5 = r5.remove(r0);	 Catch:{ all -> 0x00a6 }
                                    r5 = (java.util.ArrayList) r5;	 Catch:{ all -> 0x00a6 }
                                    if (r5 == 0) goto L_0x00af;	 Catch:{ all -> 0x00a6 }
                                L_0x0090:
                                    r5 = r5.iterator();	 Catch:{ all -> 0x00a6 }
                                L_0x0094:
                                    r0 = r5.hasNext();	 Catch:{ all -> 0x00a6 }
                                    if (r0 == 0) goto L_0x00af;	 Catch:{ all -> 0x00a6 }
                                L_0x009a:
                                    r0 = r5.next();	 Catch:{ all -> 0x00a6 }
                                    r1 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x00a6 }
                                    r2 = r7;	 Catch:{ all -> 0x00a6 }
                                    r1.invokeCallback(r0, r2);	 Catch:{ all -> 0x00a6 }
                                    goto L_0x0094;
                                L_0x00a6:
                                    r5 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;
                                    r0 = r9;
                                    r1 = r7;
                                    r5.invokeCallback(r0, r1);
                                L_0x00af:
                                    return;
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.4.onSuccess(android.graphics.Bitmap):void");
                                }

                                public void onFail(java.lang.Object r4) {
                                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                                    /*
                                    r3 = this;
                                    r4 = r7;
                                    r0 = "error";
                                    r1 = "bitmap load failed";
                                    r4.putString(r0, r1);
                                    r4 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x002d }
                                    r4 = r4.mCallbacks;	 Catch:{ all -> 0x002d }
                                    r0 = r6;	 Catch:{ all -> 0x002d }
                                    r4 = r4.remove(r0);	 Catch:{ all -> 0x002d }
                                    r4 = (java.util.ArrayList) r4;	 Catch:{ all -> 0x002d }
                                    if (r4 == 0) goto L_0x0036;	 Catch:{ all -> 0x002d }
                                L_0x0017:
                                    r4 = r4.iterator();	 Catch:{ all -> 0x002d }
                                L_0x001b:
                                    r0 = r4.hasNext();	 Catch:{ all -> 0x002d }
                                    if (r0 == 0) goto L_0x0036;	 Catch:{ all -> 0x002d }
                                L_0x0021:
                                    r0 = r4.next();	 Catch:{ all -> 0x002d }
                                    r1 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;	 Catch:{ all -> 0x002d }
                                    r2 = r7;	 Catch:{ all -> 0x002d }
                                    r1.invokeCallback(r0, r2);	 Catch:{ all -> 0x002d }
                                    goto L_0x001b;
                                L_0x002d:
                                    r4 = com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.this;
                                    r0 = r9;
                                    r1 = r7;
                                    r4.invokeCallback(r0, r1);
                                L_0x0036:
                                    return;
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule.4.onFail(java.lang.Object):void");
                                }
                            });
                        } else if (256 == jSONArray.status.get()) {
                            jSONArray = (ArrayList) this.mCallbacks.get(string);
                            if (jSONArray == null) {
                                jSONArray = new ArrayList();
                                this.mCallbacks.put(string, jSONArray);
                            }
                            jSONArray.add(jSCallback);
                        } else if (512 == jSONArray.status.get()) {
                            createJSCallbackMap2.putInt(str5, i);
                            createJSCallbackMap2.putString(str4, string);
                            createJSCallbackMap2.putInt(str, jSONArray.width);
                            createJSCallbackMap2.putInt(str3, jSONArray.height);
                            ArrayList arrayList = (ArrayList) this.mCallbacks.remove(string);
                            if (arrayList != null) {
                                jSONArray = arrayList.iterator();
                                while (jSONArray.hasNext()) {
                                    jSONArray.next();
                                    invokeCallback(jSCallback, createJSCallbackMap2);
                                }
                            }
                            invokeCallback(jSCallback, createJSCallbackMap2);
                        }
                        return;
                    } catch (JSONArray jSONArray2) {
                        Log.e(TAG, jSONArray2.getMessage(), jSONArray2);
                    }
                } catch (JSONArray jSONArray22) {
                    createJSCallbackMap.putString(str2, str);
                    str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("error parse preload image data:");
                    stringBuilder.append(jSONArray22.getMessage());
                    GLog.d(str, stringBuilder.toString());
                    invokeCallback(jSCallback, createJSCallbackMap);
                    return;
                }
            }
        }
        createJSCallbackMap.putString(str2, str);
        invokeCallback(jSCallback, createJSCallbackMap);
    }

    public Bitmap handleBase64Texture(String str) {
        try {
            str = decode(str.getBytes());
            return BitmapFactory.decodeByteArray(str, 0, str.length);
        } catch (String str2) {
            String str3 = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error in processing base64Texture,error=");
            stringBuilder.append(str2);
            Log.e(str3, stringBuilder.toString());
            return null;
        }
    }

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }

    public static byte[] decode(byte[] bArr, int i) {
        int i2 = (i / 4) * 3;
        if (i2 == 0) {
            return new byte[0];
        }
        Object obj = new byte[i2];
        int i3 = 0;
        while (true) {
            byte b = bArr[i - 1];
            if (!(b == (byte) 10 || b == HttpTokens.CARRIAGE_RETURN || b == HttpTokens.SPACE)) {
                if (b != (byte) 9) {
                    if (b != (byte) 61) {
                        break;
                    }
                    i3++;
                }
            }
            i--;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            byte b2 = bArr[i7];
            if (!(b2 == (byte) 10 || b2 == HttpTokens.CARRIAGE_RETURN || b2 == HttpTokens.SPACE)) {
                if (b2 != (byte) 9) {
                    int i8;
                    if (b2 >= (byte) 65 && b2 <= (byte) 90) {
                        i8 = b2 - 65;
                    } else if (b2 >= (byte) 97 && b2 <= (byte) 122) {
                        i8 = b2 - 71;
                    } else if (b2 >= TarConstants.LF_NORMAL && b2 <= (byte) 57) {
                        i8 = b2 + 4;
                    } else if (b2 == (byte) 43) {
                        i8 = 62;
                    } else if (b2 != (byte) 47) {
                        return null;
                    } else {
                        i8 = 63;
                    }
                    i4 = (i4 << 6) | ((byte) i8);
                    if (i6 % 4 == 3) {
                        i8 = i5 + 1;
                        obj[i5] = (byte) (i4 >> 16);
                        i5 = i8 + 1;
                        obj[i8] = (byte) (i4 >> 8);
                        i8 = i5 + 1;
                        obj[i5] = (byte) i4;
                        i5 = i8;
                    }
                    i6++;
                }
            }
        }
        if (i3 > 0) {
            bArr = i4 << (i3 * 6);
            i = i5 + 1;
            obj[i5] = (byte) (bArr >> 16);
            if (i3 == 1) {
                i5 = i + 1;
                obj[i] = (byte) (bArr >> 8);
            } else {
                i5 = i;
            }
        }
        bArr = new byte[i5];
        System.arraycopy(obj, 0, bArr, 0, i5);
        return bArr;
    }
}
