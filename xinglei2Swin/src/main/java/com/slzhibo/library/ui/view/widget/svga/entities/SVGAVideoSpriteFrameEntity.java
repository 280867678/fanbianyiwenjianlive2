package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Matrix;
import com.alipay.sdk.sys.a;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoSpriteFrameEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/slzhibo/library/ui/view/widget/svga/proto/FrameEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/FrameEntity;)V", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", "layout", "Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "getLayout", "()Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "setLayout", "(Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;)V", "maskPath", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "getMaskPath", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "setMaskPath", "(Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;)V", "shapes", "", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity;", "getShapes", "()Ljava/util/List;", "setShapes", "(Ljava/util/List;)V", "transform", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "setTransform", "(Landroid/graphics/Matrix;)V", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAVideoSpriteFrameEntity {
    private double alpha;
    @NotNull
    private SVGARect layout = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
    @Nullable
    private SVGAPathEntity maskPath;
    @NotNull
    private List<SVGAVideoShapeEntity> shapes = CollectionsKt.emptyList();
    @NotNull
    private Matrix transform = new Matrix();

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
        Intrinsics.checkNotNullParameter(sVGARect, "<set-?>");
        this.layout = sVGARect;
    }

    @NotNull
    public final Matrix getTransform() {
        return this.transform;
    }

    public final void setTransform(@NotNull Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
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
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shapes = list;
    }

    public SVGAVideoSpriteFrameEntity(@NotNull JSONObject jSONObject) {
        String str;
        int i;
        int i2;
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(jSONObject2, "obj");
        this.alpha = jSONObject2.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject2.optJSONObject(TtmlNode.TAG_LAYOUT);
        if (optJSONObject != null) {
            r0.layout = new SVGARect(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        optJSONObject = jSONObject2.optJSONObject("transform");
        String str2 = "d";
        if (optJSONObject != null) {
            r8 = new float[9];
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble("b", 0.0d);
            double optDouble3 = optJSONObject.optDouble("c", 0.0d);
            double optDouble4 = optJSONObject.optDouble(str2, 1.0d);
            double optDouble5 = optJSONObject.optDouble("tx", 0.0d);
            str = str2;
            double optDouble6 = optJSONObject.optDouble(a.g, 0.0d);
            i = 0;
            r8[0] = (float) optDouble;
            i2 = 1;
            r8[1] = (float) optDouble3;
            r8[2] = (float) optDouble5;
            r8[3] = (float) optDouble2;
            r8[4] = (float) optDouble4;
            r8[5] = (float) optDouble6;
            float f = (float) null;
            r8[6] = f;
            r8[7] = f;
            r8[8] = (float) 1.0d;
            this.transform.setValues(r8);
        } else {
            str = str2;
            i = 0;
            i2 = 1;
        }
        JSONObject jSONObject3 = jSONObject;
        Object optString = jSONObject3.optString("clipPath");
        Intrinsics.checkNotNullExpressionValue(optString, str);
        if (optString.length() <= 0) {
            i2 = 0;
        }
        if (i2 != 0) {
            r0.maskPath = new SVGAPathEntity(optString);
        }
        JSONArray optJSONArray = jSONObject3.optJSONArray("shapes");
        if (optJSONArray != null) {
            Iterable arrayList = new ArrayList();
            int length = optJSONArray.length();
            for (i = 
/*
Method generation error in method: com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoSpriteFrameEntity.<init>(org.json.JSONObject):void
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r12_3 'i' int) = (r12_1 'i' int), (r12_2 'i' int) binds: {(r12_1 'i' int)=B:5:0x0065, (r12_2 'i' int)=B:6:0x00be} in method: com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoSpriteFrameEntity.<init>(org.json.JSONObject):void
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 22 more

*/

            public SVGAVideoSpriteFrameEntity(@NotNull FrameEntity frameEntity) {
                Intrinsics.checkNotNullParameter(frameEntity, "obj");
                Float f = frameEntity.alpha;
                this.alpha = (double) (f != null ? f.floatValue() : 0.0f);
                Layout layout = frameEntity.layout;
                if (layout != null) {
                    Float f2 = layout.x;
                    double floatValue = (double) (f2 != null ? f2.floatValue() : 0.0f);
                    f2 = layout.y;
                    double floatValue2 = (double) (f2 != null ? f2.floatValue() : 0.0f);
                    f2 = layout.width;
                    double floatValue3 = (double) (f2 != null ? f2.floatValue() : 0.0f);
                    f = layout.height;
                    this.layout = new SVGARect(floatValue, floatValue2, floatValue3, (double) (f != null ? f.floatValue() : 0.0f));
                }
                Transform transform = frameEntity.transform;
                int i = 1;
                if (transform != null) {
                    float[] fArr = new float[9];
                    Float f3 = transform.a;
                    float floatValue4 = f3 != null ? f3.floatValue() : 1.0f;
                    Float f4 = transform.b;
                    float floatValue5 = f4 != null ? f4.floatValue() : 0.0f;
                    Float f5 = transform.c;
                    float floatValue6 = f5 != null ? f5.floatValue() : 0.0f;
                    Float f6 = transform.d;
                    float floatValue7 = f6 != null ? f6.floatValue() : 1.0f;
                    Float f7 = transform.tx;
                    float floatValue8 = f7 != null ? f7.floatValue() : 0.0f;
                    f = transform.ty;
                    float floatValue9 = f != null ? f.floatValue() : 0.0f;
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
                    if (str.length() <= 0) {
                        i = 0;
                    }
                    if (i == 0) {
                        str = null;
                    }
                    if (str != null) {
                        this.maskPath = new SVGAPathEntity(str);
                    }
                }
                FrameEntity<ShapeEntity> frameEntity2 = frameEntity.shapes;
                Intrinsics.checkNotNullExpressionValue(frameEntity2, "obj.shapes");
                Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(frameEntity2, 10));
                for (ShapeEntity shapeEntity : frameEntity2) {
                    Intrinsics.checkNotNullExpressionValue(shapeEntity, "it");
                    arrayList.add(new SVGAVideoShapeEntity(shapeEntity));
                }
                this.shapes = arrayList;
            }
        }
