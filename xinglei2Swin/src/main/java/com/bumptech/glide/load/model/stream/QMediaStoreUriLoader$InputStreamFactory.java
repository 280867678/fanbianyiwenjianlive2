package com.bumptech.glide.load.model.stream;

import android.content.Context;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader.Factory;
import java.io.InputStream;

@RequiresApi(29)
public final class QMediaStoreUriLoader$InputStreamFactory extends Factory<InputStream> {
    public QMediaStoreUriLoader$InputStreamFactory(Context context) {
        super(context, InputStream.class);
    }
}
