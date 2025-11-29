package cd;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.PathParser;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class animation.InterpolatorC22534 implements Interpolator {
    private static final float PRECISION = 0.002f;

    /* renamed from: ̖̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    public static final double f68382 = 1.0E-5d;

    /* renamed from: ̙̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68383 = 3000;

    /* renamed from: mX */
    private float[] f3424mX;

    /* renamed from: mY */
    private float[] f3425mY;

    public animation.InterpolatorC22534(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public animation.InterpolatorC22534(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68217);
        m69320(obtainAttributes, xmlPullParser);
        obtainAttributes.recycle();
    }

    /* renamed from: ̗ */
    private void m69320(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("DAEE2216A6FC5DC5AF968D4EB623CD1B"))) {
            String namedString = TypedArrayUtils.getNamedString(typedArray, xmlPullParser, CryptoBox.decrypt("DAEE2216A6FC5DC5AF968D4EB623CD1B"), 4);
            Path createPathFromPathData = PathParser.createPathFromPathData(namedString);
            if (createPathFromPathData != null) {
                m69319(createPathFromPathData);
                return;
            }
            throw new InflateException(CryptoBox.decrypt("5C6B2C63B5D6C5581324FDCC638AAC3D1797B5787405353505D5F51A663295B19B603F25C198A7CDFB96EB90EA5585E4") + namedString);
        } else if (!TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("91D8F316A868640832ECF415826D4264"))) {
            throw new InflateException(CryptoBox.decrypt("7F3689AB77918E975DD8BEBD06C236E6E213C797D75EA8C0B32AE0602B5215BD9FD9B00A35424B55B617E6CA073B82EA6223044E52022D70"));
        } else if (TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("4BF36A77ED463F0856ECC4512519DBFE"))) {
            float namedFloat = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("91D8F316A868640832ECF415826D4264"), 0, 0.0f);
            float namedFloat2 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("4BF36A77ED463F0856ECC4512519DBFE"), 1, 0.0f);
            boolean hasAttribute = TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("91D8F316A868640848B87145D5F53F84"));
            if (hasAttribute != TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("4BF36A77ED463F0823F4292D0767C324"))) {
                throw new InflateException(CryptoBox.decrypt("7F3689AB77918E975DD8BEBD06C236E6E213C797D75EA8C0285DD730DA0A9C88F8F3A54D56409E03E9D9575DE89D32894AC93E90F8951AB0AE470DE4016B380EC778990E4D3C3C1922070FA32CB3C912"));
            } else if (!hasAttribute) {
                m69322(namedFloat, namedFloat2);
            } else {
                m69321(namedFloat, namedFloat2, TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("91D8F316A868640848B87145D5F53F84"), 2, 0.0f), TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("4BF36A77ED463F0823F4292D0767C324"), 3, 0.0f));
            }
        } else {
            throw new InflateException(CryptoBox.decrypt("7F3689AB77918E975DD8BEBD06C236E6E213C797D75EA8C0B32AE0602B5215BD2119B9D5FE12E57B839817B014FFF7F56825026FD6B48D52"));
        }
    }

    /* renamed from: ̖ */
    private void m69322(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        m69319(path);
    }

    /* renamed from: ̗ */
    private void m69321(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        m69319(path);
    }

    /* renamed from: ̗ */
    private void m69319(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / PRECISION)) + 1);
        if (min > 0) {
            this.f3424mX = new float[min];
            this.f3425mY = new float[min];
            float[] fArr = new float[2];
            for (int i2 = 0; i2 < min; i2++) {
                pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
                this.f3424mX[i2] = fArr[0];
                this.f3425mY[i2] = fArr[1];
            }
            if (Math.abs(this.f3424mX[0]) <= 1.0E-5d && Math.abs(this.f3425mY[0]) <= 1.0E-5d) {
                int i3 = min - 1;
                if (Math.abs(this.f3424mX[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f3425mY[i3] - 1.0f) <= 1.0E-5d) {
                    int i4 = 0;
                    float f = 0.0f;
                    while (i < min) {
                        float[] fArr2 = this.f3424mX;
                        i4++;
                        float f2 = fArr2[i4];
                        if (f2 >= f) {
                            fArr2[i] = f2;
                            i++;
                            f = f2;
                        } else {
                            throw new IllegalArgumentException(CryptoBox.decrypt("B3381AF41EB788C519F44697788A7958A7624864F503573036AD32F493DD7079469FAA309A101D9AA9198AD62AE09462") + f2);
                        }
                    }
                    if (pathMeasure.nextContour()) {
                        throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(CryptoBox.decrypt("B3381AF41EB788C512DAAC0296508C2CD4FB995AADB7B95E49F6FFD10C83047C1708CF16ECC8DA6B13A721837CD249CEF6C5E0FEC8A43540"));
            sb.append(this.f3424mX[0]);
            sb.append(CryptoBox.decrypt("070250D9A74ACCE8"));
            sb.append(this.f3425mY[0]);
            sb.append(CryptoBox.decrypt("005EB1D486C4E1BB"));
            int i5 = min - 1;
            sb.append(this.f3424mX[i5]);
            sb.append(CryptoBox.decrypt("070250D9A74ACCE8"));
            sb.append(this.f3425mY[i5]);
            throw new IllegalArgumentException(sb.toString());
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("B3381AF41EB788C5A91BCFFB4083096A19DA10696F12E86D554795BCF40846E7") + length);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f3424mX.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f3424mX[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f3424mX;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f3425mY[i];
        }
        float[] fArr2 = this.f3425mY;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }
}
