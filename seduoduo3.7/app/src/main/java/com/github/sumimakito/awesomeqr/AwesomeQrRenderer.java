package com.github.sumimakito.awesomeqr;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.github.sumimakito.awesomeqr.RenderResult;
import com.github.sumimakito.awesomeqr.option.RenderOption;
import com.github.sumimakito.awesomeqr.option.background.Background;
import com.github.sumimakito.awesomeqr.option.background.BlendBackground;
import com.github.sumimakito.awesomeqr.option.background.GifBackground;
import com.github.sumimakito.awesomeqr.option.background.StillBackground;
import com.github.sumimakito.awesomeqr.util.RectUtils;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Version;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import com.google.zxing.qrcode.encoder.Encoder;
import com.google.zxing.qrcode.encoder.QRCode;
import com.tencent.smtt.sdk.WebView;
import java.io.File;
import java.util.Hashtable;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AwesomeQrRenderer.kt */
/* loaded from: classes.dex */
public final class AwesomeQrRenderer {

    /* renamed from: a */
    public static final Companion f13184a = new Companion(null);

    /* compiled from: AwesomeQrRenderer.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final RenderResult m31334a(@NotNull RenderOption renderOptions) throws Exception {
            Bitmap bitmap;
            Rect c;
            Rect c2;
            Rect c3;
            Rect c4;
            Bitmap bitmap2;
            Rect c5;
            Rect c6;
            Rect c7;
            Rect c8;
            Intrinsics.m3921d(renderOptions, "renderOptions");
            Bitmap bitmap3 = null;
            if (renderOptions.m31321a() instanceof GifBackground) {
                Background a = renderOptions.m31321a();
                if (a != null) {
                    GifBackground gifBackground = (GifBackground) a;
                    if (gifBackground.m31300f() != null) {
                        GifPipeline gifPipeline = new GifPipeline();
                        File e = gifBackground.m31301e();
                        if (e == null) {
                            Intrinsics.m3927b();
                            throw null;
                        } else if (gifPipeline.m31326a(e)) {
                            gifPipeline.m31327a(gifBackground.m31303d());
                            gifPipeline.m31324b(gifBackground.m31300f());
                            for (Bitmap b = gifPipeline.m31325b(); b != null; b = gifPipeline.m31325b()) {
                                Bitmap a2 = m31333a(renderOptions, b);
                                gifPipeline.m31328a(a2);
                                if (bitmap3 == null) {
                                    bitmap3 = a2.copy(Bitmap.Config.ARGB_8888, true);
                                }
                            }
                            if (gifPipeline.m31329a() != null) {
                                throw new Exception("GifPipeline failed to render frames: " + gifPipeline.m31329a());
                            } else if (gifPipeline.m31323c()) {
                                return new RenderResult(bitmap3, gifBackground.m31300f(), RenderResult.OutputType.GIF);
                            } else {
                                throw new Exception("GifPipeline failed to do post render works: " + gifPipeline.m31329a());
                            }
                        } else {
                            throw new Exception("GifPipeline failed to init: " + gifPipeline.m31329a());
                        }
                    } else {
                        throw new Exception("Output file has not yet been set. It is required under GIF background mode.");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.github.sumimakito.awesomeqr.option.background.GifBackground");
                }
            } else {
                if (renderOptions.m31321a() instanceof BlendBackground) {
                    Background a3 = renderOptions.m31321a();
                    if (a3 == null) {
                        Intrinsics.m3927b();
                        throw null;
                    } else if (a3.m31305b() != null) {
                        Background a4 = renderOptions.m31321a();
                        if (a4 != null) {
                            BlendBackground blendBackground = (BlendBackground) a4;
                            if (blendBackground.m31304c() != null) {
                                Bitmap b2 = blendBackground.m31305b();
                                if (blendBackground.m31304c() != null) {
                                    int round = Math.round(c5.left);
                                    if (blendBackground.m31304c() != null) {
                                        int round2 = Math.round(c6.top);
                                        if (blendBackground.m31304c() != null) {
                                            int round3 = Math.round(c7.width());
                                            if (blendBackground.m31304c() != null) {
                                                bitmap2 = Bitmap.createBitmap(b2, round, round2, round3, Math.round(c8.height()));
                                            } else {
                                                Intrinsics.m3927b();
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.m3927b();
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.m3927b();
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.m3927b();
                                    throw null;
                                }
                            } else {
                                bitmap2 = null;
                            }
                            Bitmap a5 = m31333a(renderOptions, bitmap2 != null ? bitmap2 : blendBackground.m31305b());
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                            Bitmap b3 = blendBackground.m31305b();
                            if (b3 != null) {
                                Rect[] a6 = m31335a(b3, renderOptions.m31307j(), blendBackground.m31304c());
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(blendBackground.m31305b(), a6[0].width(), a6[0].height(), true);
                                Canvas canvas = new Canvas(createScaledBitmap);
                                Paint paint = new Paint();
                                paint.setAntiAlias(true);
                                paint.setColor(renderOptions.m31313d().m31297b());
                                paint.setFilterBitmap(true);
                                canvas.drawBitmap(a5, new Rect(0, 0, a5.getWidth(), a5.getHeight()), a6[1], paint);
                                return new RenderResult(createScaledBitmap, null, RenderResult.OutputType.Blend);
                            }
                            Intrinsics.m3927b();
                            throw null;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.github.sumimakito.awesomeqr.option.background.BlendBackground");
                    }
                }
                if (!(renderOptions.m31321a() instanceof StillBackground)) {
                    return new RenderResult(m31333a(renderOptions, (Bitmap) null), null, RenderResult.OutputType.Still);
                }
                Background a7 = renderOptions.m31321a();
                if (a7 != null) {
                    StillBackground stillBackground = (StillBackground) a7;
                    if (stillBackground.m31304c() != null) {
                        Bitmap b4 = stillBackground.m31305b();
                        if (stillBackground.m31304c() != null) {
                            int round4 = Math.round(c.left);
                            if (stillBackground.m31304c() != null) {
                                int round5 = Math.round(c2.top);
                                if (stillBackground.m31304c() != null) {
                                    int round6 = Math.round(c3.width());
                                    if (stillBackground.m31304c() != null) {
                                        bitmap = Bitmap.createBitmap(b4, round4, round5, round6, Math.round(c4.height()));
                                    } else {
                                        Intrinsics.m3927b();
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.m3927b();
                                    throw null;
                                }
                            } else {
                                Intrinsics.m3927b();
                                throw null;
                            }
                        } else {
                            Intrinsics.m3927b();
                            throw null;
                        }
                    } else {
                        bitmap = null;
                    }
                    Bitmap a8 = m31333a(renderOptions, bitmap != null ? bitmap : stillBackground.m31305b());
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return new RenderResult(a8, null, RenderResult.OutputType.Still);
                }
                throw new TypeCastException("null cannot be cast to non-null type com.github.sumimakito.awesomeqr.option.background.StillBackground");
            }
        }

        /* renamed from: a */
        public final boolean m31339a(int i, int i2, int i3) {
            return (i2 == 6 && i >= 8 && i < i3 + (-8)) || (i == 6 && i2 >= 8 && i2 < i3 - 8);
        }

