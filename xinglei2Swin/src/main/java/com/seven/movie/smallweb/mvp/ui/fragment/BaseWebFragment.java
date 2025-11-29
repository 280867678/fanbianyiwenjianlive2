package com.seven.movie.smallweb.mvp.ui.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.smallweb.plugin.AppToolsPlugin;
import com.seven.movie.smallweb.plugin.ClosePlugin;
import com.seven.movie.smallweb.plugin.DownloadImagePlugin;
import com.seven.movie.smallweb.plugin.HttpHeaderPlugin;
import com.seven.movie.smallweb.plugin.OpenURLPlugin;
import com.seven.movie.smallweb.plugin.PickImagePlugin;
import com.seven.movie.smallweb.plugin.PotatoUrlPlugin;
import com.seven.movie.smallweb.plugin.QuitPlugin;
import com.seven.movie.smallweb.plugin.UserInfoPlugin;
import com.seven.movie.smallweb.plugin.UserLoginPlugin;
import java.util.HashMap;
import java.util.Map;
import me.jessyan.autosize.internal.CancelAdapt;
import timber.log.Timber;

public class BaseWebFragment extends MainFragment implements CancelAdapt {
    PluginCallback callback;
    private JumpDialog jumpDialog;
    protected IRepositoryManager mRepositoryManager;

    static /* synthetic */ void lambda$refreshData$0(Object obj) {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void openUrl(String str) {
    }

    public void toLogin() {
    }

    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new HttpHeaderPlugin());
        registerPlugin(new UserInfoPlugin());
        registerPlugin(new OpenURLPlugin());
        registerPlugin(new QuitPlugin());
        registerPlugin(new PotatoUrlPlugin());
        registerPlugin(new UserLoginPlugin());
        registerPlugin(new ClosePlugin());
        registerPlugin(new DownloadImagePlugin());
        registerPlugin(new PickImagePlugin());
        registerPlugin(new AppToolsPlugin());
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void shareResult() {
        Map hashMap = new HashMap();
        hashMap.put("code", Integer.valueOf(0));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" shareResult======\n");
        stringBuilder.append(new Gson().toJson(hashMap));
        Timber.w(stringBuilder.toString(), new Object[0]);
        this.callback.response(new Gson().toJson(hashMap));
    }

    public void onResume() {
        super.onResume();
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void refreshData() {
        executeEvent("refreshData", new HashMap(), -$$Lambda$BaseWebFragment$Dm4AiRCkFm_bT7t_DdoCTco45zw.INSTANCE);
    }

    public void downloadImage(String str) {
        if (str != null) {
            PermissionUtil.externalStorage(getContext(), new BaseWebFragment$1(this, str));
        }
    }

    public static Activity scanForActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public void scanMedia(boolean z, boolean z2, boolean z3, PluginCallback pluginCallback) {
        PermissionUtil.launchCamera(getContext(), new BaseWebFragment$2(this, z2, z3, z, pluginCallback));
    }

    private void showPermissionSettingDialog(String str) {
        Dialog dialog = this.jumpDialog;
        if (dialog == null) {
            this.jumpDialog = new JumpDialog(getActivity());
            return;
        }
        dialog.setTitle("温馨提示");
        this.jumpDialog.setContent(str);
        this.jumpDialog.setRightText("立即设置");
        this.jumpDialog.setLeftText("以后再说");
        this.jumpDialog.onConfirmClickListener(new BaseWebFragment$3(this));
        this.jumpDialog.show();
    }
}
