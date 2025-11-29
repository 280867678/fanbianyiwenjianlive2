package com.taobao.gcanvas.audio;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.taobao.gcanvas.AbstractC12115b;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.audio.GAudioPlayer;
import com.taobao.gcanvas.p348b.C12118c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.taobao.gcanvas.audio.a */
/* loaded from: classes5.dex */
public class C12113a {

    /* renamed from: a */
    public static String f41120a = "com.taobao.gcanvas.audio.a";

    /* renamed from: b */
    private Activity f41121b;

    /* renamed from: c */
    private AbstractC12115b f41122c;

    /* renamed from: f */
    private C12114a f41125f = null;

    /* renamed from: d */
    private HashMap<String, GAudioPlayer> f41123d = new HashMap<>();

    /* renamed from: e */
    private ArrayList<GAudioPlayer> f41124e = new ArrayList<>();

    /* renamed from: a */
    public static String m31306a(String str) {
        return str.startsWith("file://") ? str.substring(7) : str;
    }

    /* renamed from: a */
    public void m31308a(Context context, AbstractC12115b bVar) {
        if (context instanceof Activity) {
            this.f41121b = (Activity) context;
        }
        this.f41122c = bVar;
    }

    /* renamed from: a */
    public Activity m31310a() {
        return this.f41121b;
    }

    /* renamed from: b */
    public AbstractC12115b m31300b() {
        return this.f41122c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public HashMap<String, GAudioPlayer> m31290f() {
        return this.f41123d;
    }

    /* renamed from: a */
    public boolean m31301a(String str, JSONArray jSONArray, GCanvasResult gCanvasResult) throws JSONException {
        if (str == null) {
            C12118c.m31266d(C12118c.f41128a, " ~ GAutioHandler ::: action is null");
            return false;
        }
        if (str.equals("startRecordingAudio")) {
            m31302a(jSONArray.getString(0), m31306a(jSONArray.getString(1)), gCanvasResult);
        } else if (str.equals("stopRecordingAudio")) {
            m31299b(jSONArray.getString(0));
        } else if (str.equals("startPlayingAudio")) {
            m31298b(jSONArray.getString(0), m31306a(jSONArray.getString(1)), gCanvasResult);
        } else if (str.equals("seekToAudio")) {
            m31304a(jSONArray.getString(0), jSONArray.getInt(1));
        } else if (str.equals("pausePlayingAudio")) {
            m31296c(jSONArray.getString(0));
        } else if (str.equals("stopPlayingAudio")) {
            m31293d(jSONArray.getString(0));
        } else if (str.equals("setVolume")) {
            try {
                m31305a(jSONArray.getString(0), Float.parseFloat(jSONArray.getString(1)));
            } catch (NumberFormatException unused) {
            }
        } else if (str.equals("getCurrentPositionAudio")) {
            gCanvasResult.m31363a(m31289f(jSONArray.getString(0)));
            return true;
        } else if (str.equals("getDurationAudio")) {
            gCanvasResult.m31363a(m31295c(jSONArray.getString(0), jSONArray.getString(1), gCanvasResult));
            return true;
        } else if (str.equals("create")) {
            String string = jSONArray.getString(0);
            this.f41123d.put(string, new GAudioPlayer(this, string, m31306a(jSONArray.getString(1)), gCanvasResult));
        } else if (str.equals("release")) {
            gCanvasResult.m31355a(m31288g(jSONArray.getString(0)));
            return true;
        } else if (str.equals("disable")) {
            m31294d();
            return true;
        } else if (str.equals("setSourceAudio")) {
            String string2 = jSONArray.getString(0);
            String a = m31306a(jSONArray.getString(1));
            GAudioPlayer gAudioPlayer = this.f41123d.get(string2);
            if (gAudioPlayer == null || a.isEmpty()) {
                C12118c.m31266d(C12118c.f41128a, "audio's id error");
                return false;
            }
            gAudioPlayer.m31327a(a);
        } else if (!str.equals("startLoadingAudio")) {
            return false;
        } else {
            m31291e(jSONArray.getString(0));
        }
        gCanvasResult.m31351b("");
        return true;
    }

    /* renamed from: g */
    private boolean m31288g(String str) {
        if (!this.f41123d.containsKey(str)) {
            return false;
        }
        this.f41123d.remove(str);
        this.f41123d.get(str).m31316g();
        return true;
    }

    /* renamed from: c */
    public void m31297c() {
        m31294d();
    }

    /* renamed from: d */
    public void m31294d() {
        for (GAudioPlayer gAudioPlayer : this.f41123d.values()) {
            gAudioPlayer.m31316g();
        }
        if (this.f41125f != null) {
            this.f41121b.getContentResolver().unregisterContentObserver(this.f41125f);
        }
        this.f41123d.clear();
    }

    /* renamed from: a */
    public Object m31303a(String str, Object obj) {
        if (str.equals("telephone")) {
            if ("ringing".equals(obj) || "offhook".equals(obj)) {
                for (GAudioPlayer gAudioPlayer : this.f41123d.values()) {
                    if (gAudioPlayer.m31318f() == GAudioPlayer.STATE.MEDIA_RUNNING.ordinal()) {
                        this.f41124e.add(gAudioPlayer);
                        gAudioPlayer.m31324c();
                    }
                }
            } else if ("idle".equals(obj)) {
                Iterator<GAudioPlayer> it2 = this.f41124e.iterator();
                while (it2.hasNext()) {
                    it2.next().m31321d(null);
                }
                this.f41124e.clear();
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m31302a(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.f41123d.put(str, gAudioPlayer);
        }
        gAudioPlayer.m31325b(str2);
    }

    /* renamed from: b */
    public void m31299b(String str) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31332a();
        }
    }

    /* renamed from: b */
    public void m31298b(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer == null) {
            gAudioPlayer = new GAudioPlayer(this, str, str2, gCanvasResult);
            this.f41123d.put(str, gAudioPlayer);
        }
        gAudioPlayer.m31321d(str2);
        if (Settings.System.getInt(this.f41121b.getContentResolver(), "mode_ringer", 2) != 2) {
            gAudioPlayer.m31331a(0.0f);
        } else {
            gAudioPlayer.m31331a(1.0f);
        }
    }

