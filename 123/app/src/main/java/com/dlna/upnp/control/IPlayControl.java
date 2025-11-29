package com.dlna.upnp.control;

import androidx.annotation.Nullable;
import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.control.callback.ControlReceiveCallback;

/* loaded from: classes6.dex */
public interface IPlayControl {
    void getPositionInfo(@Nullable ControlReceiveCallback controlReceiveCallback);

    void getVolume(@Nullable ControlReceiveCallback controlReceiveCallback);

    void pause(@Nullable ControlCallback controlCallback);

    void play(@Nullable ControlCallback controlCallback);

    void playNew(String str, String str2, @Nullable ControlCallback controlCallback);

    void playNew(String str, String str2, String str3, String str4, @Nullable ControlCallback controlCallback);

    void seek(int i, @Nullable ControlCallback controlCallback);

    void setMute(boolean z, @Nullable ControlCallback controlCallback);

    void setVolume(int i, @Nullable ControlCallback controlCallback);

    void stop(@Nullable ControlCallback controlCallback);
}
