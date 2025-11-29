package tencent.p771y3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Objects;
import tencent.p031ab.ByteMatrix;
import tencent.p031ab.QRCode;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p716wa.WriterException;
import tencent.p802z3.RenderOption;
import tencent.p809za.Version;

/* compiled from: AwesomeQrRenderer.kt */
/* renamed from: tencent.y3.b */
/* loaded from: classes.dex */
public final class C6937b {
    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b A[LOOP:2: B:62:0x00dd->B:76:0x010b, LOOP_END] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final tencent.p031ab.QRCode m756a(java.lang.String r32, tencent.p809za.ErrorCorrectionLevel r33) {
        /*
            Method dump skipped, instructions count: 1924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p771y3.C6937b.m756a(java.lang.String, tencent.za.a):tencent.ab.e");
    }

    /* renamed from: b */
    public static final boolean m755b(int i, int i2, int i3, boolean z) {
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

    /* renamed from: c */
    public static final Bitmap m754c(RenderOption aVar, Bitmap bitmap) {
        ByteMatrix bVar;
        int i;
        Paint paint;
        Paint paint2;
        boolean z;
        int i2 = 1;
        if (!(aVar.f26925a.length() == 0)) {
            int i3 = aVar.f26926b;
            if (i3 >= 0) {
                int i4 = aVar.f26927c;
                if (i4 < 0) {
                    throw new IllegalArgumentException("Error: a negative borderWidth is given. (borderWidth < 0)");
                } else if (i3 - (i4 * 2) > 0) {
                    try {
                        QRCode a = m756a(aVar.f26925a, aVar.f26929e);
                        Version cVar = a.f5454c;
                        C5964j.m2156b(cVar, "qrCode.version");
                        int[] iArr = cVar.f27431b;
                        bVar = a.f5456e;
                        C5964j.m2156b(bVar, "byteMatrix");
                        int i5 = bVar.f5445b;
                        int i6 = 0;
                        while (i6 < i5) {
                            int i7 = 0;
                            while (i7 < i5) {
                                C5964j.m2156b(iArr, "agnCenter");
                                int i8 = 6;
                                if ((iArr.length == 0 ? i2 : 0) == 0) {
                                    int i9 = iArr[iArr.length - i2];
                                    int length = iArr.length;
                                    int i10 = 0;
                                    while (i10 < length) {
                                        int i11 = iArr[i10];
                                        int length2 = iArr.length;
                                        int i12 = 0;
                                        while (i12 < length2) {
                                            int i13 = iArr[i12];
                                            if ((i13 == i8 || i11 == i8 || i13 == i9 || i11 == i9) && (!(i13 == i8 && i11 == i8) && (!(i13 == i8 && i11 == i9) && (!(i11 == i8 && i13 == i9) && i7 >= i13 - 2 && i7 <= i13 + 2 && i6 >= i11 - 2 && i6 <= i11 + 2)))) {
                                                z = true;
                                                break;
                                            }
                                            i12++;
                                            i8 = 6;
                                        }
                                        i10++;
                                        i8 = 6;
                                    }
                                }
                                z = false;
                                if (z) {
                                    if (bVar.m9900a(i7, i6) != 0) {
                                        bVar.m9899b(i7, i6, (byte) 3);
                                    } else {
                                        bVar.m9899b(i7, i6, (byte) 5);
                                    }
                                } else if (!m755b(i7, i6, i5, true)) {
                                    if ((i6 == 6 && i7 >= 8 && i7 < i5 + (-8)) || (i7 == 6 && i6 >= 8 && i6 < i5 + (-8))) {
                                        if (bVar.m9900a(i7, i6) != 0) {
                                            bVar.m9899b(i7, i6, (byte) 4);
                                        } else {
                                            bVar.m9899b(i7, i6, (byte) 5);
                                        }
                                    }
                                } else if (bVar.m9900a(i7, i6) != 0) {
                                    bVar.m9899b(i7, i6, (byte) 2);
                                } else {
                                    bVar.m9899b(i7, i6, (byte) 5);
                                }
                                if (m755b(i7, i6, i5, false) && bVar.m9900a(i7, i6) == 0) {
                                    bVar.m9899b(i7, i6, (byte) 5);
                                }
                                i7++;
                                i2 = 1;
                            }
                            i6++;
                            i2 = 1;
                        }
                    } catch (WriterException e) {
                        e.printStackTrace();
                        bVar = null;
                    }
                    Objects.requireNonNull(bVar, "Error: ByteMatrix based on content is null. (getByteMatrix(content, ecl) == null)");
                    int i14 = aVar.f26926b - (aVar.f26927c * 2);
                    int i15 = bVar.f5445b;
                    int round = Math.round(i14 / i15);
                    int i16 = i15 * round;
                    int i17 = aVar.f26927c * 2;
                    int i18 = i17 + i16;
                    if (aVar.f26926b - i17 >= bVar.f5445b) {
                        if (0.4f > 0) {
                            float f = 1;
                            if (0.4f <= f) {
                                int i19 = aVar.f26927c;
                                int i20 = i18 - (i19 * 1);
                                new Rect(i19, i19, i20, i20);
                                Bitmap createBitmap = Bitmap.createBitmap(i18, i18, Bitmap.Config.ARGB_8888);
                                boolean z2 = aVar.f26928d.f5332a;
                                Paint paint3 = new Paint();
                                paint3.setAntiAlias(true);
                                Paint paint4 = new Paint();
                                paint4.setAntiAlias(true);
                                paint4.setColor(aVar.f26928d.f5333b);
                                paint4.setStyle(Paint.Style.FILL);
                                Paint paint5 = new Paint();
                                paint5.setColor(aVar.f26928d.f5335d);
                                paint5.setAntiAlias(true);
                                paint5.setStyle(Paint.Style.FILL);
                                Paint paint6 = new Paint();
                                paint6.setColor(aVar.f26928d.f5334c);
                                paint6.setAntiAlias(true);
                                paint6.setStyle(Paint.Style.FILL);
                                Paint paint7 = new Paint();
                                paint7.setColor(Color.argb(120, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos));
                                paint7.setAntiAlias(true);
                                paint7.setStyle(Paint.Style.FILL);
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.drawColor(-1);
                                int i21 = aVar.f26927c;
                                float f2 = i21;
                                float f3 = i16 + i21;
                                Paint paint8 = paint6;
                                canvas.drawRect(f2, f2, f3, f3, paint4);
                                paint3.setAlpha(NeuQuant.maxnetpos);
                                int i22 = bVar.f5446c;
                                for (int i23 = 0; i23 < i22; i23++) {
                                    int i24 = bVar.f5445b;
                                    int i25 = 0;
                                    while (i25 < i24) {
                                        byte a2 = bVar.m9900a(i25, i23);
                                        if (a2 == 0) {
                                            paint2 = paint8;
                                            i = i22;
                                            paint = paint5;
                                            float f4 = aVar.f26927c;
                                            float f5 = i25;
                                            float f6 = (f - 0.4f) * 0.5f;
                                            float f7 = round;
                                            float f8 = ((f5 + f6) * f7) + f4;
                                            float f9 = i23;
                                            float f10 = ((f6 + f9) * f7) + f4;
                                            float f11 = (0.4f + f) * 0.5f;
                                            canvas.drawRect(f8, f10, ((f5 + f11) * f7) + f4, ((f9 + f11) * f7) + f4, paint2);
                                        } else if (a2 != 1) {
                                            if (a2 == 2 || a2 == 3 || a2 == 4) {
                                                int i26 = aVar.f26927c;
                                                paint2 = paint8;
                                                paint = paint5;
                                                canvas.drawRect((i25 * round) + i26, (i23 * round) + i26, ((i25 + 1) * round) + i26, ((i23 + 1) * round) + i26, paint);
                                            } else {
                                                if (a2 == 5) {
                                                    int i27 = aVar.f26927c;
                                                    canvas.drawRect((i25 * round) + i27, (i23 * round) + i27, ((i25 + 1) * round) + i27, ((i23 + 1) * round) + i27, paint7);
                                                }
                                                paint2 = paint8;
                                                paint = paint5;
                                            }
                                            i = i22;
                                        } else {
                                            paint2 = paint8;
                                            paint = paint5;
                                            float f12 = aVar.f26927c;
                                            float f13 = i25;
                                            float f14 = (f - 0.4f) * 0.5f;
                                            float f15 = round;
                                            i = i22;
                                            float f16 = i23;
                                            float f17 = ((f14 + f16) * f15) + f12;
                                            float f18 = (0.4f + f) * 0.5f;
                                            canvas.drawRect(((f13 + f14) * f15) + f12, f17, ((f13 + f18) * f15) + f12, ((f16 + f18) * f15) + f12, paint);
                                        }
                                        i25++;
                                        i22 = i;
                                        paint8 = paint2;
                                        paint5 = paint;
                                    }
                                    paint8 = paint8;
                                }
                                int i28 = aVar.f26926b;
                                Bitmap createBitmap2 = Bitmap.createBitmap(i28, i28, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                C5964j.m2156b(createBitmap2, "renderedScaledBitmap");
                                canvas2.drawBitmap(createBitmap, (Rect) null, new Rect(0, 0, createBitmap2.getWidth(), createBitmap2.getHeight()), paint3);
                                createBitmap.recycle();
                                return createBitmap2;
                            }
                        }
                        throw new IllegalArgumentException("Error: an illegal pattern scale is given. (patternScale <= 0 || patternScale > 1)");
                    }
                    throw new IllegalArgumentException(outline.m3656J(outline.m3646T("Error: there is no space left for the QRCode. (size - 2 * borderWidth < "), bVar.f5445b, ")"));
                } else {
                    throw new IllegalArgumentException("Error: there is no space left for the QRCode. (size - 2 * borderWidth <= 0)");
                }
            } else {
                throw new IllegalArgumentException("Error: a negative size is given. (size < 0)");
            }
        } else {
            throw new IllegalArgumentException("Error: content is empty. (content.isEmpty())");
        }
    }
}
