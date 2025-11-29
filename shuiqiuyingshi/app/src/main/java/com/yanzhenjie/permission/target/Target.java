package com.yanzhenjie.permission.target;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public interface Target {
    Context getContext();

    void startActivity(Intent intent);

    void startActivityForResult(Intent intent, int i);
}
