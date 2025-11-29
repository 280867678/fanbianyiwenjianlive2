package com.jess.arms.mvp;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public interface IPresenter {
    void init();

    void init(Intent intent);

    void init(Bundle bundle);

    void onDestroy();

    void onStart();
}
