package com.taobao.gcanvas.audio;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.GCanvasWebView;
import com.taobao.gcanvas.audio.GAudioPlayer;
import com.taobao.gcanvas.util.GLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class GAudioHandler {
    public static String TAG = "com.taobao.gcanvas.audio.GAudioHandler";
    private Activity activity;
    private GCanvasWebView webView;
    private VolumeObserver volumeObserver = null;
    private HashMap<String, GAudioPlayer> players = new HashMap<>();
    private ArrayList<GAudioPlayer> pausedForPhone = new ArrayList<>();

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

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, GAudioPlayer> getPlayers() {
        return this.players;
    }

    public boolean execute(String str, JSONArray jSONArray, GCanvasResult gCanvasResult) throws JSONException {
        if (str == null) {
            GLog.m1070e(GLog.TAG, " ~ GAutioHandler ::: action is null");
            return false;
        }
        if (str.equals("startRecordingAudio")) {
            startRecordingAudio(jSONArray.getString(0), stripFileProtocol(jSONArray.getString(1)), gCanvasResult);
        } else if (str.equals("stopRecordingAudio")) {
            stopRecordingAudio(jSONArray.getString(0));
        } else if (str.equals("startPlayingAudio")) {
            startPlayingAudio(jSONArray.getString(0), stripFileProtocol(jSONArray.getString(1)), gCanvasResult);
        } else if (str.equals("seekToAudio")) {
            seekToAudio(jSONArray.getString(0), jSONArray.getInt(1));
        } else if (str.equals("pausePlayingAudio")) {
            pausePlayingAudio(jSONArray.getString(0));
        } else if (str.equals("stopPlayingAudio")) {
            stopPlayingAudio(jSONArray.getString(0));
        } else if (str.equals("setVolume")) {
            try {
                setVolume(jSONArray.getString(0), Float.parseFloat(jSONArray.getString(1)));
            } catch (NumberFormatException unused) {
            }
        } else if (str.equals("getCurrentPositionAudio")) {
            gCanvasResult.success(getCurrentPositionAudio(jSONArray.getString(0)));
            return true;
        } else if (str.equals("getDurationAudio")) {
            gCanvasResult.success(getDurationAudio(jSONArray.getString(0), jSONArray.getString(1), gCanvasResult));
            return true;
        } else if (str.equals("create")) {
            String string = jSONArray.getString(0);
            this.players.put(string, new GAudioPlayer(this, string, stripFileProtocol(jSONArray.getString(1)), gCanvasResult));
        } else if (str.equals("release")) {
            gCanvasResult.success(release(jSONArray.getString(0)));
            return true;
        } else if (str.equals("disable")) {
            onDestroy();
            return true;
        } else if (str.equals("setSourceAudio")) {
            String string2 = jSONArray.getString(0);
            String stripFileProtocol = stripFileProtocol(jSONArray.getString(1));
            GAudioPlayer gAudioPlayer = this.players.get(string2);
            if (gAudioPlayer == null || stripFileProtocol.isEmpty()) {
                GLog.m1070e(GLog.TAG, "audio's id error");
                return false;
            }
            gAudioPlayer.setSourceAudio(stripFileProtocol);
        } else if (!str.equals("startLoadingAudio")) {
            return false;
        } else {
            startLoadingAudio(jSONArray.getString(0));
        }
        gCanvasResult.success("");
        return true;
    }

    private boolean release(String str) {
        if (!this.players.containsKey(str)) {
            return false;
        }
        this.players.remove(str);
        this.players.get(str).destroy();
        return true;
    }

    public void onReset() {
        onDestroy();
    }

    public void onDestroy() {
        for (GAudioPlayer gAudioPlayer : this.players.values()) {
            gAudioPlayer.destroy();
        }
        if (this.volumeObserver != null) {
            this.activity.getContentResolver().unregisterContentObserver(this.volumeObserver);
        }
        this.players.clear();
    }

    public Object onMessage(String str, Object obj) {
        if (str.equals("telephone")) {
            if ("ringing".equals(obj) || "offhook".equals(obj)) {
                for (GAudioPlayer gAudioPlayer : this.players.values()) {
                    if (gAudioPlayer.getState() == GAudioPlayer.STATE.MEDIA_RUNNING.ordinal()) {
                        this.pausedForPhone.add(gAudioPlayer);
                        gAudioPlayer.pausePlaying();
                    }
                }
            } else if ("idle".equals(obj)) {
                Iterator<GAudioPlayer> it2 = this.pausedForPhone.iterator();
                while (it2.hasNext()) {
                    it2.next().startPlaying(null);
                }
                this.pausedForPhone.clear();
            }
        }
        return null;
    }

    public void startRecordingAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.players.put(str, gAudioPlayer);
        }
        gAudioPlayer.startRecording(str2);
    }

    public void stopRecordingAudio(String str) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.stopRecording();
        }
    }

    public void startPlayingAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.players.put(str, gAudioPlayer);
        }
        gAudioPlayer.startPlaying(str2);
        if (Settings.System.getInt(this.activity.getContentResolver(), "mode_ringer", 2) != 2) {
            gAudioPlayer.setVolume(0.0f);
        } else {
            gAudioPlayer.setVolume(1.0f);
        }
    }

    public void seekToAudio(String str, int i) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.seekToPlaying(i);
        }
    }

    public void pausePlayingAudio(String str) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.pausePlaying();
        }
    }

    public void stopPlayingAudio(String str) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.stopPlaying();
        }
    }

    public void startLoadingAudio(String str) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.loadingAudio();
        }
    }

    public float getCurrentPositionAudio(String str) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            return ((float) gAudioPlayer.getCurrentPosition()) / 1000.0f;
        }
        return -1.0f;
    }

    public float getDurationAudio(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            return gAudioPlayer.getDuration(str2);
        }
        GAudioPlayer gAudioPlayer2 = new GAudioPlayer(this, str, str2, gCanvasResult);
        this.players.put(str, gAudioPlayer2);
        return gAudioPlayer2.getDuration(str2);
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
            GLog.m1062w("AudioHandler setAudioOutputDevice Error: Unknown output device.");
        }
    }

    public void setVolume(String str, float f) {
        GAudioPlayer gAudioPlayer = this.players.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.setVolume(f);
            return;
        }
        GLog.m1062w("AudioHandler setVolume Error: Unknown Audio Player " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes9.dex */
    public static class VolumeObserver extends ContentObserver {
        private final WeakReference<GAudioHandler> mGAudioHandlerRef;

        public VolumeObserver(GAudioHandler gAudioHandler, Handler handler) {
            super(handler);
            this.mGAudioHandlerRef = new WeakReference<>(gAudioHandler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            GAudioHandler gAudioHandler = this.mGAudioHandlerRef.get();
            if (gAudioHandler == null) {
                return;
            }
            if (Settings.System.getInt(gAudioHandler.getActivity().getContentResolver(), "mode_ringer", 2) != 2) {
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
}
