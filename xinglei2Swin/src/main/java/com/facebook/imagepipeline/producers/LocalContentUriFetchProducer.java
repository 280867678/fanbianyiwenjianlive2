package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.net.Uri;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.facebook.common.memory.PooledByteBufferFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

public class LocalContentUriFetchProducer extends LocalFetchProducer {
    public static final String PRODUCER_NAME = "LocalContentUriFetchProducer";
    private static final String[] PROJECTION = new String[]{TransferTable.COLUMN_ID, "_data"};
    private final ContentResolver mContentResolver;

    protected String getProducerName() {
        return PRODUCER_NAME;
    }

    public LocalContentUriFetchProducer(Executor executor, PooledByteBufferFactory pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        this.mContentResolver = contentResolver;
    }

    protected com.facebook.imagepipeline.image.EncodedImage getEncodedImage(com.facebook.imagepipeline.request.ImageRequest r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r5 = r5.getSourceUri();
        r0 = com.facebook.common.util.UriUtil.isLocalContactUri(r5);
        r1 = -1;
        if (r0 == 0) goto L_0x0071;
    L_0x000b:
        r0 = r5.toString();
        r2 = "/photo";
        r0 = r0.endsWith(r2);
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r4.mContentResolver;
        r5 = r0.openInputStream(r5);
        goto L_0x0057;
    L_0x001e:
        r0 = r5.toString();
        r2 = "/display_photo";
        r0 = r0.endsWith(r2);
        r2 = "Contact photo does not exist: ";
        if (r0 == 0) goto L_0x004e;
    L_0x002c:
        r0 = r4.mContentResolver;	 Catch:{ IOException -> 0x0039 }
        r3 = "r";	 Catch:{ IOException -> 0x0039 }
        r0 = r0.openAssetFileDescriptor(r5, r3);	 Catch:{ IOException -> 0x0039 }
        r5 = r0.createInputStream();	 Catch:{ IOException -> 0x0039 }
        goto L_0x0057;
    L_0x0039:
        r0 = new java.io.IOException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r1.append(r5);
        r5 = r1.toString();
        r0.<init>(r5);
        throw r0;
    L_0x004e:
        r0 = r4.mContentResolver;
        r0 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r0, r5);
        if (r0 == 0) goto L_0x005c;
    L_0x0056:
        r5 = r0;
    L_0x0057:
        r5 = r4.getEncodedImage(r5, r1);
        return r5;
    L_0x005c:
        r0 = new java.io.IOException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r1.append(r5);
        r5 = r1.toString();
        r0.<init>(r5);
        throw r0;
    L_0x0071:
        r0 = com.facebook.common.util.UriUtil.isLocalCameraUri(r5);
        if (r0 == 0) goto L_0x007e;
    L_0x0077:
        r0 = r4.getCameraImage(r5);
        if (r0 == 0) goto L_0x007e;
    L_0x007d:
        return r0;
    L_0x007e:
        r0 = r4.mContentResolver;
        r5 = r0.openInputStream(r5);
        r5 = r4.getEncodedImage(r5, r1);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.LocalContentUriFetchProducer.getEncodedImage(com.facebook.imagepipeline.request.ImageRequest):com.facebook.imagepipeline.image.EncodedImage");
    }

    @Nullable
    private EncodedImage getCameraImage(Uri uri) throws IOException {
        uri = this.mContentResolver.query(uri, PROJECTION, null, null, null);
        if (uri == null) {
            return null;
        }
        try {
            if (uri.getCount() == 0) {
                return null;
            }
            uri.moveToFirst();
            String string = uri.getString(uri.getColumnIndex("_data"));
            if (string != null) {
                EncodedImage encodedImage = getEncodedImage(new FileInputStream(string), getLength(string));
                uri.close();
                return encodedImage;
            }
            uri.close();
            return null;
        } finally {
            uri.close();
        }
    }

    private static int getLength(String str) {
        return str == null ? -1 : (int) new File(str).length();
    }
}
