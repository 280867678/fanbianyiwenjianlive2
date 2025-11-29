package com.slzhibo.library.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import android.util.DisplayMetrics;
import android.util.JsonWriter;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.amazonaws.services.s3.internal.Constants;
import com.eg.android.AlipayGphone.a17a0c4424e01.R;
import com.facebook.react.uimanager.ViewProps;
import com.slzhibo.library.R;
import com.slzhibo.library.analytics.util.AopUtil;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import com.slzhibo.library.analytics.util.ViewUtil;
import com.slzhibo.library.analytics.util.WindowHelper;
import com.slzhibo.library.analytics.visual.SnapInfo;
import com.slzhibo.library.analytics.visual.ViewNode;
import com.slzhibo.library.analytics.visual.VisualUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

@TargetApi(16)
public class ViewSnapshot {
    private static final int MAX_CLASS_NAME_CACHE_SIZE = 255;
    private static final String TAG = "SA.Snapshot";
    private final ClassNameCache mClassnameCache;
    private String[] mLastImageHashArray = null;
    private final Handler mMainThreadHandler;
    private final List<PropertyDescription> mProperties;
    private final ResourceIds mResourceIds;
    private final RootViewFinder mRootViewFinder;
    private SnapInfo mSnapInfo = new SnapInfo();

    public ViewSnapshot(List<PropertyDescription> list, ResourceIds resourceIds) {
        this.mProperties = list;
        this.mResourceIds = resourceIds;
        this.mMainThreadHandler = new Handler(Looper.getMainLooper());
        this.mRootViewFinder = new RootViewFinder();
        this.mClassnameCache = new ClassNameCache(255);
    }

