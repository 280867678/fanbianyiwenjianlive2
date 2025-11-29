package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Matrix;
import com.gg.ssp.video.a.x;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Layout;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGARect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoSpriteFrameEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/slzhibo/library/ui/view/widget/svga/proto/FrameEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/FrameEntity;)V", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", TtmlNode.TAG_LAYOUT, "Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "getLayout", "()Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "setLayout", "(Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;)V", "maskPath", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "getMaskPath", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "setMaskPath", "(Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;)V", "shapes", "", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity;", "getShapes", "()Ljava/util/List;", "setShapes", "(Ljava/util/List;)V", "transform", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "setTransform", "(Landroid/graphics/Matrix;)V", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
/* compiled from: SVGAVideoSpriteFrameEntity.kt */
public final class SVGAVideoSpriteFrameEntity {
    private double alpha;
    @NotNull
    private SVGARect layout;
    @Nullable
    private SVGAPathEntity maskPath;
    @NotNull
    private List<SVGAVideoShapeEntity> shapes;
    @NotNull
    private Matrix transform;

    public final double getAlpha() {
        return this.alpha;
    }

    public final void setAlpha(double d) {
        this.alpha = d;
    }

    @NotNull
    public final SVGARect getLayout() {
        return this.layout;
    }

    public final void setLayout(@NotNull SVGARect sVGARect) {
        Intrinsics.checkParameterIsNotNull(sVGARect, "<set-?>");
        this.layout = sVGARect;
    }

    @NotNull
    public final Matrix getTransform() {
        return this.transform;
    }

    public final void setTransform(@NotNull Matrix matrix) {
        Intrinsics.checkParameterIsNotNull(matrix, "<set-?>");
        this.transform = matrix;
    }

    @Nullable
    public final SVGAPathEntity getMaskPath() {
        return this.maskPath;
    }

    public final void setMaskPath(@Nullable SVGAPathEntity sVGAPathEntity) {
        this.maskPath = sVGAPathEntity;
    }

    @NotNull
    public final List<SVGAVideoShapeEntity> getShapes() {
        return this.shapes;
    }

    public final void setShapes(@NotNull List<SVGAVideoShapeEntity> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.shapes = list;
    }

    public SVGAVideoSpriteFrameEntity(@NotNull JSONObject jSONObject) {
        String str;
        boolean z;
        int i;
        SVGAVideoSpriteFrameEntity sVGAVideoSpriteFrameEntity = this;
        Intrinsics.checkParameterIsNotNull(jSONObject, "obj");
        sVGAVideoSpriteFrameEntity.layout = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        sVGAVideoSpriteFrameEntity.transform = new Matrix();
        sVGAVideoSpriteFrameEntity.shapes = CollectionsKt.emptyList();
        sVGAVideoSpriteFrameEntity.alpha = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
        if (optJSONObject != null) {
            sVGAVideoSpriteFrameEntity.layout = new SVGARect(optJSONObject.optDouble(x.a, 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            double optDouble = optJSONObject2.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject2.optDouble("b", 0.0d);
            str = "d";
            i = 0;
            z = true;
            float f = (float) 0.0d;
            float[] fArr = {(float) optDouble, (float) optJSONObject2.optDouble("c", 0.0d), (float) optJSONObject2.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject2.optDouble("d", 1.0d), (float) optJSONObject2.optDouble("ty", 0.0d), f, f, (float) 1.0d};
            sVGAVideoSpriteFrameEntity = this;
            sVGAVideoSpriteFrameEntity.transform.setValues(fArr);
        } else {
            str = "d";
            i = 0;
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        Intrinsics.checkExpressionValueIsNotNull(optString, str);
        if (optString.length() <= 0 ? false : z) {
            sVGAVideoSpriteFrameEntity.maskPath = new SVGAPathEntity(optString);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            while (i < length) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                if (optJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                }
                i++;
            }
            sVGAVideoSpriteFrameEntity.shapes = CollectionsKt.toList(arrayList);
        }
    }

    public SVGAVideoSpriteFrameEntity(@NotNull FrameEntity frameEntity) {
        Intrinsics.checkParameterIsNotNull(frameEntity, "obj");
        this.layout = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.transform = new Matrix();
        this.shapes = CollectionsKt.emptyList();
        Float f = frameEntity.alpha;
        this.alpha = (double) (f != null ? f.floatValue() : 0.0f);
        Layout layout2 = frameEntity.layout;
        if (layout2 != null) {
            Float f2 = layout2.x;
            double floatValue = (double) (f2 != null ? f2.floatValue() : 0.0f);
            Float f3 = layout2.y;
            double floatValue2 = (double) (f3 != null ? f3.floatValue() : 0.0f);
            Float f4 = layout2.width;
            double floatValue3 = (double) (f4 != null ? f4.floatValue() : 0.0f);
            Float f5 = layout2.height;
            this.layout = new SVGARect(floatValue, floatValue2, floatValue3, (double) (f5 != null ? f5.floatValue() : 0.0f));
        }
        Transform transform2 = frameEntity.transform;
        boolean z = true;
        if (transform2 != null) {
            float[] fArr = new float[9];
            Float f6 = transform2.a;
            float floatValue4 = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = transform2.b;
            float floatValue5 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform2.c;
            float floatValue6 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform2.d;
            float floatValue7 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = transform2.tx;
            float floatValue8 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = transform2.ty;
            float floatValue9 = f11 != null ? f11.floatValue() : 0.0f;
            fArr[0] = floatValue4;
            fArr[1] = floatValue6;
            fArr[2] = floatValue8;
            fArr[3] = floatValue5;
            fArr[4] = floatValue7;
            fArr[5] = floatValue9;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.transform.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = !(str.length() <= 0 ? false : z) ? null : str;
            if (str != null) {
                this.maskPath = new SVGAPathEntity(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        Intrinsics.checkExpressionValueIsNotNull(list, "obj.shapes");
        List<ShapeEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (T t : list2) {
            Intrinsics.checkExpressionValueIsNotNull(t, "it");
            arrayList.add(new SVGAVideoShapeEntity((ShapeEntity) t));
        }
        this.shapes = arrayList;
    }
}
