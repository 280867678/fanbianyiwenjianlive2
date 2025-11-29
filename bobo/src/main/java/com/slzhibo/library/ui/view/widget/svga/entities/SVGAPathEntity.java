package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Path;
import android.support.media.ExifInterface;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "", "originValue", "", "(Ljava/lang/String;)V", "cachedPath", "Landroid/graphics/Path;", "replacedValue", "buildPath", "", "toPath", "operate", "finalPath", "method", "args", "Ljava/util/StringTokenizer;", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
/* compiled from: SVGAPathEntity.kt */
public final class SVGAPathEntity {
    private Path cachedPath;
    private final String replacedValue;

    public SVGAPathEntity(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "originValue");
        this.replacedValue = StringsKt.contains$default(str, ",", false, 2, null) ? StringsKt.replace$default(str, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, (Object) null) : str;
    }

    public final void buildPath(@NotNull Path path) {
        Intrinsics.checkParameterIsNotNull(path, "toPath");
        Path path2 = this.cachedPath;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            Intrinsics.checkExpressionValueIsNotNull(nextToken, "segment");
            if (!(nextToken.length() == 0)) {
                if (SVGAPathEntityKt.access$getVALID_METHODS$p().contains(nextToken)) {
                    if (Intrinsics.areEqual(nextToken, "Z") || Intrinsics.areEqual(nextToken, "z")) {
                        operate(path3, nextToken, new StringTokenizer("", ""));
                    }
                    str = nextToken;
                } else {
                    operate(path3, str, new StringTokenizer(nextToken, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.cachedPath = path3;
        path.set(path3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0121  */
    private final void operate(Path path, String str, StringTokenizer stringTokenizer) {
        SVGAPoint sVGAPoint;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String nextToken = stringTokenizer.nextToken();
                Intrinsics.checkExpressionValueIsNotNull(nextToken, "s");
                if (!(nextToken.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(nextToken);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(nextToken);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(nextToken);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(nextToken);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(nextToken);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(nextToken);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        SVGAPoint sVGAPoint2 = new SVGAPoint(0.0f, 0.0f, 0.0f);
        if (Intrinsics.areEqual(str, "M")) {
            path.moveTo(f, f2);
            sVGAPoint2 = new SVGAPoint(f, f2, 0.0f);
        } else if (Intrinsics.areEqual(str, "m")) {
            path.rMoveTo(f, f2);
            sVGAPoint = new SVGAPoint(sVGAPoint2.getX() + f, sVGAPoint2.getY() + f2, 0.0f);
            if (!Intrinsics.areEqual(str, "L")) {
                path.lineTo(f, f2);
            } else if (Intrinsics.areEqual(str, "l")) {
                path.rLineTo(f, f2);
            }
            if (!Intrinsics.areEqual(str, "C")) {
                path.cubicTo(f, f2, f3, f4, f5, f6);
            } else if (Intrinsics.areEqual(str, "c")) {
                path.rCubicTo(f, f2, f3, f4, f5, f6);
            }
            if (!Intrinsics.areEqual(str, "Q")) {
                path.quadTo(f, f2, f3, f4);
            } else if (Intrinsics.areEqual(str, "q")) {
                path.rQuadTo(f, f2, f3, f4);
            }
            if (!Intrinsics.areEqual(str, "H")) {
                path.lineTo(f, sVGAPoint.getY());
            } else if (Intrinsics.areEqual(str, "h")) {
                path.rLineTo(f, 0.0f);
            }
            if (!Intrinsics.areEqual(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
                path.lineTo(sVGAPoint.getX(), f);
            } else if (Intrinsics.areEqual(str, "v")) {
                path.rLineTo(0.0f, f);
            }
            if (!Intrinsics.areEqual(str, "Z")) {
                path.close();
                return;
            } else if (Intrinsics.areEqual(str, "z")) {
                path.close();
                return;
            } else {
                return;
            }
        }
        sVGAPoint = sVGAPoint2;
        if (!Intrinsics.areEqual(str, "L")) {
        }
        if (!Intrinsics.areEqual(str, "C")) {
        }
        if (!Intrinsics.areEqual(str, "Q")) {
        }
        if (!Intrinsics.areEqual(str, "H")) {
        }
        if (!Intrinsics.areEqual(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
        }
        if (!Intrinsics.areEqual(str, "Z")) {
        }
    }
}
