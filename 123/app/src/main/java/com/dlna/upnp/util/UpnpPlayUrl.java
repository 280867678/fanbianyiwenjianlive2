package com.dlna.upnp.util;

import android.os.Handler;
import android.util.Log;
import com.dlna.upnp.AndroidUpnpMrg;
import com.dlna.upnp.util.UpnpPlayUrl;

/* loaded from: classes6.dex */
public class UpnpPlayUrl {
    public static int PLAY_NEW = 2;
    public static int STOP = 1;
    PlayerStateCall call;
    String id;
    String title;
    String url;
    int mState = 0;
    Handler handler = new Handler();

    /* loaded from: classes6.dex */
    public interface PlayerStateCall {
        void playSuc();
    }

    public UpnpPlayUrl(PlayerStateCall playerStateCall) {
        this.call = playerStateCall;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.dlna.upnp.util.UpnpPlayUrl$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements AndroidUpnpMrg.StateChangeListener {
        AnonymousClass1() {
        }

        @Override // com.dlna.upnp.AndroidUpnpMrg.StateChangeListener
        public void onStateChange(boolean z, String str) {
            Log.e("startSync===", "playUrl UpnpPlayUrl= ======" + UpnpPlayUrl.this.mState);
            if (!z) {
                UpnpPlayUrl.this.mState = 0;
                return;
            }
            UpnpPlayUrl upnpPlayUrl = UpnpPlayUrl.this;
            int i = upnpPlayUrl.mState;
            if (i == UpnpPlayUrl.STOP) {
                upnpPlayUrl.mState = UpnpPlayUrl.PLAY_NEW;
                upnpPlayUrl.handler.postDelayed(new Runnable() { // from class: com.dlna.upnp.util.-$$Lambda$UpnpPlayUrl$1$LPd2FlZs1g5f28bqsFg5AbaUTow
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpnpPlayUrl.AnonymousClass1.this.lambda$onStateChange$0$UpnpPlayUrl$1();
                    }
                }, 500L);
            } else if (i == UpnpPlayUrl.PLAY_NEW) {
                upnpPlayUrl.call.playSuc();
                UpnpPlayUrl.this.mState = 0;
            }
        }

        public /* synthetic */ void lambda$onStateChange$0$UpnpPlayUrl$1() {
            AndroidUpnpMrg instance = AndroidUpnpMrg.getInstance();
            UpnpPlayUrl upnpPlayUrl = UpnpPlayUrl.this;
            instance.playNew(upnpPlayUrl.url, upnpPlayUrl.id, upnpPlayUrl.title, "");
        }
    }

    public void initCall() {
        AndroidUpnpMrg.getInstance().setmStateListener(new AnonymousClass1());
    }

    public void playUrl(String str, String str2, String str3) {
        this.url = str;
        this.id = str2;
        this.title = str3;
        initCall();
        this.mState = STOP;
        AndroidUpnpMrg.getInstance().stop();
        Log.e("startSync===", "playUrlnew====");
    }
}
