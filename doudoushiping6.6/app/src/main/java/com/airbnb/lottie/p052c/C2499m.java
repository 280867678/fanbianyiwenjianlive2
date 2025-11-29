package com.airbnb.lottie.p052c;

import android.graphics.Color;
import android.support.annotation.AbstractC0250x;
import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.model.content.C2580c;
import com.airbnb.lottie.p053d.C2519e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.c.m */
/* loaded from: classes2.dex */
public class C2499m implements AbstractC2486ak<C2580c> {

    /* renamed from: a */
    private int f4769a;

    public C2499m(int i) {
        this.f4769a = i;
    }

    /* renamed from: a */
    public C2580c mo67579b(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (z) {
            jsonReader.endArray();
        }
        if (this.f4769a == -1) {
            this.f4769a = arrayList.size() / 4;
        }
        int i = this.f4769a;
        float[] fArr = new float[i];
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f4769a * 4; i4++) {
            int i5 = i4 / 4;
            double floatValue = arrayList.get(i4).floatValue();
            int i6 = i4 % 4;
            if (i6 == 0) {
                fArr[i5] = (float) floatValue;
            } else if (i6 == 1) {
                Double.isNaN(floatValue);
                i2 = (int) (floatValue * 255.0d);
            } else if (i6 == 2) {
                Double.isNaN(floatValue);
                i3 = (int) (floatValue * 255.0d);
            } else if (i6 == 3) {
                Double.isNaN(floatValue);
                iArr[i5] = Color.argb(255, i2, i3, (int) (floatValue * 255.0d));
            }
        }
        C2580c cVar = new C2580c(fArr, iArr);
        m67610a(cVar, arrayList);
        return cVar;
    }

    /* renamed from: a */
    private void m67610a(C2580c cVar, List<Float> list) {
        int i = this.f4769a * 4;
        if (list.size() > i) {
            int size = (list.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i2 = 0;
            while (i < list.size()) {
                if (i % 2 == 0) {
                    dArr[i2] = list.get(i).floatValue();
                } else {
                    dArr2[i2] = list.get(i).floatValue();
                    i2++;
                }
                i++;
            }
            for (int i3 = 0; i3 < cVar.m67319c(); i3++) {
                int i4 = cVar.m67320b()[i3];
                cVar.m67320b()[i3] = Color.argb(m67612a(cVar.m67322a()[i3], dArr, dArr2), Color.red(i4), Color.green(i4), Color.blue(i4));
            }
        }
    }

    @AbstractC0250x(m72204a = 0, m72203b = 255)
    /* renamed from: a */
    private int m67612a(double d, double[] dArr, double[] dArr2) {
        double d2;
        int i = 1;
        while (true) {
            if (i >= dArr.length) {
                d2 = dArr2[dArr2.length - 1];
                break;
            }
            int i2 = i - 1;
            double d3 = dArr[i2];
            double d4 = dArr[i];
            if (dArr[i] >= d) {
                d2 = C2519e.m67545a(dArr2[i2], dArr2[i], (d - d3) / (d4 - d3));
                break;
            }
            i++;
        }
        return (int) (d2 * 255.0d);
    }
}
