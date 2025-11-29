package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader.Factory;

@RequiresApi(29)
public final class QMediaStoreUriLoader$FileDescriptorFactory extends Factory<ParcelFileDescriptor> {
    public QMediaStoreUriLoader$FileDescriptorFactory(Context context) {
        super(context, ParcelFileDescriptor.class);
    }
}
