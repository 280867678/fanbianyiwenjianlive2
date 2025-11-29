package com.airbnb.lottie.parser;

import android.util.JsonReader;
import java.io.IOException;

/* access modifiers changed from: package-private */
public interface ValueParser<V> {
    V parse(JsonReader jsonReader, float f) throws IOException;
}