    public synchronized SnapInfo snapshots(UIThreadSet<Activity> uIThreadSet, OutputStream outputStream) throws IOException {
        List list;
        FutureTask futureTask = new FutureTask(this.mRootViewFinder);
        this.mMainThreadHandler.post(futureTask);
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
        List emptyList = Collections.emptyList();
        outputStreamWriter.write("[");
        try {
            list = (List) futureTask.get(1, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            list = emptyList;
        }
        int size = list.size();
        String str = null;
        String str2 = null;
        for (int i = 0; i < size; i++) {
            RootViewInfo rootViewInfo = (RootViewInfo) list.get(i);
            if (i > 0) {
                outputStreamWriter.write(",");
            }
            if (rootViewInfo == null || rootViewInfo.screenshot == null || !isSnapShotUpdated(rootViewInfo.screenshot.getImageHash())) {
                outputStreamWriter.write("{}");
            } else {
                outputStreamWriter.write("{");
                outputStreamWriter.write("\"activity\":");
                str = rootViewInfo.activityName;
                str2 = rootViewInfo.activityTitle;
                outputStreamWriter.write(JSONObject.quote(rootViewInfo.activityName));
                outputStreamWriter.write(",");
                outputStreamWriter.write("\"scale\":");
                outputStreamWriter.write(String.format("%s", Float.valueOf(rootViewInfo.scale)));
                outputStreamWriter.write(",");
                outputStreamWriter.write("\"serialized_objects\":");
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                jsonWriter.beginObject();
                jsonWriter.name("rootObject").value((long) rootViewInfo.rootView.hashCode());
                jsonWriter.name("objects");
                snapshotViewHierarchy(jsonWriter, rootViewInfo.rootView);
                jsonWriter.endObject();
                jsonWriter.flush();
                outputStreamWriter.write(",");
                outputStreamWriter.write("\"image_hash\":");
                outputStreamWriter.write(JSONObject.quote(rootViewInfo.screenshot.getImageHash()));
                outputStreamWriter.write(",");
                outputStreamWriter.write("\"screenshot\":");
                outputStreamWriter.flush();
                rootViewInfo.screenshot.writeBitmapJSON(Bitmap.CompressFormat.PNG, 70, outputStream);
                outputStreamWriter.write("}");
            }
        }
        outputStreamWriter.write("]");
        outputStreamWriter.flush();
        this.mSnapInfo.screenName = str;
        this.mSnapInfo.title = str2;
        return this.mSnapInfo;
    }

    public void getVisibleRect(View view, Rect rect, boolean z) {
        if (z) {
            view.getGlobalVisibleRect(rect);
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        view.getLocalVisibleRect(rect);
        rect.offset(iArr[0], iArr[1]);
    }

    private void snapshotViewHierarchy(JsonWriter jsonWriter, View view) throws IOException {
        reset();
        jsonWriter.beginArray();
        snapshotView(jsonWriter, view, 0);
        jsonWriter.endArray();
    }

    private void reset() {
        this.mSnapInfo = new SnapInfo();
        ViewUtil.clear();
    }

    private void snapshotView(JsonWriter jsonWriter, View view, int i) throws IOException {
        float f;
        jsonWriter.beginObject();
        jsonWriter.name("hashCode").value((long) view.hashCode());
        jsonWriter.name("id").value((long) view.getId());
        jsonWriter.name("index").value((long) AopUtil.getChildIndex(view.getParent(), view));
        JsonWriter name = jsonWriter.name("element_level");
        SnapInfo snapInfo = this.mSnapInfo;
        int i2 = snapInfo.elementLevel + 1;
        snapInfo.elementLevel = i2;
        name.value((long) i2);
        ViewNode viewNode = ViewUtil.getViewNode(view, i);
        if (viewNode != null) {
            if (!TextUtils.isEmpty(viewNode.getViewPath())) {
                jsonWriter.name("element_path").value(viewNode.getViewPath());
            }
            if (!TextUtils.isEmpty(viewNode.getViewPosition())) {
                jsonWriter.name("element_position").value(viewNode.getViewPosition());
            }
            if (!TextUtils.isEmpty(viewNode.getViewContent()) && VisualUtil.isSupportElementContent(view)) {
                jsonWriter.name("element_content").value(viewNode.getViewContent());
            }
        }
        if ((view instanceof WebView) || ViewUtil.instanceOfX5WebView(view)) {
            this.mSnapInfo.isWebView = true;
        }
        jsonWriter.name("sa_id_name").value(getResName(view));
        try {
            String str = (String) view.getTag(R.id.common_analytics_tag_view_id);
            if (!TextUtils.isEmpty(str)) {
                jsonWriter.name("sa_id_name").value(str);
            }
        } catch (Exception unused) {
        }
        if (WindowHelper.isMainWindow(view.getRootView())) {
            jsonWriter.name(ViewProps.TOP).value((long) view.getTop());
            jsonWriter.name("left").value((long) view.getLeft());
            jsonWriter.name("width").value((long) view.getWidth());
            jsonWriter.name("height").value((long) view.getHeight());
        } else if (WindowHelper.isDecorView(view.getClass())) {
            DisplayMetrics displayMetrics = view.getContext().getResources().getDisplayMetrics();
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            jsonWriter.name(ViewProps.TOP).value((long) view.getTop());
            jsonWriter.name("left").value((long) view.getLeft());
            jsonWriter.name("width").value((long) i3);
            jsonWriter.name("height").value((long) i4);
        } else {
            ViewParent parent = view.getParent();
            if (parent == null || !WindowHelper.isDecorView(parent.getClass())) {
                jsonWriter.name(ViewProps.TOP).value((long) view.getTop());
                jsonWriter.name("left").value((long) view.getLeft());
                jsonWriter.name("width").value((long) view.getWidth());
                jsonWriter.name("height").value((long) view.getHeight());
            } else {
                Rect rect = new Rect();
                getVisibleRect(view, rect, false);
                jsonWriter.name(ViewProps.TOP).value((long) rect.top);
                jsonWriter.name("left").value((long) rect.left);
                jsonWriter.name("width").value((long) rect.width());
                jsonWriter.name("height").value((long) rect.height());
            }
        }
        jsonWriter.name("scrollX").value((long) view.getScrollX());
        jsonWriter.name("scrollY").value((long) view.getScrollY());
        jsonWriter.name("visibility").value((long) VisualUtil.getVisibility(view));
        float f2 = 0.0f;
        if (Build.VERSION.SDK_INT >= 11) {
            f2 = view.getTranslationX();
            f = view.getTranslationY();
        } else {
            f = 0.0f;
        }
        jsonWriter.name("translationX").value((double) f2);
        jsonWriter.name("translationY").value((double) f);
        jsonWriter.name("classes");
        jsonWriter.beginArray();
        Class<?> cls = view.getClass();
        do {
            jsonWriter.value((String) this.mClassnameCache.get(cls));
            cls = cls.getSuperclass();
            if (cls == Object.class) {
                break;
            }
        } while (cls != null);
        jsonWriter.endArray();
        addProperties(jsonWriter, view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            int[] rules = ((RelativeLayout.LayoutParams) layoutParams).getRules();
            jsonWriter.name("layoutRules");
            jsonWriter.beginArray();
            for (int i5 : rules) {
                jsonWriter.value((long) i5);
            }
            jsonWriter.endArray();
        }
        jsonWriter.name("subviews");
        jsonWriter.beginArray();
        boolean z = view instanceof ViewGroup;
        if (z) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt != null) {
                    jsonWriter.value((long) childAt.hashCode());
                }
            }
        }
        jsonWriter.endArray();
        jsonWriter.endObject();
        if (z) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount2 = viewGroup2.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = viewGroup2.getChildAt(i7);
                if (childAt2 != null) {
                    snapshotView(jsonWriter, childAt2, i7);
                }
            }
        }
    }

    private void addProperties(JsonWriter jsonWriter, View view) throws IOException {
        Object applyMethod;
        Class<?> cls = view.getClass();
        for (PropertyDescription propertyDescription : this.mProperties) {
            if (!(!propertyDescription.targetClass.isAssignableFrom(cls) || propertyDescription.accessor == null || (applyMethod = propertyDescription.accessor.applyMethod(view)) == null)) {
                if (applyMethod instanceof Number) {
                    jsonWriter.name(propertyDescription.name).value((Number) applyMethod);
                } else if (applyMethod instanceof Boolean) {
                    boolean booleanValue = ((Boolean) applyMethod).booleanValue();
                    if (TextUtils.equals("clickable", propertyDescription.name)) {
                        if (VisualUtil.isSupportClick(view)) {
                            booleanValue = true;
                        } else if (VisualUtil.isForbiddenClick(view)) {
                            booleanValue = false;
                        }
                    }
                    jsonWriter.name(propertyDescription.name).value(booleanValue);
                } else if (applyMethod instanceof ColorStateList) {
                    jsonWriter.name(propertyDescription.name).value(Integer.valueOf(((ColorStateList) applyMethod).getDefaultColor()));
                } else if (applyMethod instanceof Drawable) {
                    Drawable drawable = (Drawable) applyMethod;
                    Rect bounds = drawable.getBounds();
                    jsonWriter.name(propertyDescription.name);
                    jsonWriter.beginObject();
                    jsonWriter.name("classes");
                    jsonWriter.beginArray();
                    for (Class<?> cls2 = drawable.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                        jsonWriter.value(cls2.getCanonicalName());
                    }
                    jsonWriter.endArray();
                    jsonWriter.name("dimensions");
                    jsonWriter.beginObject();
                    jsonWriter.name("left").value((long) bounds.left);
                    jsonWriter.name("right").value((long) bounds.right);
                    jsonWriter.name(ViewProps.TOP).value((long) bounds.top);
                    jsonWriter.name(ViewProps.BOTTOM).value((long) bounds.bottom);
                    jsonWriter.endObject();
                    if (drawable instanceof ColorDrawable) {
                        jsonWriter.name("color").value((long) ((ColorDrawable) drawable).getColor());
                    }
                    jsonWriter.endObject();
                } else {
                    jsonWriter.name(propertyDescription.name).value(applyMethod.toString());
                }
            }
        }
    }

    public void updateLastImageHashArray(String str) {
        if (str == null || str.length() <= 0) {
            this.mLastImageHashArray = null;
        } else {
            this.mLastImageHashArray = str.split(",");
        }
    }

    private boolean isSnapShotUpdated(String str) {
        String[] strArr;
        if (str != null && str.length() > 0 && (strArr = this.mLastImageHashArray) != null && strArr.length > 0) {
            for (String str2 : strArr) {
                if (str2.equals(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    private String getResName(View view) {
        int id = view.getId();
        if (-1 == id) {
            return null;
        }
        return this.mResourceIds.nameForId(id);
    }

    /* access modifiers changed from: private */
    public static class ClassNameCache extends LruCache<Class<?>, String> {
        public ClassNameCache(int i) {
            super(i);
        }

        /* access modifiers changed from: protected */
        public String create(Class<?> cls) {
            return cls.getCanonicalName();
        }
    }

    private static class RootViewFinder implements Callable<List<RootViewInfo>> {
        private final CachedBitmap mCachedBitmap = new CachedBitmap();
        private final int mClientDensity = 160;
        private final List<RootViewInfo> mRootViews = new ArrayList();

        @Override // java.util.concurrent.Callable
        public List<RootViewInfo> call() throws Exception {
            this.mRootViews.clear();
            if (AppSateManager.getInstance().isInBackground()) {
                return this.mRootViews;
            }
            Activity foregroundActivity = AppSateManager.getInstance().getForegroundActivity();
            if (foregroundActivity != null) {
                String canonicalName = foregroundActivity.getClass().getCanonicalName();
                String activityTitle = SensorsDataUtils.getActivityTitle(foregroundActivity);
                RootViewInfo rootViewInfo = new RootViewInfo(canonicalName, activityTitle, foregroundActivity.getWindow().getDecorView().getRootView());
                View[] sortedWindowViews = WindowHelper.getSortedWindowViews();
                Bitmap bitmap = null;
                if (sortedWindowViews != null && sortedWindowViews.length > 0) {
                    bitmap = mergeViewLayers(sortedWindowViews, rootViewInfo);
                    for (View view : sortedWindowViews) {
                        if (view.getWindowVisibility() == 0 && view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0 && !TextUtils.equals(WindowHelper.getWindowPrefix(view), WindowHelper.getMainWindowPrefix())) {
                            RootViewInfo rootViewInfo2 = new RootViewInfo(canonicalName, activityTitle, view.getRootView());
                            scaleBitmap(rootViewInfo2, bitmap);
                            this.mRootViews.add(rootViewInfo2);
                        }
                    }
                }
                if (this.mRootViews.size() == 0) {
                    scaleBitmap(rootViewInfo, bitmap);
                    this.mRootViews.add(rootViewInfo);
                }
            }
            return this.mRootViews;
        }

        /* access modifiers changed from: package-private */
        public Bitmap mergeViewLayers(View[] viewArr, RootViewInfo rootViewInfo) {
            int width = rootViewInfo.rootView.getWidth();
            int height = rootViewInfo.rootView.getHeight();
            if (width == 0 || height == 0) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            SoftWareCanvas softWareCanvas = new SoftWareCanvas(createBitmap);
            int[] iArr = new int[2];
            boolean z = ViewUtil.getMainWindowCount(viewArr) > 1;
            WindowHelper.init();
            ViewUtil.invalidateLayerTypeView(viewArr);
            for (View view : viewArr) {
                if (view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0 && ViewUtil.isWindowNeedTraverse(view, WindowHelper.getWindowPrefix(view), z)) {
                    view.getLocationOnScreen(iArr);
                    softWareCanvas.save();
                    softWareCanvas.translate((float) iArr[0], (float) iArr[1]);
                    if (!TextUtils.equals(WindowHelper.getWindowPrefix(view), WindowHelper.getMainWindowPrefix())) {
                        Paint paint = new Paint();
                        paint.setColor(-1610612736);
                        softWareCanvas.drawRect(-((float) iArr[0]), -((float) iArr[1]), (float) softWareCanvas.getWidth(), (float) softWareCanvas.getHeight(), paint);
                    }
                    view.draw(softWareCanvas);
                    softWareCanvas.restore();
                    softWareCanvas.destroy();
                }
            }
            return createBitmap;
        }

        private void scaleBitmap(RootViewInfo rootViewInfo, Bitmap bitmap) {
            float f = 1.0f;
            if (bitmap != null) {
                int density = bitmap.getDensity();
                if (density != 0) {
                    f = 160.0f / ((float) density);
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                double width2 = (double) (((float) bitmap.getWidth()) * f);
                Double.isNaN(width2);
                int i = (int) (width2 + 0.5d);
                double height2 = (double) (((float) bitmap.getHeight()) * f);
                Double.isNaN(height2);
                int i2 = (int) (height2 + 0.5d);
                if (width > 0 && height > 0 && i > 0 && i2 > 0) {
                    this.mCachedBitmap.recreate(i, i2, 160, bitmap);
                }
            }
            rootViewInfo.scale = f;
            rootViewInfo.screenshot = this.mCachedBitmap;
        }
    }

    /* access modifiers changed from: private */
    public static class CachedBitmap {
        private Bitmap mCached = null;
        private String mImageHash = "";
        private final Paint mPaint = new Paint(2);

        public synchronized void recreate(int i, int i2, int i3, Bitmap bitmap) {
            if (!(this.mCached != null && this.mCached.getWidth() == i && this.mCached.getHeight() == i2)) {
                try {
                    this.mCached = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                } catch (OutOfMemoryError unused) {
                    this.mCached = null;
                }
                if (this.mCached != null) {
                    this.mCached.setDensity(i3);
                }
            }
            if (this.mCached != null) {
                new Canvas(this.mCached).drawBitmap(bitmap, 0.0f, 0.0f, this.mPaint);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    this.mCached.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    this.mImageHash = toHex(MessageDigest.getInstance("MD5").digest(byteArrayOutputStream.toByteArray()));
                } catch (Exception unused2) {
                }
            }
        }

        public synchronized void writeBitmapJSON(Bitmap.CompressFormat compressFormat, int i, OutputStream outputStream) throws IOException {
            if (!(this.mCached == null || this.mCached.getWidth() == 0)) {
                if (this.mCached.getHeight() != 0) {
                    outputStream.write(34);
                    Base64OutputStream base64OutputStream = new Base64OutputStream(outputStream, 2);
                    this.mCached.compress(Bitmap.CompressFormat.PNG, 100, base64OutputStream);
                    base64OutputStream.flush();
                    outputStream.write(34);
                }
            }
            outputStream.write(Constants.NULL_VERSION_ID.getBytes());
        }

        public String getImageHash() {
            return this.mImageHash;
        }

        private String toHex(byte[] bArr) {
            String str = "";
            for (int i = 0; i < bArr.length; i++) {
                str = (str + "0123456789ABCDEF".charAt((bArr[i] >> 4) & 15)) + "0123456789ABCDEF".charAt(bArr[i] & 15);
            }
            return str;
        }
    }

    /* access modifiers changed from: private */
    public static class RootViewInfo {
        final String activityName;
        final String activityTitle;
        final View rootView;
        float scale = 1.0f;
        CachedBitmap screenshot = null;

        RootViewInfo(String str, String str2, View view) {
            this.activityName = str;
            this.activityTitle = str2;
            this.rootView = view;
        }
    }
}
