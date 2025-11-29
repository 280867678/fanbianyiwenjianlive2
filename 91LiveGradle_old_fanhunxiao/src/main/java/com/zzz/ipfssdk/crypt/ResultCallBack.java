package com.zzz.ipfssdk.crypt;

import android.util.Pair;
import com.zzz.ipfssdk.callback.exception.CodeState;

public interface ResultCallBack {
    void onResult(Pair<String, CodeState> pair);
}
