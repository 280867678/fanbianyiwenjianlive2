package com.slzhibo.library.ui.view.sticker.core.file;

import android.content.Context;
import android.net.Uri;

public class IMGAssetFileDecoder extends IMGDecoder {
    private Context mContext;

    public IMGAssetFileDecoder(Context context, Uri uri) {
        super(uri);
        this.mContext = context;
    }

    public android.graphics.Bitmap decode(android.graphics.BitmapFactory.Options r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.getUri();
        r1 = 0;
        if (r0 != 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = r0.getPath();
        r2 = android.text.TextUtils.isEmpty(r0);
        if (r2 == 0) goto L_0x0013;
    L_0x0012:
        return r1;
    L_0x0013:
        r2 = 1;
        r0 = r0.substring(r2);
        r2 = r3.mContext;	 Catch:{ IOException -> 0x0027 }
        r2 = r2.getAssets();	 Catch:{ IOException -> 0x0027 }
        r0 = r2.open(r0);	 Catch:{ IOException -> 0x0027 }
        r4 = android.graphics.BitmapFactory.decodeStream(r0, r1, r4);	 Catch:{ IOException -> 0x0027 }
        return r4;
    L_0x0027:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.sticker.core.file.IMGAssetFileDecoder.decode(android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }
}
