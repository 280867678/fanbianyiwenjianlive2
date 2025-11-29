package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.IntRange;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GradientColorParser implements ValueParser<GradientColor> {
    private int colorPoints;

    public GradientColorParser(int i) {
        this.colorPoints = i;
    }

    public GradientColor parse(JsonReader jsonReader, float f) throws IOException {
        f = new ArrayList();
        Object obj = jsonReader.peek() == JsonToken.BEGIN_ARRAY ? 1 : null;
        if (obj != null) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            f.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (obj != null) {
            jsonReader.endArray();
        }
        if (this.colorPoints == -1) {
            this.colorPoints = f.size() / 4;
        }
        jsonReader = this.colorPoints;
        float[] fArr = new float[jsonReader];
        jsonReader = new int[jsonReader];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.colorPoints * 4; i3++) {
            int i4 = i3 / 4;
            double floatValue = (double) ((Float) f.get(i3)).floatValue();
            int i5 = i3 % 4;
            if (i5 == 0) {
                fArr[i4] = (float) floatValue;
            } else if (i5 == 1) {
                Double.isNaN(floatValue);
                i = (int) (floatValue * 255.0d);
            } else if (i5 == 2) {
                Double.isNaN(floatValue);
                i2 = (int) (floatValue * 255.0d);
            } else if (i5 == 3) {
                Double.isNaN(floatValue);
                jsonReader[i4] = Color.argb(255, i, i2, (int) (floatValue * 255.0d));
            }
        }
        GradientColor gradientColor = new GradientColor(fArr, jsonReader);
        addOpacityStopsToGradientIfNeeded(gradientColor, f);
        return gradientColor;
    }

    private void addOpacityStopsToGradientIfNeeded(GradientColor gradientColor, List<Float> list) {
        int i = this.colorPoints * 4;
        if (list.size() > i) {
            int size = (list.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i2 = 0;
            while (i < list.size()) {
                if (i % 2 == 0) {
                    dArr[i2] = (double) ((Float) list.get(i)).floatValue();
                } else {
                    dArr2[i2] = (double) ((Float) list.get(i)).floatValue();
                    i2++;
                }
                i++;
            }
            for (int i3 = 0; i3 < gradientColor.getSize(); i3++) {
                list = gradientColor.getColors()[i3];
                gradientColor.getColors()[i3] = Color.argb(getOpacityAtPosition((double) gradientColor.getPositions()[i3], dArr, dArr2), Color.red(list), Color.green(list), Color.blue(list));
            }
        }
    }

    @IntRange(from = 0, to = 255)
    private int getOpacityAtPosition(double d, double[] dArr, double[] dArr2) {
        double lerp;
        double[] dArr3 = dArr;
        double[] dArr4 = dArr2;
        for (int i = 1; i < dArr3.length; i++) {
            int i2 = i - 1;
            double d2 = dArr3[i2];
            double d3 = dArr3[i];
            if (dArr3[i] >= d) {
                lerp = MiscUtils.lerp(dArr4[i2], dArr4[i], (d - d2) / (d3 - d2));
                break;
            }
        }
        lerp = dArr4[dArr4.length - 1];
        return (int) (lerp * 255.0d);
    }
}
