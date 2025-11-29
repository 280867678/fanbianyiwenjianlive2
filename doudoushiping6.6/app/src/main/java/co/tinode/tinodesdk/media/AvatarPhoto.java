package co.tinode.tinodesdk.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AvatarPhoto implements Serializable {
    public byte[] data;
    protected transient Bitmap mImage;
    public String type;
    public String uri;

    public AvatarPhoto() {
        this.mImage = null;
    }

    public AvatarPhoto(byte[] bArr) {
        this.mImage = null;
        this.data = bArr;
        constructBitmap();
    }

    public AvatarPhoto(Bitmap bitmap) {
        this.mImage = null;
        this.mImage = bitmap;
        serializeBitmap();
    }

    public boolean constructBitmap() {
        Bitmap decodeByteArray;
        byte[] bArr = this.data;
        if (!(bArr == null || (decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) == null)) {
            this.mImage = Bitmap.createScaledBitmap(decodeByteArray, 128, 128, false);
            if (decodeByteArray != this.mImage) {
                decodeByteArray.recycle();
            }
        }
        return this.mImage != null;
    }

    public Bitmap getBitmap() {
        if (this.mImage == null) {
            constructBitmap();
        }
        return this.mImage;
    }

    private void serializeBitmap() {
        if (this.mImage != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.mImage.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            this.data = byteArrayOutputStream.toByteArray();
            this.type = "jpg";
        }
    }
}
