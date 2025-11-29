package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.model.DocumentData;
import java.io.IOException;

/* loaded from: classes.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {
    public static final DocumentDataParser INSTANCE = new DocumentDataParser();

    private DocumentDataParser() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ca A[SYNTHETIC] */
    @Override // com.airbnb.lottie.parser.ValueParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DocumentData parse(JsonReader jsonReader, float f) throws IOException {
        char c;
        jsonReader.beginObject();
        String str = null;
        double d = 0.0d;
        String str2 = null;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = true;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode == 102) {
                if (nextName.equals("f")) {
                    c = 1;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 106) {
                if (nextName.equals("j")) {
                    c = 3;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3261) {
                if (nextName.equals("fc")) {
                    c = 7;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3452) {
                if (nextName.equals("lh")) {
                    c = 5;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3463) {
                if (nextName.equals("ls")) {
                    c = 6;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3543) {
                if (nextName.equals("of")) {
                    c = '\n';
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3664) {
                if (nextName.equals("sc")) {
                    c = '\b';
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3684) {
                if (nextName.equals("sw")) {
                    c = '\t';
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3710) {
                if (nextName.equals("tr")) {
                    c = 4;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode != 115) {
                if (hashCode == 116 && nextName.equals("t")) {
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
                            d4 = jsonReader.nextDouble();
                            break;
                        case '\n':
                            z = jsonReader.nextBoolean();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else {
                if (nextName.equals("s")) {
                    c = 2;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            }
        }
        jsonReader.endObject();
        return new DocumentData(str, str2, d, i, i2, d2, d3, i3, i4, d4, z);
    }
}
