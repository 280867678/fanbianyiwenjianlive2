package com.taobao.gcanvas.audio;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings.System;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.GCanvasWebView;
import com.taobao.gcanvas.audio.GAudioPlayer.STATE;
import com.taobao.gcanvas.util.GLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

public class GAudioHandler {
    public static String TAG = "com.taobao.gcanvas.audio.GAudioHandler";
    private Activity activity;
    private ArrayList<GAudioPlayer> pausedForPhone = new ArrayList();
    private HashMap<String, GAudioPlayer> players = new HashMap();
    private VolumeObserver volumeObserver = null;
    private GCanvasWebView webView;

    private static class VolumeObserver extends ContentObserver {
        private final WeakReference<GAudioHandler> mGAudioHandlerRef;

        public VolumeObserver(GAudioHandler gAudioHandler, Handler handler) {
            super(handler);
            this.mGAudioHandlerRef = new WeakReference(gAudioHandler);
        }

        public void onChange(boolean z) {
            super.onChange(z);
            GAudioHandler gAudioHandler = (GAudioHandler) this.mGAudioHandlerRef.get();
            if (gAudioHandler == null) {
                return;
            }
            if (System.getInt(gAudioHandler.getActivity().getContentResolver(), "mode_ringer", 2) != 2) {
                for (String str : gAudioHandler.getPlayers().keySet()) {
                    ((GAudioPlayer) gAudioHandler.getPlayers().get(str)).setVolume(0.0f);
                }
                return;
            }
            for (String str2 : gAudioHandler.getPlayers().keySet()) {
                ((GAudioPlayer) gAudioHandler.getPlayers().get(str2)).setVolume(1.0f);
            }
        }
    }

    public static String stripFileProtocol(String str) {
        return str.startsWith("file://") ? str.substring(7) : str;
    }

    public void initialize(Context context, GCanvasWebView gCanvasWebView) {
        if (context instanceof Activity) {
            this.activity = (Activity) context;
        }
        this.webView = gCanvasWebView;
    }

    public Activity getActivity() {
        return this.activity;
    }

    public GCanvasWebView getWebView() {
        return this.webView;
    }

    private HashMap<String, GAudioPlayer> getPlayers() {
        return this.players;
    }

