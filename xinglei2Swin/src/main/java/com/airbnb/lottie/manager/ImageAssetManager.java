package com.airbnb.lottie.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.drawable.Drawable.Callback;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieImageAsset;
import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ImageAssetManager {
    private static final Object bitmapHashLock = new Object();
    private final Context context;
    @Nullable
    private ImageAssetDelegate delegate;
    private final Map<String, LottieImageAsset> imageAssets;
    private String imagesFolder;

    public ImageAssetManager(Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map) {
        this.imagesFolder = str;
        if (TextUtils.isEmpty(str) == null) {
            str = this.imagesFolder;
            if (str.charAt(str.length() - 1) != 47) {
                str = new StringBuilder();
                str.append(this.imagesFolder);
                str.append(IOUtils.DIR_SEPARATOR_UNIX);
                this.imagesFolder = str.toString();
            }
        }
        if ((callback instanceof View) == null) {
            Log.w(L.TAG, "LottieDrawable must be inside of a view for images to work.");
            this.imageAssets = new HashMap();
            this.context = null;
            return;
        }
        this.context = ((View) callback).getContext();
        this.imageAssets = map;
        setDelegate(imageAssetDelegate);
    }

    public void setDelegate(@Nullable ImageAssetDelegate imageAssetDelegate) {
        this.delegate = imageAssetDelegate;
    }

    @Nullable
    public Bitmap updateBitmap(String str, @Nullable Bitmap bitmap) {
        if (bitmap != null) {
            return putBitmap(str, bitmap);
        }
        LottieImageAsset lottieImageAsset = (LottieImageAsset) this.imageAssets.get(str);
        bitmap = lottieImageAsset.getBitmap();
        lottieImageAsset.setBitmap(null);
        return bitmap;
    }

    @Nullable
    public Bitmap bitmapForId(String str) {
        LottieImageAsset lottieImageAsset = (LottieImageAsset) this.imageAssets.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmap = lottieImageAsset.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        ImageAssetDelegate imageAssetDelegate = this.delegate;
        if (imageAssetDelegate != null) {
            Bitmap fetchBitmap = imageAssetDelegate.fetchBitmap(lottieImageAsset);
            if (fetchBitmap != null) {
                putBitmap(str, fetchBitmap);
            }
            return fetchBitmap;
        }
        String fileName = lottieImageAsset.getFileName();
        Options options = new Options();
        options.inScaled = true;
        options.inDensity = ErrorCode.STARTDOWNLOAD_1;
        boolean startsWith = fileName.startsWith("data:");
        String str2 = L.TAG;
        if (!startsWith || fileName.indexOf("base64,") <= 0) {
            try {
                if (TextUtils.isEmpty(this.imagesFolder)) {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
                AssetManager assets = this.context.getAssets();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.imagesFolder);
                stringBuilder.append(fileName);
                return putBitmap(str, BitmapFactory.decodeStream(assets.open(stringBuilder.toString()), null, options));
            } catch (String str3) {
                Log.w(str2, "Unable to open asset.", str3);
                return null;
            }
        }
        try {
            byte[] decode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
            return putBitmap(str3, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
        } catch (String str32) {
            Log.w(str2, "data URL did not have correct base64 format.", str32);
            return null;
        }
    }

    public void recycleBitmaps() {
        synchronized (bitmapHashLock) {
            for (Entry value : this.imageAssets.entrySet()) {
                LottieImageAsset lottieImageAsset = (LottieImageAsset) value.getValue();
                Bitmap bitmap = lottieImageAsset.getBitmap();
                if (bitmap != null) {
                    bitmap.recycle();
                    lottieImageAsset.setBitmap(null);
                }
            }
        }
    }

    public boolean hasSameContext(Context context) {
        return (!(context == null && this.context == null) && this.context.equals(context) == null) ? null : true;
    }

    private Bitmap putBitmap(String str, @Nullable Bitmap bitmap) {
        synchronized (bitmapHashLock) {
            ((LottieImageAsset) this.imageAssets.get(str)).setBitmap(bitmap);
        }
        return bitmap;
    }
}
