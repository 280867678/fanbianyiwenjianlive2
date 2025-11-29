package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Environment;
import android.util.Log;
import com.gen.mh.webapp_extensions.matisse.Matisse;
import com.gen.mh.webapp_extensions.matisse.MimeType;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.ActivityResultListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.luck.picture.lib.config.PictureConfig;
import com.mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.ImgUtils;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.util.TempUtil;
import com.mh.webappStart.util.TransferUtil;
import com.mh.webappStart.util.dialog.SystemDialogFactory;
import com.mh.webappStart.util.thread.ThreadManager;
import com.mh.webappStart.util.video_compress.VideoUtil;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChooseVideoImpl extends BasePluginImpl<ChooseVideoParamsBean> {
    private final int REQUEST_CODE_PICK_VIDEO = 555;
    private final int REQUEST_CODE_VIDEO_CAPTURE = 666;
    private ProgressDialog compressProgressDialog;
    private Map map = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, ChooseVideoParamsBean chooseVideoParamsBean, PluginCallback pluginCallback) {
        List sourceType = chooseVideoParamsBean.getSourceType();
        if (sourceType != null) {
            if (sourceType.size() != 0) {
                if (sourceType.size() == 1) {
                    String str = (String) sourceType.get(0);
                    if ("album".equals(str)) {
                        onChooseVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
                        return;
                    } else if ("camera".equals(str)) {
                        onRecordVideo(iWebFragmentController, chooseVideoParamsBean, pluginCallback);
                        return;
                    } else {
                        return;
                    }
                } else if (sourceType.size() == 2) {
                    iWebFragmentController = SystemDialogFactory.getItemDialog(iWebFragmentController.getContext(), new String[]{"拍摄", "从相册选取"}, new ChooseVideoImpl$1(this, iWebFragmentController, chooseVideoParamsBean, pluginCallback)).create();
                    iWebFragmentController.setCanceledOnTouchOutside(false);
                    iWebFragmentController.show();
                    return;
                } else {
                    return;
                }
            }
        }
        responseFailure(pluginCallback, this.map);
    }

    private void onRecordVideo(IWebFragmentController iWebFragmentController, ChooseVideoParamsBean chooseVideoParamsBean, PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new ChooseVideoImpl$2(this, iWebFragmentController, chooseVideoParamsBean, pluginCallback));
    }

    private void doRecordVideoWork(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final PluginCallback pluginCallback) {
        iWebFragmentController.addResultListeners(new ActivityResultListener() {
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i2 == -1 && i == 666) {
                    i = TransferUtil.getRealPathFromURI(iWebFragmentController.getActivity(), intent.getData());
                    i2 = ChooseVideoImpl.this.TAG;
                    intent = new StringBuilder();
                    intent.append("录制视频成功: ");
                    intent.append(i);
                    Log.e(i2, intent.toString());
                    i2 = 0;
                    try {
                        i2 = TempUtil.getTempFilePathFromSimpleFileName("VID.mp4");
                        ImgUtils.copyFileAndDeleteOldFile(i, i2);
                        i = ChooseVideoImpl.this.TAG;
                        intent = new StringBuilder();
                        intent.append("拷贝后的真实路径：");
                        intent.append(i2);
                        Logger.i(i, intent.toString());
                    } catch (int i3) {
                        i3.printStackTrace();
                        i3 = ChooseVideoImpl.this;
                        i3.responseFailure(pluginCallback, i3.map);
                    } catch (int i32) {
                        i32.printStackTrace();
                        i32 = ChooseVideoImpl.this;
                        i32.responseFailure(pluginCallback, i32.map);
                    }
                    if (chooseVideoParamsBean.isCompressed() != 0) {
                        ChooseVideoImpl.this.compressVideo(i2, TempUtil.getTempFilePathFromAbsoluteFilePath(i2), iWebFragmentController, pluginCallback);
                    } else {
                        try {
                            i32 = ChooseVideoImpl.this.TAG;
                            intent = new StringBuilder();
                            intent.append("tempFilePath: ");
                            intent.append(i2);
                            Log.e(i32, intent.toString());
                            i32 = VideoUtil.getVideoInfo(iWebFragmentController.getContext(), i2);
                            ChooseVideoImpl.this.map.clear();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("tmp:///");
                            stringBuilder.append(i2.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                            ChooseVideoImpl.this.map.put("tempFilePath", stringBuilder.toString());
                            ChooseVideoImpl.this.map.put("duration", Integer.valueOf(i32.getDuration()));
                            ChooseVideoImpl.this.map.put("size", Long.valueOf(i32.getSize()));
                            ChooseVideoImpl.this.map.put("height", Integer.valueOf(i32.getHeight()));
                            ChooseVideoImpl.this.map.put("width", Integer.valueOf(i32.getWidth()));
                            ChooseVideoImpl.this.responseSuccess(pluginCallback, ChooseVideoImpl.this.map);
                        } catch (int i322) {
                            i322.printStackTrace();
                            i322 = ChooseVideoImpl.this;
                            i322.responseFailure(pluginCallback, i322.map);
                        }
                    }
                }
                return false;
            }
        });
        pluginCallback = new Intent("android.media.action.VIDEO_CAPTURE");
        pluginCallback.putExtra("android.intent.extra.durationLimit", chooseVideoParamsBean.getMaxDuration());
        pluginCallback.putExtra(PictureConfig.CAMERA_FACING, chooseVideoParamsBean.getCamera().equals("front"));
        pluginCallback.putExtra("autofocus", true);
        pluginCallback.putExtra("android.intent.extra.fullScreen", false);
        pluginCallback.putExtra("showActionIcons", false);
        iWebFragmentController.getFragment().startActivityForResult(pluginCallback, 666);
    }

    private void onChooseVideo(final IWebFragmentController iWebFragmentController, final ChooseVideoParamsBean chooseVideoParamsBean, final PluginCallback pluginCallback) {
        Matisse.from(iWebFragmentController.getFragment()).choose(MimeType.ofVideo()).capture(false).showSingleMediaType(true).maxSelectable(1).restrictOrientation(-1).imageEngine(SelectionSpec.getInstance().imageEngine).forResult(555, Environment.getExternalStorageDirectory().getAbsolutePath());
        iWebFragmentController.addResultListeners(new ActivityResultListener() {
            public boolean onSdkActivityResult(int i, int i2, Intent intent) {
                if (i == 555 && i2 == -1) {
                    i = Matisse.obtainPathResult(intent);
                    if (i == 0 || i.size() != 1) {
                        i = ChooseVideoImpl.this;
                        i.responseFailure(pluginCallback, i.map);
                    } else {
                        String str = (String) i.get(0);
                        i2 = ChooseVideoImpl.this.TAG;
                        intent = new StringBuilder();
                        intent.append("选择视频: ");
                        intent.append(str);
                        Logger.e(i2, intent.toString());
                        i2 = VideoUtil.getVideoInfo(iWebFragmentController.getContext(), str);
                        intent = ChooseVideoImpl.this.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("压缩前 videoInfo: ");
                        stringBuilder.append(i2);
                        Logger.e(intent, stringBuilder.toString());
                        if (chooseVideoParamsBean.isCompressed() != null) {
                            i2 = TempUtil.getTempFilePathFromAbsoluteFilePath(str);
                            intent = new File(i2);
                            File parentFile = intent.getParentFile();
                            if (!parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            if (intent.exists()) {
                                intent.delete();
                            }
                            try {
                                intent.createNewFile();
                            } catch (Intent intent2) {
                                intent2.printStackTrace();
                            }
                            ChooseVideoImpl.this.compressVideo(str, i2, iWebFragmentController, pluginCallback);
                        } else {
                            intent2 = new File(TempUtil.getTempFilePathFromAbsoluteFilePath(str));
                            try {
                                ImgUtils.copyFile(str, intent2.getAbsolutePath());
                                i = ChooseVideoImpl.this.TAG;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("tempFilePath: ");
                                stringBuilder.append(intent2.getAbsolutePath());
                                Logger.e(i, stringBuilder.toString());
                                ChooseVideoImpl.this.map.clear();
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("tmp:///");
                                stringBuilder2.append(intent2.getAbsolutePath().replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
                                ChooseVideoImpl.this.map.put("tempFilePath", stringBuilder2.toString());
                                ChooseVideoImpl.this.map.put("duration", Integer.valueOf(i2.getDuration()));
                                ChooseVideoImpl.this.map.put("size", Long.valueOf(i2.getSize()));
                                ChooseVideoImpl.this.map.put("height", Integer.valueOf(i2.getHeight()));
                                ChooseVideoImpl.this.map.put("width", Integer.valueOf(i2.getWidth()));
                                ChooseVideoImpl.this.responseSuccess(pluginCallback, ChooseVideoImpl.this.map);
                            } catch (int i3) {
                                i3.printStackTrace();
                                i3 = ChooseVideoImpl.this;
                                i3.responseFailure(pluginCallback, i3.map);
                            }
                        }
                    }
                }
                return false;
            }
        });
    }

    private void compressVideo(String str, String str2, IWebFragmentController iWebFragmentController, PluginCallback pluginCallback) {
        try {
            this.compressProgressDialog = SystemDialogFactory.getProgressDialog(iWebFragmentController.getContext(), new String[]{"正在压缩中..."});
            this.compressProgressDialog.show();
            ThreadManager.getInstance().executeTask(new ChooseVideoImpl$5(this, str, str2, iWebFragmentController, pluginCallback));
        } catch (String str3) {
            this.compressProgressDialog.dismiss();
            str3.printStackTrace();
            responseFailure(pluginCallback);
        }
    }
}