    public boolean execute(java.lang.String r5, org.json.JSONArray r6, com.taobao.gcanvas.GCanvasResult r7) throws org.json.JSONException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "CANVAS";
        r1 = 0;
        if (r5 != 0) goto L_0x000b;
    L_0x0005:
        r5 = " ~ GAutioHandler ::: action is null";
        com.taobao.gcanvas.util.GLog.e(r0, r5);
        return r1;
    L_0x000b:
        r2 = "startRecordingAudio";
        r2 = r5.equals(r2);
        r3 = 1;
        if (r2 == 0) goto L_0x0025;
    L_0x0014:
        r5 = r6.getString(r1);
        r6 = r6.getString(r3);
        r6 = stripFileProtocol(r6);
        r4.startRecordingAudio(r5, r6, r7);
        goto L_0x0148;
    L_0x0025:
        r2 = "stopRecordingAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x0036;
    L_0x002d:
        r5 = r6.getString(r1);
        r4.stopRecordingAudio(r5);
        goto L_0x0148;
    L_0x0036:
        r2 = "startPlayingAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x004f;
    L_0x003e:
        r5 = r6.getString(r1);
        r6 = r6.getString(r3);
        r6 = stripFileProtocol(r6);
        r4.startPlayingAudio(r5, r6, r7);
        goto L_0x0148;
    L_0x004f:
        r2 = "seekToAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x0064;
    L_0x0057:
        r5 = r6.getString(r1);
        r6 = r6.getInt(r3);
        r4.seekToAudio(r5, r6);
        goto L_0x0148;
    L_0x0064:
        r2 = "pausePlayingAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x0075;
    L_0x006c:
        r5 = r6.getString(r1);
        r4.pausePlayingAudio(r5);
        goto L_0x0148;
    L_0x0075:
        r2 = "stopPlayingAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x0086;
    L_0x007d:
        r5 = r6.getString(r1);
        r4.stopPlayingAudio(r5);
        goto L_0x0148;
    L_0x0086:
        r2 = "setVolume";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x009f;
    L_0x008e:
        r5 = r6.getString(r1);	 Catch:{ NumberFormatException -> 0x0148 }
        r6 = r6.getString(r3);	 Catch:{ NumberFormatException -> 0x0148 }
        r6 = java.lang.Float.parseFloat(r6);	 Catch:{ NumberFormatException -> 0x0148 }
        r4.setVolume(r5, r6);	 Catch:{ NumberFormatException -> 0x0148 }
        goto L_0x0148;
    L_0x009f:
        r2 = "getCurrentPositionAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x00b3;
    L_0x00a7:
        r5 = r6.getString(r1);
        r5 = r4.getCurrentPositionAudio(r5);
        r7.success(r5);
        return r3;
    L_0x00b3:
        r2 = "getDurationAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x00cb;
    L_0x00bb:
        r5 = r6.getString(r1);
        r6 = r6.getString(r3);
        r5 = r4.getDurationAudio(r5, r6, r7);
        r7.success(r5);
        return r3;
    L_0x00cb:
        r2 = "create";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x00ea;
    L_0x00d3:
        r5 = r6.getString(r1);
        r6 = r6.getString(r3);
        r6 = stripFileProtocol(r6);
        r0 = new com.taobao.gcanvas.audio.GAudioPlayer;
        r0.<init>(r4, r5, r6, r7);
        r6 = r4.players;
        r6.put(r5, r0);
        goto L_0x0148;
    L_0x00ea:
        r2 = "release";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x00fe;
    L_0x00f2:
        r5 = r6.getString(r1);
        r5 = r4.release(r5);
        r7.success(r5);
        return r3;
    L_0x00fe:
        r2 = "disable";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x010a;
    L_0x0106:
        r4.onDestroy();
        return r3;
    L_0x010a:
        r2 = "setSourceAudio";
        r2 = r5.equals(r2);
        if (r2 == 0) goto L_0x0139;
    L_0x0112:
        r5 = r6.getString(r1);
        r6 = r6.getString(r3);
        r6 = stripFileProtocol(r6);
        r2 = r4.players;
        r5 = r2.get(r5);
        r5 = (com.taobao.gcanvas.audio.GAudioPlayer) r5;
        if (r5 == 0) goto L_0x0133;
    L_0x0128:
        r2 = r6.isEmpty();
        if (r2 == 0) goto L_0x012f;
    L_0x012e:
        goto L_0x0133;
    L_0x012f:
        r5.setSourceAudio(r6);
        goto L_0x0148;
    L_0x0133:
        r5 = "audio's id error";
        com.taobao.gcanvas.util.GLog.e(r0, r5);
        return r1;
    L_0x0139:
        r0 = "startLoadingAudio";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x014e;
    L_0x0141:
        r5 = r6.getString(r1);
        r4.startLoadingAudio(r5);
    L_0x0148:
        r5 = "";
        r7.success(r5);
        return r3;
    L_0x014e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.audio.GAudioHandler.execute(java.lang.String, org.json.JSONArray, com.taobao.gcanvas.GCanvasResult):boolean");
    }

    private boolean release(String str) {
        if (!this.players.containsKey(str)) {
            return null;
        }
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        this.players.remove(str);
        gAudioPlayer.destroy();
        return true;
    }

    public void onReset() {
        onDestroy();
    }

    public void onDestroy() {
        for (GAudioPlayer destroy : this.players.values()) {
            destroy.destroy();
        }
        if (this.volumeObserver != null) {
            this.activity.getContentResolver().unregisterContentObserver(this.volumeObserver);
        }
        this.players.clear();
    }

    public Object onMessage(String str, Object obj) {
        if (str.equals("telephone") != null) {
            if ("ringing".equals(obj) == null) {
                if ("offhook".equals(obj) == null) {
                    if ("idle".equals(obj) != null) {
                        str = this.pausedForPhone.iterator();
                        while (str.hasNext() != null) {
                            ((GAudioPlayer) str.next()).startPlaying(null);
                        }
                        this.pausedForPhone.clear();
                    }
                }
            }
            for (GAudioPlayer gAudioPlayer : this.players.values()) {
                if (gAudioPlayer.getState() == STATE.MEDIA_RUNNING.ordinal()) {
                    this.pausedForPhone.add(gAudioPlayer);
                    gAudioPlayer.pausePlaying();
                }
            }
        }
        return null;
    }

    public void startRecordingAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.players.put(str, gAudioPlayer);
        }
        gAudioPlayer.startRecording(str2);
    }

    public void stopRecordingAudio(String str) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.stopRecording();
        }
    }

    public void startPlayingAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.players.put(str, gAudioPlayer);
        }
        gAudioPlayer.startPlaying(str2);
        if (System.getInt(this.activity.getContentResolver(), "mode_ringer", 2) != 2) {
            gAudioPlayer.setVolume(null);
        } else {
            gAudioPlayer.setVolume(1.0f);
        }
    }

    public void seekToAudio(String str, int i) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.seekToPlaying(i);
        }
    }

    public void pausePlayingAudio(String str) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.pausePlaying();
        }
    }

    public void stopPlayingAudio(String str) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.stopPlaying();
        }
    }

    public void startLoadingAudio(String str) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.loadingAudio();
        }
    }

    public float getCurrentPositionAudio(String str) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        return gAudioPlayer != null ? ((float) gAudioPlayer.getCurrentPosition()) / 1000.0f : -1.0f;
    }

    public float getDurationAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            return gAudioPlayer.getDuration(str2);
        }
        gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
        this.players.put(str, gAudioPlayer);
        return gAudioPlayer.getDuration(str2);
    }

    public int getAudioOutputDevice() {
        AudioManager audioManager = (AudioManager) this.activity.getSystemService("audio");
        if (audioManager.getRouting(0) == 1) {
            return 1;
        }
        return audioManager.getRouting(0) == 2 ? 2 : -1;
    }

    public void setAudioOutputDevice(int i) {
        AudioManager audioManager = (AudioManager) this.activity.getSystemService("audio");
        if (i == 2) {
            audioManager.setRouting(0, 2, -1);
        } else if (i == 1) {
            audioManager.setRouting(0, 1, -1);
        } else {
            GLog.w("AudioHandler setAudioOutputDevice Error: Unknown output device.");
        }
    }

    public void setVolume(String str, float f) {
        GAudioPlayer gAudioPlayer = (GAudioPlayer) this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.setVolume(f);
            return;
        }
        f = new StringBuilder();
        f.append("AudioHandler setVolume Error: Unknown Audio Player ");
        f.append(str);
        GLog.w(f.toString());
    }
}
