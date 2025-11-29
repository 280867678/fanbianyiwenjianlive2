package com.taobao.gcanvas.audio;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Environment;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.p348b.C12118c;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes5.dex */
public class GAudioPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    private static final String f41092a = "GAudioPlayer";

    /* renamed from: b */
    private static int f41093b = 1;

    /* renamed from: c */
    private static int f41094c = 2;

    /* renamed from: d */
    private static int f41095d = 3;

    /* renamed from: e */
    private static int f41096e = 4;

    /* renamed from: f */
    private static int f41097f = 9;

    /* renamed from: g */
    private static int f41098g = 0;

    /* renamed from: h */
    private static int f41099h = 1;

    /* renamed from: i */
    private static int f41100i = 2;

    /* renamed from: j */
    private static int f41101j = 3;

    /* renamed from: k */
    private static int f41102k = 4;

    /* renamed from: l */
    private C12113a f41103l;

    /* renamed from: m */
    private String f41104m;

    /* renamed from: p */
    private String f41107p;

    /* renamed from: r */
    private MediaRecorder f41109r;

    /* renamed from: s */
    private String f41110s;

    /* renamed from: x */
    private GCanvasResult f41115x;

    /* renamed from: n */
    private MODE f41105n = MODE.NONE;

    /* renamed from: o */
    private STATE f41106o = STATE.MEDIA_NONE;

    /* renamed from: q */
    private float f41108q = -1.0f;

    /* renamed from: t */
    private MediaPlayer f41111t = null;

    /* renamed from: u */
    private boolean f41112u = true;

    /* renamed from: v */
    private int f41113v = 0;

    /* renamed from: w */
    private int f41114w = 0;

    /* loaded from: classes5.dex */
    public enum MODE {
        NONE,
        PLAY,
        RECORD
    }

    /* loaded from: classes5.dex */
    public enum STATE {
        MEDIA_NONE,
        MEDIA_STARTING,
        MEDIA_RUNNING,
        MEDIA_PAUSED,
        MEDIA_STOPPED,
        MEDIA_LOADING
    }

    public GAudioPlayer(C12113a aVar, String str, String str2, GCanvasResult gCanvasResult) {
        this.f41107p = null;
        this.f41109r = null;
        this.f41110s = null;
        this.f41103l = aVar;
        this.f41104m = str;
        this.f41107p = str2;
        this.f41109r = new MediaRecorder();
        this.f41115x = gCanvasResult;
        if (Environment.getExternalStorageState().equals("mounted")) {
            this.f41110s = Environment.getExternalStorageDirectory().getAbsolutePath() + "/tmprecording.3gp";
            return;
        }
        this.f41110s = C16399a.f51338a + aVar.m31310a().getPackageName() + "/cache/tmprecording.3gp";
    }

    /* renamed from: a */
    public void m31327a(String str) {
        this.f41107p = str;
    }

    /* renamed from: g */
    private void m31315g(String str) {
        GCanvasResult gCanvasResult = this.f41115x;
        if (gCanvasResult != null) {
            gCanvasResult.m31346d(str);
        }
    }

    /* renamed from: b */
    public void m31325b(String str) {
        int i = C121121.f41116a[this.f41105n.ordinal()];
        if (i == 1) {
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
        } else if (i == 2) {
            this.f41107p = str;
            this.f41109r.setOutputFormat(0);
            this.f41109r.setAudioEncoder(0);
            this.f41109r.setOutputFile(this.f41110s);
            try {
                this.f41109r.prepare();
                this.f41109r.start();
                m31328a(STATE.MEDIA_RUNNING);
                this.f41114w++;
            } catch (IOException e) {
                e.printStackTrace();
                m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
            }
        } else if (i == 3) {
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
        }
    }

    /* renamed from: c */
    public void m31323c(String str) {
        File file = new File(this.f41110s);
        if (!str.startsWith("/")) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + str;
            } else {
                str = C16399a.f51338a + this.f41103l.m31310a().getPackageName() + "/cache/" + str;
            }
        }
        if (!file.renameTo(new File(str))) {
            C12118c.m31266d(f41092a, "FAILED " + ("renaming " + this.f41110s + " to " + str));
        }
    }

    /* renamed from: a */
    public void m31332a() {
        if (this.f41109r != null && this.f41114w > 0) {
            try {
                if (this.f41106o == STATE.MEDIA_RUNNING) {
                    this.f41109r.stop();
                    m31328a(STATE.MEDIA_STOPPED);
                }
                this.f41114w--;
                this.f41109r.reset();
                m31323c(this.f41107p);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m31321d(String str) {
        MediaPlayer mediaPlayer;
        if (!m31313h(str) || (mediaPlayer = this.f41111t) == null) {
            this.f41112u = false;
            return;
        }
        mediaPlayer.start();
        m31328a(STATE.MEDIA_RUNNING);
        this.f41113v = 0;
    }

    /* renamed from: a */
    public void m31330a(int i) {
        if (m31313h(this.f41107p)) {
            this.f41111t.seekTo(i);
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41095d + ", " + (i / 1000.0f) + ");");
            return;
        }
        this.f41113v = i;
    }

    /* renamed from: b */
    public void m31326b() {
        if (m31313h(this.f41107p)) {
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41096e + ");");
        }
    }

    /* renamed from: c */
    public void m31324c() {
        MediaPlayer mediaPlayer;
        if (this.f41106o != STATE.MEDIA_RUNNING || (mediaPlayer = this.f41111t) == null) {
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41098g + "});");
            return;
        }
        mediaPlayer.pause();
        m31328a(STATE.MEDIA_PAUSED);
    }

    /* renamed from: d */
    public void m31322d() {
        if (this.f41106o == STATE.MEDIA_RUNNING || this.f41106o == STATE.MEDIA_PAUSED) {
            this.f41111t.pause();
            this.f41111t.seekTo(0);
            m31328a(STATE.MEDIA_STOPPED);
            return;
        }
        m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41098g + "});");
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        m31328a(STATE.MEDIA_STOPPED);
    }

    /* renamed from: e */
    public long m31320e() {
        if (this.f41106o != STATE.MEDIA_RUNNING && this.f41106o != STATE.MEDIA_PAUSED) {
            return -1L;
        }
        int currentPosition = this.f41111t.getCurrentPosition();
        m31315g("Media.onStatus('" + this.f41104m + "', " + f41095d + ", " + (currentPosition / 1000.0f) + ");");
        return currentPosition;
    }

    /* renamed from: e */
    public boolean m31319e(String str) {
        return str.contains("http://") || str.contains("https://");
    }

    /* renamed from: f */
    public float m31317f(String str) {
        if (this.f41109r != null) {
            return -2.0f;
        }
        if (this.f41111t != null) {
            return this.f41108q;
        }
        this.f41112u = true;
        m31321d(str);
        return this.f41108q;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.f41111t.setOnCompletionListener(this);
        m31330a(this.f41113v);
        if (!this.f41112u) {
            this.f41111t.start();
            m31328a(STATE.MEDIA_RUNNING);
            this.f41113v = 0;
        } else {
            m31328a(STATE.MEDIA_STARTING);
        }
        this.f41108q = m31314h();
        this.f41112u = true;
        m31315g("Media.onStatus('" + this.f41104m + "', " + f41094c + C16737c.f52602r + this.f41108q + ");");
    }

    /* renamed from: h */
    private float m31314h() {
        return this.f41111t.getDuration() / 1000.0f;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.f41111t.stop();
        this.f41111t.release();
        m31315g("Media.onStatus('" + this.f41104m + "', { \"code\":" + i + "});");
        return false;
    }

    /* renamed from: a */
    private void m31329a(MODE mode) {
        this.f41105n = mode;
    }

    /* renamed from: f */
    public int m31318f() {
        return this.f41106o.ordinal();
    }

    /* renamed from: a */
    private void m31328a(STATE state) {
        if (this.f41106o != state) {
            m31315g("Media.onStatus('" + this.f41104m + "', " + f41093b + ", " + state.ordinal() + ");");
        }
        this.f41106o = state;
    }

    /* renamed from: a */
    public void m31331a(float f) {
        MediaPlayer mediaPlayer = this.f41111t;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
    }

    /* renamed from: g */
    public void m31316g() {
        if (this.f41111t != null) {
            if (this.f41106o == STATE.MEDIA_RUNNING || this.f41106o == STATE.MEDIA_PAUSED) {
                this.f41111t.stop();
                m31328a(STATE.MEDIA_STOPPED);
            }
            this.f41111t.release();
            this.f41111t = null;
        }
        if (this.f41109r != null) {
            m31332a();
            this.f41109r.release();
            this.f41109r = null;
        }
    }

    /* renamed from: i */
    private boolean m31312i() {
        int i = C121121.f41116a[this.f41105n.ordinal()];
        if (i != 1) {
            if (i == 2) {
                m31329a(MODE.PLAY);
            } else if (i == 3) {
                m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.gcanvas.audio.GAudioPlayer$1 */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class C121121 {

        /* renamed from: a */
        static final /* synthetic */ int[] f41116a;

        static {
            try {
                f41117b[STATE.MEDIA_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41117b[STATE.MEDIA_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41117b[STATE.MEDIA_STARTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41117b[STATE.MEDIA_RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41117b[STATE.MEDIA_PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41117b[STATE.MEDIA_STOPPED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f41116a = new int[MODE.values().length];
            try {
                f41116a[MODE.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41116a[MODE.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41116a[MODE.RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: h */
    private boolean m31313h(String str) {
        if (m31312i()) {
            switch (this.f41106o) {
                case MEDIA_NONE:
                    if (this.f41111t == null) {
                        this.f41111t = new MediaPlayer();
                    }
                    try {
                        m31311i(str);
                        break;
                    } catch (Exception unused) {
                        m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
                        break;
                    }
                case MEDIA_LOADING:
                    this.f41112u = false;
                    return false;
                case MEDIA_STARTING:
                case MEDIA_RUNNING:
                case MEDIA_PAUSED:
                    return true;
                case MEDIA_STOPPED:
                    if (this.f41107p.compareTo(str) == 0) {
                        this.f41111t.seekTo(0);
                        this.f41111t.pause();
                        return true;
                    }
                    this.f41111t.reset();
                    try {
                        m31311i(str);
                    } catch (Exception unused2) {
                        m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
                    }
                    return false;
                default:
                    m31315g("Media.onStatus('" + this.f41104m + "', " + f41097f + ", { \"code\":" + f41099h + "});");
                    break;
            }
        }
        return false;
    }

    /* renamed from: i */
    private void m31311i(String str) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
        if (m31319e(str)) {
            this.f41111t.setDataSource(str);
            this.f41111t.setAudioStreamType(3);
            m31329a(MODE.PLAY);
            m31328a(STATE.MEDIA_STARTING);
            this.f41111t.setOnPreparedListener(this);
            this.f41111t.prepareAsync();
            return;
        }
        if (str.startsWith("/android_asset/")) {
            AssetFileDescriptor openFd = this.f41103l.m31310a().getAssets().openFd(str.substring(15));
            this.f41111t.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
        } else if (new File(str).exists()) {
            FileInputStream fileInputStream = new FileInputStream(str);
            this.f41111t.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
        } else {
            throw new IOException();
        }
        m31328a(STATE.MEDIA_STARTING);
        this.f41111t.setOnPreparedListener(this);
        this.f41111t.prepare();
        this.f41108q = m31314h();
    }
}
