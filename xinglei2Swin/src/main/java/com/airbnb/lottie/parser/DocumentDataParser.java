package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.model.DocumentData;
import java.io.IOException;

public class DocumentDataParser implements ValueParser<DocumentData> {
    public static final DocumentDataParser INSTANCE = new DocumentDataParser();

    private DocumentDataParser() {
    }

    public DocumentData parse(JsonReader jsonReader, float f) throws IOException {
        jsonReader.beginObject();
        String str = null;
        String str2 = str;
        double d = 0.0d;
        double d2 = d;
        double d3 = d2;
        double d4 = d3;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = true;
        while (jsonReader.hasNext()) {
            Object obj;
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode == 102) {
                if (nextName.equals("f")) {
                    obj = 1;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 106) {
                if (nextName.equals("j")) {
                    obj = 3;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3261) {
                if (nextName.equals("fc")) {
                    obj = 7;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3452) {
                if (nextName.equals("lh")) {
                    obj = 5;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3463) {
                if (nextName.equals("ls")) {
                    obj = 6;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3543) {
                if (nextName.equals("of")) {
                    obj = 10;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3664) {
                if (nextName.equals("sc")) {
                    obj = 8;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3684) {
                if (nextName.equals("sw")) {
                    obj = 9;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 3710) {
                if (nextName.equals("tr")) {
                    obj = 4;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 115) {
                if (nextName.equals("s")) {
                    obj = 2;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode == 116) {
                if (nextName.equals("t")) {
                    obj = null;
                    switch (obj) {
                        case null:
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            d = jsonReader.nextDouble();
                            break;
                        case 3:
                            i = jsonReader.nextInt();
                            break;
                        case 4:
                            i2 = jsonReader.nextInt();
                            break;
                        case 5:
                            d2 = jsonReader.nextDouble();
                            break;
                        case 6:
                            d3 = jsonReader.nextDouble();
                            break;
                        case 7:
                            i3 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 8:
                            i4 = JsonUtils.jsonToColor(jsonReader);
                            break;
                        case 9:
                            d4 = jsonReader.nextDouble();
                            break;
                        case 10:
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            }
            obj = -1;
            switch (obj) {
                case null:
                    str = jsonReader.nextString();
                    break;
                case 1:
                    str2 = jsonReader.nextString();
                    break;
                case 2:
                    d = jsonReader.nextDouble();
                    break;
                case 3:
                    i = jsonReader.nextInt();
                    break;
                case 4:
                    i2 = jsonReader.nextInt();
                    break;
                case 5:
                    d2 = jsonReader.nextDouble();
                    break;
                case 6:
                    d3 = jsonReader.nextDouble();
                    break;
                case 7:
                    i3 = JsonUtils.jsonToColor(jsonReader);
                    break;
                case 8:
                    i4 = JsonUtils.jsonToColor(jsonReader);
                    break;
                case 9:
                    d4 = jsonReader.nextDouble();
                    break;
                case 10:
                    z = jsonReader.nextBoolean();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new DocumentData(str, str2, d, i, i2, d2, d3, i3, i4, d4, z);
    }
}
