package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.google.gson.Gson;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class UserInfoPlugin extends Plugin {
    public UserInfoPlugin() {
        super("userInfo");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        HashMap hashMap = new HashMap();
        hashMap.put("code", 0);
        hashMap.put("userId", SessionManager.getDefault().getSessionUser().getUserId() + "");
        hashMap.put("invitationCode", SessionManager.getDefault().getSessionUser().getInvitationCode() + "");
        hashMap.put("telephone", SessionManager.getDefault().getSessionUser() + "");
        hashMap.put("proMark", 0);
        Timber.m27w(getName() + " string======\n" + new Gson().toJson(hashMap), new Object[0]);
        pluginCallback.response(new Gson().toJson(hashMap));
    }
}
