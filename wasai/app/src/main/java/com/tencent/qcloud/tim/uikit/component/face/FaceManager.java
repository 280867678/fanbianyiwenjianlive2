package com.tencent.qcloud.tim.uikit.component.face;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.LruCache;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.config.CustomFaceConfig;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class FaceManager {
    private static final int drawableWidth = ScreenUtil.getPxByDp(32.0f);
    private static ArrayList<Emoji> emojiList = new ArrayList<>();
    private static LruCache<String, Bitmap> drawableCache = new LruCache<>(1024);
    private static Context context = TUIKit.getAppContext();
    private static String[] emojiFilters = context.getResources().getStringArray(C4267R.array.emoji_filter);
    private static ArrayList<FaceGroup> customFace = new ArrayList<>();

    public static ArrayList<Emoji> getEmojiList() {
        return emojiList;
    }

    public static ArrayList<FaceGroup> getCustomFaceList() {
        return customFace;
    }

    public static Bitmap getCustomBitmap(int i, String str) {
        for (int i2 = 0; i2 < customFace.size(); i2++) {
            FaceGroup faceGroup = customFace.get(i2);
            if (faceGroup.getGroupId() == i) {
                ArrayList<Emoji> faces = faceGroup.getFaces();
                for (int i3 = 0; i3 < faces.size(); i3++) {
                    Emoji emoji = faces.get(i3);
                    if (emoji.getFilter().equals(str)) {
                        return emoji.getIcon();
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.qcloud.tim.uikit.component.face.FaceManager$1] */
    public static void loadFaceFiles() {
        new Thread() { // from class: com.tencent.qcloud.tim.uikit.component.face.FaceManager.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                List<CustomFaceGroup> faceGroups;
                for (int i = 0; i < FaceManager.emojiFilters.length; i++) {
                    try {
                        String str = FaceManager.emojiFilters[i];
                        FaceManager.loadAssetBitmap(str, "emoji/" + FaceManager.emojiFilters[i] + "@2x.png", true);
                    } catch (Exception unused) {
                    }
                }
                CustomFaceConfig customFaceConfig = TUIKit.getConfigs().getCustomFaceConfig();
                if (!(customFaceConfig == null || (faceGroups = customFaceConfig.getFaceGroups()) == null)) {
                    for (int i2 = 0; i2 < faceGroups.size(); i2++) {
                        CustomFaceGroup customFaceGroup = faceGroups.get(i2);
                        FaceGroup faceGroup = new FaceGroup();
                        faceGroup.setGroupId(customFaceGroup.getFaceGroupId());
                        faceGroup.setDesc(customFaceGroup.getFaceIconName());
                        faceGroup.setPageColumnCount(customFaceGroup.getPageColumnCount());
                        faceGroup.setPageRowCount(customFaceGroup.getPageRowCount());
                        faceGroup.setGroupIcon(FaceManager.loadAssetBitmap(customFaceGroup.getFaceIconName(), customFaceGroup.getFaceIconPath(), false).getIcon());
                        ArrayList<CustomFace> customFaceList = customFaceGroup.getCustomFaceList();
                        ArrayList<Emoji> arrayList = new ArrayList<>();
                        for (int i3 = 0; i3 < customFaceList.size(); i3++) {
                            CustomFace customFace2 = customFaceList.get(i3);
                            Emoji loadAssetBitmap = FaceManager.loadAssetBitmap(customFace2.getFaceName(), customFace2.getAssetPath(), false);
                            loadAssetBitmap.setWidth(customFace2.getFaceWidth());
                            loadAssetBitmap.setHeight(customFace2.getFaceHeight());
                            arrayList.add(loadAssetBitmap);
                        }
                        faceGroup.setFaces(arrayList);
                        FaceManager.customFace.add(faceGroup);
                    }
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.qcloud.tim.uikit.component.face.Emoji loadAssetBitmap(java.lang.String r7, java.lang.String r8, boolean r9) {
        /*
            r0 = 0
            com.tencent.qcloud.tim.uikit.component.face.Emoji r1 = new com.tencent.qcloud.tim.uikit.component.face.Emoji     // Catch: all -> 0x0069, Exception -> 0x006b
            r1.<init>()     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.Context r2 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.context     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.res.Resources r2 = r2.getResources()     // Catch: all -> 0x0069, Exception -> 0x006b
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options     // Catch: all -> 0x0069, Exception -> 0x006b
            r3.<init>()     // Catch: all -> 0x0069, Exception -> 0x006b
            r4 = 480(0x1e0, float:6.73E-43)
            r3.inDensity = r4     // Catch: all -> 0x0069, Exception -> 0x006b
            android.util.DisplayMetrics r4 = r2.getDisplayMetrics()     // Catch: all -> 0x0069, Exception -> 0x006b
            int r4 = r4.densityDpi     // Catch: all -> 0x0069, Exception -> 0x006b
            r3.inScreenDensity = r4     // Catch: all -> 0x0069, Exception -> 0x006b
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()     // Catch: all -> 0x0069, Exception -> 0x006b
            int r2 = r2.densityDpi     // Catch: all -> 0x0069, Exception -> 0x006b
            r3.inTargetDensity = r2     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.Context r2 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.context     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.res.AssetManager r2 = r2.getAssets()     // Catch: all -> 0x0069, Exception -> 0x006b
            java.lang.String r4 = ""
            r2.list(r4)     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.Context r2 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.context     // Catch: all -> 0x0069, Exception -> 0x006b
            android.content.res.AssetManager r2 = r2.getAssets()     // Catch: all -> 0x0069, Exception -> 0x006b
            java.io.InputStream r8 = r2.open(r8)     // Catch: all -> 0x0069, Exception -> 0x006b
            android.graphics.Rect r2 = new android.graphics.Rect     // Catch: Exception -> 0x0067, all -> 0x007b
            int r4 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.drawableWidth     // Catch: Exception -> 0x0067, all -> 0x007b
            int r5 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.drawableWidth     // Catch: Exception -> 0x0067, all -> 0x007b
            r6 = 0
            r2.<init>(r6, r6, r4, r5)     // Catch: Exception -> 0x0067, all -> 0x007b
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r8, r2, r3)     // Catch: Exception -> 0x0067, all -> 0x007b
            if (r2 == 0) goto L_0x005c
            android.util.LruCache<java.lang.String, android.graphics.Bitmap> r3 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.drawableCache     // Catch: Exception -> 0x0067, all -> 0x007b
            r3.put(r7, r2)     // Catch: Exception -> 0x0067, all -> 0x007b
            r1.setIcon(r2)     // Catch: Exception -> 0x0067, all -> 0x007b
            r1.setFilter(r7)     // Catch: Exception -> 0x0067, all -> 0x007b
            if (r9 == 0) goto L_0x005c
            java.util.ArrayList<com.tencent.qcloud.tim.uikit.component.face.Emoji> r7 = com.tencent.qcloud.tim.uikit.component.face.FaceManager.emojiList     // Catch: Exception -> 0x0067, all -> 0x007b
            r7.add(r1)     // Catch: Exception -> 0x0067, all -> 0x007b
        L_0x005c:
            if (r8 == 0) goto L_0x0066
            r8.close()     // Catch: IOException -> 0x0062
            goto L_0x0066
        L_0x0062:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0066:
            return r1
        L_0x0067:
            r7 = move-exception
            goto L_0x006d
        L_0x0069:
            r7 = move-exception
            goto L_0x007d
        L_0x006b:
            r7 = move-exception
            r8 = r0
        L_0x006d:
            r7.printStackTrace()     // Catch: all -> 0x007b
            if (r8 == 0) goto L_0x007a
            r8.close()     // Catch: IOException -> 0x0076
            goto L_0x007a
        L_0x0076:
            r7 = move-exception
            r7.printStackTrace()
        L_0x007a:
            return r0
        L_0x007b:
            r7 = move-exception
            r0 = r8
        L_0x007d:
            if (r0 == 0) goto L_0x0087
            r0.close()     // Catch: IOException -> 0x0083
            goto L_0x0087
        L_0x0083:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0087:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.component.face.FaceManager.loadAssetBitmap(java.lang.String, java.lang.String, boolean):com.tencent.qcloud.tim.uikit.component.face.Emoji");
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int round = Math.round(i3 / i2);
        int round2 = Math.round(i4 / i);
        return round < round2 ? round : round2;
    }

    public static Bitmap decodeSampledBitmapFromResource(Resources resources, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = calculateInSampleSize(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public static int dip2px(Context context2, float f) {
        return (int) ((f * context2.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean isFaceChar(String str) {
        return drawableCache.get(str) != null;
    }

    public static void handlerEmojiText(TextView textView, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Matcher matcher = Pattern.compile("\\[(\\S+?)\\]").matcher(str);
        boolean z2 = false;
        while (matcher.find()) {
            Bitmap bitmap = drawableCache.get(matcher.group());
            if (bitmap != null) {
                z2 = true;
                spannableStringBuilder.setSpan(new ImageSpan(context, bitmap), matcher.start(), matcher.end(), 17);
            }
        }
        if (z2 || !z) {
            int selectionStart = textView.getSelectionStart();
            textView.setText(spannableStringBuilder);
            if (textView instanceof EditText) {
                ((EditText) textView).setSelection(selectionStart);
            }
        }
    }

    public static Bitmap getEmoji(String str) {
        return drawableCache.get(str);
    }
}
