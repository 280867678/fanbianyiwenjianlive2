package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import com.alipay.sdk.sys.a;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$LineCap;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$LineJoin;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeType;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.EllipseArgs;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeArgs;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeStyle.RGBAColor;
import com.slzhibo.library.utils.litepal.util.Const.Config;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002()B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010%\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R:\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u001e@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006*"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/slzhibo/library/ui/view/widget/svga/proto/ShapeEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/ShapeEntity;)V", "<set-?>", "", "", "args", "getArgs", "()Ljava/util/Map;", "isKeep", "", "()Z", "shapePath", "Landroid/graphics/Path;", "getShapePath", "()Landroid/graphics/Path;", "setShapePath", "(Landroid/graphics/Path;)V", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "styles", "getStyles", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "Landroid/graphics/Matrix;", "transform", "getTransform", "()Landroid/graphics/Matrix;", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "type", "getType", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "buildPath", "", "parseArgs", "parseStyles", "parseTransform", "parseType", "Styles", "Type", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAVideoShapeEntity {
    @Nullable
    private Map<String, ? extends Object> args;
    @Nullable
    private Path shapePath;
    @Nullable
    private Styles styles;
    @Nullable
    private Matrix transform;
    @NotNull
    private Type type = Type.shape;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "", "()V", "<set-?>", "", "fill", "getFill", "()I", "setFill$TomatoLiveLibrary_zmRelease", "(I)V", "", "lineCap", "getLineCap", "()Ljava/lang/String;", "setLineCap$TomatoLiveLibrary_zmRelease", "(Ljava/lang/String;)V", "", "lineDash", "getLineDash", "()[F", "setLineDash$TomatoLiveLibrary_zmRelease", "([F)V", "lineJoin", "getLineJoin", "setLineJoin$TomatoLiveLibrary_zmRelease", "miterLimit", "getMiterLimit", "setMiterLimit$TomatoLiveLibrary_zmRelease", "stroke", "getStroke", "setStroke$TomatoLiveLibrary_zmRelease", "", "strokeWidth", "getStrokeWidth", "()F", "setStrokeWidth$TomatoLiveLibrary_zmRelease", "(F)V", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Styles {
        private int fill;
        @NotNull
        private String lineCap = "butt";
        @NotNull
        private float[] lineDash = new float[0];
        @NotNull
        private String lineJoin = "miter";
        private int miterLimit;
        private int stroke;
        private float strokeWidth;

        public final int getFill() {
            return this.fill;
        }

        public final void setFill$TomatoLiveLibrary_zmRelease(int i) {
            this.fill = i;
        }

        public final int getStroke() {
            return this.stroke;
        }

        public final void setStroke$TomatoLiveLibrary_zmRelease(int i) {
            this.stroke = i;
        }

        public final float getStrokeWidth() {
            return this.strokeWidth;
        }

        public final void setStrokeWidth$TomatoLiveLibrary_zmRelease(float f) {
            this.strokeWidth = f;
        }

        @NotNull
        public final String getLineCap() {
            return this.lineCap;
        }

        public final void setLineCap$TomatoLiveLibrary_zmRelease(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lineCap = str;
        }

        @NotNull
        public final String getLineJoin() {
            return this.lineJoin;
        }

        public final void setLineJoin$TomatoLiveLibrary_zmRelease(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lineJoin = str;
        }

        public final int getMiterLimit() {
            return this.miterLimit;
        }

        public final void setMiterLimit$TomatoLiveLibrary_zmRelease(int i) {
            this.miterLimit = i;
        }

        @NotNull
        public final float[] getLineDash() {
            return this.lineDash;
        }

        public final void setLineDash$TomatoLiveLibrary_zmRelease(@NotNull float[] fArr) {
            Intrinsics.checkNotNullParameter(fArr, "<set-?>");
            this.lineDash = fArr;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "", "(Ljava/lang/String;I)V", "shape", "rect", "ellipse", "keep", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    public enum Type {
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[ShapeEntity$ShapeType.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[ShapeEntity$ShapeStyle$LineCap.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = new int[ShapeEntity$ShapeStyle$LineJoin.values().length];

        static {
            $EnumSwitchMapping$0[ShapeEntity$ShapeType.SHAPE.ordinal()] = 1;
            $EnumSwitchMapping$0[ShapeEntity$ShapeType.RECT.ordinal()] = 2;
            $EnumSwitchMapping$0[ShapeEntity$ShapeType.ELLIPSE.ordinal()] = 3;
            $EnumSwitchMapping$0[ShapeEntity$ShapeType.KEEP.ordinal()] = 4;
            $EnumSwitchMapping$1[ShapeEntity$ShapeStyle$LineCap.LineCap_BUTT.ordinal()] = 1;
            $EnumSwitchMapping$1[ShapeEntity$ShapeStyle$LineCap.LineCap_ROUND.ordinal()] = 2;
            $EnumSwitchMapping$1[ShapeEntity$ShapeStyle$LineCap.LineCap_SQUARE.ordinal()] = 3;
            $EnumSwitchMapping$2[ShapeEntity$ShapeStyle$LineJoin.LineJoin_BEVEL.ordinal()] = 1;
            $EnumSwitchMapping$2[ShapeEntity$ShapeStyle$LineJoin.LineJoin_MITER.ordinal()] = 2;
            $EnumSwitchMapping$2[ShapeEntity$ShapeStyle$LineJoin.LineJoin_ROUND.ordinal()] = 3;
        }
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final Map<String, Object> getArgs() {
        return this.args;
    }

    @Nullable
    public final Styles getStyles() {
        return this.styles;
    }

    @Nullable
    public final Matrix getTransform() {
        return this.transform;
    }

    public SVGAVideoShapeEntity(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "obj");
        parseType(jSONObject);
        parseArgs(jSONObject);
        parseStyles(jSONObject);
        parseTransform(jSONObject);
    }

    public SVGAVideoShapeEntity(@NotNull ShapeEntity shapeEntity) {
        Intrinsics.checkNotNullParameter(shapeEntity, "obj");
        parseType(shapeEntity);
        parseArgs(shapeEntity);
        parseStyles(shapeEntity);
        parseTransform(shapeEntity);
    }

    public final boolean isKeep() {
        return this.type == Type.keep;
    }

    @Nullable
    public final Path getShapePath() {
        return this.shapePath;
    }

    public final void setShapePath(@Nullable Path path) {
        this.shapePath = path;
    }

    private final void parseType(JSONObject jSONObject) {
        jSONObject = jSONObject.optString("type");
        if (StringsKt.equals(jSONObject, "shape", true)) {
            this.type = Type.shape;
        } else if (StringsKt.equals(jSONObject, "rect", true)) {
            this.type = Type.rect;
        } else if (StringsKt.equals(jSONObject, "ellipse", true)) {
            this.type = Type.ellipse;
        } else if (StringsKt.equals(jSONObject, Config.CASES_KEEP, true) != null) {
            this.type = Type.keep;
        }
    }

    private final void parseType(ShapeEntity shapeEntity) {
        shapeEntity = shapeEntity.type;
        if (shapeEntity != null) {
            shapeEntity = WhenMappings.$EnumSwitchMapping$0[shapeEntity.ordinal()];
            if (shapeEntity == 1) {
                shapeEntity = Type.shape;
            } else if (shapeEntity == 2) {
                shapeEntity = Type.rect;
            } else if (shapeEntity == 3) {
                shapeEntity = Type.ellipse;
            } else if (shapeEntity == 4) {
                shapeEntity = Type.keep;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.type = shapeEntity;
        }
    }

    private final void parseArgs(JSONObject jSONObject) {
        Map hashMap = new HashMap();
        jSONObject = jSONObject.optJSONObject("args");
        if (jSONObject != null) {
            Iterator keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "values.keys()");
            while (keys.hasNext()) {
                String str = (String) keys.next();
                hashMap.put(str, jSONObject.get(str));
            }
            this.args = hashMap;
        }
    }

    private final void parseArgs(ShapeEntity shapeEntity) {
        Map hashMap = new HashMap();
        ShapeArgs shapeArgs = shapeEntity.shape;
        if (shapeArgs != null) {
            String str = shapeArgs.d;
            if (str != null) {
                hashMap.put("d", str);
            }
        }
        EllipseArgs ellipseArgs = shapeEntity.ellipse;
        String str2 = "y";
        String str3 = "x";
        float f = 0.0f;
        if (ellipseArgs != null) {
            Float f2 = ellipseArgs.x;
            hashMap.put(str3, Float.valueOf(f2 != null ? f2.floatValue() : 0.0f));
            f2 = ellipseArgs.y;
            hashMap.put(str2, Float.valueOf(f2 != null ? f2.floatValue() : 0.0f));
            f2 = ellipseArgs.radiusX;
            hashMap.put("radiusX", Float.valueOf(f2 != null ? f2.floatValue() : 0.0f));
            Float f3 = ellipseArgs.radiusY;
            hashMap.put("radiusY", Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
        }
        shapeEntity = shapeEntity.rect;
        if (shapeEntity != null) {
            f3 = shapeEntity.x;
            hashMap.put(str3, Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
            f3 = shapeEntity.y;
            hashMap.put(str2, Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
            f3 = shapeEntity.width;
            hashMap.put("width", Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
            f3 = shapeEntity.height;
            hashMap.put("height", Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
            shapeEntity = shapeEntity.cornerRadius;
            if (shapeEntity != null) {
                f = shapeEntity.floatValue();
            }
            hashMap.put("cornerRadius", Float.valueOf(f));
        }
        this.args = hashMap;
    }

    private final void parseStyles(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            double optDouble;
            int i;
            Styles styles = new Styles();
            JSONArray optJSONArray = optJSONObject.optJSONArray("fill");
            int i2 = 0;
            if (optJSONArray != null && optJSONArray.length() == 4) {
                optDouble = optJSONArray.optDouble(3);
                double d = (double) 255;
                Double.isNaN(d);
                int i3 = (int) (optDouble * d);
                double optDouble2 = optJSONArray.optDouble(0);
                Double.isNaN(d);
                int i4 = (int) (optDouble2 * d);
                optDouble2 = optJSONArray.optDouble(1);
                Double.isNaN(d);
                int i5 = (int) (optDouble2 * d);
                double optDouble3 = optJSONArray.optDouble(2);
                Double.isNaN(d);
                styles.setFill$TomatoLiveLibrary_zmRelease(Color.argb(i3, i4, i5, (int) (optDouble3 * d)));
            }
            optJSONArray = optJSONObject.optJSONArray("stroke");
            if (optJSONArray != null && optJSONArray.length() == 4) {
                double optDouble4 = optJSONArray.optDouble(3);
                optDouble = (double) 255;
                Double.isNaN(optDouble);
                i = (int) (optDouble4 * optDouble);
                optDouble4 = optJSONArray.optDouble(0);
                Double.isNaN(optDouble);
                int i6 = (int) (optDouble4 * optDouble);
                double optDouble5 = optJSONArray.optDouble(1);
                Double.isNaN(optDouble);
                int i7 = (int) (optDouble5 * optDouble);
                double optDouble6 = optJSONArray.optDouble(2);
                Double.isNaN(optDouble);
                styles.setStroke$TomatoLiveLibrary_zmRelease(Color.argb(i, i6, i7, (int) (optDouble6 * optDouble)));
            }
            styles.setStrokeWidth$TomatoLiveLibrary_zmRelease((float) optJSONObject.optDouble("strokeWidth", 0.0d));
            String optString = optJSONObject.optString("lineCap", "butt");
            Intrinsics.checkNotNullExpressionValue(optString, "it.optString(\"lineCap\", \"butt\")");
            styles.setLineCap$TomatoLiveLibrary_zmRelease(optString);
            optString = optJSONObject.optString("lineJoin", "miter");
            Intrinsics.checkNotNullExpressionValue(optString, "it.optString(\"lineJoin\", \"miter\")");
            styles.setLineJoin$TomatoLiveLibrary_zmRelease(optString);
            styles.setMiterLimit$TomatoLiveLibrary_zmRelease(optJSONObject.optInt("miterLimit", 0));
            JSONArray optJSONArray2 = optJSONObject.optJSONArray("lineDash");
            if (optJSONArray2 != null) {
                styles.setLineDash$TomatoLiveLibrary_zmRelease(new float[optJSONArray2.length()]);
                i = optJSONArray2.length();
                while (i2 < i) {
                    styles.getLineDash()[i2] = (float) optJSONArray2.optDouble(i2, 0.0d);
                    i2++;
                }
            }
            this.styles = styles;
            return;
        }
        SVGAVideoShapeEntity sVGAVideoShapeEntity = this;
    }

    private final void parseStyles(ShapeEntity shapeEntity) {
        shapeEntity = shapeEntity.styles;
        if (shapeEntity != null) {
            Float f;
            int floatValue;
            Float f2;
            int floatValue2;
            Float f3;
            int i;
            Styles styles = new Styles();
            RGBAColor rGBAColor = shapeEntity.fill;
            float f4 = 0.0f;
            if (rGBAColor != null) {
                f = rGBAColor.a;
                float f5 = (float) 255;
                floatValue = (int) ((f != null ? f.floatValue() : 0.0f) * f5);
                f2 = rGBAColor.r;
                floatValue2 = (int) ((f2 != null ? f2.floatValue() : 0.0f) * f5);
                Float f6 = rGBAColor.g;
                int floatValue3 = (int) ((f6 != null ? f6.floatValue() : 0.0f) * f5);
                f3 = rGBAColor.b;
                styles.setFill$TomatoLiveLibrary_zmRelease(Color.argb(floatValue, floatValue2, floatValue3, (int) ((f3 != null ? f3.floatValue() : 0.0f) * f5)));
            }
            rGBAColor = shapeEntity.stroke;
            if (rGBAColor != null) {
                f = rGBAColor.a;
                float f7 = (float) 255;
                floatValue = (int) ((f != null ? f.floatValue() : 0.0f) * f7);
                Float f8 = rGBAColor.r;
                int floatValue4 = (int) ((f8 != null ? f8.floatValue() : 0.0f) * f7);
                f2 = rGBAColor.g;
                floatValue2 = (int) ((f2 != null ? f2.floatValue() : 0.0f) * f7);
                f3 = rGBAColor.b;
                styles.setStroke$TomatoLiveLibrary_zmRelease(Color.argb(floatValue, floatValue4, floatValue2, (int) ((f3 != null ? f3.floatValue() : 0.0f) * f7)));
            }
            f3 = shapeEntity.strokeWidth;
            styles.setStrokeWidth$TomatoLiveLibrary_zmRelease(f3 != null ? f3.floatValue() : 0.0f);
            Enum enumR = shapeEntity.lineCap;
            String str = "round";
            if (enumR != null) {
                i = WhenMappings.$EnumSwitchMapping$1[enumR.ordinal()];
                if (i == 1) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease("butt");
                } else if (i == 2) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease(str);
                } else if (i == 3) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease("square");
                }
            }
            enumR = shapeEntity.lineJoin;
            if (enumR != null) {
                i = WhenMappings.$EnumSwitchMapping$2[enumR.ordinal()];
                if (i == 1) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease("bevel");
                } else if (i == 2) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease("miter");
                } else if (i == 3) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease(str);
                }
            }
            f3 = shapeEntity.miterLimit;
            if (f3 != null) {
                f4 = f3.floatValue();
            }
            styles.setMiterLimit$TomatoLiveLibrary_zmRelease((int) f4);
            styles.setLineDash$TomatoLiveLibrary_zmRelease(new float[3]);
            Number number = shapeEntity.lineDashI;
            if (number != null) {
                styles.getLineDash()[0] = number.floatValue();
            }
            number = shapeEntity.lineDashII;
            if (number != null) {
                styles.getLineDash()[1] = number.floatValue();
            }
            shapeEntity = shapeEntity.lineDashIII;
            if (shapeEntity != null) {
                styles.getLineDash()[2] = shapeEntity.floatValue();
            }
            this.styles = styles;
        }
    }

    private final void parseTransform(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            Matrix matrix = new Matrix();
            r2 = new float[9];
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble("b", 0.0d);
            double optDouble3 = optJSONObject.optDouble("c", 0.0d);
            double optDouble4 = optJSONObject.optDouble("d", 1.0d);
            double optDouble5 = optJSONObject.optDouble("tx", 0.0d);
            Matrix matrix2 = matrix;
            double optDouble6 = optJSONObject.optDouble(a.g, 0.0d);
            r2[0] = (float) optDouble;
            r2[1] = (float) optDouble3;
            r2[2] = (float) optDouble5;
            r2[3] = (float) optDouble2;
            r2[4] = (float) optDouble4;
            r2[5] = (float) optDouble6;
            float f = (float) null;
            r2[6] = f;
            r2[7] = f;
            r2[8] = (float) 1.0d;
            Matrix matrix3 = matrix2;
            matrix3.setValues(r2);
            this.transform = matrix3;
            return;
        }
        SVGAVideoShapeEntity sVGAVideoShapeEntity = this;
    }

    private final void parseTransform(ShapeEntity shapeEntity) {
        shapeEntity = shapeEntity.transform;
        if (shapeEntity != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f = shapeEntity.a;
            float floatValue = f != null ? f.floatValue() : 1.0f;
            Float f2 = shapeEntity.b;
            float floatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = shapeEntity.c;
            float floatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = shapeEntity.d;
            float floatValue4 = f4 != null ? f4.floatValue() : 1.0f;
            Float f5 = shapeEntity.tx;
            float floatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            shapeEntity = shapeEntity.ty;
            shapeEntity = shapeEntity != null ? shapeEntity.floatValue() : null;
            fArr[0] = floatValue;
            fArr[1] = floatValue3;
            fArr[2] = floatValue5;
            fArr[3] = floatValue2;
            fArr[4] = floatValue4;
            fArr[5] = shapeEntity;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            this.transform = matrix;
        }
    }

    public final void buildPath() {
        if (this.shapePath == null) {
            SVGAVideoShapeEntityKt.getSharedPath().reset();
            Type type = this.type;
            Object obj = null;
            Map map;
            Object obj2;
            if (type == Type.shape) {
                map = this.args;
                obj2 = map != null ? map.get("d") : null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    new SVGAPathEntity(str).buildPath(SVGAVideoShapeEntityKt.getSharedPath());
                }
            } else {
                String str2 = "y";
                String str3 = "x";
                Number number;
                Map map2;
                Object obj3;
                Number number2;
                Map map3;
                Object obj4;
                Number number3;
                Map map4;
                Object obj5;
                Number number4;
                float floatValue;
                float floatValue2;
                float floatValue3;
                float floatValue4;
                if (type == Type.ellipse) {
                    map = this.args;
                    obj2 = map != null ? map.get(str3) : null;
                    if (!(obj2 instanceof Number)) {
                        obj2 = null;
                    }
                    number = (Number) obj2;
                    if (number != null) {
                        map2 = this.args;
                        obj3 = map2 != null ? map2.get(str2) : null;
                        if (!(obj3 instanceof Number)) {
                            obj3 = null;
                        }
                        number2 = (Number) obj3;
                        if (number2 != null) {
                            map3 = this.args;
                            obj4 = map3 != null ? map3.get("radiusX") : null;
                            if (!(obj4 instanceof Number)) {
                                obj4 = null;
                            }
                            number3 = (Number) obj4;
                            if (number3 != null) {
                                map4 = this.args;
                                obj5 = map4 != null ? map4.get("radiusY") : null;
                                if (obj5 instanceof Number) {
                                    obj = obj5;
                                }
                                number4 = (Number) obj;
                                if (number4 != null) {
                                    floatValue = number.floatValue();
                                    floatValue2 = number2.floatValue();
                                    floatValue3 = number3.floatValue();
                                    floatValue4 = number4.floatValue();
                                    SVGAVideoShapeEntityKt.getSharedPath().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Direction.CW);
                                }
                            }
                        }
                    }
                    return;
                } else if (type == Type.rect) {
                    map = this.args;
                    obj2 = map != null ? map.get(str3) : null;
                    if (!(obj2 instanceof Number)) {
                        obj2 = null;
                    }
                    number = (Number) obj2;
                    if (number != null) {
                        map2 = this.args;
                        obj3 = map2 != null ? map2.get(str2) : null;
                        if (!(obj3 instanceof Number)) {
                            obj3 = null;
                        }
                        number2 = (Number) obj3;
                        if (number2 != null) {
                            map3 = this.args;
                            obj4 = map3 != null ? map3.get("width") : null;
                            if (!(obj4 instanceof Number)) {
                                obj4 = null;
                            }
                            number3 = (Number) obj4;
                            if (number3 != null) {
                                map4 = this.args;
                                obj5 = map4 != null ? map4.get("height") : null;
                                if (!(obj5 instanceof Number)) {
                                    obj5 = null;
                                }
                                Number number5 = (Number) obj5;
                                if (number5 != null) {
                                    Map map5 = this.args;
                                    Object obj6 = map5 != null ? map5.get("cornerRadius") : null;
                                    if (obj6 instanceof Number) {
                                        obj = obj6;
                                    }
                                    number4 = (Number) obj;
                                    if (number4 != null) {
                                        floatValue = number.floatValue();
                                        floatValue2 = number2.floatValue();
                                        floatValue3 = number3.floatValue();
                                        float floatValue5 = number5.floatValue();
                                        floatValue4 = number4.floatValue();
                                        SVGAVideoShapeEntityKt.getSharedPath().addRoundRect(new RectF(floatValue, floatValue2, floatValue3 + floatValue, floatValue5 + floatValue2), floatValue4, floatValue4, Direction.CW);
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
            }
            this.shapePath = new Path();
            Path path = this.shapePath;
            if (path != null) {
                path.set(SVGAVideoShapeEntityKt.getSharedPath());
            }
        }
    }
}
