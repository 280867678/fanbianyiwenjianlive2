package com.nesp.android.cling.control;

import com.nesp.android.cling.control.callback.ControlCallback;
import com.nesp.android.cling.control.callback.ControlReceiveCallback;

/* loaded from: classes6.dex */
public interface IPlayControl {
    void getPositionInfo(ControlReceiveCallback controlReceiveCallback);

    void getVolume(ControlReceiveCallback controlReceiveCallback);

    void pause(ControlCallback controlCallback);

    void play(ControlCallback controlCallback);

    void playNew(String str, String str2, String str3, String str4, ControlCallback controlCallback);

    void seek(int i, ControlCallback controlCallback);

    void setMute(boolean z, ControlCallback controlCallback);

    void setVolume(int i, ControlCallback controlCallback);

    void stop(ControlCallback controlCallback);
}
