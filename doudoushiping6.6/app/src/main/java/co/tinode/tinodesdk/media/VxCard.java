package co.tinode.tinodesdk.media;

import android.graphics.Bitmap;
import co.tinode.tinodesdk.model.VCard;
import com.fasterxml.jackson.annotation.AbstractC4752n;

/* loaded from: classes3.dex */
public class VxCard extends VCard {
    @AbstractC4752n
    public AvatarPhoto avatar;

    public VxCard() {
    }

    public VxCard(String str, byte[] bArr) {
        super(str, bArr);
        constructBitmap();
    }

    public VxCard(String str, Bitmap bitmap) {
        this.f3996fn = str;
        this.avatar = new AvatarPhoto(bitmap);
        this.photo = new VCard.Photo(this.avatar.data);
    }

    @Override // co.tinode.tinodesdk.model.VCard
    public VxCard copy() {
        VxCard vxCard = (VxCard) copy(new VxCard(), this);
        vxCard.avatar = this.avatar;
        return vxCard;
    }

    @AbstractC4752n
    public Bitmap getBitmap() {
        if (this.avatar == null) {
            constructBitmap();
        }
        AvatarPhoto avatarPhoto = this.avatar;
        if (avatarPhoto != null) {
            return avatarPhoto.getBitmap();
        }
        return null;
    }

    @AbstractC4752n
    public void setBitmap(Bitmap bitmap) {
        this.avatar = new AvatarPhoto(bitmap);
        this.photo = new VCard.Photo(this.avatar.data);
    }

    @AbstractC4752n
    public void setAvatar(AvatarPhoto avatarPhoto) {
        this.avatar = avatarPhoto;
        this.photo = new VCard.Photo(this.avatar.data);
    }

    public void constructBitmap() {
        if (this.photo != null) {
            this.avatar = new AvatarPhoto(this.photo.data);
        }
    }
}
