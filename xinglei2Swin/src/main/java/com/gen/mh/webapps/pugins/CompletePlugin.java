package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.shuyu.gsyvideoplayer.model.PlayRecord;

public class CompletePlugin extends Plugin {
    public static final int DOCUMENT_READY = 0;
    public static final int GAME_READY = 2;
    public static final int WEBAPP_READY = 1;
    int completeCount = 0;
    boolean documentReady = false;
    boolean entered = false;

    public CompletePlugin() {
        super("module");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(PlayRecord.FLOW_TAG_COMPLETE, str);
        str = (String) new Gson().fromJson(str, String.class);
        if (!str.equals(TtmlNode.START)) {
            if (!str.equals("begin")) {
                if (str.equals(TtmlNode.END)) {
                    if (this.entered == null) {
                        str = this.completeCount - 1;
                        this.completeCount = str;
                        if (str <= null && this.documentReady != null) {
                            this.entered = true;
                            getWebViewFragment().loadComplete(0);
                        }
                    }
                } else if (str.equals("documentReady")) {
                    this.documentReady = true;
                    if (this.entered == null && this.completeCount <= null) {
                        this.entered = true;
                        getWebViewFragment().loadComplete(0);
                    }
                } else if (str.equals("webappReady") != null) {
                    getWebViewFragment().loadComplete(1);
                }
                pluginCallback.response(null);
            }
        }
        this.completeCount += 1;
        pluginCallback.response(null);
    }
}
