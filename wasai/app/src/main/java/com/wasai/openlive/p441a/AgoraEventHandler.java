package com.wasai.openlive.p441a;

import io.agora.rtc.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.wasai.openlive.a.a */
/* loaded from: classes2.dex */
public class AgoraEventHandler extends IRtcEngineEventHandler {

    /* renamed from: a */
    private ArrayList<EventHandler> f23588a = new ArrayList<>();

    /* renamed from: a */
    public void m3332a(EventHandler cVar) {
        this.f23588a.add(cVar);
    }

    /* renamed from: b */
    public void m3331b(EventHandler cVar) {
        this.f23588a.remove(cVar);
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onError(int i) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onError(i);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onJoinChannelSuccess(String str, int i, int i2) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onJoinChannelSuccess(str, i, i2);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onLeaveChannel(IRtcEngineEventHandler.RtcStats rtcStats) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onLeaveChannel(rtcStats);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onFirstRemoteVideoDecoded(int i, int i2, int i3, int i4) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onFirstRemoteVideoDecoded(i, i2, i3, i4);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onUserJoined(int i, int i2) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onUserJoined(i, i2);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onUserEnableVideo(int i, boolean z) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onUserEnableVideo(i, z);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onUserOffline(int i, int i2) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onUserOffline(i, i2);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onLocalVideoStats(localVideoStats);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onRtcStats(rtcStats);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onNetworkQuality(int i, int i2, int i3) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onNetworkQuality(i, i2, i3);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onRemoteVideoStats(remoteVideoStats);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onRemoteAudioStats(remoteAudioStats);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onLastmileQuality(int i) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onLastmileQuality(i);
        }
    }

    @Override // io.agora.rtc.IRtcEngineEventHandler
    public void onLastmileProbeResult(IRtcEngineEventHandler.LastmileProbeResult lastmileProbeResult) {
        Iterator<EventHandler> it2 = this.f23588a.iterator();
        while (it2.hasNext()) {
            it2.next().onLastmileProbeResult(lastmileProbeResult);
        }
    }
}
