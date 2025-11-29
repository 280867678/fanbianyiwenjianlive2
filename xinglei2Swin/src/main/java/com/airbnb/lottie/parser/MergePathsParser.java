package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.model.content.MergePaths.MergePathsMode;
import java.io.IOException;

class MergePathsParser {
    private MergePathsParser() {
    }

    static MergePaths parse(JsonReader jsonReader) throws IOException {
        String str = null;
        MergePathsMode mergePathsMode = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 3488) {
                if (hashCode == 3519) {
                    if (nextName.equals("nm")) {
                        i = 0;
                    }
                }
            } else if (nextName.equals("mm")) {
                i = 1;
            }
            if (i == 0) {
                str = jsonReader.nextString();
            } else if (i != 1) {
                jsonReader.skipValue();
            } else {
                mergePathsMode = MergePathsMode.forId(jsonReader.nextInt());
            }
        }
        return new MergePaths(str, mergePathsMode);
    }
}
