package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShapeDataParser implements ValueParser<ShapeData> {
    public static final ShapeDataParser INSTANCE = new ShapeDataParser();

    private ShapeDataParser() {
    }

    public ShapeData parse(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List list = null;
        List list2 = null;
        List list3 = list2;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 99) {
                if (hashCode != 105) {
                    if (hashCode != 111) {
                        if (hashCode == 118) {
                            if (nextName.equals("v")) {
                                i = 1;
                            }
                        }
                    } else if (nextName.equals("o")) {
                        i = 3;
                    }
                } else if (nextName.equals("i")) {
                    i = 2;
                }
            } else if (nextName.equals("c")) {
                i = 0;
            }
            if (i == 0) {
                z = jsonReader.nextBoolean();
            } else if (i == 1) {
                list = JsonUtils.jsonToPoints(jsonReader, f);
            } else if (i == 2) {
                list2 = JsonUtils.jsonToPoints(jsonReader, f);
            } else if (i == 3) {
                list3 = JsonUtils.jsonToPoints(jsonReader, f);
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty() != null) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
        } else {
            jsonReader = list.size();
            PointF pointF = (PointF) list.get(0);
            List arrayList = new ArrayList(jsonReader);
            for (i = 1; i < jsonReader; i++) {
                PointF pointF2 = (PointF) list.get(i);
                int i2 = i - 1;
                arrayList.add(new CubicCurveData(MiscUtils.addPoints((PointF) list.get(i2), (PointF) list3.get(i2)), MiscUtils.addPoints(pointF2, (PointF) list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = (PointF) list.get(0);
                jsonReader -= 1;
                arrayList.add(new CubicCurveData(MiscUtils.addPoints((PointF) list.get(jsonReader), (PointF) list3.get(jsonReader)), MiscUtils.addPoints(pointF3, (PointF) list2.get(0)), pointF3));
            }
            return new ShapeData(pointF, z, arrayList);
        }
    }
}
