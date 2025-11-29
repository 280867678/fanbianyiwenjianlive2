package com.tencent.rtmp;

import android.os.Bundle;

/* loaded from: classes5.dex */
public interface ITXLivePushListener {
    void onNetStatus(Bundle bundle);

    void onPushEvent(int i, Bundle bundle);
}
