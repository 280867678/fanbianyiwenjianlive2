package com.one.tomato.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.v4.app.NotificationCompat;
import com.broccoli.bh.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.entity.PublishInfo;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.topic.TopicPublishUtils;
import com.one.tomato.utils.AppSecretUtil;
import com.one.tomato.utils.BitmapUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.FileUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.utils.encrypt.MD5Util;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Locale;
import org.slf4j.Marker;

/* loaded from: classes3.dex */
public class TopicPublishService extends Service {
    private PublishInfo publishInfo;
    private int publishType;
    private TTUtil ttUtil;
    private ArrayList<LocalMedia> selectList = new ArrayList<>();
    private ArrayList<LocalMedia> uploadSuccessList = new ArrayList<>();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public static void startService(Context context, PublishInfo publishInfo) {
        Intent intent = new Intent();
        intent.setClass(context, TopicPublishService.class);
        intent.putExtra("publish_info", publishInfo);
        if (DeviceInfoUtil.isOverO()) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (DeviceInfoUtil.isOverO()) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("publish_channel_id", "publish_channel_name", 3));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "publish_channel_id");
            builder.setChannelId("publish_channel_id").setContentTitle("New Message").setContentText("You've received new messages.").setSmallIcon(R.drawable.ic_launcher);
            startForeground(2, builder.build());
        }
        if (intent == null || intent.getExtras() == null) {
            stopSelf();
            return super.onStartCommand(intent, i, i2);
        }
        this.publishInfo = (PublishInfo) intent.getExtras().getParcelable("publish_info");
        PublishInfo publishInfo = this.publishInfo;
        if (publishInfo == null) {
            stopSelf();
            return super.onStartCommand(intent, i, i2);
        }
        publishInfo.setPublishTopicFlag(1);
        TopicPublishUtils.INSTANCE.setPublishInfo(this.publishInfo);
        this.publishType = this.publishInfo.getPostType();
        if (this.publishType == 3) {
            publishPost();
            return super.onStartCommand(intent, i, i2);
        }
        this.selectList.clear();
        if (this.publishInfo.getSelectList() != null && !this.publishInfo.getSelectList().isEmpty()) {
            this.selectList.addAll(this.publishInfo.getSelectList());
        }
        this.uploadSuccessList.clear();
        int i3 = this.publishType;
        if (i3 == 1) {
            uploadTT(1, this.selectList);
        } else if (i3 == 2) {
            asynBuildImage(this.selectList, 3);
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadTT(int i, final ArrayList<LocalMedia> arrayList) {
        if (arrayList != null || !arrayList.isEmpty()) {
            this.ttUtil = new TTUtil(i, new TTUtil.UploadFileToTTListener() { // from class: com.one.tomato.service.TopicPublishService.1
                @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
                public void start() {
                }

                @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
                public void uploadSuccess(LocalMedia localMedia) {
                    TopicPublishService.this.uploadSuccessList.add(localMedia);
                    if (TopicPublishService.this.uploadSuccessList.size() == arrayList.size()) {
                        TopicPublishService.this.publishPost();
                    }
                }

                @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
                public void uploadFail() {
                    TopicPublishService.this.publishInfo.setPublishTopicFlag(3);
                    TopicPublishUtils.INSTANCE.setPublishInfo(TopicPublishService.this.publishInfo);
                }
            });
            this.ttUtil.getStsToken(arrayList);
            return;
        }
        LogUtil.e("yan", "獲取視頻封面為空");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) {
        TTUtil tTUtil = this.ttUtil;
        if (tTUtil != null) {
            tTUtil.close();
        }
        return super.stopService(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (DeviceInfoUtil.isOverO()) {
            stopForeground(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void publishPost() {
        HashMap hashMap = new HashMap();
        hashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        for (int i = 0; i < this.uploadSuccessList.size(); i++) {
            LocalMedia localMedia = this.uploadSuccessList.get(i);
            sb2.append(MD5Util.md5(new File(localMedia.getPath())));
            String ceph = this.ttUtil.getCeph(localMedia);
            if (localMedia.isCover()) {
                sb5.append("/");
                sb5.append(this.ttUtil.getBucketName());
                sb5.append("/");
                sb5.append(ceph);
                sb3.append(localMedia.getWidth() + Marker.ANY_MARKER + localMedia.getHeight());
            } else {
                sb.append("/");
                sb.append(this.ttUtil.getBucketName());
                sb.append("/");
                sb.append(ceph);
                if (this.publishType == 1) {
                    sb3.append(localMedia.getWidth() + Marker.ANY_MARKER + localMedia.getHeight());
                }
            }
            if (localMedia.getDuration() > 0) {
                sb4.append(stringForTime(localMedia.getDuration()));
            }
            if (i < this.uploadSuccessList.size() - 1) {
                sb2.append(";");
                if (this.publishType == 1) {
                    sb.append(";");
                    sb3.append(";");
                }
            }
        }
        hashMap.put("articleId", Integer.valueOf(this.publishInfo.getTopicId()));
        hashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        hashMap.put("content", AppSecretUtil.decodeResponse(this.publishInfo.getTitle()));
        hashMap.put("type", 1);
        int i2 = this.publishType;
        if (i2 == 1) {
            hashMap.put("secImageUrl", sb.toString());
            hashMap.put("imageSize", sb3.toString());
            hashMap.put("commentType", 1);
        } else if (i2 == 2) {
            hashMap.put("commentType", 2);
            hashMap.put("secVideoUrl", sb.toString());
            hashMap.put("secVideoCover", sb5.toString());
            hashMap.put("imageSize", sb3.toString());
        } else if (i2 == 3) {
            hashMap.put("commentType", 3);
        }
        ApiImplService.Companion.getApiImplService().saveTopicComment(hashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.service.TopicPublishService.2
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                TopicPublishService.this.publishInfo.setPublishTopicFlag(2);
                RxBus.getDefault().post(TopicPublishService.this.publishInfo);
                TopicPublishUtils.INSTANCE.setPublishInfo(TopicPublishService.this.publishInfo);
                TopicPublishService.this.stopSelf();
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                TopicPublishService.this.publishInfo.setPublishTopicFlag(3);
                RxBus.getDefault().post(TopicPublishService.this.publishInfo);
                TopicPublishUtils.INSTANCE.setPublishInfo(TopicPublishService.this.publishInfo);
            }
        });
    }

    protected String stringForTime(long j) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        int i = ((int) j) / 1000;
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i4 = i / 3600;
        sb.setLength(0);
        return i4 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<LocalMedia> buildVideoCover(ArrayList<LocalMedia> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList2.get(i);
            Bitmap compressImage = BitmapUtil.compressImage(ThumbnailUtils.createVideoThumbnail(localMedia.getPath(), 2));
            if (compressImage != null) {
                File imageCacheDir = FileUtil.getImageCacheDir();
                File file = new File(imageCacheDir, MD5Util.md5(localMedia.getPath()) + ".png");
                if (BitmapUtil.saveImage(compressImage, file.getPath())) {
                    LocalMedia localMedia2 = new LocalMedia();
                    localMedia2.setPath(file.getPath());
                    localMedia2.setWidth(compressImage.getWidth());
                    localMedia2.setHeight(compressImage.getHeight());
                    localMedia2.setMimeType(PictureMimeType.ofImage());
                    localMedia2.setCover(true);
                    this.publishInfo.setVideoCover(file.getPath());
                    arrayList.add(localMedia2);
                    compressImage.recycle();
                    this.publishInfo.setPublishTopicFlag(1);
                    RxBus.getDefault().post(this.publishInfo);
                }
            }
        }
        return arrayList;
    }

    private void asynBuildImage(final ArrayList<LocalMedia> arrayList, final int i) {
        Observable create = Observable.create(new ObservableOnSubscribe<ArrayList<LocalMedia>>() { // from class: com.one.tomato.service.TopicPublishService.3
            @Override // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter<ArrayList<LocalMedia>> observableEmitter) throws Exception {
                TopicPublishService topicPublishService = TopicPublishService.this;
                ArrayList<LocalMedia> arrayList2 = arrayList;
                topicPublishService.buildVideoCover(arrayList2);
                observableEmitter.onNext(arrayList2);
                observableEmitter.onComplete();
            }
        });
        create.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ArrayList<LocalMedia>>() { // from class: com.one.tomato.service.TopicPublishService.4
            public void accept(ArrayList<LocalMedia> arrayList2) throws Exception {
                TopicPublishService.this.uploadTT(i, arrayList2);
            }
        });
    }
}