        /* renamed from: a */
        public final boolean m31338a(int i, int i2, int i3, boolean z) {
            if (z) {
                if (i < 7 && (i2 < 7 || i2 >= i3 - 7)) {
                    return true;
                }
                if (i >= i3 - 7 && i2 < 7) {
                    return true;
                }
            } else if (i <= 7 && (i2 <= 7 || i2 >= i3 - 8)) {
                return true;
            } else {
                if (i >= i3 - 8 && i2 <= 7) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        public final QRCode m31330b(String str, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
            if (!(str.length() == 0)) {
                Hashtable hashtable = new Hashtable();
                hashtable.put(EncodeHintType.CHARACTER_SET, "UTF-8");
                hashtable.put(EncodeHintType.ERROR_CORRECTION, errorCorrectionLevel);
                QRCode a = Encoder.m15028a(str, errorCorrectionLevel, hashtable);
                Intrinsics.m3932a((Object) a, "Encoder.encode(contents,…CorrectionLevel, hintMap)");
                return a;
            }
            throw new IllegalArgumentException("Found empty content.");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m31332a(@NotNull final RenderOption renderOptions, @Nullable final Function1<? super RenderResult, Unit> function1, @Nullable final Function1<? super Exception, Unit> function12) {
            Intrinsics.m3921d(renderOptions, "renderOptions");
            new Thread(new Runnable() { // from class: com.github.sumimakito.awesomeqr.AwesomeQrRenderer$Companion$renderAsync$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        RenderResult a = AwesomeQrRenderer.f13184a.m31334a(RenderOption.this);
                        Function1 function13 = function1;
                        if (function13 != null) {
                            Unit unit = (Unit) function13.mo238a(a);
                        }
                    } catch (Exception e) {
                        Function1 function14 = function12;
                        if (function14 != null) {
                            Unit unit2 = (Unit) function14.mo238a(e);
                        }
                    }
                }
            }).start();
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0288  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0299  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x0463  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x056d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0138  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x016f  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0173  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0212  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0219  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0228  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0230  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0237  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0248  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x024d  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0276  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.graphics.Bitmap m31333a(com.github.sumimakito.awesomeqr.option.RenderOption r27, android.graphics.Bitmap r28) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 1599
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.sumimakito.awesomeqr.AwesomeQrRenderer.Companion.m31333a(com.github.sumimakito.awesomeqr.option.RenderOption, android.graphics.Bitmap):android.graphics.Bitmap");
        }

        /* renamed from: a */
        public final ByteMatrix m31331a(String str, ErrorCorrectionLevel errorCorrectionLevel) {
            try {
                QRCode b = m31330b(str, errorCorrectionLevel);
                Version b2 = b.m14990b();
                Intrinsics.m3932a((Object) b2, "qrCode.version");
                int[] agnCenter = b2.m15066b();
                ByteMatrix byteMatrix = b.m14996a();
                Intrinsics.m3932a((Object) byteMatrix, "byteMatrix");
                int c = byteMatrix.m15043c();
                for (int i = 0; i < c; i++) {
                    for (int i2 = 0; i2 < c; i2++) {
                        Intrinsics.m3932a((Object) agnCenter, "agnCenter");
                        if (m31337a(i2, i, agnCenter, true)) {
                            if (byteMatrix.m15048a(i2, i) != 0) {
                                byteMatrix.m15047a(i2, i, (byte) 3);
                            } else {
                                byteMatrix.m15047a(i2, i, (byte) 5);
                            }
                        } else if (m31338a(i2, i, c, true)) {
                            if (byteMatrix.m15048a(i2, i) != 0) {
                                byteMatrix.m15047a(i2, i, (byte) 2);
                            } else {
                                byteMatrix.m15047a(i2, i, (byte) 5);
                            }
                        } else if (m31339a(i2, i, c)) {
                            if (byteMatrix.m15048a(i2, i) != 0) {
                                byteMatrix.m15047a(i2, i, (byte) 4);
                            } else {
                                byteMatrix.m15047a(i2, i, (byte) 5);
                            }
                        }
                        if (m31338a(i2, i, c, false) && byteMatrix.m15048a(i2, i) == 0) {
                            byteMatrix.m15047a(i2, i, (byte) 5);
                        }
                    }
                }
                return byteMatrix;
            } catch (WriterException e) {
                e.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public final boolean m31337a(int i, int i2, int[] iArr, boolean z) {
            if (iArr.length == 0) {
                return false;
            }
            int i3 = iArr[iArr.length - 1];
            for (int i4 : iArr) {
                for (int i5 : iArr) {
                    if ((!z || i5 == 6 || i4 == 6 || i5 == i3 || i4 == i3) && (!(i5 == 6 && i4 == 6) && (!(i5 == 6 && i4 == i3) && (!(i4 == 6 && i5 == i3) && i >= i5 - 2 && i <= i5 + 2 && i2 >= i4 - 2 && i2 <= i4 + 2)))) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: a */
        public final int m31336a(Bitmap bitmap) {
            Bitmap newBitmap = Bitmap.createScaledBitmap(bitmap, 8, 8, true);
            Intrinsics.m3932a((Object) newBitmap, "newBitmap");
            int height = newBitmap.getHeight();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i < height) {
                int height2 = newBitmap.getHeight();
                int i6 = i2;
                for (int i7 = 0; i7 < height2; i7++) {
                    int pixel = newBitmap.getPixel(i7, i);
                    int i8 = (pixel >> 16) & 255;
                    int i9 = (pixel >> 8) & 255;
                    int i10 = pixel & 255;
                    if (i8 <= 200 && i9 <= 200 && i10 <= 200) {
                        i3 += i8;
                        i4 += i9;
                        i5 += i10;
                        i6++;
                    }
                }
                i++;
                i2 = i6;
            }
            newBitmap.recycle();
            if (i2 == 0) {
                return WebView.NIGHT_MODE_COLOR;
            }
            Color.RGBToHSV(Math.max(0, Math.min(255, i3 / i2)), Math.max(0, Math.min(255, i4 / i2)), Math.max(0, Math.min(255, i5 / i2)), r3);
            float[] fArr = {0.0f, 0.0f, Math.max(fArr[2], 0.7f)};
            return (-16777216) | Color.HSVToColor(fArr);
        }

        /* renamed from: a */
        public final Rect[] m31335a(Bitmap bitmap, int i, Rect rect) {
            if (rect == null) {
                return m31335a(bitmap, i, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
            }
            if (rect.width() != rect.height() || rect.width() <= i) {
                return new Rect[]{new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), rect};
            }
            float width = i / rect.width();
            return new Rect[]{RectUtils.f13226a.m31285a(new RectF(0.0f, 0.0f, bitmap.getWidth() * width, bitmap.getHeight() * width)), RectUtils.f13226a.m31285a(new RectF(rect.left * width, rect.top * width, rect.right * width, rect.bottom * width))};
        }
    }
}
