package com.dylanvann.fastimage;

import android.app.Activity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

class FastImageViewModule extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "FastImageView";

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    FastImageViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void preload(final ReadableArray readableArray) {
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() {
                /* class com.dylanvann.fastimage.FastImageViewModule.AnonymousClass1 */

                public void run() {
                    Object obj;
                    for (int i = 0; i < readableArray.size(); i++) {
                        ReadableMap map = readableArray.getMap(i);
                        FastImageSource imageSource = FastImageViewConverter.getImageSource(currentActivity, map);
                        RequestManager with = Glide.with(currentActivity.getApplicationContext());
                        if (imageSource.isBase64Resource()) {
                            obj = imageSource.getSource();
                        } else {
                            obj = imageSource.isResource() ? imageSource.getUri() : imageSource.getGlideUrl();
                        }
                        with.load(obj).apply(FastImageViewConverter.getOptions(currentActivity, imageSource, map)).preload();
                    }
                }
            });
        }
    }
}
