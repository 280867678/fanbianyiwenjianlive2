package co.tinode.tinodesdk.basic.zlbum.engine.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.widget.ImageView;
import co.tinode.tinodesdk.basic.zlbum.engine.IRender;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes2.dex */
public class GlideImageView extends ImageView implements IRender {
    private static final String TAG = "GlideImageView";
    private Context mContext;
    private int mHeight;
    private int mWidth;

    public void loadImage(int i, int i2, Uri uri) {
    }

    public void loadImageByte(int i, int i2, byte[] bArr) {
    }

    @Override // co.tinode.tinodesdk.basic.zlbum.engine.IRender
    public void onRender(int i, int i2) {
    }

    public GlideImageView(Context context) {
        this(context, null);
    }

    public GlideImageView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GlideImageView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mWidth = -1;
        this.mHeight = -1;
        this.mContext = context;
    }

    @Override // co.tinode.tinodesdk.basic.zlbum.engine.IRender
    public void loadImage(Uri uri) {
        loadImage(1080, 1920, uri);
    }

    public void loadImageByte(byte[] bArr) {
        loadImageByte(1080, 1920, bArr);
    }
}
