package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import okio.ByteString;

public final class ShapeEntity extends Message<ShapeEntity, ShapeEntity$Builder> {
    public static final ProtoAdapter<ShapeEntity> ADAPTER = new ShapeEntity$ProtoAdapter_ShapeEntity();
    public static final ShapeEntity$ShapeType DEFAULT_TYPE = ShapeEntity$ShapeType.SHAPE;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$EllipseArgs#ADAPTER", tag = 4)
    public final EllipseArgs ellipse;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$RectArgs#ADAPTER", tag = 3)
    public final RectArgs rect;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeArgs#ADAPTER", tag = 2)
    public final ShapeArgs shape;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle#ADAPTER", tag = 10)
    public final ShapeStyle styles;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.Transform#ADAPTER", tag = 11)
    public final Transform transform;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeType#ADAPTER", tag = 1)
    public final ShapeEntity$ShapeType type;

    public static final class EllipseArgs extends Message<EllipseArgs, ShapeEntity$EllipseArgs$Builder> {
        public static final ProtoAdapter<EllipseArgs> ADAPTER = new ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs();
        public static final Float DEFAULT_RADIUSX;
        public static final Float DEFAULT_RADIUSY;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float radiusX;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)
        public final Float radiusY;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
        public final Float x;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
        public final Float y;

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_X = valueOf;
            DEFAULT_Y = valueOf;
            DEFAULT_RADIUSX = valueOf;
            DEFAULT_RADIUSY = valueOf;
        }

        public EllipseArgs(Float f, Float f2, Float f3, Float f4) {
            this(f, f2, f3, f4, ByteString.EMPTY);
        }

        public EllipseArgs(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f;
            this.y = f2;
            this.radiusX = f3;
            this.radiusY = f4;
        }

        public ShapeEntity$EllipseArgs$Builder newBuilder() {
            Message$Builder shapeEntity$EllipseArgs$Builder = new ShapeEntity$EllipseArgs$Builder();
            shapeEntity$EllipseArgs$Builder.x = this.x;
            shapeEntity$EllipseArgs$Builder.y = this.y;
            shapeEntity$EllipseArgs$Builder.radiusX = this.radiusX;
            shapeEntity$EllipseArgs$Builder.radiusY = this.radiusY;
            shapeEntity$EllipseArgs$Builder.addUnknownFields(unknownFields());
            return shapeEntity$EllipseArgs$Builder;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EllipseArgs)) {
                return false;
            }
            EllipseArgs ellipseArgs = (EllipseArgs) obj;
            if (!unknownFields().equals(ellipseArgs.unknownFields()) || !Internal.equals(this.x, ellipseArgs.x) || !Internal.equals(this.y, ellipseArgs.y) || !Internal.equals(this.radiusX, ellipseArgs.radiusX) || Internal.equals(this.radiusY, ellipseArgs.radiusY) == null) {
                z = false;
            }
            return z;
        }

        public int hashCode() {
            int i = this.hashCode;
            if (i != 0) {
                return i;
            }
            i = unknownFields().hashCode() * 37;
            Float f = this.x;
            int i2 = 0;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.y;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.radiusX;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.radiusY;
            if (f != null) {
                i2 = f.hashCode();
            }
            i += i2;
            this.hashCode = i;
            return i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            if (this.x != null) {
                stringBuilder.append(", x=");
                stringBuilder.append(this.x);
            }
            if (this.y != null) {
                stringBuilder.append(", y=");
                stringBuilder.append(this.y);
            }
            if (this.radiusX != null) {
                stringBuilder.append(", radiusX=");
                stringBuilder.append(this.radiusX);
            }
            if (this.radiusY != null) {
                stringBuilder.append(", radiusY=");
                stringBuilder.append(this.radiusY);
            }
            stringBuilder = stringBuilder.replace(0, 2, "EllipseArgs{");
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static final class RectArgs extends Message<RectArgs, ShapeEntity$RectArgs$Builder> {
        public static final ProtoAdapter<RectArgs> ADAPTER = new ShapeEntity$RectArgs$ProtoAdapter_RectArgs();
        public static final Float DEFAULT_CORNERRADIUS;
        public static final Float DEFAULT_HEIGHT;
        public static final Float DEFAULT_WIDTH;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)
        public final Float cornerRadius;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)
        public final Float height;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float width;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
        public final Float x;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
        public final Float y;

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_X = valueOf;
            DEFAULT_Y = valueOf;
            DEFAULT_WIDTH = valueOf;
            DEFAULT_HEIGHT = valueOf;
            DEFAULT_CORNERRADIUS = valueOf;
        }

        public RectArgs(Float f, Float f2, Float f3, Float f4, Float f5) {
            this(f, f2, f3, f4, f5, ByteString.EMPTY);
        }

        public RectArgs(Float f, Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
            super(ADAPTER, byteString);
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
            this.cornerRadius = f5;
        }

        public ShapeEntity$RectArgs$Builder newBuilder() {
            Message$Builder shapeEntity$RectArgs$Builder = new ShapeEntity$RectArgs$Builder();
            shapeEntity$RectArgs$Builder.x = this.x;
            shapeEntity$RectArgs$Builder.y = this.y;
            shapeEntity$RectArgs$Builder.width = this.width;
            shapeEntity$RectArgs$Builder.height = this.height;
            shapeEntity$RectArgs$Builder.cornerRadius = this.cornerRadius;
            shapeEntity$RectArgs$Builder.addUnknownFields(unknownFields());
            return shapeEntity$RectArgs$Builder;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RectArgs)) {
                return false;
            }
            RectArgs rectArgs = (RectArgs) obj;
            if (!unknownFields().equals(rectArgs.unknownFields()) || !Internal.equals(this.x, rectArgs.x) || !Internal.equals(this.y, rectArgs.y) || !Internal.equals(this.width, rectArgs.width) || !Internal.equals(this.height, rectArgs.height) || Internal.equals(this.cornerRadius, rectArgs.cornerRadius) == null) {
                z = false;
            }
            return z;
        }

        public int hashCode() {
            int i = this.hashCode;
            if (i != 0) {
                return i;
            }
            i = unknownFields().hashCode() * 37;
            Float f = this.x;
            int i2 = 0;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.y;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.width;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.height;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.cornerRadius;
            if (f != null) {
                i2 = f.hashCode();
            }
            i += i2;
            this.hashCode = i;
            return i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            if (this.x != null) {
                stringBuilder.append(", x=");
                stringBuilder.append(this.x);
            }
            if (this.y != null) {
                stringBuilder.append(", y=");
                stringBuilder.append(this.y);
            }
            if (this.width != null) {
                stringBuilder.append(", width=");
                stringBuilder.append(this.width);
            }
            if (this.height != null) {
                stringBuilder.append(", height=");
                stringBuilder.append(this.height);
            }
            if (this.cornerRadius != null) {
                stringBuilder.append(", cornerRadius=");
                stringBuilder.append(this.cornerRadius);
            }
            stringBuilder = stringBuilder.replace(0, 2, "RectArgs{");
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static final class ShapeArgs extends Message<ShapeArgs, ShapeEntity$ShapeArgs$Builder> {
        public static final ProtoAdapter<ShapeArgs> ADAPTER = new ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs();
        public static final String DEFAULT_D = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 1)
        public final String d;

        public ShapeArgs(String str) {
            this(str, ByteString.EMPTY);
        }

        public ShapeArgs(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.d = str;
        }

        public ShapeEntity$ShapeArgs$Builder newBuilder() {
            Message$Builder shapeEntity$ShapeArgs$Builder = new ShapeEntity$ShapeArgs$Builder();
            shapeEntity$ShapeArgs$Builder.d = this.d;
            shapeEntity$ShapeArgs$Builder.addUnknownFields(unknownFields());
            return shapeEntity$ShapeArgs$Builder;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeArgs)) {
                return false;
            }
            ShapeArgs shapeArgs = (ShapeArgs) obj;
            if (!unknownFields().equals(shapeArgs.unknownFields()) || Internal.equals(this.d, shapeArgs.d) == null) {
                z = false;
            }
            return z;
        }

        public int hashCode() {
            int i = this.hashCode;
            if (i != 0) {
                return i;
            }
            i = unknownFields().hashCode() * 37;
            String str = this.d;
            i += str != null ? str.hashCode() : 0;
            this.hashCode = i;
            return i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            if (this.d != null) {
                stringBuilder.append(", d=");
                stringBuilder.append(this.d);
            }
            stringBuilder = stringBuilder.replace(0, 2, "ShapeArgs{");
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static final class ShapeStyle extends Message<ShapeStyle, ShapeEntity$ShapeStyle$Builder> {
        public static final ProtoAdapter<ShapeStyle> ADAPTER = new ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle();
        public static final ShapeEntity$ShapeStyle$LineCap DEFAULT_LINECAP = ShapeEntity$ShapeStyle$LineCap.LineCap_BUTT;
        public static final Float DEFAULT_LINEDASHI;
        public static final Float DEFAULT_LINEDASHII;
        public static final Float DEFAULT_LINEDASHIII;
        public static final ShapeEntity$ShapeStyle$LineJoin DEFAULT_LINEJOIN = ShapeEntity$ShapeStyle$LineJoin.LineJoin_MITER;
        public static final Float DEFAULT_MITERLIMIT;
        public static final Float DEFAULT_STROKEWIDTH;
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", tag = 1)
        public final RGBAColor fill;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$LineCap#ADAPTER", tag = 4)
        public final ShapeEntity$ShapeStyle$LineCap lineCap;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 7)
        public final Float lineDashI;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 8)
        public final Float lineDashII;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 9)
        public final Float lineDashIII;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$LineJoin#ADAPTER", tag = 5)
        public final ShapeEntity$ShapeStyle$LineJoin lineJoin;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)
        public final Float miterLimit;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", tag = 2)
        public final RGBAColor stroke;
        @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float strokeWidth;

        public static final class RGBAColor extends Message<RGBAColor, ShapeEntity$ShapeStyle$RGBAColor$Builder> {
            public static final ProtoAdapter<RGBAColor> ADAPTER = new ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor();
            public static final Float DEFAULT_A;
            public static final Float DEFAULT_B;
            public static final Float DEFAULT_G;
            public static final Float DEFAULT_R;
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)
            public final Float a;
            @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)
            public final Float b;
            @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
            public final Float g;
            @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
            public final Float r;

            static {
                Float valueOf = Float.valueOf(0.0f);
                DEFAULT_R = valueOf;
                DEFAULT_G = valueOf;
                DEFAULT_B = valueOf;
                DEFAULT_A = valueOf;
            }

            public RGBAColor(Float f, Float f2, Float f3, Float f4) {
                this(f, f2, f3, f4, ByteString.EMPTY);
            }

            public RGBAColor(Float f, Float f2, Float f3, Float f4, ByteString byteString) {
                super(ADAPTER, byteString);
                this.r = f;
                this.g = f2;
                this.b = f3;
                this.a = f4;
            }

            public ShapeEntity$ShapeStyle$RGBAColor$Builder newBuilder() {
                Message$Builder shapeEntity$ShapeStyle$RGBAColor$Builder = new ShapeEntity$ShapeStyle$RGBAColor$Builder();
                shapeEntity$ShapeStyle$RGBAColor$Builder.r = this.r;
                shapeEntity$ShapeStyle$RGBAColor$Builder.g = this.g;
                shapeEntity$ShapeStyle$RGBAColor$Builder.b = this.b;
                shapeEntity$ShapeStyle$RGBAColor$Builder.a = this.a;
                shapeEntity$ShapeStyle$RGBAColor$Builder.addUnknownFields(unknownFields());
                return shapeEntity$ShapeStyle$RGBAColor$Builder;
            }

            public boolean equals(Object obj) {
                boolean z = true;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RGBAColor)) {
                    return false;
                }
                RGBAColor rGBAColor = (RGBAColor) obj;
                if (!unknownFields().equals(rGBAColor.unknownFields()) || !Internal.equals(this.r, rGBAColor.r) || !Internal.equals(this.g, rGBAColor.g) || !Internal.equals(this.b, rGBAColor.b) || Internal.equals(this.a, rGBAColor.a) == null) {
                    z = false;
                }
                return z;
            }

            public int hashCode() {
                int i = this.hashCode;
                if (i != 0) {
                    return i;
                }
                i = unknownFields().hashCode() * 37;
                Float f = this.r;
                int i2 = 0;
                i = (i + (f != null ? f.hashCode() : 0)) * 37;
                f = this.g;
                i = (i + (f != null ? f.hashCode() : 0)) * 37;
                f = this.b;
                i = (i + (f != null ? f.hashCode() : 0)) * 37;
                f = this.a;
                if (f != null) {
                    i2 = f.hashCode();
                }
                i += i2;
                this.hashCode = i;
                return i;
            }

            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                if (this.r != null) {
                    stringBuilder.append(", r=");
                    stringBuilder.append(this.r);
                }
                if (this.g != null) {
                    stringBuilder.append(", g=");
                    stringBuilder.append(this.g);
                }
                if (this.b != null) {
                    stringBuilder.append(", b=");
                    stringBuilder.append(this.b);
                }
                if (this.a != null) {
                    stringBuilder.append(", a=");
                    stringBuilder.append(this.a);
                }
                stringBuilder = stringBuilder.replace(0, 2, "RGBAColor{");
                stringBuilder.append('}');
                return stringBuilder.toString();
            }
        }

        static {
            Float valueOf = Float.valueOf(0.0f);
            DEFAULT_STROKEWIDTH = valueOf;
            DEFAULT_MITERLIMIT = valueOf;
            DEFAULT_LINEDASHI = valueOf;
            DEFAULT_LINEDASHII = valueOf;
            DEFAULT_LINEDASHIII = valueOf;
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f, ShapeEntity$ShapeStyle$LineCap shapeEntity$ShapeStyle$LineCap, ShapeEntity$ShapeStyle$LineJoin shapeEntity$ShapeStyle$LineJoin, Float f2, Float f3, Float f4, Float f5) {
            this(rGBAColor, rGBAColor2, f, shapeEntity$ShapeStyle$LineCap, shapeEntity$ShapeStyle$LineJoin, f2, f3, f4, f5, ByteString.EMPTY);
        }

        public ShapeStyle(RGBAColor rGBAColor, RGBAColor rGBAColor2, Float f, ShapeEntity$ShapeStyle$LineCap shapeEntity$ShapeStyle$LineCap, ShapeEntity$ShapeStyle$LineJoin shapeEntity$ShapeStyle$LineJoin, Float f2, Float f3, Float f4, Float f5, ByteString byteString) {
            super(ADAPTER, byteString);
            this.fill = rGBAColor;
            this.stroke = rGBAColor2;
            this.strokeWidth = f;
            this.lineCap = shapeEntity$ShapeStyle$LineCap;
            this.lineJoin = shapeEntity$ShapeStyle$LineJoin;
            this.miterLimit = f2;
            this.lineDashI = f3;
            this.lineDashII = f4;
            this.lineDashIII = f5;
        }

        public ShapeEntity$ShapeStyle$Builder newBuilder() {
            Message$Builder shapeEntity$ShapeStyle$Builder = new ShapeEntity$ShapeStyle$Builder();
            shapeEntity$ShapeStyle$Builder.fill = this.fill;
            shapeEntity$ShapeStyle$Builder.stroke = this.stroke;
            shapeEntity$ShapeStyle$Builder.strokeWidth = this.strokeWidth;
            shapeEntity$ShapeStyle$Builder.lineCap = this.lineCap;
            shapeEntity$ShapeStyle$Builder.lineJoin = this.lineJoin;
            shapeEntity$ShapeStyle$Builder.miterLimit = this.miterLimit;
            shapeEntity$ShapeStyle$Builder.lineDashI = this.lineDashI;
            shapeEntity$ShapeStyle$Builder.lineDashII = this.lineDashII;
            shapeEntity$ShapeStyle$Builder.lineDashIII = this.lineDashIII;
            shapeEntity$ShapeStyle$Builder.addUnknownFields(unknownFields());
            return shapeEntity$ShapeStyle$Builder;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShapeStyle)) {
                return false;
            }
            ShapeStyle shapeStyle = (ShapeStyle) obj;
            if (!unknownFields().equals(shapeStyle.unknownFields()) || !Internal.equals(this.fill, shapeStyle.fill) || !Internal.equals(this.stroke, shapeStyle.stroke) || !Internal.equals(this.strokeWidth, shapeStyle.strokeWidth) || !Internal.equals(this.lineCap, shapeStyle.lineCap) || !Internal.equals(this.lineJoin, shapeStyle.lineJoin) || !Internal.equals(this.miterLimit, shapeStyle.miterLimit) || !Internal.equals(this.lineDashI, shapeStyle.lineDashI) || !Internal.equals(this.lineDashII, shapeStyle.lineDashII) || Internal.equals(this.lineDashIII, shapeStyle.lineDashIII) == null) {
                z = false;
            }
            return z;
        }

        public int hashCode() {
            int i = this.hashCode;
            if (i != 0) {
                return i;
            }
            i = unknownFields().hashCode() * 37;
            RGBAColor rGBAColor = this.fill;
            int i2 = 0;
            i = (i + (rGBAColor != null ? rGBAColor.hashCode() : 0)) * 37;
            rGBAColor = this.stroke;
            i = (i + (rGBAColor != null ? rGBAColor.hashCode() : 0)) * 37;
            Float f = this.strokeWidth;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            Enum enumR = this.lineCap;
            i = (i + (enumR != null ? enumR.hashCode() : 0)) * 37;
            enumR = this.lineJoin;
            i = (i + (enumR != null ? enumR.hashCode() : 0)) * 37;
            f = this.miterLimit;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.lineDashI;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.lineDashII;
            i = (i + (f != null ? f.hashCode() : 0)) * 37;
            f = this.lineDashIII;
            if (f != null) {
                i2 = f.hashCode();
            }
            i += i2;
            this.hashCode = i;
            return i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            if (this.fill != null) {
                stringBuilder.append(", fill=");
                stringBuilder.append(this.fill);
            }
            if (this.stroke != null) {
                stringBuilder.append(", stroke=");
                stringBuilder.append(this.stroke);
            }
            if (this.strokeWidth != null) {
                stringBuilder.append(", strokeWidth=");
                stringBuilder.append(this.strokeWidth);
            }
            if (this.lineCap != null) {
                stringBuilder.append(", lineCap=");
                stringBuilder.append(this.lineCap);
            }
            if (this.lineJoin != null) {
                stringBuilder.append(", lineJoin=");
                stringBuilder.append(this.lineJoin);
            }
            if (this.miterLimit != null) {
                stringBuilder.append(", miterLimit=");
                stringBuilder.append(this.miterLimit);
            }
            if (this.lineDashI != null) {
                stringBuilder.append(", lineDashI=");
                stringBuilder.append(this.lineDashI);
            }
            if (this.lineDashII != null) {
                stringBuilder.append(", lineDashII=");
                stringBuilder.append(this.lineDashII);
            }
            if (this.lineDashIII != null) {
                stringBuilder.append(", lineDashIII=");
                stringBuilder.append(this.lineDashIII);
            }
            stringBuilder = stringBuilder.replace(0, 2, "ShapeStyle{");
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public ShapeEntity(ShapeEntity$ShapeType shapeEntity$ShapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs) {
        this(shapeEntity$ShapeType, shapeStyle, transform, shapeArgs, rectArgs, ellipseArgs, ByteString.EMPTY);
    }

    public ShapeEntity(ShapeEntity$ShapeType shapeEntity$ShapeType, ShapeStyle shapeStyle, Transform transform, ShapeArgs shapeArgs, RectArgs rectArgs, EllipseArgs ellipseArgs, ByteString byteString) {
        super(ADAPTER, byteString);
        if (Internal.countNonNull(shapeArgs, rectArgs, ellipseArgs) <= 1) {
            this.type = shapeEntity$ShapeType;
            this.styles = shapeStyle;
            this.transform = transform;
            this.shape = shapeArgs;
            this.rect = rectArgs;
            this.ellipse = ellipseArgs;
            return;
        }
        throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
    }

    public ShapeEntity$Builder newBuilder() {
        Message$Builder shapeEntity$Builder = new ShapeEntity$Builder();
        shapeEntity$Builder.type = this.type;
        shapeEntity$Builder.styles = this.styles;
        shapeEntity$Builder.transform = this.transform;
        shapeEntity$Builder.shape = this.shape;
        shapeEntity$Builder.rect = this.rect;
        shapeEntity$Builder.ellipse = this.ellipse;
        shapeEntity$Builder.addUnknownFields(unknownFields());
        return shapeEntity$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShapeEntity)) {
            return false;
        }
        ShapeEntity shapeEntity = (ShapeEntity) obj;
        if (!unknownFields().equals(shapeEntity.unknownFields()) || !Internal.equals(this.type, shapeEntity.type) || !Internal.equals(this.styles, shapeEntity.styles) || !Internal.equals(this.transform, shapeEntity.transform) || !Internal.equals(this.shape, shapeEntity.shape) || !Internal.equals(this.rect, shapeEntity.rect) || Internal.equals(this.ellipse, shapeEntity.ellipse) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        i = unknownFields().hashCode() * 37;
        Enum enumR = this.type;
        int i2 = 0;
        i = (i + (enumR != null ? enumR.hashCode() : 0)) * 37;
        ShapeStyle shapeStyle = this.styles;
        i = (i + (shapeStyle != null ? shapeStyle.hashCode() : 0)) * 37;
        Transform transform = this.transform;
        i = (i + (transform != null ? transform.hashCode() : 0)) * 37;
        ShapeArgs shapeArgs = this.shape;
        i = (i + (shapeArgs != null ? shapeArgs.hashCode() : 0)) * 37;
        RectArgs rectArgs = this.rect;
        i = (i + (rectArgs != null ? rectArgs.hashCode() : 0)) * 37;
        EllipseArgs ellipseArgs = this.ellipse;
        if (ellipseArgs != null) {
            i2 = ellipseArgs.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.type != null) {
            stringBuilder.append(", type=");
            stringBuilder.append(this.type);
        }
        if (this.styles != null) {
            stringBuilder.append(", styles=");
            stringBuilder.append(this.styles);
        }
        if (this.transform != null) {
            stringBuilder.append(", transform=");
            stringBuilder.append(this.transform);
        }
        if (this.shape != null) {
            stringBuilder.append(", shape=");
            stringBuilder.append(this.shape);
        }
        if (this.rect != null) {
            stringBuilder.append(", rect=");
            stringBuilder.append(this.rect);
        }
        if (this.ellipse != null) {
            stringBuilder.append(", ellipse=");
            stringBuilder.append(this.ellipse);
        }
        stringBuilder = stringBuilder.replace(0, 2, "ShapeEntity{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
