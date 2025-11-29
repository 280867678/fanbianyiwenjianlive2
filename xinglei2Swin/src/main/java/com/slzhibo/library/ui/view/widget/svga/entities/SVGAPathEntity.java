package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Path;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAPathEntity;", "", "originValue", "", "(Ljava/lang/String;)V", "cachedPath", "Landroid/graphics/Path;", "replacedValue", "buildPath", "", "toPath", "operate", "finalPath", "method", "args", "Ljava/util/StringTokenizer;", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAPathEntity {
    private Path cachedPath;
    private final String replacedValue;

    public SVGAPathEntity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "originValue");
        if (StringsKt.contains$default(str, ",", false, 2, null)) {
            str = StringsKt.replace$default(str, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, null);
        }
        this.replacedValue = str;
    }

    public final void buildPath(@NotNull Path path) {
        Intrinsics.checkNotNullParameter(path, "toPath");
        Path path2 = this.cachedPath;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        path2 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        String str2 = str;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            Intrinsics.checkNotNullExpressionValue(nextToken, "segment");
            if ((nextToken.length() == 0 ? 1 : null) == null) {
                if (SVGAPathEntityKt.VALID_METHODS.contains(nextToken)) {
                    if (Intrinsics.areEqual(nextToken, "Z") || Intrinsics.areEqual(nextToken, CompressorStreamFactory.Z)) {
                        operate(path2, nextToken, new StringTokenizer(str, str));
                    }
                    str2 = nextToken;
                } else {
                    operate(path2, str2, new StringTokenizer(nextToken, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.cachedPath = path2;
        path.set(path2);
    }

    private final void operate(android.graphics.Path r16, java.lang.String r17, java.util.StringTokenizer r18) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r15 = this;
        r7 = r16;
        r8 = r17;
        r0 = 0;
        r9 = 0;
        r1 = 0;
        r2 = 0;
        r3 = 0;
        r4 = 0;
        r5 = 0;
        r6 = 0;
        r10 = 0;
    L_0x000d:
        r11 = r18.hasMoreTokens();	 Catch:{ Exception -> 0x0054 }
        if (r11 == 0) goto L_0x0054;	 Catch:{ Exception -> 0x0054 }
    L_0x0013:
        r11 = r18.nextToken();	 Catch:{ Exception -> 0x0054 }
        r12 = "s";	 Catch:{ Exception -> 0x0054 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12);	 Catch:{ Exception -> 0x0054 }
        r12 = r11.length();	 Catch:{ Exception -> 0x0054 }
        r13 = 1;	 Catch:{ Exception -> 0x0054 }
        if (r12 != 0) goto L_0x0025;	 Catch:{ Exception -> 0x0054 }
    L_0x0023:
        r12 = 1;	 Catch:{ Exception -> 0x0054 }
        goto L_0x0026;	 Catch:{ Exception -> 0x0054 }
    L_0x0025:
        r12 = 0;	 Catch:{ Exception -> 0x0054 }
    L_0x0026:
        if (r12 == 0) goto L_0x0029;	 Catch:{ Exception -> 0x0054 }
    L_0x0028:
        goto L_0x000d;	 Catch:{ Exception -> 0x0054 }
    L_0x0029:
        if (r10 != 0) goto L_0x002f;	 Catch:{ Exception -> 0x0054 }
    L_0x002b:
        r1 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x002f:
        if (r10 != r13) goto L_0x0035;	 Catch:{ Exception -> 0x0054 }
    L_0x0031:
        r2 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x0035:
        r12 = 2;	 Catch:{ Exception -> 0x0054 }
        if (r10 != r12) goto L_0x003c;	 Catch:{ Exception -> 0x0054 }
    L_0x0038:
        r3 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x003c:
        r12 = 3;	 Catch:{ Exception -> 0x0054 }
        if (r10 != r12) goto L_0x0043;	 Catch:{ Exception -> 0x0054 }
    L_0x003f:
        r4 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x0043:
        r12 = 4;	 Catch:{ Exception -> 0x0054 }
        if (r10 != r12) goto L_0x004a;	 Catch:{ Exception -> 0x0054 }
    L_0x0046:
        r5 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x004a:
        r12 = 5;	 Catch:{ Exception -> 0x0054 }
        if (r10 != r12) goto L_0x0051;	 Catch:{ Exception -> 0x0054 }
    L_0x004d:
        r6 = java.lang.Float.parseFloat(r11);	 Catch:{ Exception -> 0x0054 }
    L_0x0051:
        r10 = r10 + 1;
        goto L_0x000d;
    L_0x0054:
        r10 = r1;
        r11 = r2;
        r12 = r3;
        r13 = r4;
        r0 = new com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
        r0.<init>(r9, r9, r9);
        r1 = "M";
        r1 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1);
        if (r1 == 0) goto L_0x006e;
    L_0x0065:
        r7.moveTo(r10, r11);
        r0 = new com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
        r0.<init>(r10, r11, r9);
        goto L_0x008a;
    L_0x006e:
        r1 = "m";
        r1 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1);
        if (r1 == 0) goto L_0x008a;
    L_0x0076:
        r7.rMoveTo(r10, r11);
        r1 = new com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
        r2 = r0.getX();
        r2 = r2 + r10;
        r0 = r0.getY();
        r0 = r0 + r11;
        r1.<init>(r2, r0, r9);
        r14 = r1;
        goto L_0x008b;
    L_0x008a:
        r14 = r0;
    L_0x008b:
        r0 = "L";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x0097;
    L_0x0093:
        r7.lineTo(r10, r11);
        goto L_0x00a2;
    L_0x0097:
        r0 = "l";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00a2;
    L_0x009f:
        r7.rLineTo(r10, r11);
    L_0x00a2:
        r0 = "C";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00b4;
    L_0x00aa:
        r0 = r16;
        r1 = r10;
        r2 = r11;
        r3 = r12;
        r4 = r13;
        r0.cubicTo(r1, r2, r3, r4, r5, r6);
        goto L_0x00c5;
    L_0x00b4:
        r0 = "c";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00c5;
    L_0x00bc:
        r0 = r16;
        r1 = r10;
        r2 = r11;
        r3 = r12;
        r4 = r13;
        r0.rCubicTo(r1, r2, r3, r4, r5, r6);
    L_0x00c5:
        r0 = "Q";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00d1;
    L_0x00cd:
        r7.quadTo(r10, r11, r12, r13);
        goto L_0x00dc;
    L_0x00d1:
        r0 = "q";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00dc;
    L_0x00d9:
        r7.rQuadTo(r10, r11, r12, r13);
    L_0x00dc:
        r0 = "H";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00ec;
    L_0x00e4:
        r0 = r14.getY();
        r7.lineTo(r10, r0);
        goto L_0x00f7;
    L_0x00ec:
        r0 = "h";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x00f7;
    L_0x00f4:
        r7.rLineTo(r10, r9);
    L_0x00f7:
        r0 = "V";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x0107;
    L_0x00ff:
        r0 = r14.getX();
        r7.lineTo(r0, r10);
        goto L_0x0112;
    L_0x0107:
        r0 = "v";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x0112;
    L_0x010f:
        r7.rLineTo(r9, r10);
    L_0x0112:
        r0 = "Z";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x011e;
    L_0x011a:
        r16.close();
        goto L_0x0129;
    L_0x011e:
        r0 = "z";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0);
        if (r0 == 0) goto L_0x0129;
    L_0x0126:
        r16.close();
    L_0x0129:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.entities.SVGAPathEntity.operate(android.graphics.Path, java.lang.String, java.util.StringTokenizer):void");
    }
}
