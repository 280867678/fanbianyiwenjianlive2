package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.matisse.Matisse;
import com.gen.p172mh.webapp_extensions.matisse.MimeType;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.ActivityResultListener;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.iceteck.silicompressorr.C7668b;
import com.one.cucumber.p290i.C9025c;
import com.p262mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8249h;
import com.p262mh.webappStart.util.C8261m;
import com.p262mh.webappStart.util.C8267p;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.util.p265a.C8221a;
import com.p262mh.webappStart.util.p271e.C8242a;
import com.p262mh.webappStart.util.p272f.C8246a;
import com.p262mh.webappStart.util.p272f.C8247b;
import io.reactivex.p468c.AbstractC17773g;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl */
/* loaded from: classes4.dex */
public class ChooseVideoImpl extends BasePluginImpl<ChooseVideoParamsBean> {
    private ProgressDialog compressProgressDialog;
    private final int REQUEST_CODE_PICK_VIDEO = 555;
    private final int REQUEST_CODE_VIDEO_CAPTURE = 666;
    private Map map = new HashMap();

    public void action(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.AbstractC5681b bVar) {
        List<String> sourceType = chooseVideoParamsBean.getSourceType();
        if (sourceType == null || sourceType.size() == 0) {
            responseFailure(bVar, this.map);
        } else if (sourceType.size() == 1) {
            String str = sourceType.get(0);
            if ("album".equals(str)) {
                onChooseVideo(iWebFragmentController, chooseVideoParamsBean, bVar);
            } else if (Menu.TAG_CAMERA.equals(str)) {
                onRecordVideo(iWebFragmentController, chooseVideoParamsBean, bVar);
            }
        } else if (sourceType.size() == 2) {
            AlertDialog create = C8221a.m43404a(iWebFragmentController.getContext(), new String[]{C9025c.C9102z.C9118p.f30210b, "从相册选取"}, new DialogInterface.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i == 0) {
                        ChooseVideoImpl.this.onRecordVideo(iWebFragmentController, chooseVideoParamsBean, bVar);
                    } else {
                        ChooseVideoImpl.this.onChooseVideo(iWebFragmentController, chooseVideoParamsBean, bVar);
                    }
                }
            }).create();
            create.setCanceledOnTouchOutside(false);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRecordVideo(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.AbstractC5681b bVar) {
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.2
            @Override // java.lang.Runnable
            public void run() {
                new RxPermissions(iWebFragmentController.getActivity()).request("android.permission.CAMERA").m15126j(new AbstractC17773g<Boolean>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.2.1
                    public void accept(Boolean bool) throws Exception {
                        if (bool.booleanValue()) {
                            Toast.makeText(iWebFragmentController.getContext(), "允许了权限!", 0).show();
                            ChooseVideoImpl.this.doRecordVideoWork(iWebFragmentController, chooseVideoParamsBean, bVar);
                            return;
                        }
                        Toast.makeText(iWebFragmentController.getContext(), "未授权权限，部分功能不能使用", 0).show();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRecordVideoWork(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.AbstractC5681b bVar) {
        iWebFragmentController.addResultListeners(new ActivityResultListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.3
            @Override // com.gen.p172mh.webapps.listener.ActivityResultListener
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i2 != -1 || i != 666) {
                    return false;
                }
                String a = C8267p.m43304a(iWebFragmentController.getActivity(), intent.getData());
                String str = ChooseVideoImpl.this.TAG;
                Log.e(str, "录制视频成功: " + a);
                String str2 = null;
                try {
                    str2 = C8261m.m43321a("VID.mp4");
                    C8249h.m43336b(a, str2);
                    String str3 = ChooseVideoImpl.this.TAG;
                    Logger.m51440i(str3, "拷贝后的真实路径：" + str2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl = ChooseVideoImpl.this;
                    chooseVideoImpl.responseFailure(bVar, chooseVideoImpl.map);
                } catch (ExecutionException e2) {
                    e2.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl2 = ChooseVideoImpl.this;
                    chooseVideoImpl2.responseFailure(bVar, chooseVideoImpl2.map);
                }
                if (chooseVideoParamsBean.isCompressed()) {
                    ChooseVideoImpl.this.compressVideo(str2, C8261m.m43320b(str2), iWebFragmentController, bVar);
                    return false;
                }
                try {
                    String str4 = ChooseVideoImpl.this.TAG;
                    Log.e(str4, "tempFilePath: " + str2);
                    C8246a a2 = C8247b.m43344a(iWebFragmentController.getContext(), str2);
                    ChooseVideoImpl.this.map.clear();
                    Map map = ChooseVideoImpl.this.map;
                    map.put("tempFilePath", "tmp:///" + str2.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                    ChooseVideoImpl.this.map.put("duration", Integer.valueOf(a2.m43352a()));
                    ChooseVideoImpl.this.map.put("size", Long.valueOf(a2.m43349b()));
                    ChooseVideoImpl.this.map.put("height", Integer.valueOf(a2.m43347c()));
                    ChooseVideoImpl.this.map.put("width", Integer.valueOf(a2.m43345d()));
                    ChooseVideoImpl.this.responseSuccess(bVar, ChooseVideoImpl.this.map);
                    return false;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl3 = ChooseVideoImpl.this;
                    chooseVideoImpl3.responseFailure(bVar, chooseVideoImpl3.map);
                    return false;
                }
            }
        });
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        intent.putExtra("android.intent.extra.durationLimit", chooseVideoParamsBean.getMaxDuration());
        intent.putExtra("android.intent.extras.CAMERA_FACING", chooseVideoParamsBean.getCamera().equals("front") ? 1 : 0);
        intent.putExtra("autofocus", true);
        intent.putExtra("android.intent.extra.fullScreen", false);
        intent.putExtra("showActionIcons", false);
        iWebFragmentController.getFragment().startActivityForResult(intent, 666);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChooseVideo(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.AbstractC5681b bVar) {
        Matisse.from(iWebFragmentController.getFragment()).choose(MimeType.ofVideo()).capture(false).showSingleMediaType(true).maxSelectable(1).restrictOrientation(-1).imageEngine(SelectionSpec.getInstance().imageEngine).forResult(555, Environment.getExternalStorageDirectory().getAbsolutePath());
        iWebFragmentController.addResultListeners(new ActivityResultListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.4
            @Override // com.gen.p172mh.webapps.listener.ActivityResultListener
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i == 555 && i2 == -1) {
                    List<String> obtainPathResult = Matisse.obtainPathResult(intent);
                    if (obtainPathResult == null || obtainPathResult.size() != 1) {
                        ChooseVideoImpl chooseVideoImpl = ChooseVideoImpl.this;
                        chooseVideoImpl.responseFailure(bVar, chooseVideoImpl.map);
                    } else {
                        String str = obtainPathResult.get(0);
                        String str2 = ChooseVideoImpl.this.TAG;
                        Logger.m51442e(str2, "选择视频: " + str);
                        C8246a a = C8247b.m43344a(iWebFragmentController.getContext(), str);
                        String str3 = ChooseVideoImpl.this.TAG;
                        Logger.m51442e(str3, "压缩前 videoInfo: " + a);
                        if (chooseVideoParamsBean.isCompressed()) {
                            String b = C8261m.m43320b(str);
                            File file = new File(b);
                            File parentFile = file.getParentFile();
                            if (!parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            if (file.exists()) {
                                file.delete();
                            }
                            try {
                                file.createNewFile();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            ChooseVideoImpl.this.compressVideo(str, b, iWebFragmentController, bVar);
                        } else {
                            File file2 = new File(C8261m.m43320b(str));
                            try {
                                C8249h.m43337a(str, file2.getAbsolutePath());
                                String str4 = ChooseVideoImpl.this.TAG;
                                Logger.m51442e(str4, "tempFilePath: " + file2.getAbsolutePath());
                                ChooseVideoImpl.this.map.clear();
                                Map map = ChooseVideoImpl.this.map;
                                map.put("tempFilePath", "tmp:///" + file2.getAbsolutePath().replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                                ChooseVideoImpl.this.map.put("duration", Integer.valueOf(a.m43352a()));
                                ChooseVideoImpl.this.map.put("size", Long.valueOf(a.m43349b()));
                                ChooseVideoImpl.this.map.put("height", Integer.valueOf(a.m43347c()));
                                ChooseVideoImpl.this.map.put("width", Integer.valueOf(a.m43345d()));
                                ChooseVideoImpl.this.responseSuccess(bVar, ChooseVideoImpl.this.map);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                ChooseVideoImpl chooseVideoImpl2 = ChooseVideoImpl.this;
                                chooseVideoImpl2.responseFailure(bVar, chooseVideoImpl2.map);
                            }
                        }
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void compressVideo(final String str, final String str2, final IWebFragmentController iWebFragmentController, final Plugin.AbstractC5681b bVar) {
        try {
            this.compressProgressDialog = C8221a.m43405a(iWebFragmentController.getContext(), "正在压缩中...");
            this.compressProgressDialog.show();
            C8242a.m43362a().m43359b(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String a = C7668b.m44200a(WebApplication.getInstance().getApplication()).m44195a(str, new File(str2).getParent());
                        ChooseVideoImpl.this.compressProgressDialog.dismiss();
                        try {
                            C8246a a2 = C8247b.m43344a(iWebFragmentController.getContext(), a);
                            String str3 = ChooseVideoImpl.this.TAG;
                            Logger.m51440i(str3, "压缩后路径:" + a);
                            String str4 = ChooseVideoImpl.this.TAG;
                            Logger.m51442e(str4, "压缩后 videoInfo: " + a2);
                            ChooseVideoImpl.this.map.clear();
                            Map map = ChooseVideoImpl.this.map;
                            map.put("tempFilePath", "tmp:///" + new File(a).getAbsolutePath().replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                            ChooseVideoImpl.this.map.put("duration", Integer.valueOf(a2.m43352a()));
                            ChooseVideoImpl.this.map.put("size", Long.valueOf(a2.m43349b()));
                            ChooseVideoImpl.this.map.put("height", Integer.valueOf(a2.m43347c()));
                            ChooseVideoImpl.this.map.put("width", Integer.valueOf(a2.m43345d()));
                            ChooseVideoImpl.this.responseSuccess(bVar, ChooseVideoImpl.this.map);
                        } catch (Exception e) {
                            e.printStackTrace();
                            ChooseVideoImpl.this.responseFailure(bVar);
                        }
                    } catch (URISyntaxException e2) {
                        ChooseVideoImpl.this.compressProgressDialog.dismiss();
                        e2.printStackTrace();
                        ChooseVideoImpl.this.responseFailure(bVar);
                    }
                }
            });
        } catch (Exception e) {
            this.compressProgressDialog.dismiss();
            e.printStackTrace();
            responseFailure(bVar);
        }
    }
}
