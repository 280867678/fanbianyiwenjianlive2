package com.facebook.stetho.inspector.domstorage;

import android.content.SharedPreferences;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager.DevToolsSharedPreferencesListener;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;
import java.util.ArrayList;
import java.util.List;

class DOMStoragePeerManager$1 extends PeersRegisteredListener {
    private final List<DevToolsSharedPreferencesListener> mPrefsListeners = new ArrayList();
    final /* synthetic */ DOMStoragePeerManager this$0;

    DOMStoragePeerManager$1(DOMStoragePeerManager dOMStoragePeerManager) {
        this.this$0 = dOMStoragePeerManager;
    }

    protected synchronized void onFirstPeerRegistered() {
        for (String str : SharedPreferencesHelper.getSharedPreferenceTags(DOMStoragePeerManager.access$000(this.this$0))) {
            SharedPreferences sharedPreferences = DOMStoragePeerManager.access$000(this.this$0).getSharedPreferences(str, 0);
            OnSharedPreferenceChangeListener devToolsSharedPreferencesListener = new DevToolsSharedPreferencesListener(this.this$0, sharedPreferences, str);
            sharedPreferences.registerOnSharedPreferenceChangeListener(devToolsSharedPreferencesListener);
            this.mPrefsListeners.add(devToolsSharedPreferencesListener);
        }
    }

    protected synchronized void onLastPeerUnregistered() {
        for (DevToolsSharedPreferencesListener unregister : this.mPrefsListeners) {
            unregister.unregister();
        }
        this.mPrefsListeners.clear();
    }
}
