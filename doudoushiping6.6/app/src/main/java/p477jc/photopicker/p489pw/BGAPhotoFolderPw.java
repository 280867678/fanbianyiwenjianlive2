package p477jc.photopicker.p489pw;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import p477jc.baseadapter.BGAOnRVItemClickListener;
import p477jc.baseadapter.BGARecyclerViewAdapter;
import p477jc.baseadapter.BGAViewHolderHelper;
import p477jc.photopicker.imageloader.BGAImage;
import p477jc.photopicker.model.BGAPhotoFolderModel;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* renamed from: jc.photopicker.pw.BGAPhotoFolderPw */
/* loaded from: classes.dex */
public class BGAPhotoFolderPw extends BGABasePopupWindow implements BGAOnRVItemClickListener {
    public static final int ANIM_DURATION = 300;
    private RecyclerView mContentRv;
    private int mCurrentPosition;
    private Delegate mDelegate;
    private FolderAdapter mFolderAdapter;
    private LinearLayout mRootLl;

    /* renamed from: jc.photopicker.pw.BGAPhotoFolderPw$Delegate */
    /* loaded from: classes.dex */
    public interface Delegate {
        void executeDismissAnim();

        void onSelectedFolder(int i);
    }

    public BGAPhotoFolderPw(Activity activity, View view, Delegate delegate) {
        super(activity, C1908R.C1912layout.jccore_bga_pp_pw_photo_folder, view, -1, -1);
        this.mDelegate = delegate;
    }

    @Override // p477jc.photopicker.p489pw.BGABasePopupWindow
    protected void initView() {
        this.mRootLl = (LinearLayout) findViewById(C1908R.C1911id.ll_photo_folder_root);
        this.mContentRv = (RecyclerView) findViewById(C1908R.C1911id.rv_photo_folder_content);
    }

    @Override // p477jc.photopicker.p489pw.BGABasePopupWindow
    protected void setListener() {
        this.mRootLl.setOnClickListener(this);
        this.mFolderAdapter = new FolderAdapter(this.mContentRv);
        this.mFolderAdapter.setOnRVItemClickListener(this);
    }

    @Override // p477jc.photopicker.p489pw.BGABasePopupWindow
    protected void processLogic() {
        setAnimationStyle(16973824);
        setBackgroundDrawable(new ColorDrawable(-1879048192));
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this.mActivity));
        this.mContentRv.setAdapter(this.mFolderAdapter);
    }

    public void setData(ArrayList<BGAPhotoFolderModel> arrayList) {
        this.mFolderAdapter.setData(arrayList);
    }

    @Override // p477jc.photopicker.p489pw.BGABasePopupWindow
    public void show() {
        if (Build.VERSION.SDK_INT >= 24) {
            int[] iArr = new int[2];
            this.mAnchorView.getLocationInWindow(iArr);
            int height = iArr[1] + this.mAnchorView.getHeight();
            if (Build.VERSION.SDK_INT > 24) {
                setHeight(BGAPhotoPickerUtil.getScreenHeight() - height);
            }
            showAtLocation(this.mAnchorView, 0, 0, height);
        } else {
            showAsDropDown(this.mAnchorView);
        }
        ViewCompat.animate(this.mContentRv).translationY(-this.mWindowRootView.getHeight()).setDuration(0L).start();
        ViewCompat.animate(this.mContentRv).translationY(0.0f).setDuration(300L).start();
        ViewCompat.animate(this.mRootLl).alpha(0.0f).setDuration(0L).start();
        ViewCompat.animate(this.mRootLl).alpha(1.0f).setDuration(300L).start();
    }

    @Override // p477jc.photopicker.p489pw.BGABasePopupWindow, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C1908R.C1911id.ll_photo_folder_root) {
            dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        ViewCompat.animate(this.mContentRv).translationY(-this.mWindowRootView.getHeight()).setDuration(300L).start();
        ViewCompat.animate(this.mRootLl).alpha(1.0f).setDuration(0L).start();
        ViewCompat.animate(this.mRootLl).alpha(0.0f).setDuration(300L).start();
        Delegate delegate = this.mDelegate;
        if (delegate != null) {
            delegate.executeDismissAnim();
        }
        this.mContentRv.postDelayed(new Runnable() { // from class: jc.photopicker.pw.BGAPhotoFolderPw.1
            @Override // java.lang.Runnable
            public void run() {
                BGAPhotoFolderPw.super.dismiss();
            }
        }, 300L);
    }

    public int getCurrentPosition() {
        return this.mCurrentPosition;
    }

    @Override // p477jc.baseadapter.BGAOnRVItemClickListener
    public void onRVItemClick(ViewGroup viewGroup, View view, int i) {
        Delegate delegate = this.mDelegate;
        if (!(delegate == null || this.mCurrentPosition == i)) {
            delegate.onSelectedFolder(i);
        }
        this.mCurrentPosition = i;
        dismiss();
    }

    /* renamed from: jc.photopicker.pw.BGAPhotoFolderPw$FolderAdapter */
    /* loaded from: classes.dex */
    private class FolderAdapter extends BGARecyclerViewAdapter<BGAPhotoFolderModel> {
        private int mImageSize = BGAPhotoPickerUtil.getScreenWidth() / 10;

        public FolderAdapter(RecyclerView recyclerView) {
            super(recyclerView, C1908R.C1912layout.jccore_bga_pp_item_photo_folder);
            this.mData = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void fillData(BGAViewHolderHelper bGAViewHolderHelper, int i, BGAPhotoFolderModel bGAPhotoFolderModel) {
            bGAViewHolderHelper.setText(C1908R.C1911id.tv_item_photo_folder_name, bGAPhotoFolderModel.name);
            int i2 = C1908R.C1911id.tv_item_photo_folder_count;
            bGAViewHolderHelper.setText(i2, "（" + String.valueOf(bGAPhotoFolderModel.getCount()) + "）");
            BGAImage.display(bGAViewHolderHelper.getImageView(C1908R.C1911id.iv_item_photo_folder_photo), C1908R.C1910drawable.jccore_bga_pp_ic_holder_light, bGAPhotoFolderModel.coverPath, this.mImageSize);
        }
    }
}
