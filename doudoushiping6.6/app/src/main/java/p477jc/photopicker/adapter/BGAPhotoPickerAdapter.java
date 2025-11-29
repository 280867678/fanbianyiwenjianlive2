package p477jc.photopicker.adapter;

import android.graphics.ColorFilter;
import android.support.p022v7.widget.RecyclerView;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import p477jc.baseadapter.BGARecyclerViewAdapter;
import p477jc.baseadapter.BGAViewHolderHelper;
import p477jc.photopicker.imageloader.BGAImage;
import p477jc.photopicker.model.BGAPhotoFolderModel;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* renamed from: jc.photopicker.adapter.BGAPhotoPickerAdapter */
/* loaded from: classes.dex */
public class BGAPhotoPickerAdapter extends BGARecyclerViewAdapter<String> {
    private boolean mTakePhotoEnabled;
    private ArrayList<String> mSelectedPhotos = new ArrayList<>();
    private int mPhotoSize = BGAPhotoPickerUtil.getScreenWidth() / 6;

    public BGAPhotoPickerAdapter(RecyclerView recyclerView) {
        super(recyclerView, C1908R.C1912layout.jccore_bga_pp_item_photo_picker);
    }

    @Override // p477jc.baseadapter.BGARecyclerViewAdapter, android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!this.mTakePhotoEnabled || i != 0) {
            return C1908R.C1912layout.jccore_bga_pp_item_photo_picker;
        }
        return C1908R.C1912layout.jccore_bga_pp_item_photo_camera;
    }

    @Override // p477jc.baseadapter.BGARecyclerViewAdapter
    public void setItemChildListener(BGAViewHolderHelper bGAViewHolderHelper, int i) {
        if (i == C1908R.C1912layout.jccore_bga_pp_item_photo_camera) {
            bGAViewHolderHelper.setItemChildClickListener(C1908R.C1911id.iv_item_photo_camera_camera);
            return;
        }
        bGAViewHolderHelper.setItemChildClickListener(C1908R.C1911id.iv_item_photo_picker_flag);
        bGAViewHolderHelper.setItemChildClickListener(C1908R.C1911id.iv_item_photo_picker_photo);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fillData(BGAViewHolderHelper bGAViewHolderHelper, int i, String str) {
        if (getItemViewType(i) == C1908R.C1912layout.jccore_bga_pp_item_photo_picker) {
            BGAImage.display(bGAViewHolderHelper.getImageView(C1908R.C1911id.iv_item_photo_picker_photo), C1908R.C1910drawable.jccore_bga_pp_ic_holder_dark, str, this.mPhotoSize);
            if (this.mSelectedPhotos.contains(str)) {
                bGAViewHolderHelper.setImageResource(C1908R.C1911id.iv_item_photo_picker_flag, C1908R.C1910drawable.jccore_checkbox_selected);
                bGAViewHolderHelper.getImageView(C1908R.C1911id.iv_item_photo_picker_photo).setColorFilter(bGAViewHolderHelper.getConvertView().getResources().getColor(C1908R.color.jccore_bga_pp_photo_selected_mask));
                return;
            }
            bGAViewHolderHelper.setImageResource(C1908R.C1911id.iv_item_photo_picker_flag, C1908R.C1910drawable.jccore_chat_icon_yuantu_unselect);
            bGAViewHolderHelper.getImageView(C1908R.C1911id.iv_item_photo_picker_photo).setColorFilter((ColorFilter) null);
        }
    }

    public void setSelectedPhotos(ArrayList<String> arrayList) {
        if (arrayList != null) {
            this.mSelectedPhotos = arrayList;
        }
        notifyDataSetChanged();
    }

    public ArrayList<String> getSelectedPhotos() {
        return this.mSelectedPhotos;
    }

    public int getSelectedCount() {
        return this.mSelectedPhotos.size();
    }

    public void setPhotoFolderModel(BGAPhotoFolderModel bGAPhotoFolderModel) {
        this.mTakePhotoEnabled = bGAPhotoFolderModel.isTakePhotoEnabled();
        setData(bGAPhotoFolderModel.getPhotos());
    }
}
