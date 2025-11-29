package com.slzhibo.library.utils.ucrop;

import com.slzhibo.library.utils.ucrop.UCropFragment.UCropResult;

public interface UCropFragmentCallback {
    void loadingProgress(boolean z);

    void onCropFinish(UCropResult uCropResult);
}
