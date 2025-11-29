package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;
import timber.log.Timber;

public class UserInfoPlugin extends Plugin {
    public UserInfoPlugin() {
        super("userInfo");
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getName());
        String str2 = " string======\n";
        stringBuilder.append(str2);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        Integer valueOf = Integer.valueOf(0);
        Timber.w(str, new Object[0]);
        str = new HashMap();
        str.put("code", valueOf);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(SessionManager.getDefault().getSessionUser().getUserId());
        String str3 = "";
        stringBuilder2.append(str3);
        str.put("userId", stringBuilder2.toString());
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(SessionManager.getDefault().getSessionUser().getInvitationCode());
        stringBuilder2.append(str3);
        str.put("invitationCode", stringBuilder2.toString());
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(SessionManager.getDefault().getSessionUser());
        stringBuilder2.append(str3);
        str.put("telephone", stringBuilder2.toString());
        str.put("proMark", valueOf);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(getName());
        stringBuilder3.append(str2);
        stringBuilder3.append(new Gson().toJson(str));
        Timber.w(stringBuilder3.toString(), new Object[0]);
        pluginCallback.response(new Gson().toJson(str));
    }
}
