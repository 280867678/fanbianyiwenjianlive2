package com.slzhibo.library.utils;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.Matisse;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.slzhibo.library.utils.ucrop.UCrop;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class ImageUploadManager {
    private WeakReference<FragmentActivity> mActivityWeakReference;
    private MediaStoreCompat mediaStoreCompat;
    private String parentImgPath = "";
    private File tempImgFile;

    public ImageUploadManager(FragmentActivity fragmentActivity) {
        this.mActivityWeakReference = new WeakReference(fragmentActivity);
        initFile();
    }

    public void showTakePhotoDialog() {
        String[] stringArray = getActivity().getResources().getStringArray(R.array.take_photo_text);
        List arrayList = new ArrayList();
        for (String menuEntity : stringArray) {
            arrayList.add(new MenuEntity(menuEntity));
        }
        ActionSheetView.showOperateCancelDialog(getActivity(), arrayList, new UploadImageActionListener(getActivity(), this.mediaStoreCompat));
    }

    public void onCameraActivityResult() {
        Uri currentPhotoUri = this.mediaStoreCompat.getCurrentPhotoUri();
        if (currentPhotoUri == null) {
            showToast(R.string.fq_pic_take_fail);
        } else {
            picCrop(currentPhotoUri);
        }
    }

    public void onAlbumActivityResult(Intent intent) {
        if (intent != null) {
            if (isPicUseAge((String) Matisse.obtainPathResult(intent).get(0))) {
                Uri uri = (Uri) Matisse.obtainResult(intent).get(0);
                if (uri == null) {
                    showToast(R.string.fq_pic_format_error);
                    return;
                } else {
                    picCrop(uri);
                    return;
                }
            }
            showToast(R.string.fq_pic_format_error);
        }
    }

    public void imageCropSuccessCallback(final ResultCallBack<File> resultCallBack) {
        File file = this.tempImgFile;
        if (file != null) {
            if (file.exists()) {
                try {
                    Luban.with(getActivity()).load(file).ignoreBy(50).setTargetDir(this.parentImgPath).setCompressListener(new OnCompressListener() {
                        public void onStart() {
                        }

                        public void onSuccess(File file) {
                            LogManager.s(file.getAbsolutePath());
                            ResultCallBack resultCallBack = resultCallBack;
                            if (resultCallBack != null) {
                                resultCallBack.onSuccess(file);
                            }
                        }

                        public void onError(Throwable th) {
                            ImageUploadManager.this.showToast(R.string.fq_pic_compress_fail);
                        }
                    }).launch();
                } catch (ResultCallBack<File> resultCallBack2) {
                    resultCallBack2.printStackTrace();
                    showToast(R.string.fq_pic_compress_fail);
                }
                return;
            }
        }
        showToast(R.string.fq_pic_compress_fail);
    }

    public void deleteTempImage() {
        FileUtils.delete(this.tempImgFile);
        FileUtils.deleteAllInDir(this.parentImgPath);
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(getActivity());
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        this.tempImgFile = new File(this.parentImgPath, "tempAvatarImg.jpg");
    }

    private String getAuthority() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getActivity().getPackageName());
        stringBuilder.append(".provider");
        return stringBuilder.toString();
    }

    private void picCrop(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.tempImgFile)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(getActivity());
    }

    private boolean isPicUseAge(String str) {
        if (str == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str = str.split("\\.");
        str = str[str.length - 1].toLowerCase();
        if (str.equals("jpg") || str.equals("jpeg") || str.equals("png") != null) {
            return true;
        }
        return false;
    }

    private FragmentActivity getActivity() {
        return (FragmentActivity) this.mActivityWeakReference.get();
    }

    private void showToast(@StringRes int i) {
        ToastUtils.showShort(getActivity().getString(i));
    }
}
