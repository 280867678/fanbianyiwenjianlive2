package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.model.DocumentData;
import com.gg.ssp.video.a.f;
import com.gg.ssp.video.a.t;
import java.io.IOException;

public class DocumentDataParser implements ValueParser<DocumentData> {
    public static final DocumentDataParser INSTANCE = new DocumentDataParser();

    private DocumentDataParser() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0119  */
    @Override // com.airbnb.lottie.parser.ValueParser
    public DocumentData parse(JsonReader jsonReader, float f) throws IOException {
        char c;
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = true;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode != 102) {
                if (hashCode != 106) {
                    if (hashCode != 3261) {
                        if (hashCode != 3452) {
                            if (hashCode != 3463) {
                                if (hashCode != 3543) {
                                    if (hashCode != 3664) {
                                        if (hashCode != 3684) {
                                            if (hashCode != 3710) {
                                                if (hashCode != 115) {
                                                    if (hashCode == 116 && nextName.equals(t.b)) {
                                                        c = 0;
                                                        switch (c) {
                                                            case 0:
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
                                                            case '\b':
                                                                i4 = JsonUtils.jsonToColor(jsonReader);
                                                                break;
                                                            case '\t':
                                                                i5 = jsonReader.nextInt();
                                                                break;
                                                            case '\n':
                                                                z = jsonReader.nextBoolean();
                                                                break;
                                                            default:
                                                                jsonReader.skipValue();
                                                                break;
                                                        }
                                                    }
                                                } else if (nextName.equals("s")) {
                                                    c = 2;
                                                    switch (c) {
                                                    }
                                                }
                                            } else if (nextName.equals("tr")) {
                                                c = 4;
                                                switch (c) {
                                                }
                                            }
                                        } else if (nextName.equals("sw")) {
                                            c = '\t';
                                            switch (c) {
                                            }
                                        }
                                    } else if (nextName.equals("sc")) {
                                        c = '\b';
                                        switch (c) {
                                        }
                                    }
                                } else if (nextName.equals("of")) {
                                    c = '\n';
                                    switch (c) {
                                    }
                                }
                            } else if (nextName.equals("ls")) {
                                c = 6;
                                switch (c) {
                                }
                            }
                        } else if (nextName.equals("lh")) {
                            c = 5;
                            switch (c) {
                            }
                        }
                    } else if (nextName.equals("fc")) {
                        c = 7;
                        switch (c) {
                        }
                    }
                } else if (nextName.equals("j")) {
                    c = 3;
                    switch (c) {
                    }
                }
            } else if (nextName.equals(f.a)) {
                c = 1;
                switch (c) {
                }
            }
            c = 65535;
            switch (c) {
            }
        }
        jsonReader.endObject();
        return new DocumentData(str, str2, d, i, i2, d2, d3, i3, i4, i5, z);
    }
}
