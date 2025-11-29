package com.seven.movie.uploadfilm.app.service;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.uploadfilm.log.LogCtl;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.Luban;

@Route(name = "图片视频转换重命名", path = RouterHub.UploadComponent.UPLOAD_CONVERSION_RENAME_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\rj\b\u0012\u0004\u0012\u00020\n`\u000e0\fH\u0016J\u0016\u0010\u000f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0016J\"\u0010\u0010\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/ConversionRenameServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "()V", "getCompressPic", "", "context", "Landroid/content/Context;", "paths", "", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLogInfo", "getVideoInfo", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "moviePath", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class ConversionRenameServiceImpl extends HBizService implements ConversionRenameService {
    @Override // com.seven.movie.commonservice.lvideo.service.ConversionRenameService
    public void getVideoInfo(@NotNull final PostContent postContent, @NotNull final NetModelCallback<PostContent> callback) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable.create(new ObservableOnSubscribe<VideoInfo>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getVideoInfo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(@NotNull ObservableEmitter<VideoInfo> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ConversionRenameServiceImpl.this.getVideoInfo(postContent.getVodPath(), emitter);
            }
        }).subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<VideoInfo>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getVideoInfo$2
            public final void accept(@NotNull VideoInfo videoInfo) {
                Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
                LocalVideoInfo localVideoInfo = new LocalVideoInfo(PostContent.this.getVodPath());
                PostContent.this.setDuration(videoInfo.getDuration());
                PostContent.this.setSize(localVideoInfo.getSize() / 1024);
                PostContent.this.setRotate(videoInfo.getRotate());
                PostContent.this.setDimension(localVideoInfo.getDimension());
                if (!Intrinsics.areEqual(videoInfo.getCodec(), "h264")) {
                    callback.onFail("上传视频仅能h264编码.mp4的影片");
                } else {
                    callback.onSuccess(PostContent.this);
                }
            }
        }, new Consumer<Throwable>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getVideoInfo$3
            public final void accept(@Nullable Throwable th) {
                NetModelCallback.this.onFail(th != null ? th.getMessage() : null);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.seven.movie.commonres.widget.dialog.LoadingDialog] */
    @Override // com.seven.movie.commonservice.lvideo.service.ConversionRenameService
    public void getLogInfo(@NotNull NetModelCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LogCtl logCtl = new LogCtl();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        objectRef.element = new LoadingDialog(topActivity);
        ((LoadingDialog) objectRef.element).showDialog();
        logCtl.fetchLogPath(new ConversionRenameServiceImpl$getLogInfo$1(objectRef, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getVideoInfo(String str, final ObservableEmitter<VideoInfo> observableEmitter) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new ConcatVideoListener() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getVideoInfo$4
            @Override // com.ffmpeg.util.ConcatVideoListener
            public /* synthetic */ void onProgress(int i) {
                ConcatVideoListener.CC.$default$onProgress(this, i);
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onError(int i) {
                ObservableEmitter observableEmitter2 = ObservableEmitter.this;
                if (observableEmitter2 != null) {
                    observableEmitter2.onError(new Throwable("获取视频信息错误"));
                }
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onSuccess(@NotNull String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                ObservableEmitter observableEmitter2 = ObservableEmitter.this;
                if (observableEmitter2 != null) {
                    observableEmitter2.onComplete();
                }
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onInfo(@NotNull VideoInfo videoInfo) {
                Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
                ObservableEmitter observableEmitter2 = ObservableEmitter.this;
                if (observableEmitter2 != null) {
                    observableEmitter2.onNext(videoInfo);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.ConversionRenameService
    public void getCompressPic(@NotNull final Context context, @NotNull List<String> paths, @NotNull final NetModelCallback<ArrayList<String>> callback) {
        int collectionSizeOrDefault;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(callback, "callback");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(paths, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (String str : paths) {
            if (VideoPathUtils.isContent(str)) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                str = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(str));
            }
            arrayList.add(new File(VideoPathUtils.getCopyNewPicPath(str)));
        }
        Flowable.just(arrayList).observeOn(Schedulers.m107io()).map(new Function<List<? extends File>, List<? extends File>>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getCompressPic$1
            public final List<File> apply(@NotNull List<? extends File> list) {
                int collectionSizeOrDefault2;
                Intrinsics.checkNotNullParameter(list, "list");
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                for (File file : list) {
                    arrayList2.add(file.getAbsolutePath());
                }
                return Luban.with(context).setTargetDir(FileUtil.getHlwUpLoadMovieCachePath()).load(arrayList2).get();
            }
        }).observeOn(AndroidSchedulers.mainThread()).doOnError(new Consumer<Throwable>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getCompressPic$2
            public final void accept(Throwable th) {
                NetModelCallback.this.onFail(th.getMessage());
            }
        }).onErrorResumeNext(Flowable.empty()).subscribe(new Consumer<List<? extends File>>() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getCompressPic$3
            public final void accept(List<? extends File> list) {
                ArrayList arrayList2 = new ArrayList();
                Intrinsics.checkNotNullExpressionValue(list, "list");
                for (File file : list) {
                    arrayList2.add(file.getAbsolutePath());
                }
                NetModelCallback.this.onSuccess(arrayList2);
            }
        });
    }
}