    /* renamed from: a */
    public void m31304a(String str, int i) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31330a(i);
        }
    }

    /* renamed from: c */
    public void m31296c(String str) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31324c();
        }
    }

    /* renamed from: d */
    public void m31293d(String str) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31322d();
        }
    }

    /* renamed from: e */
    public void m31291e(String str) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31326b();
        }
    }

    /* renamed from: f */
    public float m31289f(String str) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            return ((float) gAudioPlayer.m31320e()) / 1000.0f;
        }
        return -1.0f;
    }

    /* renamed from: c */
    public float m31295c(String str, String str2, GCanvasResult gCanvasResult) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            return gAudioPlayer.m31317f(str2);
        }
        GAudioPlayer gAudioPlayer2 = new GAudioPlayer(this, str, str2, gCanvasResult);
        this.f41123d.put(str, gAudioPlayer2);
        return gAudioPlayer2.m31317f(str2);
    }

    /* renamed from: e */
    public int m31292e() {
        AudioManager audioManager = (AudioManager) this.f41121b.getSystemService("audio");
        if (audioManager.getRouting(0) == 1) {
            return 1;
        }
        return audioManager.getRouting(0) == 2 ? 2 : -1;
    }

    /* renamed from: a */
    public void m31309a(int i) {
        AudioManager audioManager = (AudioManager) this.f41121b.getSystemService("audio");
        if (i == 2) {
            audioManager.setRouting(0, 2, -1);
        } else if (i == 1) {
            audioManager.setRouting(0, 1, -1);
        } else {
            C12118c.m31264e("AudioHandler setAudioOutputDevice Error: Unknown output device.");
        }
    }

    /* renamed from: a */
    public void m31305a(String str, float f) {
        GAudioPlayer gAudioPlayer = this.f41123d.get(str);
        if (gAudioPlayer != null) {
            gAudioPlayer.m31331a(f);
            return;
        }
        C12118c.m31264e("AudioHandler setVolume Error: Unknown Audio Player " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.gcanvas.audio.a$a */
    /* loaded from: classes5.dex */
    public static class C12114a extends ContentObserver {

        /* renamed from: a */
        private final WeakReference<C12113a> f41126a;

        public C12114a(C12113a aVar, Handler handler) {
            super(handler);
            this.f41126a = new WeakReference<>(aVar);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            C12113a aVar = this.f41126a.get();
            if (aVar == null) {
                return;
            }
            if (Settings.System.getInt(aVar.m31310a().getContentResolver(), "mode_ringer", 2) != 2) {
                for (String str : aVar.m31290f().keySet()) {
                    ((GAudioPlayer) aVar.m31290f().get(str)).m31331a(0.0f);
                }
                return;
            }
            for (String str2 : aVar.m31290f().keySet()) {
                ((GAudioPlayer) aVar.m31290f().get(str2)).m31331a(1.0f);
            }
        }
    }
}
