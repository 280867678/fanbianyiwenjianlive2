package p477jc.photopicker.model;

import java.util.ArrayList;

/* renamed from: jc.photopicker.model.BGAPhotoFolderModel */
/* loaded from: classes.dex */
public class BGAPhotoFolderModel {
    public String coverPath;
    private ArrayList<String> mPhotos = new ArrayList<>();
    private boolean mTakePhotoEnabled;
    public String name;

    public BGAPhotoFolderModel(boolean z) {
        this.mTakePhotoEnabled = z;
        if (z) {
            this.mPhotos.add("");
        }
    }

    public BGAPhotoFolderModel(String str, String str2) {
        this.name = str;
        this.coverPath = str2;
    }

    public boolean isTakePhotoEnabled() {
        return this.mTakePhotoEnabled;
    }

    public void addLastPhoto(String str) {
        this.mPhotos.add(str);
    }

    public ArrayList<String> getPhotos() {
        return this.mPhotos;
    }

    public int getCount() {
        return this.mTakePhotoEnabled ? this.mPhotos.size() - 1 : this.mPhotos.size();
    }
}
