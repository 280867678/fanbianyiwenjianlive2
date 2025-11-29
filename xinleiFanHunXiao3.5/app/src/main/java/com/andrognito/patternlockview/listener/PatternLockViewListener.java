package com.andrognito.patternlockview.listener;

import com.andrognito.patternlockview.PatternLockView;
import java.util.List;

/* loaded from: classes7.dex */
public interface PatternLockViewListener {
    void onCleared();

    void onComplete(List<PatternLockView.Dot> list);

    void onProgress(List<PatternLockView.Dot> list);

    void onStarted();
}
