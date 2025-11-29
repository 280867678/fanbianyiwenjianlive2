package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapp_extensions.matisse.Matisse;
import com.gen.p060mh.webapp_extensions.matisse.MimeType;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p060mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.ActivityResultListener;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Logger;
import com.iceteck.silicompressorr.SiliCompressor;
import com.p076mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.util.ImgUtils;
import com.p076mh.webappStart.util.MainHandler;
import com.p076mh.webappStart.util.TempUtil;
import com.p076mh.webappStart.util.TransferUtil;
import com.p076mh.webappStart.util.dialog.SystemDialogFactory;
import com.p076mh.webappStart.util.thread.ThreadManager;
import com.p076mh.webappStart.util.video_compress.VideoInfo;
import com.p076mh.webappStart.util.video_compress.VideoUtil;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl */
public class ChooseVideoImpl extends BasePluginImpl<ChooseVideoParamsBean> {
    private final int REQUEST_CODE_PICK_VIDEO = 555;
    private final int REQUEST_CODE_VIDEO_CAPTURE = 666;
    private ProgressDialog compressProgressDialog;
    private Map map = new HashMap();

    public void action(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.PluginCallback pluginCallback) {
        List<String> sourceType = chooseVideoParamsBean.getSourceType();
        if (sourceType == null || sourceType.size() == 0) {
            responseFailure(pluginCallback, this.map);
        } else if (sourceType.size() == 1) {
            String str = sourceType.get(0);
            if ("album".equals(str)) {
                onChooseVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
            } else if ("camera".equals(str)) {
                onRecordVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
            }
        } else if (sourceType.size() == 2) {
            AlertDialog create = SystemDialogFactory.getItemDialog(iWebFragmentController.getContext(), new String[]{"拍摄", "从相册选取"}, new DialogInterface.OnClickListener() {
                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.DialogInterface$OnClickListenerC22601 */

                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i == 0) {
                        ChooseVideoImpl.this.onRecordVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
                    } else {
                        ChooseVideoImpl.this.onChooseVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
                    }
                }
            }).create();
            create.setCanceledOnTouchOutside(false);
            create.show();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onRecordVideo(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.RunnableC22612 */

            public void run() {
                new RxPermissions(iWebFragmentController.getActivity()).request("android.permission.CAMERA").subscribe(new Consumer<Boolean>() {
                    /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.RunnableC22612.C22621 */

                    public void accept(Boolean bool) throws Exception {
                        if (bool.booleanValue()) {
                            Toast.makeText(iWebFragmentController.getContext(), "允许了权限!", 0).show();
                            RunnableC22612 r4 = RunnableC22612.this;
                            ChooseVideoImpl.this.doRecordVideoWork(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
                            return;
                        }
                        Toast.makeText(iWebFragmentController.getContext(), "未授权权限，部分功能不能使用", 0).show();
                    }
                });
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void doRecordVideoWork(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.PluginCallback pluginCallback) {
        iWebFragmentController.addResultListeners(new ActivityResultListener() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.C22633 */

            @Override // com.gen.p060mh.webapps.listener.ActivityResultListener
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i2 != -1 || i != 666) {
                    return false;
                }
                String realPathFromURI = TransferUtil.getRealPathFromURI(iWebFragmentController.getActivity(), intent.getData());
                String str = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                Log.e(str, "录制视频成功: " + realPathFromURI);
                String str2 = null;
                try {
                    str2 = TempUtil.getTempFilePathFromSimpleFileName("VID.mp4");
                    ImgUtils.copyFileAndDeleteOldFile(realPathFromURI, str2);
                    String str3 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                    Logger.m1712i(str3, "拷贝后的真实路径：" + str2);
                } catch (ExecutionException e) {
                    e.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl = ChooseVideoImpl.this;
                    chooseVideoImpl.responseFailure(pluginCallback, chooseVideoImpl.map);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl2 = ChooseVideoImpl.this;
                    chooseVideoImpl2.responseFailure(pluginCallback, chooseVideoImpl2.map);
                }
                if (chooseVideoParamsBean.isCompressed()) {
                    ChooseVideoImpl.this.compressVideo(str2, TempUtil.getTempFilePathFromAbsoluteFilePath(str2), iWebFragmentController, pluginCallback);
                    return false;
                }
                try {
                    String str4 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                    Log.e(str4, "tempFilePath: " + str2);
                    VideoInfo videoInfo = VideoUtil.getVideoInfo(iWebFragmentController.getContext(), str2);
                    ChooseVideoImpl.this.map.clear();
                    Map map = ChooseVideoImpl.this.map;
                    map.put("tempFilePath", "tmp:///" + str2.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                    ChooseVideoImpl.this.map.put("duration", Integer.valueOf(videoInfo.getDuration()));
                    ChooseVideoImpl.this.map.put("size", Long.valueOf(videoInfo.getSize()));
                    ChooseVideoImpl.this.map.put("height", Integer.valueOf(videoInfo.getHeight()));
                    ChooseVideoImpl.this.map.put("width", Integer.valueOf(videoInfo.getWidth()));
                    ChooseVideoImpl.this.responseSuccess(pluginCallback, ChooseVideoImpl.this.map);
                    return false;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    ChooseVideoImpl chooseVideoImpl3 = ChooseVideoImpl.this;
                    chooseVideoImpl3.responseFailure(pluginCallback, chooseVideoImpl3.map);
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onChooseVideo(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final Plugin.PluginCallback pluginCallback) {
        Matisse.from(iWebFragmentController.getFragment()).choose(MimeType.ofVideo()).capture(false).showSingleMediaType(true).maxSelectable(1).restrictOrientation(-1).imageEngine(SelectionSpec.getInstance().imageEngine).forResult(555, Environment.getExternalStorageDirectory().getAbsolutePath());
        iWebFragmentController.addResultListeners(new ActivityResultListener() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.C22644 */

            @Override // com.gen.p060mh.webapps.listener.ActivityResultListener
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i == 555 && i2 == -1) {
                    List<String> obtainPathResult = Matisse.obtainPathResult(intent);
                    if (obtainPathResult == null || obtainPathResult.size() != 1) {
                        ChooseVideoImpl chooseVideoImpl = ChooseVideoImpl.this;
                        chooseVideoImpl.responseFailure(pluginCallback, chooseVideoImpl.map);
                    } else {
                        String str = obtainPathResult.get(0);
                        String str2 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                        Logger.m1710e(str2, "选择视频: " + str);
                        VideoInfo videoInfo = VideoUtil.getVideoInfo(iWebFragmentController.getContext(), str);
                        String str3 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                        Logger.m1710e(str3, "压缩前 videoInfo: " + videoInfo);
                        if (chooseVideoParamsBean.isCompressed()) {
                            String tempFilePathFromAbsoluteFilePath = TempUtil.getTempFilePathFromAbsoluteFilePath(str);
                            File file = new File(tempFilePathFromAbsoluteFilePath);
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
                            ChooseVideoImpl.this.compressVideo(str, tempFilePathFromAbsoluteFilePath, iWebFragmentController, pluginCallback);
                        } else {
                            File file2 = new File(TempUtil.getTempFilePathFromAbsoluteFilePath(str));
                            try {
                                ImgUtils.copyFile(str, file2.getAbsolutePath());
                                String str4 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                                Logger.m1710e(str4, "tempFilePath: " + file2.getAbsolutePath());
                                ChooseVideoImpl.this.map.clear();
                                Map map = ChooseVideoImpl.this.map;
                                map.put("tempFilePath", "tmp:///" + file2.getAbsolutePath().replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                                ChooseVideoImpl.this.map.put("duration", Integer.valueOf(videoInfo.getDuration()));
                                ChooseVideoImpl.this.map.put("size", Long.valueOf(videoInfo.getSize()));
                                ChooseVideoImpl.this.map.put("height", Integer.valueOf(videoInfo.getHeight()));
                                ChooseVideoImpl.this.map.put("width", Integer.valueOf(videoInfo.getWidth()));
                                ChooseVideoImpl.this.responseSuccess(pluginCallback, ChooseVideoImpl.this.map);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                ChooseVideoImpl chooseVideoImpl2 = ChooseVideoImpl.this;
                                chooseVideoImpl2.responseFailure(pluginCallback, chooseVideoImpl2.map);
                            }
                        }
                    }
                }
                return false;
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void compressVideo(final String str, final String str2, final IWebFragmentController iWebFragmentController, final Plugin.PluginCallback pluginCallback) {
        try {
            this.compressProgressDialog = SystemDialogFactory.getProgressDialog(iWebFragmentController.getContext(), "正在压缩中...");
            this.compressProgressDialog.show();
            ThreadManager.getInstance().executeTask(new Runnable() {
                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl.RunnableC22655 */

                public void run() {
                    try {
                        String compressVideo = SiliCompressor.with(WebApplication.getInstance().getApplication()).compressVideo(str, new File(str2).getParent());
                        ChooseVideoImpl.this.compressProgressDialog.dismiss();
                        try {
                            VideoInfo videoInfo = VideoUtil.getVideoInfo(iWebFragmentController.getContext(), compressVideo);
                            String str = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                            Logger.m1712i(str, "压缩后路径:" + compressVideo);
                            String str2 = ((BasePluginImpl) ChooseVideoImpl.this).TAG;
                            Logger.m1710e(str2, "压缩后 videoInfo: " + videoInfo);
                            ChooseVideoImpl.this.map.clear();
                            Map map = ChooseVideoImpl.this.map;
                            map.put("tempFilePath", "tmp:///" + new File(compressVideo).getAbsolutePath().replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                            ChooseVideoImpl.this.map.put("duration", Integer.valueOf(videoInfo.getDuration()));
                            ChooseVideoImpl.this.map.put("size", Long.valueOf(videoInfo.getSize()));
                            ChooseVideoImpl.this.map.put("height", Integer.valueOf(videoInfo.getHeight()));
                            ChooseVideoImpl.this.map.put("width", Integer.valueOf(videoInfo.getWidth()));
                            ChooseVideoImpl.this.responseSuccess(pluginCallback, ChooseVideoImpl.this.map);
                        } catch (Exception e) {
                            e.printStackTrace();
                            ChooseVideoImpl.this.responseFailure(pluginCallback);
                        }
                    } catch (URISyntaxException e2) {
                        ChooseVideoImpl.this.compressProgressDialog.dismiss();
                        e2.printStackTrace();
                        ChooseVideoImpl.this.responseFailure(pluginCallback);
                    }
                }
            });
        } catch (Exception e) {
            this.compressProgressDialog.dismiss();
            e.printStackTrace();
            responseFailure(pluginCallback);
        }
    }
}
