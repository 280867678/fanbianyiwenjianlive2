package com.slzhibo.library.ui.view.widget.svga.drawer;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.media.SoundPool;
import android.os.Build.VERSION;
import android.widget.ImageView.ScaleType;
import com.slzhibo.library.ui.view.widget.svga.IClickAreaListener;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.ui.view.widget.svga.drawer.SGVADrawer.SVGADrawerSprite;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAAudioEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAPathEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.Styles;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u000267B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0016J\u001c\u0010$\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010%\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J$\u0010&\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J,\u0010'\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000e2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\"\u0010/\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020*H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0002R\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer;", "Lcom/slzhibo/library/ui/view/widget/svga/drawer/SGVADrawer;", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "dynamicItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;)V", "beginIndexList", "", "", "[Ljava/lang/Boolean;", "drawTextCache", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "getDynamicItem", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "endIndexList", "matrixScaleTempValues", "", "pathCache", "Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer$PathCache;", "sharedValues", "Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer$ShareValues;", "drawDynamic", "", "sprite", "Lcom/slzhibo/library/ui/view/widget/svga/drawer/SGVADrawer$SVGADrawerSprite;", "canvas", "Landroid/graphics/Canvas;", "frameIndex", "", "drawFrame", "scaleType", "Landroid/widget/ImageView$ScaleType;", "drawImage", "drawShape", "drawSprite", "drawTextOnBitmap", "drawingBitmap", "frameMatrix", "Landroid/graphics/Matrix;", "isMatteBegin", "spriteIndex", "sprites", "", "isMatteEnd", "matrixScale", "", "matrix", "playAudio", "shareFrameMatrix", "transform", "PathCache", "ShareValues", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGACanvasDrawer extends SGVADrawer {
    private Boolean[] beginIndexList;
    private final HashMap<String, Bitmap> drawTextCache = new HashMap();
    @NotNull
    private final SVGADynamicEntity dynamicItem;
    private Boolean[] endIndexList;
    private final float[] matrixScaleTempValues = new float[16];
    private final PathCache pathCache = new PathCache();
    private final ShareValues sharedValues = new ShareValues();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer$PathCache;", "", "()V", "cache", "Ljava/util/HashMap;", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity;", "Landroid/graphics/Path;", "Lkotlin/collections/HashMap;", "canvasHeight", "", "canvasWidth", "buildPath", "shape", "onSizeChanged", "", "canvas", "Landroid/graphics/Canvas;", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    public static final class PathCache {
        private final HashMap<SVGAVideoShapeEntity, Path> cache = new HashMap();
        private int canvasHeight;
        private int canvasWidth;

        public final void onSizeChanged(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (!(this.canvasWidth == canvas.getWidth() && this.canvasHeight == canvas.getHeight())) {
                this.cache.clear();
            }
            this.canvasWidth = canvas.getWidth();
            this.canvasHeight = canvas.getHeight();
        }

        @NotNull
        public final Path buildPath(@NotNull SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            Intrinsics.checkNotNullParameter(sVGAVideoShapeEntity, "shape");
            if (!this.cache.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                Path shapePath = sVGAVideoShapeEntity.getShapePath();
                if (shapePath != null) {
                    path.set(shapePath);
                }
                this.cache.put(sVGAVideoShapeEntity, path);
            }
            sVGAVideoShapeEntity = this.cache.get(sVGAVideoShapeEntity);
            Intrinsics.checkNotNull(sVGAVideoShapeEntity);
            return (Path) sVGAVideoShapeEntity;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer$ShareValues;", "", "()V", "shareMatteCanvas", "Landroid/graphics/Canvas;", "shareMattePaint", "Landroid/graphics/Paint;", "sharedMatrix", "Landroid/graphics/Matrix;", "sharedMatrix2", "sharedMatteBitmap", "Landroid/graphics/Bitmap;", "sharedPaint", "sharedPath", "Landroid/graphics/Path;", "sharedPath2", "width", "", "height", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    public static final class ShareValues {
        private Canvas shareMatteCanvas;
        private final Paint shareMattePaint = new Paint();
        private final Matrix sharedMatrix = new Matrix();
        private final Matrix sharedMatrix2 = new Matrix();
        private Bitmap sharedMatteBitmap;
        private final Paint sharedPaint = new Paint();
        private final Path sharedPath = new Path();
        private final Path sharedPath2 = new Path();

        @NotNull
        public final Paint sharedPaint() {
            this.sharedPaint.reset();
            return this.sharedPaint;
        }

        @NotNull
        public final Path sharedPath() {
            this.sharedPath.reset();
            return this.sharedPath;
        }

        @NotNull
        public final Path sharedPath2() {
            this.sharedPath2.reset();
            return this.sharedPath2;
        }

        @NotNull
        public final Matrix sharedMatrix() {
            this.sharedMatrix.reset();
            return this.sharedMatrix;
        }

        @NotNull
        public final Matrix sharedMatrix2() {
            this.sharedMatrix2.reset();
            return this.sharedMatrix2;
        }

        @NotNull
        public final Paint shareMattePaint() {
            this.shareMattePaint.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
            return this.shareMattePaint;
        }

        @NotNull
        public final Bitmap sharedMatteBitmap() {
            Bitmap bitmap = this.sharedMatteBitmap;
            if (bitmap != null) {
                return bitmap;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        @Nullable
        public final Canvas shareMatteCanvas(int i, int i2) {
            if (this.shareMatteCanvas == null) {
                this.sharedMatteBitmap = Bitmap.createBitmap(i, i2, Config.ALPHA_8);
            }
            i = this.sharedMatteBitmap;
            return i != 0 ? new Canvas(i) : 0;
        }
    }

    public SVGACanvasDrawer(@NotNull SVGAVideoEntity sVGAVideoEntity, @NotNull SVGADynamicEntity sVGADynamicEntity) {
        Intrinsics.checkNotNullParameter(sVGAVideoEntity, "videoItem");
        Intrinsics.checkNotNullParameter(sVGADynamicEntity, "dynamicItem");
        super(sVGAVideoEntity);
        this.dynamicItem = sVGADynamicEntity;
    }

    @NotNull
    public final SVGADynamicEntity getDynamicItem() {
        return this.dynamicItem;
    }

    public void drawFrame(@NotNull Canvas canvas, int i, @NotNull ScaleType scaleType) {
        Canvas canvas2 = canvas;
        int i2 = i;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        super.drawFrame(canvas, i, scaleType);
        playAudio(i2);
        this.pathCache.onSizeChanged(canvas2);
        List requestFrameSprites$TomatoLiveLibrary_zmRelease = requestFrameSprites$TomatoLiveLibrary_zmRelease(i2);
        if (requestFrameSprites$TomatoLiveLibrary_zmRelease.size() > 0) {
            boolean endsWith$default;
            Map linkedHashMap = new LinkedHashMap();
            Object obj = null;
            r0.beginIndexList = null;
            r0.endIndexList = null;
            boolean z = false;
            String imageKey = ((SVGADrawerSprite) requestFrameSprites$TomatoLiveLibrary_zmRelease.get(0)).getImageKey();
            int i3 = 2;
            String str = ".matte";
            if (imageKey != null) {
                endsWith$default = StringsKt.endsWith$default(imageKey, str, false, 2, null);
            } else {
                endsWith$default = false;
            }
            int i4 = -1;
            int i5 = 0;
            for (Object next : requestFrameSprites$TomatoLiveLibrary_zmRelease) {
                SVGADrawerSprite sVGADrawerSprite;
                int i6;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SVGADrawerSprite sVGADrawerSprite2 = (SVGADrawerSprite) next;
                String imageKey2 = sVGADrawerSprite2.getImageKey();
                if (imageKey2 != null) {
                    if (endsWith$default) {
                        if (VERSION.SDK_INT >= 21) {
                            if (StringsKt.endsWith$default(imageKey2, str, z, i3, obj)) {
                                linkedHashMap.put(imageKey2, sVGADrawerSprite2);
                                i5 = i7;
                            }
                        }
                    }
                    drawSprite(sVGADrawerSprite2, canvas2, i2);
                    i5 = i7;
                }
                if (!isMatteBegin(i5, requestFrameSprites$TomatoLiveLibrary_zmRelease)) {
                    sVGADrawerSprite = sVGADrawerSprite2;
                    i6 = i5;
                    i3 = -1;
                } else if (VERSION.SDK_INT >= 21) {
                    sVGADrawerSprite = sVGADrawerSprite2;
                    float width = (float) canvas.getWidth();
                    i6 = i5;
                    i3 = -1;
                    i4 = canvas.saveLayer(0.0f, 0.0f, width, (float) canvas.getHeight(), null);
                } else {
                    sVGADrawerSprite = sVGADrawerSprite2;
                    i6 = i5;
                    i3 = -1;
                    canvas.save();
                }
                drawSprite(sVGADrawerSprite, canvas2, i2);
                if (isMatteEnd(i6, requestFrameSprites$TomatoLiveLibrary_zmRelease)) {
                    SVGADrawerSprite sVGADrawerSprite3 = (SVGADrawerSprite) linkedHashMap.get(sVGADrawerSprite.getMatteKey());
                    if (sVGADrawerSprite3 != null) {
                        Canvas shareMatteCanvas = r0.sharedValues.shareMatteCanvas(canvas.getWidth(), canvas.getHeight());
                        if (shareMatteCanvas != null) {
                            drawSprite(sVGADrawerSprite3, shareMatteCanvas, i2);
                        }
                        canvas2.drawBitmap(r0.sharedValues.sharedMatteBitmap(), 0.0f, 0.0f, r0.sharedValues.shareMattePaint());
                        if (i4 != i3) {
                            canvas2.restoreToCount(i4);
                        } else {
                            canvas.restore();
                        }
                    }
                }
                i5 = i7;
                obj = null;
                z = false;
                i3 = 2;
            }
        }
    }

    private final boolean isMatteBegin(int i, List<SVGADrawerSprite> list) {
        if (this.beginIndexList == null) {
            int i2;
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.valueOf(false);
            }
            i2 = 0;
            for (Object next : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SVGADrawerSprite sVGADrawerSprite = (SVGADrawerSprite) next;
                String imageKey = sVGADrawerSprite.getImageKey();
                if (imageKey == null || !StringsKt.endsWith$default(imageKey, ".matte", false, 2, null)) {
                    imageKey = sVGADrawerSprite.getMatteKey();
                    if (imageKey != null && imageKey.length() > 0) {
                        SVGADrawerSprite sVGADrawerSprite2 = (SVGADrawerSprite) list.get(i2 - 1);
                        if (sVGADrawerSprite2.getMatteKey() != null) {
                            if (sVGADrawerSprite2.getMatteKey().length() != 0) {
                                if ((Intrinsics.areEqual(sVGADrawerSprite2.getMatteKey(), sVGADrawerSprite.getMatteKey()) ^ 1) != 0) {
                                    boolArr[i2] = Boolean.valueOf(true);
                                }
                            }
                        }
                        boolArr[i2] = Boolean.valueOf(true);
                    }
                }
                i2 = i3;
            }
            this.beginIndexList = boolArr;
        }
        list = this.beginIndexList;
        if (list == null) {
            return false;
        }
        i = list[i];
        if (i != 0) {
            return i.booleanValue();
        }
        return false;
    }

    private final boolean isMatteEnd(int i, List<SVGADrawerSprite> list) {
        if (this.endIndexList == null) {
            int i2;
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.valueOf(false);
            }
            i2 = 0;
            for (Object next : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SVGADrawerSprite sVGADrawerSprite = (SVGADrawerSprite) next;
                String imageKey = sVGADrawerSprite.getImageKey();
                if (imageKey == null || !StringsKt.endsWith$default(imageKey, ".matte", false, 2, null)) {
                    imageKey = sVGADrawerSprite.getMatteKey();
                    if (imageKey != null && imageKey.length() > 0) {
                        if (i2 == list.size() - 1) {
                            boolArr[i2] = Boolean.valueOf(true);
                        } else {
                            SVGADrawerSprite sVGADrawerSprite2 = (SVGADrawerSprite) list.get(i3);
                            if (sVGADrawerSprite2.getMatteKey() != null) {
                                if (sVGADrawerSprite2.getMatteKey().length() != 0) {
                                    if ((Intrinsics.areEqual(sVGADrawerSprite2.getMatteKey(), sVGADrawerSprite.getMatteKey()) ^ 1) != 0) {
                                        boolArr[i2] = Boolean.valueOf(true);
                                    }
                                }
                            }
                            boolArr[i2] = Boolean.valueOf(true);
                        }
                    }
                }
                i2 = i3;
            }
            this.endIndexList = boolArr;
        }
        list = this.endIndexList;
        if (list == null) {
            return false;
        }
        i = list[i];
        if (i != 0) {
            return i.booleanValue();
        }
        return false;
    }

    private final void playAudio(int i) {
        for (SVGAAudioEntity sVGAAudioEntity : getVideoItem().getAudioList$TomatoLiveLibrary_zmRelease()) {
            SoundPool soundPool$TomatoLiveLibrary_zmRelease;
            Number soundID;
            if (sVGAAudioEntity.getStartFrame() == i) {
                soundPool$TomatoLiveLibrary_zmRelease = getVideoItem().getSoundPool$TomatoLiveLibrary_zmRelease();
                if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                    soundID = sVGAAudioEntity.getSoundID();
                    if (soundID != null) {
                        sVGAAudioEntity.setPlayID(Integer.valueOf(soundPool$TomatoLiveLibrary_zmRelease.play(soundID.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
                    }
                }
            }
            if (sVGAAudioEntity.getEndFrame() <= i) {
                soundID = sVGAAudioEntity.getPlayID();
                if (soundID != null) {
                    int intValue = soundID.intValue();
                    soundPool$TomatoLiveLibrary_zmRelease = getVideoItem().getSoundPool$TomatoLiveLibrary_zmRelease();
                    if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                        soundPool$TomatoLiveLibrary_zmRelease.stop(intValue);
                    }
                }
                sVGAAudioEntity.setPlayID(null);
            }
        }
    }

    private final Matrix shareFrameMatrix(Matrix matrix) {
        Matrix sharedMatrix = this.sharedValues.sharedMatrix();
        sharedMatrix.postScale(getScaleInfo().getScaleFx(), getScaleInfo().getScaleFy());
        sharedMatrix.postTranslate(getScaleInfo().getTranFx(), getScaleInfo().getTranFy());
        sharedMatrix.preConcat(matrix);
        return sharedMatrix;
    }

    private final void drawSprite(SVGADrawerSprite sVGADrawerSprite, Canvas canvas, int i) {
        drawImage(sVGADrawerSprite, canvas);
        drawShape(sVGADrawerSprite, canvas);
        drawDynamic(sVGADrawerSprite, canvas, i);
    }

    private final void drawImage(SVGADrawerSprite sVGADrawerSprite, Canvas canvas) {
        String imageKey = sVGADrawerSprite.getImageKey();
        if (imageKey != null && !Intrinsics.areEqual((Boolean) this.dynamicItem.getDynamicHidden$TomatoLiveLibrary_zmRelease().get(imageKey), Boolean.valueOf(true))) {
            String replace$default = StringsKt.replace$default(imageKey, ".matte", "", false, 4, null);
            Bitmap bitmap = (Bitmap) this.dynamicItem.getDynamicImage$TomatoLiveLibrary_zmRelease().get(replace$default);
            if (bitmap == null) {
                bitmap = (Bitmap) getVideoItem().getImageMap$TomatoLiveLibrary_zmRelease().get(replace$default);
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                Intrinsics.checkNotNullExpressionValue(bitmap2, "(dynamicItem.dynamicImag…Map[bitmapKey]) ?: return");
                Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                Paint sharedPaint = this.sharedValues.sharedPaint();
                sharedPaint.setAntiAlias(getVideoItem().getAntiAlias());
                sharedPaint.setFilterBitmap(getVideoItem().getAntiAlias());
                double alpha = sVGADrawerSprite.getFrameEntity().getAlpha();
                double d = (double) 255;
                Double.isNaN(d);
                sharedPaint.setAlpha((int) (alpha * d));
                float f;
                double width;
                double width2;
                if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                    SVGAPathEntity maskPath = sVGADrawerSprite.getFrameEntity().getMaskPath();
                    if (maskPath != null) {
                        canvas.save();
                        Path sharedPath = this.sharedValues.sharedPath();
                        maskPath.buildPath(sharedPath);
                        sharedPath.transform(shareFrameMatrix);
                        canvas.clipPath(sharedPath);
                        alpha = sVGADrawerSprite.getFrameEntity().getLayout().getWidth();
                        d = (double) bitmap2.getWidth();
                        Double.isNaN(d);
                        f = (float) (alpha / d);
                        width = sVGADrawerSprite.getFrameEntity().getLayout().getWidth();
                        width2 = (double) bitmap2.getWidth();
                        Double.isNaN(width2);
                        shareFrameMatrix.preScale(f, (float) (width / width2));
                        if (!bitmap2.isRecycled()) {
                            canvas.drawBitmap(bitmap2, shareFrameMatrix, sharedPaint);
                        }
                        canvas.restore();
                    } else {
                        return;
                    }
                }
                alpha = sVGADrawerSprite.getFrameEntity().getLayout().getWidth();
                d = (double) bitmap2.getWidth();
                Double.isNaN(d);
                f = (float) (alpha / d);
                width = sVGADrawerSprite.getFrameEntity().getLayout().getWidth();
                width2 = (double) bitmap2.getWidth();
                Double.isNaN(width2);
                shareFrameMatrix.preScale(f, (float) (width / width2));
                if (!bitmap2.isRecycled()) {
                    canvas.drawBitmap(bitmap2, shareFrameMatrix, sharedPaint);
                }
                IClickAreaListener iClickAreaListener = (IClickAreaListener) this.dynamicItem.getDynamicIClickArea$TomatoLiveLibrary_zmRelease().get(imageKey);
                if (iClickAreaListener != null) {
                    float[] fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    shareFrameMatrix.getValues(fArr);
                    iClickAreaListener.onResponseArea(imageKey, (int) fArr[2], (int) fArr[5], (int) ((((float) bitmap2.getWidth()) * fArr[0]) + fArr[2]), (int) ((((float) bitmap2.getHeight()) * fArr[4]) + fArr[5]));
                }
                drawTextOnBitmap(canvas, bitmap2, sVGADrawerSprite, shareFrameMatrix);
            }
        }
    }

    private final void drawTextOnBitmap(android.graphics.Canvas r27, android.graphics.Bitmap r28, com.slzhibo.library.ui.view.widget.svga.drawer.SGVADrawer.SVGADrawerSprite r29, android.graphics.Matrix r30) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r26 = this;
        r0 = r26;
        r1 = r27;
        r2 = r30;
        r3 = r0.dynamicItem;
        r3 = r3.isTextDirty$TomatoLiveLibrary_zmRelease();
        r4 = 0;
        if (r3 == 0) goto L_0x0019;
    L_0x000f:
        r3 = r0.drawTextCache;
        r3.clear();
        r3 = r0.dynamicItem;
        r3.setTextDirty$TomatoLiveLibrary_zmRelease(r4);
    L_0x0019:
        r3 = r29.getImageKey();
        if (r3 == 0) goto L_0x0261;
    L_0x001f:
        r5 = 0;
        r6 = r0.dynamicItem;
        r6 = r6.getDynamicText$TomatoLiveLibrary_zmRelease();
        r6 = r6.get(r3);
        r6 = (java.lang.String) r6;
        r7 = "null cannot be cast to non-null type android.graphics.Bitmap";
        r8 = 2;
        r9 = 1;
        if (r6 == 0) goto L_0x00ab;
    L_0x0032:
        r10 = r0.dynamicItem;
        r10 = r10.getDynamicTextPaint$TomatoLiveLibrary_zmRelease();
        r10 = r10.get(r3);
        r10 = (android.text.TextPaint) r10;
        if (r10 == 0) goto L_0x00ab;
    L_0x0040:
        r5 = r0.drawTextCache;
        r5 = r5.get(r3);
        r5 = (android.graphics.Bitmap) r5;
        if (r5 == 0) goto L_0x004b;
    L_0x004a:
        goto L_0x00ab;
    L_0x004b:
        r5 = r28.getWidth();
        r11 = r28.getHeight();
        r12 = android.graphics.Bitmap.Config.ARGB_8888;
        r5 = android.graphics.Bitmap.createBitmap(r5, r11, r12);
        r11 = new android.graphics.Rect;
        r12 = r28.getWidth();
        r13 = r28.getHeight();
        r11.<init>(r4, r4, r12, r13);
        r12 = new android.graphics.Canvas;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r12.<init>(r5);
        r13 = "drawingTextPaint";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r13);
        r10.setAntiAlias(r9);
        r13 = android.graphics.Paint.Style.FILL;
        r10.setStyle(r13);
        r13 = android.graphics.Paint.Align.CENTER;
        r10.setTextAlign(r13);
        r13 = r10.getFontMetrics();
        r14 = r13.top;
        r13 = r13.bottom;
        r15 = r11.centerY();
        r15 = (float) r15;
        r4 = (float) r8;
        r14 = r14 / r4;
        r15 = r15 - r14;
        r13 = r13 / r4;
        r15 = r15 - r13;
        r4 = r11.centerX();
        r4 = (float) r4;
        r12.drawText(r6, r4, r15, r10);
        r4 = r0.drawTextCache;
        if (r5 == 0) goto L_0x00a5;
    L_0x009e:
        r4 = r4.put(r3, r5);
        r4 = (android.graphics.Bitmap) r4;
        goto L_0x00ab;
    L_0x00a5:
        r1 = new java.lang.NullPointerException;
        r1.<init>(r7);
        throw r1;
    L_0x00ab:
        r4 = r0.dynamicItem;
        r4 = r4.getDynamicBoringLayoutText$TomatoLiveLibrary_zmRelease();
        r4 = r4.get(r3);
        r4 = (android.text.BoringLayout) r4;
        r6 = 0;
        r10 = "it.paint";
        r11 = "it";
        if (r4 == 0) goto L_0x010e;
    L_0x00be:
        r5 = r0.drawTextCache;
        r5 = r5.get(r3);
        r5 = (android.graphics.Bitmap) r5;
        if (r5 == 0) goto L_0x00c9;
    L_0x00c8:
        goto L_0x010e;
    L_0x00c9:
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r11);
        r5 = r4.getPaint();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r10);
        r5.setAntiAlias(r9);
        r5 = r28.getWidth();
        r12 = r28.getHeight();
        r13 = android.graphics.Bitmap.Config.ARGB_8888;
        r5 = android.graphics.Bitmap.createBitmap(r5, r12, r13);
        r12 = new android.graphics.Canvas;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r12.<init>(r5);
        r13 = r28.getHeight();
        r14 = r4.getHeight();
        r13 = r13 - r14;
        r13 = r13 / r8;
        r13 = (float) r13;
        r12.translate(r6, r13);
        r4.draw(r12);
        r4 = r0.drawTextCache;
        if (r5 == 0) goto L_0x0108;
    L_0x0101:
        r4 = r4.put(r3, r5);
        r4 = (android.graphics.Bitmap) r4;
        goto L_0x010e;
    L_0x0108:
        r1 = new java.lang.NullPointerException;
        r1.<init>(r7);
        throw r1;
    L_0x010e:
        r4 = r0.dynamicItem;
        r4 = r4.getDynamicStaticLayoutText$TomatoLiveLibrary_zmRelease();
        r4 = r4.get(r3);
        r4 = (android.text.StaticLayout) r4;
        if (r4 == 0) goto L_0x01ec;
    L_0x011c:
        r5 = r0.drawTextCache;
        r5 = r5.get(r3);
        r5 = (android.graphics.Bitmap) r5;
        if (r5 == 0) goto L_0x0128;
    L_0x0126:
        goto L_0x01ec;
    L_0x0128:
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r11);
        r5 = r4.getPaint();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r10);
        r5.setAntiAlias(r9);
        r5 = android.os.Build.VERSION.SDK_INT;
        r10 = 23;
        if (r5 < r10) goto L_0x0183;
    L_0x013b:
        r5 = android.text.StaticLayout.class;	 Catch:{ Exception -> 0x0150 }
        r10 = "mMaximumVisibleLineCount";	 Catch:{ Exception -> 0x0150 }
        r5 = r5.getDeclaredField(r10);	 Catch:{ Exception -> 0x0150 }
        r10 = "field";	 Catch:{ Exception -> 0x0150 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r10);	 Catch:{ Exception -> 0x0150 }
        r5.setAccessible(r9);	 Catch:{ Exception -> 0x0150 }
        r5 = r5.getInt(r4);	 Catch:{ Exception -> 0x0150 }
        goto L_0x0153;
    L_0x0150:
        r5 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
    L_0x0153:
        r9 = r4.getText();
        r10 = r4.getText();
        r10 = r10.length();
        r11 = r4.getPaint();
        r12 = r28.getWidth();
        r13 = 0;
        r9 = android.text.StaticLayout.Builder.obtain(r9, r13, r10, r11, r12);
        r4 = r4.getAlignment();
        r4 = r9.setAlignment(r4);
        r4 = r4.setMaxLines(r5);
        r5 = android.text.TextUtils.TruncateAt.END;
        r4 = r4.setEllipsize(r5);
        r4 = r4.build();
        goto L_0x01af;
    L_0x0183:
        r5 = new android.text.StaticLayout;
        r17 = r4.getText();
        r18 = 0;
        r9 = r4.getText();
        r19 = r9.length();
        r20 = r4.getPaint();
        r21 = r28.getWidth();
        r22 = r4.getAlignment();
        r23 = r4.getSpacingMultiplier();
        r24 = r4.getSpacingAdd();
        r25 = 0;
        r16 = r5;
        r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25);
        r4 = r5;
    L_0x01af:
        r5 = "if (Build.VERSION.SDK_IN… false)\n                }";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5);
        r5 = r28.getWidth();
        r9 = r28.getHeight();
        r10 = android.graphics.Bitmap.Config.ARGB_8888;
        r5 = android.graphics.Bitmap.createBitmap(r5, r9, r10);
        r9 = new android.graphics.Canvas;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r9.<init>(r5);
        r10 = r28.getHeight();
        r11 = r4.getHeight();
        r10 = r10 - r11;
        r10 = r10 / r8;
        r8 = (float) r10;
        r9.translate(r6, r8);
        r4.draw(r9);
        r4 = r0.drawTextCache;
        if (r5 == 0) goto L_0x01e6;
    L_0x01df:
        r3 = r4.put(r3, r5);
        r3 = (android.graphics.Bitmap) r3;
        goto L_0x01ec;
    L_0x01e6:
        r1 = new java.lang.NullPointerException;
        r1.<init>(r7);
        throw r1;
    L_0x01ec:
        if (r5 == 0) goto L_0x0261;
    L_0x01ee:
        r3 = r0.sharedValues;
        r3 = r3.sharedPaint();
        r4 = r26.getVideoItem();
        r4 = r4.getAntiAlias();
        r3.setAntiAlias(r4);
        r4 = r29.getFrameEntity();
        r6 = r4.getAlpha();
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r8 = (double) r4;
        java.lang.Double.isNaN(r8);
        r6 = r6 * r8;
        r4 = (int) r6;
        r3.setAlpha(r4);
        r4 = r29.getFrameEntity();
        r4 = r4.getMaskPath();
        if (r4 == 0) goto L_0x0253;
    L_0x021d:
        r4 = r29.getFrameEntity();
        r4 = r4.getMaskPath();
        if (r4 == 0) goto L_0x0261;
    L_0x0227:
        r27.save();
        r1.concat(r2);
        r2 = r28.getWidth();
        r6 = r28.getHeight();
        r7 = 0;
        r1.clipRect(r7, r7, r2, r6);
        r2 = new android.graphics.BitmapShader;
        r6 = android.graphics.Shader.TileMode.REPEAT;
        r2.<init>(r5, r6, r6);
        r3.setShader(r2);
        r2 = r0.sharedValues;
        r2 = r2.sharedPath();
        r4.buildPath(r2);
        r1.drawPath(r2, r3);
        r27.restore();
        goto L_0x0261;
    L_0x0253:
        r4 = r26.getVideoItem();
        r4 = r4.getAntiAlias();
        r3.setFilterBitmap(r4);
        r1.drawBitmap(r5, r2, r3);
    L_0x0261:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.drawer.SVGACanvasDrawer.drawTextOnBitmap(android.graphics.Canvas, android.graphics.Bitmap, com.slzhibo.library.ui.view.widget.svga.drawer.SGVADrawer$SVGADrawerSprite, android.graphics.Matrix):void");
    }

    private final void drawShape(SVGADrawerSprite sVGADrawerSprite, Canvas canvas) {
        Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : sVGADrawerSprite.getFrameEntity().getShapes()) {
            sVGAVideoShapeEntity.buildPath();
            if (sVGAVideoShapeEntity.getShapePath() != null) {
                Paint sharedPaint = this.sharedValues.sharedPaint();
                sharedPaint.reset();
                sharedPaint.setAntiAlias(getVideoItem().getAntiAlias());
                double alpha = sVGADrawerSprite.getFrameEntity().getAlpha();
                double d = (double) 255;
                Double.isNaN(d);
                sharedPaint.setAlpha((int) (alpha * d));
                Path sharedPath = this.sharedValues.sharedPath();
                sharedPath.reset();
                sharedPath.addPath(this.pathCache.buildPath(sVGAVideoShapeEntity));
                Matrix sharedMatrix2 = this.sharedValues.sharedMatrix2();
                sharedMatrix2.reset();
                Matrix transform = sVGAVideoShapeEntity.getTransform();
                if (transform != null) {
                    sharedMatrix2.postConcat(transform);
                }
                sharedMatrix2.postConcat(shareFrameMatrix);
                sharedPath.transform(sharedMatrix2);
                Styles styles = sVGAVideoShapeEntity.getStyles();
                if (styles != null) {
                    int fill = styles.getFill();
                    if (fill != 0) {
                        sharedPaint.setStyle(Style.FILL);
                        sharedPaint.setColor(fill);
                        double alpha2 = sVGADrawerSprite.getFrameEntity().getAlpha();
                        Double.isNaN(d);
                        sharedPaint.setAlpha(Math.min(255, Math.max(0, (int) (alpha2 * d))));
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.save();
                        }
                        SVGAPathEntity maskPath = sVGADrawerSprite.getFrameEntity().getMaskPath();
                        if (maskPath != null) {
                            Path sharedPath2 = this.sharedValues.sharedPath2();
                            maskPath.buildPath(sharedPath2);
                            sharedPath2.transform(shareFrameMatrix);
                            canvas.clipPath(sharedPath2);
                        }
                        canvas.drawPath(sharedPath, sharedPaint);
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.restore();
                        }
                    }
                }
                styles = sVGAVideoShapeEntity.getStyles();
                if (styles != null) {
                    float f = (float) null;
                    if (styles.getStrokeWidth() > f) {
                        String lineCap;
                        sharedPaint.setStyle(Style.STROKE);
                        styles = sVGAVideoShapeEntity.getStyles();
                        if (styles != null) {
                            sharedPaint.setColor(styles.getStroke());
                            double alpha3 = sVGADrawerSprite.getFrameEntity().getAlpha();
                            Double.isNaN(d);
                            sharedPaint.setAlpha(Math.min(255, Math.max(0, (int) (alpha3 * d))));
                        }
                        float matrixScale = matrixScale(shareFrameMatrix);
                        Styles styles2 = sVGAVideoShapeEntity.getStyles();
                        if (styles2 != null) {
                            sharedPaint.setStrokeWidth(styles2.getStrokeWidth() * matrixScale);
                        }
                        styles2 = sVGAVideoShapeEntity.getStyles();
                        String str = "round";
                        if (styles2 != null) {
                            lineCap = styles2.getLineCap();
                            if (lineCap != null) {
                                if (StringsKt.equals(lineCap, "butt", true)) {
                                    sharedPaint.setStrokeCap(Cap.BUTT);
                                } else if (StringsKt.equals(lineCap, str, true)) {
                                    sharedPaint.setStrokeCap(Cap.ROUND);
                                } else if (StringsKt.equals(lineCap, "square", true)) {
                                    sharedPaint.setStrokeCap(Cap.SQUARE);
                                }
                            }
                        }
                        styles2 = sVGAVideoShapeEntity.getStyles();
                        if (styles2 != null) {
                            lineCap = styles2.getLineJoin();
                            if (lineCap != null) {
                                if (StringsKt.equals(lineCap, "miter", true)) {
                                    sharedPaint.setStrokeJoin(Join.MITER);
                                } else if (StringsKt.equals(lineCap, str, true)) {
                                    sharedPaint.setStrokeJoin(Join.ROUND);
                                } else if (StringsKt.equals(lineCap, "bevel", true)) {
                                    sharedPaint.setStrokeJoin(Join.BEVEL);
                                }
                            }
                        }
                        styles2 = sVGAVideoShapeEntity.getStyles();
                        if (styles2 != null) {
                            sharedPaint.setStrokeMiter(((float) styles2.getMiterLimit()) * matrixScale);
                        }
                        Styles styles3 = sVGAVideoShapeEntity.getStyles();
                        if (styles3 != null) {
                            float[] lineDash = styles3.getLineDash();
                            if (lineDash != null && lineDash.length == 3 && (lineDash[0] > f || lineDash[1] > f)) {
                                float[] fArr = new float[2];
                                float f2 = 1.0f;
                                if (lineDash[0] >= 1.0f) {
                                    f2 = lineDash[0];
                                }
                                fArr[0] = f2 * matrixScale;
                                float f3 = 0.1f;
                                if (lineDash[1] >= 0.1f) {
                                    f3 = lineDash[1];
                                }
                                fArr[1] = f3 * matrixScale;
                                sharedPaint.setPathEffect(new DashPathEffect(fArr, lineDash[2] * matrixScale));
                            }
                        }
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.save();
                        }
                        SVGAPathEntity maskPath2 = sVGADrawerSprite.getFrameEntity().getMaskPath();
                        if (maskPath2 != null) {
                            Path sharedPath22 = this.sharedValues.sharedPath2();
                            maskPath2.buildPath(sharedPath22);
                            sharedPath22.transform(shareFrameMatrix);
                            canvas.clipPath(sharedPath22);
                        }
                        canvas.drawPath(sharedPath, sharedPaint);
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    private final float matrixScale(Matrix matrix) {
        matrix.getValues(this.matrixScaleTempValues);
        float[] fArr = this.matrixScaleTempValues;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d = (double) fArr[0];
        double d2 = (double) fArr[3];
        double d3 = (double) fArr[1];
        double d4 = (double) fArr[4];
        Double.isNaN(d);
        Double.isNaN(d4);
        double d5 = d * d4;
        Double.isNaN(d2);
        Double.isNaN(d3);
        if (d5 == d2 * d3) {
            return 0.0f;
        }
        Double.isNaN(d);
        Double.isNaN(d);
        d5 = d * d;
        Double.isNaN(d2);
        Double.isNaN(d2);
        d5 = Math.sqrt(d5 + (d2 * d2));
        Double.isNaN(d);
        d /= d5;
        Double.isNaN(d2);
        d2 /= d5;
        Double.isNaN(d3);
        double d6 = d * d3;
        Double.isNaN(d4);
        d6 += d2 * d4;
        double d7 = d * d6;
        Double.isNaN(d3);
        d3 -= d7;
        d6 *= d2;
        Double.isNaN(d4);
        d4 -= d6;
        d6 = Math.sqrt((d3 * d3) + (d4 * d4));
        if (d * (d4 / d6) < d2 * (d3 / d6)) {
            d5 = -d5;
        }
        return Math.abs(getScaleInfo().getRatioX() ? (float) d5 : (float) d6);
    }

    private final void drawDynamic(SVGADrawerSprite sVGADrawerSprite, Canvas canvas, int i) {
        String imageKey = sVGADrawerSprite.getImageKey();
        if (imageKey != null) {
            Function2 function2 = (Function2) this.dynamicItem.getDynamicDrawer$TomatoLiveLibrary_zmRelease().get(imageKey);
            if (function2 != null) {
                Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                canvas.save();
                canvas.concat(shareFrameMatrix);
                function2.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            Function4 function4 = (Function4) this.dynamicItem.getDynamicDrawerSized$TomatoLiveLibrary_zmRelease().get(imageKey);
            if (function4 != null) {
                Matrix shareFrameMatrix2 = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                canvas.save();
                canvas.concat(shareFrameMatrix2);
                function4.invoke(canvas, Integer.valueOf(i), Integer.valueOf((int) sVGADrawerSprite.getFrameEntity().getLayout().getWidth()), Integer.valueOf((int) sVGADrawerSprite.getFrameEntity().getLayout().getHeight()));
                canvas.restore();
            }
        }
    }
}
